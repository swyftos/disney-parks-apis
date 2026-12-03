package X1;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class F extends E {
    F() {
    }

    @Override // X1.G
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // X1.G
    public void d(View view, int i5, int i6, int i7, int i8) {
        view.setLeftTopRightBottom(i5, i6, i7, i8);
    }

    @Override // X1.G
    public void e(View view, float f5) {
        view.setTransitionAlpha(f5);
    }

    @Override // X1.G
    public void f(View view, int i5) {
        view.setTransitionVisibility(i5);
    }

    @Override // X1.G
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // X1.G
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
