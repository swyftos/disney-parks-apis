package j5;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f18705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18706b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18707c = 0;

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    private static class C0232a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f18708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f18709b;

        C0232a(EditText editText, boolean z6) {
            this.f18708a = editText;
            g gVar = new g(editText, z6);
            this.f18709b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(j5.b.getInstance());
        }

        @Override // j5.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // j5.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f18708a, inputConnection, editorInfo);
        }

        @Override // j5.a.b
        void c(boolean z6) {
            this.f18709b.e(z6);
        }
    }

    static class b {
        b() {
        }

        KeyListener a(KeyListener keyListener) {
            throw null;
        }

        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            throw null;
        }

        void c(boolean z6) {
            throw null;
        }
    }

    public a(EditText editText, boolean z6) {
        j.k(editText, "editText cannot be null");
        this.f18705a = new C0232a(editText, z6);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f18705a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f18705a.b(inputConnection, editorInfo);
    }

    public void c(boolean z6) {
        this.f18705a.c(z6);
    }
}
