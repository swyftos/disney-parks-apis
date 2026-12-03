package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEmojiTextHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0787n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f7112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D0.f f7113b;

    C0787n(TextView textView) {
        this.f7112a = textView;
        this.f7113b = new D0.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f7113b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f7113b.b();
    }

    void c(AttributeSet attributeSet, int i5) {
        TypedArray typedArrayObtainStyledAttributes = this.f7112a.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i5, 0);
        try {
            boolean z4 = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z4);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z4) {
        this.f7113b.c(z4);
    }

    void e(boolean z4) {
        this.f7113b.d(z4);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f7113b.e(transformationMethod);
    }
}
