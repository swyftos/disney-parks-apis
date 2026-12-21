package C0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: compiled from: EmojiEditTextHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f791b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f792c = 0;

    /* JADX INFO: renamed from: C0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    private static class C0014a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f794b;

        C0014a(EditText editText, boolean z10) {
            this.f793a = editText;
            g gVar = new g(editText, z10);
            this.f794b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(C0.b.getInstance());
        }

        @Override // C0.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // C0.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f793a, inputConnection, editorInfo);
        }

        @Override // C0.a.b
        void c(boolean z10) {
            this.f794b.c(z10);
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

        void c(boolean z10) {
            throw null;
        }
    }

    public a(EditText editText, boolean z10) {
        p146l0.h.h(editText, "editText cannot be null");
        this.f790a = new C0014a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f790a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f790a.b(inputConnection, editorInfo);
    }

    public void c(boolean z10) {
        this.f790a.c(z10);
    }
}
