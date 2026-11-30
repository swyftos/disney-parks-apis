package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j5.f f1824b;

    g(TextView textView) {
        this.f1823a = textView;
        this.f1824b = new j5.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1824b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1824b.b();
    }

    void c(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f1823a.getContext().obtainStyledAttributes(attributeSet, i.j.f16932g0, i6, 0);
        try {
            boolean z6 = typedArrayObtainStyledAttributes.hasValue(i.j.f17002u0) ? typedArrayObtainStyledAttributes.getBoolean(i.j.f17002u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z6);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z6) {
        this.f1824b.c(z6);
    }

    void e(boolean z6) {
        this.f1824b.d(z6);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f1824b.e(transformationMethod);
    }
}
