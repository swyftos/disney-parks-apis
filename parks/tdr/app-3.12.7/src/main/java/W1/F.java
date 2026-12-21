package W1;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class F extends E {
    F() {
    }

    @Override // W1.G
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // W1.G
    public void d(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // W1.G
    public void e(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // W1.G
    public void f(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // W1.G
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // W1.G
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
