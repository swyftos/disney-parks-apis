package androidx.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d0 {
    public static /* synthetic */ boolean a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static /* synthetic */ boolean b(Object obj) {
        return !(obj instanceof y5.f);
    }

    public static void c(y5.a.b bVar) {
        bVar.b();
        if (bVar.e() instanceof Spanned) {
            if (!(bVar.e() instanceof Spannable)) {
                bVar.o(SpannableString.valueOf(bVar.e()));
            }
            e((Spannable) com.google.common.base.p.s(bVar.e()), new com.google.common.base.q() { // from class: androidx.media3.ui.b0
                public final boolean apply(Object obj) {
                    return d0.b(obj);
                }
            });
        }
        d(bVar);
    }

    public static void d(y5.a.b bVar) {
        bVar.q(-3.4028235E38f, LinearLayoutManager.INVALID_OFFSET);
        if (bVar.e() instanceof Spanned) {
            if (!(bVar.e() instanceof Spannable)) {
                bVar.o(SpannableString.valueOf(bVar.e()));
            }
            e((Spannable) com.google.common.base.p.s(bVar.e()), new com.google.common.base.q() { // from class: androidx.media3.ui.c0
                public final boolean apply(Object obj) {
                    return d0.a(obj);
                }
            });
        }
    }

    private static void e(Spannable spannable, com.google.common.base.q<Object> qVar) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (qVar.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float f(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }
}
