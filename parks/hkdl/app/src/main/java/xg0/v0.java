package xg0;

import android.view.SurfaceHolder;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class v0 implements SurfaceHolder.Callback {
    public final /* synthetic */ k a;

    public v0(k kVar) {
        this.a = kVar;
    }

    public final void a() {
        this.a.b.a.r();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        zg0.e.a(this, "Surface changed to size: {}x{}, format: {}", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i));
        k kVar = this.a;
        c2 c2Var = kVar.f;
        if (c2Var == null || c2Var.a != i2 || c2Var.b != i3 || kVar.c == null) {
            return;
        }
        zg0.e.a(this, "Setting surface holder fixed size to {}", c2Var);
        k kVar2 = this.a;
        SurfaceHolder surfaceHolder2 = kVar2.c;
        c2 c2Var2 = kVar2.f;
        surfaceHolder2.setFixedSize(c2Var2.a, c2Var2.b);
        k kVar3 = this.a;
        kVar3.d = true;
        kVar3.a.b(new Runnable() { // from class: xg0.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        zg0.e.g(this, "Surface has been created!", new Object[0]);
        k kVar = this.a;
        kVar.c = surfaceHolder;
        c2 c2Var = kVar.f;
        if (c2Var != null) {
            surfaceHolder.setFixedSize(c2Var.a, c2Var.b);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        zg0.e.g(this, "Surface is being destroyed", new Object[0]);
        if (this.a.c != null) {
            zg0.e.g(this, "Removing callback from surface holder", new Object[0]);
            this.a.c.removeCallback(this);
            this.a.c = null;
        }
    }
}
