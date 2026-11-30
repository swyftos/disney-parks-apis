package lh0;

import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes3.dex */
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
        com.microblink.blinkcard.util.b.a(this, "Surface changed to size: {}x{}, format: {}", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i));
        k kVar = this.a;
        d2 d2Var = kVar.f;
        if (d2Var == null || d2Var.a != i2 || d2Var.b != i3 || kVar.c == null) {
            return;
        }
        com.microblink.blinkcard.util.b.a(this, "Setting surface holder fixed size to {}", d2Var);
        k kVar2 = this.a;
        SurfaceHolder surfaceHolder2 = kVar2.c;
        d2 d2Var2 = kVar2.f;
        surfaceHolder2.setFixedSize(d2Var2.a, d2Var2.b);
        k kVar3 = this.a;
        kVar3.d = true;
        kVar3.a.b(new Runnable() { // from class: lh0.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        com.microblink.blinkcard.util.b.g(this, "Surface has been created!", new Object[0]);
        k kVar = this.a;
        kVar.c = surfaceHolder;
        d2 d2Var = kVar.f;
        if (d2Var != null) {
            surfaceHolder.setFixedSize(d2Var.a, d2Var.b);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.microblink.blinkcard.util.b.g(this, "Surface is being destroyed", new Object[0]);
        if (this.a.c != null) {
            com.microblink.blinkcard.util.b.g(this, "Removing callback from surface holder", new Object[0]);
            this.a.c.removeCallback(this);
            this.a.c = null;
        }
    }
}
