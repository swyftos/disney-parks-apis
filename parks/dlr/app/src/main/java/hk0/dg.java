package hk0;

import android.media.AudioTimestamp;
import android.os.SystemClock;
import java.util.EnumMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dg {
    public final i6 a;
    public final boolean b;
    public final m3 c;
    public final ReentrantReadWriteLock d;
    public final EnumMap e;
    public final cj f;

    public dg(jf mediaTransaction, i6 clock) {
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.a = clock;
        this.b = false;
        this.c = new m3("AudioRecordingTracker", mediaTransaction);
        this.d = new ReentrantReadWriteLock();
        this.e = new EnumMap(xa.class);
        this.f = new cj();
    }

    public static long a(AudioTimestamp audioTimestamp, ym audioConfig) {
        Intrinsics.checkNotNullParameter(audioTimestamp, "audioTimestamp");
        Intrinsics.checkNotNullParameter(audioConfig, "audioConfig");
        double d = audioTimestamp.nanoTime;
        double d2 = audioTimestamp.framePosition;
        audioConfig.getClass();
        return TimeUnit.NANOSECONDS.toMillis((long) (d - ((d2 / ((double) 44100)) * 1000000000)));
    }

    public static Long e(bg audioRecord, ym audioConfig) {
        Intrinsics.checkNotNullParameter(audioRecord, "audioRecord");
        Intrinsics.checkNotNullParameter(audioConfig, "audioConfig");
        AudioTimestamp audioTimestamp = new AudioTimestamp();
        if (audioRecord.e(audioTimestamp) == 0) {
            return Long.valueOf(a(audioTimestamp, audioConfig));
        }
        return null;
    }

    public final long b(xa event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lock lock = this.d.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
        lock.lock();
        try {
            Long l = (Long) this.e.get(event);
            if (l == null) {
                l = -1L;
            }
            Intrinsics.checkNotNullExpressionValue(l, "definedEventTimestampsMs[event] ?: INVALID");
            long jLongValue = l.longValue();
            Long l2 = (Long) this.e.get(xa.FIRST_VIDEO_FRAME);
            if (l2 == null) {
                l2 = Long.MIN_VALUE;
            }
            Intrinsics.checkNotNullExpressionValue(l2, "definedEventTimestampsMs…] ?: INVALID_ARRIVAL_TIME");
            long jG = g() - Math.max(jLongValue, l2.longValue());
            m3 m3Var = this.c;
            cd message = new cd(event, jLongValue, jG);
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return jLongValue != -1 ? jG : -1L;
        } finally {
            lock.unlock();
        }
    }

    public final long c(yb section) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(section, "section");
        Lock lock = this.d.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
        lock.lock();
        try {
            if (this.e.containsKey(section.b()) && this.e.containsKey(section.a())) {
                Object obj = this.e.get(section.a());
                Intrinsics.checkNotNull(obj);
                long jLongValue2 = ((Number) obj).longValue();
                Object obj2 = this.e.get(section.b());
                Intrinsics.checkNotNull(obj2);
                jLongValue = jLongValue2 - ((Number) obj2).longValue();
            } else {
                jLongValue = -1;
            }
            m3 m3Var = this.c;
            be message = new be(section, jLongValue);
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return jLongValue;
        } finally {
            lock.unlock();
        }
    }

    public final cj d() {
        return this.f;
    }

    public final void f(xa event, long j) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lock lockWriteLock = this.d.writeLock();
        Intrinsics.checkNotNullExpressionValue(lockWriteLock, "readWriteLock.writeLock()");
        lockWriteLock.lock();
        try {
            if (this.e.containsKey(event)) {
                m3 m3Var = this.c;
                xe message = new xe(event);
                m3Var.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
            }
            this.e.put(event, Long.valueOf(j));
            Unit unit = Unit.INSTANCE;
        } finally {
            lockWriteLock.unlock();
        }
    }

    public final long g() {
        if (this.b) {
            ((ob) this.a).getClass();
            return SystemClock.uptimeMillis();
        }
        ((ob) this.a).getClass();
        return System.currentTimeMillis();
    }
}
