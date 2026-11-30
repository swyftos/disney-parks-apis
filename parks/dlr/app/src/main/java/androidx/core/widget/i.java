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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class i {

    static class a {
        static void a(TextView textView, int i6, int i7, int i8, int i9) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
        }

        static void b(TextView textView, int i6) {
            textView.setAutoSizeTextTypeWithDefaults(i6);
        }
    }

    static class b {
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

    static class c {
        public static void a(TextView textView, int i6, float f6) {
            textView.setLineHeight(i6, f6);
        }
    }

    private static class d implements ActionMode.Callback {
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

    public static v4.c.a d(TextView textView) {
        return new v4.c.a(b.b(textView));
    }

    public static void e(TextView textView, int i6, int i7, int i8, int i9) throws IllegalArgumentException {
        a.a(textView, i6, i7, i8, i9);
    }

    public static void f(TextView textView, int i6) {
        a.b(textView, i6);
    }

    public static void g(TextView textView, ColorStateList colorStateList) {
        x4.j.j(textView);
        textView.setCompoundDrawableTintList(colorStateList);
    }

    public static void h(TextView textView, PorterDuff.Mode mode) {
        x4.j.j(textView);
        textView.setCompoundDrawableTintMode(mode);
    }

    public static void i(TextView textView, int i6) {
        x4.j.g(i6);
        b.c(textView, i6);
    }

    public static void j(TextView textView, int i6) {
        x4.j.g(i6);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i7 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i6 > Math.abs(i7)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i6 - i7);
        }
    }

    public static void k(TextView textView, int i6) {
        x4.j.g(i6);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i6 != fontMetricsInt) {
            textView.setLineSpacing(i6 - fontMetricsInt, 1.0f);
        }
    }

    public static void l(TextView textView, int i6, float f6) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.a(textView, i6, f6);
        } else {
            k(textView, Math.round(TypedValue.applyDimension(i6, f6, textView.getResources().getDisplayMetrics())));
        }
    }

    public static void m(TextView textView, v4.c cVar) {
        textView.setText(b.a(cVar.a()));
    }

    public static void n(TextView textView, int i6) {
        textView.setTextAppearance(i6);
    }

    public static void o(TextView textView, v4.c.a aVar) {
        textView.setTextDirection(c(aVar.d()));
        textView.getPaint().set(aVar.e());
        textView.setBreakStrategy(aVar.b());
        textView.setHyphenationFrequency(aVar.c());
    }

    public static ActionMode.Callback p(ActionMode.Callback callback) {
        return callback instanceof d ? ((d) callback).a() : callback;
    }

    public static ActionMode.Callback q(TextView textView, ActionMode.Callback callback) {
        return callback;
    }
}
