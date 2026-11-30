package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f1759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p5.a f1760b;

    f(EditText editText) {
        this.f1759a = editText;
        this.f1760b = new p5.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f1760b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    boolean c() {
        return this.f1760b.b();
    }

    void d(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f1759a.getContext().obtainStyledAttributes(attributeSet, i.j.f12317g0, i6, 0);
        try {
            boolean z5 = typedArrayObtainStyledAttributes.hasValue(i.j.f12387u0) ? typedArrayObtainStyledAttributes.getBoolean(i.j.f12387u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            f(z5);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection e(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1760b.c(inputConnection, editorInfo);
    }

    void f(boolean z5) {
        this.f1760b.d(z5);
    }
}
