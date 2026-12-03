package D0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiInputFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.emoji2.text.e.AbstractC0098e f582b;

    /* JADX INFO: compiled from: EmojiInputFilter.java */
    private static class a extends androidx.emoji2.text.e.AbstractC0098e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<TextView> f583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Reference<d> f584b;

        a(TextView textView, d dVar) {
            this.f583a = new WeakReference(textView);
            this.f584b = new WeakReference(dVar);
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

        @Override // androidx.emoji2.text.e.AbstractC0098e
        public void b() {
            CharSequence text;
            CharSequence charSequenceO;
            super.b();
            TextView textView = this.f583a.get();
            if (c(textView, this.f584b.get()) && textView.isAttachedToWindow() && text != (charSequenceO = androidx.emoji2.text.e.b().o((text = textView.getText())))) {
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
        this.f581a = textView;
    }

    private androidx.emoji2.text.e.AbstractC0098e a() {
        if (this.f582b == null) {
            this.f582b = new a(this.f581a, this);
        }
        return this.f582b;
    }

    static void b(Spannable spannable, int i5, int i6) {
        if (i5 >= 0 && i6 >= 0) {
            Selection.setSelection(spannable, i5, i6);
        } else if (i5 >= 0) {
            Selection.setSelection(spannable, i5);
        } else if (i6 >= 0) {
            Selection.setSelection(spannable, i6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r0 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence filter(CharSequence charSequence, int i5, int i6, Spanned spanned, int i7, int i8) {
        if (!this.f581a.isInEditMode()) {
            int iD = androidx.emoji2.text.e.b().d();
            if (iD != 0) {
                if (iD == 1) {
                    if ((i8 != 0 || i7 != 0 || spanned.length() != 0 || charSequence != this.f581a.getText()) && charSequence != null) {
                        if (i5 != 0 || i6 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i5, i6);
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
