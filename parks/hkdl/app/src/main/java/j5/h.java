package j5;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class h implements TransformationMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransformationMethod f18733a;

    h(TransformationMethod transformationMethod) {
        this.f18733a = transformationMethod;
    }

    public TransformationMethod a() {
        return this.f18733a;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f18733a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || androidx.emoji2.text.e.c().g() != 1) ? charSequence : androidx.emoji2.text.e.c().r(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z6, int i6, Rect rect) {
        TransformationMethod transformationMethod = this.f18733a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z6, i6, rect);
        }
    }
}
