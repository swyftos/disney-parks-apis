package xg0;

import com.microblink.blinkcard.hardware.camera.Camera2Frame;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class w0 implements e {
    public final /* synthetic */ t0 a;
    public final /* synthetic */ a b;

    public w0(a aVar, t0 t0Var) {
        this.b = aVar;
        this.a = t0Var;
    }

    @Override // xg0.e
    public final h6 a() {
        t0 t0Var = this.a;
        a aVar = this.b;
        ((w3) t0Var).getClass();
        return new Camera2Frame(aVar);
    }
}
