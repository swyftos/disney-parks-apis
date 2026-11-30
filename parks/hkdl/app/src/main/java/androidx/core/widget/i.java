package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i {

    static class a {
        static CharSequence a(PrecomputedText precomputedText) {
            return precomputedText;
        }

        static PrecomputedText.Params b(TextView textView) {
            return textView.getTextMetricsParams();
        }

        static void c(TextView textView, int i6) {
            textView.setFirstBaselineToTopHeight(i6);
        }
    }

    static class b {
        public static void a(TextView textView, int i6, float f6) {
            textView.setLineHeight(i6, f6);
        }
    }

    private static class c implements ActionMode.Callback {
        ActionMode.Callback a() {
            throw null;
        }
    }

    public static int a(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static int b(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    private static int c(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    public static r4.c.a d(TextView textView) {
        return new r4.c.a(a.b(textView));
    }

    public static void e(TextView textView, ColorStateList colorStateList) {
        t4.j.j(textView);
        textView.setCompoundDrawableTintList(colorStateList);
    }

    public static void f(TextView textView, PorterDuff.Mode mode) {
        t4.j.j(textView);
        textView.setCompoundDrawableTintMode(mode);
    }

    public static void g(TextView textView, int i6) {
        t4.j.g(i6);
        a.c(textView, i6);
    }

    public static void h(TextView textView, int i6) {
        t4.j.g(i6);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i7 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i6 > Math.abs(i7)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i6 - i7);
        }
    }

    public static void i(TextView textView, int i6) {
        t4.j.g(i6);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i6 != fontMetricsInt) {
            textView.setLineSpacing(i6 - fontMetricsInt, 1.0f);
        }
    }

    public static void j(TextView textView, int i6, float f6) {
        if (Build.VERSION.SDK_INT >= 34) {
            b.a(textView, i6, f6);
        } else {
            i(textView, Math.round(TypedValue.applyDimension(i6, f6, textView.getResources().getDisplayMetrics())));
        }
    }

    public static void k(TextView textView, r4.c cVar) {
        textView.setText(a.a(cVar.a()));
    }

    public static void l(TextView textView, int i6) {
        textView.setTextAppearance(i6);
    }

    public static void m(TextView textView, r4.c.a aVar) {
        textView.setTextDirection(c(aVar.d()));
        textView.getPaint().set(aVar.e());
        textView.setBreakStrategy(aVar.b());
        textView.setHyphenationFrequency(aVar.c());
    }

    public static ActionMode.Callback n(ActionMode.Callback callback) {
        return callback instanceof c ? ((c) callback).a() : callback;
    }

    public static ActionMode.Callback o(TextView textView, ActionMode.Callback callback) {
        return callback;
    }
}
