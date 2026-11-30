package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p5.f f1766b;

    g(TextView textView) {
        this.f1765a = textView;
        this.f1766b = new p5.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1766b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1766b.b();
    }

    void c(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f1765a.getContext().obtainStyledAttributes(attributeSet, i.j.f12317g0, i6, 0);
        try {
            boolean z5 = typedArrayObtainStyledAttributes.hasValue(i.j.f12387u0) ? typedArrayObtainStyledAttributes.getBoolean(i.j.f12387u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z5);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z5) {
        this.f1766b.c(z5);
    }

    void e(boolean z5) {
        this.f1766b.d(z5);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f1766b.e(transformationMethod);
    }
}
