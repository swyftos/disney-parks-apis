package p5;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f21106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.e.f f21108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21109d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21110e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21111f = true;

    static class a extends androidx.emoji2.text.e.f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<EditText> f21112a;

        a(EditText editText) {
            this.f21112a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            Handler handler;
            super.b();
            EditText editText = this.f21112a.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.e(this.f21112a.get(), 1);
        }
    }

    g(EditText editText, boolean z5) {
        this.f21106a = editText;
        this.f21107b = z5;
    }

    static void e(EditText editText, int i6) {
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.c().r(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean g() {
        if (this.f21111f) {
            return (this.f21107b || androidx.emoji2.text.e.k()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    androidx.emoji2.text.e.f b() {
        if (this.f21108c == null) {
            this.f21108c = new a(this.f21106a);
        }
        return this.f21108c;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }

    public boolean c() {
        return this.f21111f;
    }

    public void f(boolean z5) {
        if (this.f21111f != z5) {
            if (this.f21108c != null) {
                androidx.emoji2.text.e.c().w(this.f21108c);
            }
            this.f21111f = z5;
            if (z5) {
                e(this.f21106a, androidx.emoji2.text.e.c().g());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        if (this.f21106a.isInEditMode() || g() || i7 > i8 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iG = androidx.emoji2.text.e.c().g();
        if (iG != 0) {
            if (iG == 1) {
                androidx.emoji2.text.e.c().u((Spannable) charSequence, i6, i6 + i8, this.f21109d, this.f21110e);
                return;
            } else if (iG != 3) {
                return;
            }
        }
        androidx.emoji2.text.e.c().v(b());
    }
}
