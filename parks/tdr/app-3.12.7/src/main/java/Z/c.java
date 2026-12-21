package Z;

import V.e;
import android.view.View;

/* JADX INFO: compiled from: ViewSpline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c extends e {
    public abstract void b(View view, float f10);

    /* JADX INFO: compiled from: ViewSpline.java */
    public static class a extends c {
        public void c(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // Z.c
        public void b(View view, float f10) {
        }
    }
}
