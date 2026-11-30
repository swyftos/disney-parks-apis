package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class qp {
    public static final se5 a;
    public static final se5 b;
    public static final se5 c;
    public static final se5 d;
    public static final se5 e;
    public static final se5 f;

    static {
        yn3 yn3Var = se5.g;
        a = new se5(yn3Var, Constants.HTTPS_SCHEME);
        b = new se5(yn3Var, Constants.HTTP_SCHEME);
        yn3 yn3Var2 = se5.e;
        c = new se5(yn3Var2, HybridContentServer.WebRequestMethodType.POST);
        d = new se5(yn3Var2, HybridContentServer.WebRequestMethodType.GET);
        e = new se5(hi2.i.a, "application/grpc");
        f = new se5("te", "trailers");
    }
}
