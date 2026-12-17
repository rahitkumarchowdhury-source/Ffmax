import React, { useRef, useState } from 'react';

interface Point {
  x: number;
  y: number;
}

interface DragPracticePadProps {
  dragSpeedSetting: number;
  fireButtonSizePercent: number;
  targetAngleDeg: number;
  hits: number;
  onHeadshotHit: () => void;
}

export const DragPracticePad: React.FC<DragPracticePadProps> = ({
  dragSpeedSetting,
  fireButtonSizePercent,
  targetAngleDeg,
  hits,
  onHeadshotHit,
}) => {
  const containerRef = useRef<HTMLDivElement | null>(null);
  const [trail, setTrail] = useState<Point[]>([]);
  const [isDragging, setIsDragging] = useState(false);
  const startTimeRef = useRef<number>(0);
  const [feedback, setFeedback] = useState<{ text: string; tone: 'neutral' | 'cyan' | 'orange' | 'lime' }>({
    text: 'Drag upward from the Fire Button to the Head Zone to test your pull speed.',
    tone: 'neutral',
  });

  const getRelativePoint = (clientX: number, clientY: number): Point => {
    const rect = containerRef.current?.getBoundingClientRect();
    if (!rect) return { x: 0, y: 0 };
    return {
      x: clientX - rect.left,
      y: clientY - rect.top,
    };
  };

  const handlePointerDown = (e: React.PointerEvent<HTMLDivElement>) => {
    e.currentTarget.setPointerCapture(e.pointerId);
    const pt = getRelativePoint(e.clientX, e.clientY);
    setTrail([pt]);
    setIsDragging(true);
    startTimeRef.current = performance.now();
    setFeedback({ text: 'Dragging upward...', tone: 'cyan' });
  };

  const handlePointerMove = (e: React.PointerEvent<HTMLDivElement>) => {
    if (!isDragging) return;
    const pt = getRelativePoint(e.clientX, e.clientY);
    setTrail((prev) => [...prev, pt]);
  };

  const finishDrag = () => {
    if (!isDragging) return;
    setIsDragging(false);
    if (trail.length < 2) return;

    const first = trail[0];
    const last = trail[trail.length - 1];
    const dy = first.y - last.y;
    const dx = Math.abs(last.x - first.x);
    const elapsed = Math.max(1, Math.round(performance.now() - startTimeRef.current));
    const angle = Math.round((Math.atan2(dy, dx) * 180) / Math.PI);
    const speedFactor = Math.max(0.7, dragSpeedSetting / 70);
    const minPull = Math.round(75 / speedFactor);

    if (dy < minPull) {
      setFeedback({
        text: `Drag too short (${Math.round(dy)}px). Pull higher toward the Head Zone.`,
        tone: 'orange',
      });
    } else if (angle < targetAngleDeg - 22) {
      setFeedback({
        text: `Too sideways (${angle}°). Keep your swipe closer to vertical.`,
        tone: 'orange',
      });
    } else if (elapsed > 440) {
      setFeedback({
        text: `Swipe faster (${elapsed}ms). Aim for snappy 110–220ms drags.`,
        tone: 'orange',
      });
    } else {
      setFeedback({
        text: `Clean Headshot Drag! ${elapsed}ms · ${angle}° vertical angle`,
        tone: 'lime',
      });
      onHeadshotHit();
    }
  };

  const toneClass =
    feedback.tone === 'lime'
      ? 'text-[#00E676]'
      : feedback.tone === 'orange'
        ? 'text-[#FF5A1F]'
        : feedback.tone === 'cyan'
          ? 'text-[#00E5FF]'
          : 'text-slate-400';

  const fireDiameterPx = Math.round(fireButtonSizePercent * 1.15);

  const polylinePoints = trail.map((p) => `${p.x.toFixed(1)},${p.y.toFixed(1)}`).join(' ');

  return (
    <div className="space-y-3">
      <div className="flex items-center justify-between">
        <h3 className="text-base font-semibold text-slate-100">Interactive Drag Practice Pad</h3>
        <span className="font-mono text-sm font-semibold text-[#00E676] tabular-nums">
          Hits: {hits}
        </span>
      </div>

      <div
        ref={containerRef}
        onPointerDown={handlePointerDown}
        onPointerMove={handlePointerMove}
        onPointerUp={finishDrag}
        onPointerCancel={finishDrag}
        className="relative h-64 w-full select-none touch-none overflow-hidden rounded-xl border border-[#222C42] bg-[#07090F]"
      >
        {/* Subtle tactical grid */}
        <div
          aria-hidden="true"
          className="pointer-events-none absolute inset-0 opacity-25"
          style={{
            backgroundImage:
              'linear-gradient(to right, #1F293D 1px, transparent 1px), linear-gradient(to bottom, #1F293D 1px, transparent 1px)',
            backgroundSize: '28px 28px',
          }}
        />

        {/* Guide vertical corridor */}
        <div
          aria-hidden="true"
          className="pointer-events-none absolute left-1/2 top-[20%] h-[60%] w-0.5 -translate-x-1/2 bg-[#00E5FF]/20"
        />

        {/* Head Zone target */}
        <div className="pointer-events-none absolute left-1/2 top-[12%] flex -translate-x-1/2 flex-col items-center gap-1.5">
          <div className="flex h-14 w-14 items-center justify-center rounded-full border-2 border-[#FF5A1F] bg-[#FF5A1F]/15">
            <div className="h-2.5 w-2.5 rounded-full bg-[#FF5A1F]" />
          </div>
          <span className="font-mono text-[11px] font-semibold tracking-wide text-[#FF5A1F]">
            HEAD ZONE
          </span>
        </div>

        {/* Upper chest anchor */}
        <div className="pointer-events-none absolute left-1/2 top-[48%] h-7 w-7 -translate-x-1/2 -translate-y-1/2 rounded-full border border-slate-500/40" />

        {/* Fire Button target scaled by Fire Button Size % */}
        <div className="pointer-events-none absolute bottom-4 left-1/2 flex -translate-x-1/2 flex-col items-center gap-1.5">
          <div
            style={{ width: `${fireDiameterPx}px`, height: `${fireDiameterPx}px` }}
            className="flex items-center justify-center rounded-full border-2 border-[#00E5FF] bg-[#00E5FF]/15 transition-all duration-150"
          >
            <span className="font-mono text-[10px] font-bold text-[#00E5FF]">FIRE</span>
          </div>
          <span className="font-mono text-[11px] text-slate-400 tabular-nums">
            Size {fireButtonSizePercent}%
          </span>
        </div>

        {/* Drag Trail SVG */}
        <svg className="pointer-events-none absolute inset-0 h-full w-full">
          {trail.length > 1 && (
            <polyline
              fill="none"
              stroke="#00E676"
              strokeWidth="4"
              strokeLinecap="round"
              strokeLinejoin="round"
              points={polylinePoints}
            />
          )}
        </svg>
      </div>

      <p className={`text-sm font-medium ${toneClass}`}>{feedback.text}</p>
    </div>
  );
};
