package xg0;

import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c5 extends OrientationEventListener {
    public final gg0.b a;
    public gg0.a b;
    public final int c;

    public c5(p4 p4Var, gg0.b bVar) {
        super(p4Var.b);
        this.a = bVar;
        int rotation = ((WindowManager) p4Var.b.getApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (l2.d(p4Var.b)) {
            zg0.e.a(this, "Screen is in portrait", new Object[0]);
            if (rotation == 0) {
                zg0.e.a(this, "Screen orientation is 0", new Object[0]);
                this.c = 0;
            } else if (rotation == 2) {
                zg0.e.a(this, "Screen orientation is 180", new Object[0]);
                this.c = 0;
            } else if (rotation == 3) {
                zg0.e.a(this, "Screen orientation is 270", new Object[0]);
                this.c = 270;
            } else {
                zg0.e.a(this, "Screen orientation is 90", new Object[0]);
                this.c = 270;
            }
        } else {
            zg0.e.a(this, "Screen is in landscape", new Object[0]);
            if (rotation == 1) {
                zg0.e.a(this, "Screen orientation is 90", new Object[0]);
                this.c = 0;
            } else if (rotation == 3) {
                zg0.e.a(this, "Screen orientation is 270", new Object[0]);
                this.c = 0;
            } else if (rotation == 0) {
                zg0.e.a(this, "Screen orientation is 0", new Object[0]);
                this.c = 270;
            } else {
                zg0.e.a(this, "Screen orientation is 180", new Object[0]);
                this.c = 270;
            }
        }
        zg0.e.a(this, "Calculated degrees offset: {}", Integer.valueOf(this.c));
        if (this.c == 270) {
            zg0.e.a(this, "Natural Orientation is landscape", new Object[0]);
            u5 u5VarA = p4Var.a();
            if (u5VarA != null ? p4Var.h(u5VarA.i) : false) {
                this.c = 90;
            } else {
                this.c = 270;
            }
        } else {
            zg0.e.a(this, "Natural Orientation is portrait", new Object[0]);
        }
        this.b = gg0.a.ORIENTATION_UNKNOWN;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        gg0.a aVar;
        int i2 = this.c;
        gg0.b bVar = this.a;
        if (bVar == null || i == -1) {
            return;
        }
        int i3 = (i + i2) % 360;
        if (i3 < 0) {
            aVar = this.b;
        } else if (i3 >= 315 || i3 < 45) {
            aVar = gg0.a.ORIENTATION_PORTRAIT;
        } else if (i3 >= 45 && i3 < 135) {
            aVar = gg0.a.ORIENTATION_LANDSCAPE_LEFT;
        } else if (i3 < 135 || i3 >= 225) {
            aVar = (i3 < 225 || i3 >= 315) ? this.b : gg0.a.ORIENTATION_LANDSCAPE_RIGHT;
        } else {
            aVar = gg0.a.ORIENTATION_PORTRAIT_UPSIDE;
        }
        if (aVar != this.b) {
            this.b = aVar;
            bVar.a(aVar);
        }
    }
}
