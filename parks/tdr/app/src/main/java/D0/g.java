package D0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiTextWatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.e.AbstractC0098e f594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f595d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f596e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f597f = true;

    /* JADX INFO: compiled from: EmojiTextWatcher.java */
    private static class a extends androidx.emoji2.text.e.AbstractC0098e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<EditText> f598a;

        a(EditText editText) {
            this.f598a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.AbstractC0098e
        public void b() {
            super.b();
            g.b(this.f598a.get(), 1);
        }
    }

    g(EditText editText, boolean z4) {
        this.f592a = editText;
        this.f593b = z4;
    }

    private androidx.emoji2.text.e.AbstractC0098e a() {
        if (this.f594c == null) {
            this.f594c = new a(this.f592a);
        }
        return this.f594c;
    }

    static void b(EditText editText, int i5) {
        if (i5 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f597f) {
            return (this.f593b || androidx.emoji2.text.e.h()) ? false : true;
        }
        return true;
    }

    public void c(boolean z4) {
        if (this.f597f != z4) {
            if (this.f594c != null) {
                androidx.emoji2.text.e.b().t(this.f594c);
            }
            this.f597f = z4;
            if (z4) {
                b(this.f592a, androidx.emoji2.text.e.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        if (this.f592a.isInEditMode() || d() || i6 > i7 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iD = androidx.emoji2.text.e.b().d();
        if (iD != 0) {
            if (iD == 1) {
                androidx.emoji2.text.e.b().r((Spannable) charSequence, i5, i5 + i7, this.f595d, this.f596e);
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
    public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
    }
}
