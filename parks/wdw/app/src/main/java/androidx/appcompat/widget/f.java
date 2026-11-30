package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f1756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p5.a f1757b;

    f(EditText editText) {
        this.f1756a = editText;
        this.f1757b = new p5.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f1757b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    boolean c() {
        return this.f1757b.b();
    }

    void d(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f1756a.getContext().obtainStyledAttributes(attributeSet, i.j.AppCompatTextView, i6, 0);
        try {
            boolean z5 = typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(i.j.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            f(z5);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection e(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1757b.c(inputConnection, editorInfo);
    }

    void f(boolean z5) {
        this.f1757b.d(z5);
    }
}
