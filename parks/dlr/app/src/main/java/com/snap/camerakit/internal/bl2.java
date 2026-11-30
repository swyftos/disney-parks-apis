package com.snap.camerakit.internal;

import com.looksery.sdk.DeviceMotionTracker;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bl2 extends ec2 implements hc {
    public final /* synthetic */ sx0 b;
    public final /* synthetic */ fc2 c;
    public final /* synthetic */ sc3 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ rq0 f;
    public final /* synthetic */ bd4 g;
    public final /* synthetic */ bd4 h;
    public final /* synthetic */ bd4 i;
    public final /* synthetic */ bd4 j;
    public final /* synthetic */ rk3 k;
    public final /* synthetic */ rk3 l;
    public final /* synthetic */ af1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl2(sx0 sx0Var, fc2 fc2Var, sc3 sc3Var, boolean z, rq0 rq0Var, bd4 bd4Var, bd4 bd4Var2, bd4 bd4Var3, bd4 bd4Var4, rk3 rk3Var, rk3 rk3Var2, af1 af1Var) {
        super(0);
        cv2 cv2Var = cv2.a;
        this.b = sx0Var;
        this.c = fc2Var;
        this.d = sc3Var;
        this.e = z;
        this.f = rq0Var;
        this.g = bd4Var;
        this.h = bd4Var2;
        this.i = bd4Var3;
        this.j = bd4Var4;
        this.k = rk3Var;
        this.l = rk3Var2;
        this.m = af1Var;
    }

    public static final void c(af1 af1Var) throws IOException {
        vc0.j(af1Var, "$activeDeviceMotionTracker");
        DeviceMotionTracker deviceMotionTracker = (DeviceMotionTracker) af1Var.a;
        if (deviceMotionTracker != null) {
            deviceMotionTracker.close();
        }
        af1Var.a = null;
    }

    @Override // com.snap.camerakit.internal.hc
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final gb2 a() {
        gb2 gb2Var = new gb2(this.b, this.c, this.d, this.e);
        rq0 rq0Var = this.f;
        bd4 bd4Var = this.g;
        bd4 bd4Var2 = this.h;
        bd4 bd4Var3 = this.i;
        bd4 bd4Var4 = this.j;
        cv2 cv2Var = cv2.a;
        rk3 rk3Var = this.k;
        rk3 rk3Var2 = this.l;
        final af1 af1Var = this.m;
        um0 um0Var = new um0();
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        gb2Var.d.a(rq0Var.i(um0Var, mv3Var, jw1Var));
        gb2Var.d.a(bd4Var.i(new bx0(rk3Var), mv3Var, jw1Var));
        gb2Var.d.a(bd4Var2.i(new u61(rk3Var2), mv3Var, jw1Var));
        gb2Var.d.a(bd4Var3.i(new wq1(gb2Var), mv3Var, jw1Var));
        gb2Var.d.a(bd4Var4.i(new za2(gb2Var), mv3Var, jw1Var));
        gb2Var.e.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.al2
            @Override // com.snap.camerakit.internal.jz4
            public final void run() throws IOException {
                bl2.c(af1Var);
            }
        }));
        return gb2Var;
    }
}
