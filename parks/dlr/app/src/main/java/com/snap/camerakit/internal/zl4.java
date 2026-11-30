package com.snap.camerakit.internal;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zl4 implements t64 {
    public final lj1 a;
    public final AtomicReference b;
    public final et4 c;

    public zl4(Context context, gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = l15.a();
        this.b = new AtomicReference();
        this.c = new et4(new s94(this));
        gb2Var.d.a(gb2Var.b(new bz3(context, this)));
    }

    public final void a(vv3 vv3Var) {
        fu0.a.a("DefaultGeoDataProcessor", "process: " + vv3Var, new Object[0]);
        if (vv3Var != null) {
            this.b.set(vv3Var.a);
        }
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return new mo2() { // from class: com.snap.camerakit.internal.yl4
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                this.a.a((vv3) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return (bd4) this.c.getValue();
    }
}
