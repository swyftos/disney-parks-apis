package xg0;

import com.microblink.blinkcard.hardware.camera.Camera1Frame;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class i5 implements e {
    public final /* synthetic */ t0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ g6 e;
    public final /* synthetic */ e2 f;

    public i5(e2 e2Var, t0 t0Var, int i, int i2, int i3, g6 g6Var) {
        this.f = e2Var;
        this.a = t0Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = g6Var;
    }

    @Override // xg0.e
    public final h6 a() {
        t0 t0Var = this.a;
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        e2 e2Var = this.f;
        g6 g6Var = this.e;
        ((w3) t0Var).getClass();
        return new Camera1Frame(i, i2, i3, e2Var, g6Var);
    }
}
