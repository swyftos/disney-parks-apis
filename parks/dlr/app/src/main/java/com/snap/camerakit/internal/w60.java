package com.snap.camerakit.internal;

import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w60 extends ac {
    public static final ny2 m;
    public static final gk1 n;
    public final ux1 a;
    public SSLSocketFactory e;
    public final zo5 b = fz5.c;
    public vi1 c = n;
    public vi1 d = new gk1(hi2.q);
    public final ny2 f = m;
    public c56 g = c56.TLS;
    public final long h = LongCompanionObject.MAX_VALUE;
    public final long i = hi2.l;
    public final int j = 65535;
    public final int k = 4194304;
    public final int l = IntCompanionObject.MAX_VALUE;

    static {
        Logger.getLogger(w60.class.getName());
        yd2 yd2VarA = new yd2(ny2.e).b(q14.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, q14.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, q14.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, q14.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, q14.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, q14.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256).a(yj0.TLS_1_2);
        if (!yd2VarA.a) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        yd2VarA.d = true;
        m = new ny2(yd2VarA);
        TimeUnit.DAYS.toNanos(1000L);
        n = new gk1(new el5());
        EnumSet.of(fp.MTLS, fp.CUSTOM_MANAGERS);
    }

    public w60(String str) {
        this.a = new ux1(str, new nb(this), new w1(this));
    }
}
