package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f1817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j5.a f1818b;

    f(EditText editText) {
        this.f1817a = editText;
        this.f1818b = new j5.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f1818b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void c(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f1817a.getContext().obtainStyledAttributes(attributeSet, i.j.f16932g0, i6, 0);
        try {
            boolean z6 = typedArrayObtainStyledAttributes.hasValue(i.j.f17002u0) ? typedArrayObtainStyledAttributes.getBoolean(i.j.f17002u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z6);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1818b.b(inputConnection, editorInfo);
    }

    void e(boolean z6) {
        this.f1818b.c(z6);
    }
}
