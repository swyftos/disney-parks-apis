package vg0;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class a extends b {
    private AnimationDrawable v;
    private int w;

    public a(AnimationDrawable animationDrawable) {
        this.v = animationDrawable;
        this.a = ((BitmapDrawable) animationDrawable.getFrame(0)).getBitmap();
        this.w = 0;
        for (int i = 0; i < this.v.getNumberOfFrames(); i++) {
            this.w += this.v.getDuration(i);
        }
    }

    @Override // vg0.b
    public boolean e(long j) {
        boolean zE = super.e(j);
        if (zE) {
            long j2 = j - this.r;
            if (j2 > this.w) {
                if (this.v.isOneShot()) {
                    return false;
                }
                j2 %= (long) this.w;
            }
            long duration = 0;
            for (int i = 0; i < this.v.getNumberOfFrames(); i++) {
                duration += (long) this.v.getDuration(i);
                if (duration > j2) {
                    this.a = ((BitmapDrawable) this.v.getFrame(i)).getBitmap();
                    return zE;
                }
            }
        }
        return zE;
    }
}
