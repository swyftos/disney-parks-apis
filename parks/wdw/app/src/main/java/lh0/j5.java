package lh0;

import com.microblink.blinkcard.hardware.camera.Camera1Frame;

/* JADX INFO: loaded from: classes3.dex */
public final class j5 implements e {
    public final /* synthetic */ t0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ h6 e;
    public final /* synthetic */ f2 f;

    public j5(f2 f2Var, t0 t0Var, int i, int i2, int i3, h6 h6Var) {
        this.f = f2Var;
        this.a = t0Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = h6Var;
    }

    @Override // lh0.e
    public final i6 a() {
        t0 t0Var = this.a;
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        f2 f2Var = this.f;
        h6 h6Var = this.e;
        ((x3) t0Var).getClass();
        return new Camera1Frame(i, i2, i3, f2Var, h6Var);
    }
}
