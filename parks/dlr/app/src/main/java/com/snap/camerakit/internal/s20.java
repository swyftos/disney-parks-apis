package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s20 extends k70 {
    public final /* synthetic */ wm0 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(p30 p30Var, wm0 wm0Var, long j, String str) {
        super(p30Var);
        this.b = wm0Var;
        this.c = j;
        this.d = str;
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void c(lg2 lg2Var, jg1 jg1Var) {
        vc0.j(lg2Var, "status");
        vc0.j(jg1Var, "trailers");
        this.b.getClass();
        ec6 ec6Var = ec6.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jA = ec6Var.a(timeUnit) - this.c;
        this.b.getClass();
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        String str = this.d + JwtParser.SEPARATOR_CHAR + lg2Var.a.b();
        cs1 cs1Var = this.b.a;
        String str2 = "grpc.request.count." + str;
        vc0.j(str2, "name");
        cs1Var.a(new ur4(str2, jConvert, 1L));
        this.b.a.a(new r56("grpc.request.latency." + str, jConvert, jA));
        this.a.c(lg2Var, jg1Var);
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void d(Object obj) {
        vc0.j(obj, "message");
        this.b.getClass();
        long jA = a.a.a(TimeUnit.MILLISECONDS);
        cs1 cs1Var = this.b.a;
        String str = "grpc.message.count." + this.d;
        vc0.j(str, "name");
        cs1Var.a(new ur4(str, jA, 1L));
        if (obj instanceof sm1) {
            int iA = ((sm1) obj).a(null);
            this.b.a.a(new x15("grpc.message.size." + this.d, jA, iA));
        }
        this.a.d(obj);
    }
}
