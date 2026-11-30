package p5;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f20451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f20452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.e.f f20453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20454d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20455e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20456f = true;

    static class a extends androidx.emoji2.text.e.f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<EditText> f20457a;

        a(EditText editText) {
            this.f20457a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            Handler handler;
            super.b();
            EditText editText = this.f20457a.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.e(this.f20457a.get(), 1);
        }
    }

    g(EditText editText, boolean z5) {
        this.f20451a = editText;
        this.f20452b = z5;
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
        if (this.f20456f) {
            return (this.f20452b || androidx.emoji2.text.e.k()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    androidx.emoji2.text.e.f b() {
        if (this.f20453c == null) {
            this.f20453c = new a(this.f20451a);
        }
        return this.f20453c;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }

    public boolean c() {
        return this.f20456f;
    }

    public void f(boolean z5) {
        if (this.f20456f != z5) {
            if (this.f20453c != null) {
                androidx.emoji2.text.e.c().w(this.f20453c);
            }
            this.f20456f = z5;
            if (z5) {
                e(this.f20451a, androidx.emoji2.text.e.c().g());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        if (this.f20451a.isInEditMode() || g() || i7 > i8 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iG = androidx.emoji2.text.e.c().g();
        if (iG != 0) {
            if (iG == 1) {
                androidx.emoji2.text.e.c().u((Spannable) charSequence, i6, i6 + i8, this.f20454d, this.f20455e);
                return;
            } else if (iG != 3) {
                return;
            }
        }
        androidx.emoji2.text.e.c().v(b());
    }
}
