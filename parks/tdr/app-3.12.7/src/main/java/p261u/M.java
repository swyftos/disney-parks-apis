package p261u;

import android.graphics.Matrix;
import p300x.w0;
import p313y.h;

/* JADX INFO: compiled from: ImmutableImageInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class M implements H {
    public static H e(w0 w0Var, long j10, int i10, Matrix matrix) {
        return new C5132d(w0Var, j10, i10, matrix);
    }

    @Override // p261u.H
    public void a(h.b bVar) {
        bVar.m(d());
    }

    @Override // p261u.H
    public abstract w0 b();

    @Override // p261u.H
    public abstract long c();

    @Override // p261u.H
    public abstract int d();

    public abstract Matrix f();
}
