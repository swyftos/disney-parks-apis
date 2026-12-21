package com.microblink.blinkcard.secured;

import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.hardware.orientation.OrientationChangeListener;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIllIlIll extends OrientationEventListener {
    public Orientation IlIllIlIIl;
    public final int IllIIIllII;
    public final OrientationChangeListener llIIlIlIIl;

    public llIllIlIll(llIIllllIl lliillllil, OrientationChangeListener orientationChangeListener) {
        super(lliillllil.IlIllIlIIl);
        this.llIIlIlIIl = orientationChangeListener;
        int rotation = ((WindowManager) lliillllil.IlIllIlIIl.getApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (IlllllIIll.llIIlIlIIl(lliillllil.IlIllIlIIl)) {
            Log.d(this, "Screen is in portrait", new Object[0]);
            if (rotation == 0) {
                Log.d(this, "Screen orientation is 0", new Object[0]);
                this.IllIIIllII = 0;
            } else if (rotation == 2) {
                Log.d(this, "Screen orientation is 180", new Object[0]);
                this.IllIIIllII = 0;
            } else if (rotation == 3) {
                Log.d(this, "Screen orientation is 270", new Object[0]);
                this.IllIIIllII = 270;
            } else {
                Log.d(this, "Screen orientation is 90", new Object[0]);
                this.IllIIIllII = 270;
            }
        } else {
            Log.d(this, "Screen is in landscape", new Object[0]);
            if (rotation == 1) {
                Log.d(this, "Screen orientation is 90", new Object[0]);
                this.IllIIIllII = 0;
            } else if (rotation == 3) {
                Log.d(this, "Screen orientation is 270", new Object[0]);
                this.IllIIIllII = 0;
            } else if (rotation == 0) {
                Log.d(this, "Screen orientation is 0", new Object[0]);
                this.IllIIIllII = 270;
            } else {
                Log.d(this, "Screen orientation is 180", new Object[0]);
                this.IllIIIllII = 270;
            }
        }
        Log.d(this, "Calculated degrees offset: {}", Integer.valueOf(this.IllIIIllII));
        if (this.IllIIIllII == 270) {
            Log.d(this, "Natural Orientation is landscape", new Object[0]);
            lllllIIIlI llllliiiliIlIllIlIIl = lliillllil.IlIllIlIIl();
            if (llllliiiliIlIllIlIIl != null ? lliillllil.llIIlIlIIl(llllliiiliIlIllIlIIl.lIIIIIllll) : false) {
                this.IllIIIllII = 90;
            } else {
                this.IllIIIllII = 270;
            }
        } else {
            Log.d(this, "Natural Orientation is portrait", new Object[0]);
        }
        this.IlIllIlIIl = Orientation.ORIENTATION_UNKNOWN;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        Orientation orientation;
        int i2 = this.IllIIIllII;
        OrientationChangeListener orientationChangeListener = this.llIIlIlIIl;
        if (orientationChangeListener == null || i == -1) {
            return;
        }
        int i3 = (i + i2) % 360;
        if (i3 < 0) {
            orientation = this.IlIllIlIIl;
        } else if (i3 >= 315 || i3 < 45) {
            orientation = Orientation.ORIENTATION_PORTRAIT;
        } else if (i3 >= 45 && i3 < 135) {
            orientation = Orientation.ORIENTATION_LANDSCAPE_LEFT;
        } else if (i3 < 135 || i3 >= 225) {
            orientation = (i3 < 225 || i3 >= 315) ? this.IlIllIlIIl : Orientation.ORIENTATION_LANDSCAPE_RIGHT;
        } else {
            orientation = Orientation.ORIENTATION_PORTRAIT_UPSIDE;
        }
        if (orientation != this.IlIllIlIIl) {
            this.IlIllIlIIl = orientation;
            orientationChangeListener.onOrientationChange(orientation);
        }
    }
}
