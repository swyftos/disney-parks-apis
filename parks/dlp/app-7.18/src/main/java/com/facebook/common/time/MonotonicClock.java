package com.facebook.common.time;

import com.facebook.common.internal.DoNotStrip;
import com.facebook.infer.annotation.Nullsafe;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@ThreadSafe
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface MonotonicClock {
    @DoNotStrip
    long nowNanos();

    @DoNotStrip
    default long now() {
        return TimeUnit.NANOSECONDS.toMillis(nowNanos());
    }

    static MonotonicClock of(Clock clock) {
        return new MonotonicClockWrapper(clock);
    }

    public static final class MonotonicClockWrapper implements MonotonicClock {
        private long mLast;
        private final Clock provider;

        private MonotonicClockWrapper(Clock clock) {
            this.provider = clock;
            this.mLast = clock.now();
        }

        @Override // com.facebook.common.time.MonotonicClock
        public long nowNanos() {
            return TimeUnit.MILLISECONDS.toNanos(now());
        }

        @Override // com.facebook.common.time.MonotonicClock
        public long now() {
            long jMax = Math.max(this.mLast, this.provider.now());
            this.mLast = jMax;
            return jMax;
        }
    }
}
