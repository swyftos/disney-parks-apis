package dg0;

import com.microblink.blinkcard.hardware.camera.Camera2Frame;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 implements e {
    public final /* synthetic */ t0 a;
    public final /* synthetic */ a b;

    public w0(a aVar, t0 t0Var) {
        this.b = aVar;
        this.a = t0Var;
    }

    @Override // dg0.e
    public final i6 a() {
        t0 t0Var = this.a;
        a aVar = this.b;
        ((x3) t0Var).getClass();
        return new Camera2Frame(aVar);
    }
}
