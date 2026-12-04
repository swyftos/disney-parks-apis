package D0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: compiled from: EmojiEditTextHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f572b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f573c = 0;

    /* JADX INFO: renamed from: D0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    private static class C0009a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f575b;

        C0009a(EditText editText, boolean z4) {
            this.f574a = editText;
            g gVar = new g(editText, z4);
            this.f575b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(D0.b.getInstance());
        }

        @Override // D0.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // D0.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f574a, inputConnection, editorInfo);
        }

        @Override // D0.a.b
        void c(boolean z4) {
            this.f575b.c(z4);
        }
    }

    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    static class b {
        b() {
        }

        KeyListener a(KeyListener keyListener) {
            throw null;
        }

        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            throw null;
        }

        void c(boolean z4) {
            throw null;
        }
    }

    public a(EditText editText, boolean z4) {
        p062m0.h.h(editText, "editText cannot be null");
        this.f571a = new C0009a(editText, z4);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f571a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f571a.b(inputConnection, editorInfo);
    }

    public void c(boolean z4) {
        this.f571a.c(z4);
    }
}
