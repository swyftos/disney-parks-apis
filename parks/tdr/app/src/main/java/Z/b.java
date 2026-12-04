package Z;

import android.view.View;

/* JADX INFO: compiled from: ViewOscillator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b extends V.d {
    public abstract void b(View view, float f5);

    /* JADX INFO: compiled from: ViewOscillator.java */
    public static class a extends b {
        public void c(View view, float f5, double d5, double d6) {
            view.setRotation(a(f5) + ((float) Math.toDegrees(Math.atan2(d6, d5))));
        }

        @Override // Z.b
        public void b(View view, float f5) {
        }
    }
}
