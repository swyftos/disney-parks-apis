package C0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiInputFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.emoji2.text.e.AbstractC0214e f801b;

    /* JADX INFO: compiled from: EmojiInputFilter.java */
    private static class a extends androidx.emoji2.text.e.AbstractC0214e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<TextView> f802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Reference<d> f803b;

        a(TextView textView, d dVar) {
            this.f802a = new WeakReference(textView);
            this.f803b = new WeakReference(dVar);
        }

        private boolean c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.e.AbstractC0214e
        public void b() {
            CharSequence text;
            CharSequence charSequenceO;
            super.b();
            TextView textView = this.f802a.get();
            if (c(textView, this.f803b.get()) && textView.isAttachedToWindow() && text != (charSequenceO = androidx.emoji2.text.e.b().o((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceO);
                int selectionEnd = Selection.getSelectionEnd(charSequenceO);
                textView.setText(charSequenceO);
                if (charSequenceO instanceof Spannable) {
                    d.b((Spannable) charSequenceO, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(TextView textView) {
        this.f800a = textView;
    }

    private androidx.emoji2.text.e.AbstractC0214e a() {
        if (this.f801b == null) {
            this.f801b = new a(this.f800a, this);
        }
        return this.f801b;
    }

    static void b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r0 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (!this.f800a.isInEditMode()) {
            int iD = androidx.emoji2.text.e.b().d();
            if (iD != 0) {
                if (iD == 1) {
                    if ((i13 != 0 || i12 != 0 || spanned.length() != 0 || charSequence != this.f800a.getText()) && charSequence != null) {
                        if (i10 != 0 || i11 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i10, i11);
                        }
                        return androidx.emoji2.text.e.b().p(charSequence, 0, charSequence.length());
                    }
                }
            }
            androidx.emoji2.text.e.b().s(a());
            return charSequence;
        }
        return charSequence;
    }
}
