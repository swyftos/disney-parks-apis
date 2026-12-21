package C0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiTextWatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.e.AbstractC0214e f813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f814d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f815e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f816f = true;

    /* JADX INFO: compiled from: EmojiTextWatcher.java */
    private static class a extends androidx.emoji2.text.e.AbstractC0214e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<EditText> f817a;

        a(EditText editText) {
            this.f817a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.AbstractC0214e
        public void b() {
            super.b();
            g.b(this.f817a.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f811a = editText;
        this.f812b = z10;
    }

    private androidx.emoji2.text.e.AbstractC0214e a() {
        if (this.f813c == null) {
            this.f813c = new a(this.f811a);
        }
        return this.f813c;
    }

    static void b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f816f) {
            return (this.f812b || androidx.emoji2.text.e.h()) ? false : true;
        }
        return true;
    }

    public void c(boolean z10) {
        if (this.f816f != z10) {
            if (this.f813c != null) {
                androidx.emoji2.text.e.b().t(this.f813c);
            }
            this.f816f = z10;
            if (z10) {
                b(this.f811a, androidx.emoji2.text.e.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f811a.isInEditMode() || d() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iD = androidx.emoji2.text.e.b().d();
        if (iD != 0) {
            if (iD == 1) {
                androidx.emoji2.text.e.b().r((Spannable) charSequence, i10, i10 + i12, this.f814d, this.f815e);
                return;
            } else if (iD != 3) {
                return;
            }
        }
        androidx.emoji2.text.e.b().s(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
