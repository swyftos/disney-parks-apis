package Z;

import V.f;
import android.view.View;

/* JADX INFO: compiled from: ViewTimeCycle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class d extends f {

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    public static class a extends d {
        @Override // Z.d
        public boolean b(View view, float f5, long j5, V.c cVar) {
            return this.f4528h;
        }

        public boolean c(View view, V.c cVar, float f5, long j5, double d5, double d6) {
            view.setRotation(a(f5, j5, view, cVar) + ((float) Math.toDegrees(Math.atan2(d6, d5))));
            return this.f4528h;
        }
    }

    public float a(float f5, long j5, View view, V.c cVar) {
        this.f4521a.c(f5, this.f4527g);
        float[] fArr = this.f4527g;
        float f6 = fArr[1];
        if (f6 == 0.0f) {
            this.f4528h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f4530j)) {
            throw null;
        }
        this.f4530j = (float) ((((double) this.f4530j) + (((j5 - this.f4529i) * 1.0E-9d) * ((double) f6))) % 1.0d);
        throw null;
    }

    public abstract boolean b(View view, float f5, long j5, V.c cVar);
}
