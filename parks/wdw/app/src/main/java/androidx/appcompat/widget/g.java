package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p5.f f1763b;

    g(TextView textView) {
        this.f1762a = textView;
        this.f1763b = new p5.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1763b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1763b.b();
    }

    void c(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f1762a.getContext().obtainStyledAttributes(attributeSet, i.j.AppCompatTextView, i6, 0);
        try {
            boolean z5 = typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(i.j.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z5);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z5) {
        this.f1763b.c(z5);
    }

    void e(boolean z5) {
        this.f1763b.d(z5);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f1763b.e(transformationMethod);
    }
}
