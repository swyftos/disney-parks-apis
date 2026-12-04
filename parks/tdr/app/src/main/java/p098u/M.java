package p098u;

import android.graphics.Matrix;
import p112x.w0;
import p117y.h;

/* JADX INFO: compiled from: ImmutableImageInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class M implements H {
    public static H e(w0 w0Var, long j5, int i5, Matrix matrix) {
        return new C1383d(w0Var, j5, i5, matrix);
    }

    @Override // p098u.H
    public void a(h.b bVar) {
        bVar.m(d());
    }

    @Override // p098u.H
    public abstract w0 b();

    @Override // p098u.H
    public abstract long c();

    @Override // p098u.H
    public abstract int d();

    public abstract Matrix f();
}
