package j5;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class e implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyListener f18719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18720b;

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
        this.f18719a.clearMetaKeyState(view, editable, i6);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f18719a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f18720b.a(editable, i6, keyEvent) || this.f18719a.onKeyDown(view, editable, i6, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f18719a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f18719a.onKeyUp(view, editable, i6, keyEvent);
    }

    e(KeyListener keyListener, a aVar) {
        this.f18719a = keyListener;
        this.f18720b = aVar;
    }
}
