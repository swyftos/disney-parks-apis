package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j82 implements z10 {
    @Override // com.snap.camerakit.internal.z10
    public final String a(Object obj) {
        Long l = (Long) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (l.longValue() < 0) {
            throw new IllegalArgumentException("Timeout too small");
        }
        if (l.longValue() < 100000000) {
            return l + "n";
        }
        if (l.longValue() < 100000000000L) {
            return timeUnit.toMicros(l.longValue()) + "u";
        }
        if (l.longValue() < 100000000000000L) {
            return timeUnit.toMillis(l.longValue()) + "m";
        }
        if (l.longValue() < 100000000000000000L) {
            return timeUnit.toSeconds(l.longValue()) + "S";
        }
        if (l.longValue() < 6000000000000000000L) {
            return timeUnit.toMinutes(l.longValue()) + "M";
        }
        return timeUnit.toHours(l.longValue()) + "H";
    }

    @Override // com.snap.camerakit.internal.z10
    public final Object a(String str) {
        if (str.length() > 0) {
            if (str.length() <= 9) {
                long j = Long.parseLong(str.substring(0, str.length() - 1));
                char cCharAt = str.charAt(str.length() - 1);
                if (cCharAt == 'H') {
                    return Long.valueOf(TimeUnit.HOURS.toNanos(j));
                }
                if (cCharAt == 'M') {
                    return Long.valueOf(TimeUnit.MINUTES.toNanos(j));
                }
                if (cCharAt == 'S') {
                    return Long.valueOf(TimeUnit.SECONDS.toNanos(j));
                }
                if (cCharAt == 'u') {
                    return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j));
                }
                if (cCharAt == 'm') {
                    return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
                }
                if (cCharAt == 'n') {
                    return Long.valueOf(j);
                }
                throw new IllegalArgumentException("Invalid timeout unit: " + cCharAt);
            }
            throw new IllegalArgumentException("bad timeout format");
        }
        throw new IllegalArgumentException("empty timeout");
    }
}
