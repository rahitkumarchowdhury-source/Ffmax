import React from 'react';
import { CrosshairStyleKey } from '../data/panelModel';

interface CrosshairPreviewProps {
  style: CrosshairStyleKey;
  color: string;
  size: number;
  thickness: number;
  gap: number;
  opacity: number;
}

export const CrosshairPreview: React.FC<CrosshairPreviewProps> = ({
  style,
  color,
  size,
  thickness,
  gap,
  opacity,
}) => {
  const cx = 160;
  const cy = 110;

  return (
    <div className="relative flex h-56 w-full items-center justify-center overflow-hidden rounded-xl border border-[#222C42] bg-[#07090F]">
      <div
        aria-hidden="true"
        className="pointer-events-none absolute inset-0 opacity-25"
        style={{
          backgroundImage:
            'linear-gradient(to right, #1F293D 1px, transparent 1px), linear-gradient(to bottom, #1F293D 1px, transparent 1px)',
          backgroundSize: '28px 28px',
        }}
      />

      <svg viewBox="0 0 320 220" className="relative h-full w-full max-w-[360px]">
        {/* Head target reference circle */}
        <circle
          cx={cx}
          cy={cy}
          r={42}
          fill="none"
          stroke="rgba(148, 163, 184, 0.22)"
          strokeWidth="1.5"
          strokeDasharray="4 4"
        />

        <g opacity={opacity}>
          {style === 'CLASSIC_PLUS' && (
            <>
              <line
                x1={cx - gap - size}
                y1={cy}
                x2={cx - gap}
                y2={cy}
                stroke={color}
                strokeWidth={thickness}
                strokeLinecap="round"
              />
              <line
                x1={cx + gap}
                y1={cy}
                x2={cx + gap + size}
                y2={cy}
                stroke={color}
                strokeWidth={thickness}
                strokeLinecap="round"
              />
              <line
                x1={cx}
                y1={cy - gap - size}
                x2={cx}
                y2={cy - gap}
                stroke={color}
                strokeWidth={thickness}
                strokeLinecap="round"
              />
              <line
                x1={cx}
                y1={cy + gap}
                x2={cx}
                y2={cy + gap + size}
                stroke={color}
                strokeWidth={thickness}
                strokeLinecap="round"
              />
              <circle cx={cx} cy={cy} r={Math.max(2, thickness * 0.65)} fill={color} />
            </>
          )}

          {style === 'TACTICAL_DOT' && (
            <>
              <circle
                cx={cx}
                cy={cy}
                r={size * 0.6}
                fill="none"
                stroke={color}
                strokeOpacity={0.38}
                strokeWidth={thickness}
              />
              <circle cx={cx} cy={cy} r={Math.max(3.5, thickness * 1.35)} fill={color} />
            </>
          )}

          {style === 'CIRCLE_RETICLE' && (
            <>
              <circle
                cx={cx}
                cy={cy}
                r={size * 0.85}
                fill="none"
                stroke={color}
                strokeWidth={thickness}
              />
              <circle cx={cx} cy={cy} r={Math.max(2.5, thickness)} fill={color} />
              <line
                x1={cx - size - gap * 0.5}
                y1={cy}
                x2={cx - size * 0.6}
                y2={cy}
                stroke={color}
                strokeWidth={thickness}
                strokeLinecap="round"
              />
              <line
                x1={cx + size * 0.6}
                y1={cy}
                x2={cx + size + gap * 0.5}
                y2={cy}
                stroke={color}
                strokeWidth={thickness}
                strokeLinecap="round"
              />
            </>
          )}

          {style === 'DIAMOND' && (
            <>
              <polygon
                points={`${cx},${cy - (size * 0.85 + gap * 0.4)} ${cx + (size * 0.85 + gap * 0.4)},${cy} ${cx},${cy + (size * 0.85 + gap * 0.4)} ${cx - (size * 0.85 + gap * 0.4)},${cy}`}
                fill="none"
                stroke={color}
                strokeWidth={thickness}
                strokeLinejoin="round"
              />
              <circle cx={cx} cy={cy} r={Math.max(3, thickness * 1.1)} fill={color} />
            </>
          )}
        </g>
      </svg>
    </div>
  );
};
