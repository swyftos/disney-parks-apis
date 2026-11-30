package g3;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004\u001a\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0004\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001b\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u00020\u0002*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010\u0004¨\u0006 "}, d2 = {"Lr3/j;", "align", "", "m", "(I)I", "Lr3/e;", "hyphens", "o", "Lr3/f$b;", "breakStrategy", "n", "Lr3/f$c;", "lineBreakStrictness", "p", "Lr3/f$d;", "lineBreakWordStyle", "q", "Lh3/j0;", "maxHeight", "k", "(Lh3/j0;I)I", "Lg3/z2;", "textStyle", "", "ellipsis", "l", "(Lg3/z2;Z)Z", "", "j", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Lg3/o2;", "r", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannableString == null) {
            spannableString = new SpannableString(charSequence);
        }
        if (!h3.x.a(spannableString, j3.c.class)) {
            p3.d.y(spannableString, new j3.c(), spannableString.length() - 1, spannableString.length() - 1);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(h3.j0 j0Var, int i6) {
        int lineCount = j0Var.getLineCount();
        for (int i7 = 0; i7 < lineCount; i7++) {
            if (j0Var.l(i7) > i6) {
                return i7;
            }
        }
        return j0Var.getLineCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(TextStyle textStyle, boolean z6) {
        if (z6 && !u3.v.e(textStyle.q(), u3.w.f(0)) && !u3.v.e(textStyle.q(), u3.v.INSTANCE.a())) {
            int iA = textStyle.A();
            r3.j.Companion companion = r3.j.INSTANCE;
            if (!r3.j.k(iA, companion.g()) && !r3.j.k(textStyle.A(), companion.f()) && !r3.j.k(textStyle.A(), companion.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i6) {
        r3.j.Companion companion = r3.j.INSTANCE;
        if (r3.j.k(i6, companion.d())) {
            return 3;
        }
        if (r3.j.k(i6, companion.e())) {
            return 4;
        }
        if (r3.j.k(i6, companion.a())) {
            return 2;
        }
        return (!r3.j.k(i6, companion.f()) && r3.j.k(i6, companion.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(int i6) {
        r3.f.b.Companion companion = r3.f.b.INSTANCE;
        if (r3.f.b.e(i6, companion.c())) {
            return 0;
        }
        if (r3.f.b.e(i6, companion.b())) {
            return 1;
        }
        return r3.f.b.e(i6, companion.a()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i6) {
        r3.e.Companion companion = r3.e.INSTANCE;
        if (r3.e.g(i6, companion.a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        r3.e.g(i6, companion.b());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(int i6) {
        r3.f.c.Companion companion = r3.f.c.INSTANCE;
        if (r3.f.c.f(i6, companion.a())) {
            return 0;
        }
        if (r3.f.c.f(i6, companion.b())) {
            return 1;
        }
        if (r3.f.c.f(i6, companion.c())) {
            return 2;
        }
        return r3.f.c.f(i6, companion.d()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(int i6) {
        r3.f.d.Companion companion = r3.f.d.INSTANCE;
        return (!r3.f.d.d(i6, companion.a()) && r3.f.d.d(i6, companion.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int i6) {
        o2.Companion companion = o2.INSTANCE;
        return (!o2.d(i6, companion.a()) && o2.d(i6, companion.b())) ? 1 : 0;
    }
}
