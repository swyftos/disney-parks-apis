package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m93 {
    public static final Logger c = Logger.getLogger(m93.class.getName());
    public final String a;
    public final AtomicLong b;

    public m93(long j) {
        AtomicLong atomicLong = new AtomicLong();
        this.b = atomicLong;
        if (!(j > 0)) {
            throw new IllegalArgumentException("value must be positive");
        }
        this.a = "keepalive time nanos";
        atomicLong.set(j);
    }
}
