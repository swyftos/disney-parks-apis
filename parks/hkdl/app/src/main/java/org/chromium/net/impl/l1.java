package org.chromium.net.impl;

import android.content.Context;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class l1 extends g0 {
    private static final AtomicLong r = new AtomicLong(0);
    private static final t0.d s = L();

    public l1(Context context) {
        super(context, s);
    }

    private static t0.d L() {
        ClassLoader classLoader = g0.class.getClassLoader();
        if (ll0.a.e) {
            return t0.d.CRONET_SOURCE_PLATFORM;
        }
        return !org.chromium.net.i.class.getClassLoader().equals(classLoader) ? t0.d.CRONET_SOURCE_PLAY_SERVICES : t0.d.CRONET_SOURCE_STATICALLY_LINKED;
    }

    static t0.d M() {
        return s;
    }

    @Override // org.chromium.net.m
    public org.chromium.net.i a() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (u() == null) {
            I(s());
        }
        CronetUrlRequestContext cronetUrlRequestContext = new CronetUrlRequestContext(this, jUptimeMillis);
        this.n = 0L;
        return cronetUrlRequestContext;
    }

    @Override // org.chromium.net.impl.g0, org.chromium.net.m
    public /* bridge */ /* synthetic */ org.chromium.net.m b(boolean z) {
        return super.b(z);
    }

    @Override // org.chromium.net.impl.g0, org.chromium.net.m
    public /* bridge */ /* synthetic */ org.chromium.net.m c(boolean z) {
        return super.c(z);
    }

    @Override // org.chromium.net.impl.g0, org.chromium.net.m
    public /* bridge */ /* synthetic */ org.chromium.net.m d(int i, long j) {
        return super.d(i, j);
    }

    @Override // org.chromium.net.impl.g0, org.chromium.net.m
    public /* bridge */ /* synthetic */ org.chromium.net.m e(boolean z) {
        return super.e(z);
    }

    @Override // org.chromium.net.impl.g0, org.chromium.net.m
    protected long f() {
        AtomicLong atomicLong = r;
        atomicLong.compareAndSet(0L, this.a.a());
        return atomicLong.get();
    }

    @Override // org.chromium.net.impl.g0, org.chromium.net.m
    public /* bridge */ /* synthetic */ org.chromium.net.m g(String str) {
        return super.g(str);
    }
}
