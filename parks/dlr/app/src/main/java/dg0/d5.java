package dg0;

import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes8.dex */
public final class d5 extends OrientationEventListener {
    public final mf0.b a;
    public mf0.a b;
    public final int c;

    public d5(q4 q4Var, mf0.b bVar) {
        super(q4Var.b);
        this.a = bVar;
        int rotation = ((WindowManager) q4Var.b.getApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (m2.d(q4Var.b)) {
            com.microblink.blinkcard.util.b.a(this, "Screen is in portrait", new Object[0]);
            if (rotation == 0) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 0", new Object[0]);
                this.c = 0;
            } else if (rotation == 2) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 180", new Object[0]);
                this.c = 0;
            } else if (rotation == 3) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 270", new Object[0]);
                this.c = 270;
            } else {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 90", new Object[0]);
                this.c = 270;
            }
        } else {
            com.microblink.blinkcard.util.b.a(this, "Screen is in landscape", new Object[0]);
            if (rotation == 1) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 90", new Object[0]);
                this.c = 0;
            } else if (rotation == 3) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 270", new Object[0]);
                this.c = 0;
            } else if (rotation == 0) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 0", new Object[0]);
                this.c = 270;
            } else {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 180", new Object[0]);
                this.c = 270;
            }
        }
        com.microblink.blinkcard.util.b.a(this, "Calculated degrees offset: {}", Integer.valueOf(this.c));
        if (this.c == 270) {
            com.microblink.blinkcard.util.b.a(this, "Natural Orientation is landscape", new Object[0]);
            v5 v5VarA = q4Var.a();
            if (v5VarA != null ? q4Var.h(v5VarA.i) : false) {
                this.c = 90;
            } else {
                this.c = 270;
            }
        } else {
            com.microblink.blinkcard.util.b.a(this, "Natural Orientation is portrait", new Object[0]);
        }
        this.b = mf0.a.ORIENTATION_UNKNOWN;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        mf0.a aVar;
        int i2 = this.c;
        mf0.b bVar = this.a;
        if (bVar == null || i == -1) {
            return;
        }
        int i3 = (i + i2) % 360;
        if (i3 < 0) {
            aVar = this.b;
        } else if (i3 >= 315 || i3 < 45) {
            aVar = mf0.a.ORIENTATION_PORTRAIT;
        } else if (i3 >= 45 && i3 < 135) {
            aVar = mf0.a.ORIENTATION_LANDSCAPE_LEFT;
        } else if (i3 < 135 || i3 >= 225) {
            aVar = (i3 < 225 || i3 >= 315) ? this.b : mf0.a.ORIENTATION_LANDSCAPE_RIGHT;
        } else {
            aVar = mf0.a.ORIENTATION_PORTRAIT_UPSIDE;
        }
        if (aVar != this.b) {
            this.b = aVar;
            bVar.a(aVar);
        }
    }
}
