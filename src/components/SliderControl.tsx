import React from 'react';
import { Minus, Plus } from 'lucide-react';

interface SliderControlProps {
  title: string;
  subtitle: string;
  value: number;
  min?: number;
  max?: number;
  unit?: string;
  accentColor?: string;
  onChange: (value: number) => void;
}

export const SliderControl: React.FC<SliderControlProps> = ({
  title,
  subtitle,
  value,
  min = 0,
  max = 200,
  unit = '',
  accentColor = '#00E5FF',
  onChange,
}) => {
  const percent = ((value - min) / (max - min)) * 100;

  return (
    <div className="space-y-2.5">
      <div className="flex items-start justify-between gap-3">
        <div className="min-w-0">
          <p className="text-sm font-semibold text-slate-100">{title}</p>
          <p className="text-xs text-slate-400">{subtitle}</p>
        </div>
        <span
          className="shrink-0 font-mono text-sm font-bold tabular-nums"
          style={{ color: accentColor }}
        >
          {unit ? `${value}${unit}` : `${value} / ${max}`}
        </span>
      </div>

      <div className="flex items-center gap-2.5">
        <button
          type="button"
          aria-label={`Decrease ${title}`}
          onClick={() => onChange(Math.max(min, value - 1))}
          className="flex h-10 w-10 shrink-0 items-center justify-center rounded-lg border border-[#222C42] bg-[#151C2C] text-slate-200 transition-colors hover:border-[#00E5FF]/50 hover:text-white active:scale-95"
        >
          <Minus className="h-4 w-4" />
        </button>

        <input
          type="range"
          min={min}
          max={max}
          value={value}
          aria-label={title}
          onChange={(e) => onChange(Number(e.target.value))}
          className="neon-slider w-full"
          style={{
            background: `linear-gradient(to right, ${accentColor} 0%, ${accentColor} ${percent}%, #1B2336 ${percent}%, #1B2336 100%)`,
          }}
        />

        <button
          type="button"
          aria-label={`Increase ${title}`}
          onClick={() => onChange(Math.min(max, value + 1))}
          className="flex h-10 w-10 shrink-0 items-center justify-center rounded-lg border border-[#222C42] bg-[#151C2C] text-slate-200 transition-colors hover:border-[#00E5FF]/50 hover:text-white active:scale-95"
        >
          <Plus className="h-4 w-4" />
        </button>
      </div>
    </div>
  );
};
