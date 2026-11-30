package j5;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f18726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.e.f f18728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18729d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18730e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18731f = true;

    static class a extends androidx.emoji2.text.e.f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<EditText> f18732a;

        a(EditText editText) {
            this.f18732a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            Handler handler;
            super.b();
            EditText editText = this.f18732a.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.d(this.f18732a.get(), 1);
        }
    }

    g(EditText editText, boolean z6) {
        this.f18726a = editText;
        this.f18727b = z6;
    }

    static void d(EditText editText, int i6) {
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.c().r(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean f() {
        if (this.f18731f) {
            return (this.f18727b || androidx.emoji2.text.e.k()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    androidx.emoji2.text.e.f b() {
        if (this.f18728c == null) {
            this.f18728c = new a(this.f18726a);
        }
        return this.f18728c;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }

    public void e(boolean z6) {
        if (this.f18731f != z6) {
            if (this.f18728c != null) {
                androidx.emoji2.text.e.c().w(this.f18728c);
            }
            this.f18731f = z6;
            if (z6) {
                d(this.f18726a, androidx.emoji2.text.e.c().g());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        if (this.f18726a.isInEditMode() || f() || i7 > i8 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iG = androidx.emoji2.text.e.c().g();
        if (iG != 0) {
            if (iG == 1) {
                androidx.emoji2.text.e.c().u((Spannable) charSequence, i6, i6 + i8, this.f18729d, this.f18730e);
                return;
            } else if (iG != 3) {
                return;
            }
        }
        androidx.emoji2.text.e.c().v(b());
    }
}
