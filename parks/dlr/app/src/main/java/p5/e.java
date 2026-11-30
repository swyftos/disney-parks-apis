package p5;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class e implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyListener f21099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f21100b;

    public static class a {
        public boolean a(Editable editable, int i6, KeyEvent keyEvent) {
            return androidx.emoji2.text.e.i(editable, i6, keyEvent);
        }
    }

    e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i6) {
        this.f21099a.clearMetaKeyState(view, editable, i6);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f21099a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f21100b.a(editable, i6, keyEvent) || this.f21099a.onKeyDown(view, editable, i6, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f21099a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f21099a.onKeyUp(view, editable, i6, keyEvent);
    }

    e(KeyListener keyListener, a aVar) {
        this.f21099a = keyListener;
        this.f21100b = aVar;
    }
}
