package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensUriDataHandler;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class at3 implements ik2 {
    public final b56 a;
    public final LensUriDataHandler b;
    public final AtomicBoolean c;
    public final x53 d;
    public final mo2 e;
    public final et4 f;

    public at3(b56 b56Var, LensUriDataHandler lensUriDataHandler) {
        vc0.j(b56Var, "lensRepository");
        vc0.j(lensUriDataHandler, "lensUriDataHandler");
        this.a = b56Var;
        this.b = lensUriDataHandler;
        this.c = new AtomicBoolean();
        x53 x53VarJ = x53.J();
        x53VarJ.L();
        this.d = x53VarJ;
        this.e = new mo2() { // from class: com.snap.camerakit.internal.ts3
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                at3.b(this.a, (wb0) obj);
            }
        };
        this.f = new et4(new gj3(this));
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.ik2, com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.c.compareAndSet(false, true)) {
            this.b.close();
        }
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return (bd4) this.f.getValue();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.get();
    }

    public static final void b(at3 at3Var, wb0 wb0Var) {
        vc0.j(at3Var, "this$0");
        vc0.j(wb0Var, "it");
        at3Var.d.a(wb0Var);
    }

    @Override // com.snap.camerakit.internal.ik2
    public final boolean e(wb0 wb0Var) {
        return this.b.canProcess(q43.c(wb0Var));
    }
}
