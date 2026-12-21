package Z;

import V.f;
import android.view.View;

/* JADX INFO: compiled from: ViewTimeCycle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class d extends f {

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    public static class a extends d {
        @Override // Z.d
        public boolean b(View view, float f10, long j10, V.c cVar) {
            return this.f11909h;
        }

        public boolean c(View view, V.c cVar, float f10, long j10, double d10, double d11) {
            view.setRotation(a(f10, j10, view, cVar) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.f11909h;
        }
    }

    public float a(float f10, long j10, View view, V.c cVar) {
        this.f11902a.c(f10, this.f11908g);
        float[] fArr = this.f11908g;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.f11909h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f11911j)) {
            throw null;
        }
        this.f11911j = (float) ((((double) this.f11911j) + (((j10 - this.f11910i) * 1.0E-9d) * ((double) f11))) % 1.0d);
        throw null;
    }

    public abstract boolean b(View view, float f10, long j10, V.c cVar);
}
