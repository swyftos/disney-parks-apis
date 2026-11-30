package p5;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f21085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21086b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21087c = 0;

    /* JADX INFO: renamed from: p5.a$a, reason: collision with other inner class name */
    private static class C0256a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f21088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f21089b;

        C0256a(EditText editText, boolean z5) {
            this.f21088a = editText;
            g gVar = new g(editText, z5);
            this.f21089b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(p5.b.getInstance());
        }

        @Override // p5.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // p5.a.b
        boolean b() {
            return this.f21089b.c();
        }

        @Override // p5.a.b
        InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f21088a, inputConnection, editorInfo);
        }

        @Override // p5.a.b
        void d(boolean z5) {
            this.f21089b.f(z5);
        }
    }

    static class b {
        b() {
        }

        KeyListener a(KeyListener keyListener) {
            throw null;
        }

        boolean b() {
            throw null;
        }

        InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            throw null;
        }

        void d(boolean z5) {
            throw null;
        }
    }

    public a(EditText editText, boolean z5) {
        j.k(editText, "editText cannot be null");
        this.f21085a = new C0256a(editText, z5);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f21085a.a(keyListener);
    }

    public boolean b() {
        return this.f21085a.b();
    }

    public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f21085a.c(inputConnection, editorInfo);
    }

    public void d(boolean z5) {
        this.f21085a.d(z5);
    }
}
