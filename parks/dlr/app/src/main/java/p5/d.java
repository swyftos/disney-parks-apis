package p5;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f21095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.emoji2.text.e.f f21096b;

    static class a extends androidx.emoji2.text.e.f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<TextView> f21097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Reference<d> f21098b;

        a(TextView textView, d dVar) {
            this.f21097a = new WeakReference(textView);
            this.f21098b = new WeakReference(dVar);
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

        @Override // androidx.emoji2.text.e.f
        public void b() {
            Handler handler;
            super.b();
            TextView textView = this.f21097a.get();
            if (textView == null || (handler = textView.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            CharSequence text;
            CharSequence charSequenceR;
            TextView textView = this.f21097a.get();
            if (c(textView, this.f21098b.get()) && textView.isAttachedToWindow() && text != (charSequenceR = androidx.emoji2.text.e.c().r((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceR);
                int selectionEnd = Selection.getSelectionEnd(charSequenceR);
                textView.setText(charSequenceR);
                if (charSequenceR instanceof Spannable) {
                    d.b((Spannable) charSequenceR, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(TextView textView) {
        this.f21095a = textView;
    }

    static void b(Spannable spannable, int i6, int i7) {
        if (i6 >= 0 && i7 >= 0) {
            Selection.setSelection(spannable, i6, i7);
        } else if (i6 >= 0) {
            Selection.setSelection(spannable, i6);
        } else if (i7 >= 0) {
            Selection.setSelection(spannable, i7);
        }
    }

    androidx.emoji2.text.e.f a() {
        if (this.f21096b == null) {
            this.f21096b = new a(this.f21095a, this);
        }
        return this.f21096b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r0 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
        if (!this.f21095a.isInEditMode()) {
            int iG = androidx.emoji2.text.e.c().g();
            if (iG != 0) {
                if (iG == 1) {
                    if ((i9 != 0 || i8 != 0 || spanned.length() != 0 || charSequence != this.f21095a.getText()) && charSequence != null) {
                        if (i6 != 0 || i7 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i6, i7);
                        }
                        return androidx.emoji2.text.e.c().s(charSequence, 0, charSequence.length());
                    }
                }
            }
            androidx.emoji2.text.e.c().v(a());
            return charSequence;
        }
        return charSequence;
    }
}
