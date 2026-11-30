package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class g0 extends f0 {
    g0() {
    }

    @Override // androidx.transition.c0
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.c0
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // androidx.transition.c0
    public void e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // androidx.transition.c0
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // androidx.transition.c0
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.c0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
