package Z;

import android.view.View;

/* JADX INFO: compiled from: ViewOscillator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b extends V.d {
    public abstract void b(View view, float f10);

    /* JADX INFO: compiled from: ViewOscillator.java */
    public static class a extends b {
        public void c(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // Z.b
        public void b(View view, float f10) {
        }
    }
}
