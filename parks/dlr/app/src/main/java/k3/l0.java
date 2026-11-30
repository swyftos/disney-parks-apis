package k3;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 \"\u0014\u0010$\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"", "textDirectionHeuristic", "Landroid/text/TextDirectionHeuristic;", "k", "(I)Landroid/text/TextDirectionHeuristic;", "topPadding", "bottomPadding", "Lk3/m0;", "a", "(II)J", "Lk3/j0;", "l", "(Lk3/j0;)J", "", "Lm3/h;", "i", "([Lm3/h;)J", "Landroid/text/TextPaint;", "textPaint", "frameworkTextDir", "lineHeightSpans", "Landroid/graphics/Paint$FontMetricsInt;", "h", "(Lk3/j0;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;[Lm3/h;)Landroid/graphics/Paint$FontMetricsInt;", "j", "(Lk3/j0;)[Lm3/h;", "Landroid/text/Layout;", "lineIndex", "", "m", "(Landroid/text/Layout;I)Z", "Lk3/i0;", "Lk3/i0;", "SharedTextAndroidCanvas", "b", "J", "ZeroVerticalPadding", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout_androidKt\n+ 2 InlineClassUtils.android.kt\nandroidx/compose/ui/text/android/InlineClassUtils_androidKt\n*L\n1#1,1124:1\n23#2:1125\n*S KotlinDebug\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout_androidKt\n*L\n956#1:1125\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final i0 f17609a = new i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f17610b = a(0, 0);

    public static final long a(int i6, int i7) {
        return m0.a((((long) i7) & 4294967295L) | (((long) i6) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint.FontMetricsInt h(j0 j0Var, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, m3.h[] hVarArr) {
        int iM = j0Var.m() - 1;
        if (j0Var.i().getLineStart(iM) != j0Var.i().getLineEnd(iM) || hVarArr == null || hVarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        m3.h hVar = (m3.h) ArraysKt.first(hVarArr);
        spannableString.setSpan(hVar.b(0, spannableString.length(), (iM == 0 || !hVar.getTrimLastLineBottom()) ? hVar.getTrimLastLineBottom() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutA = e0.f17555a.a(spannableString, textPaint, Integer.MAX_VALUE, (2072512 & 8) != 0 ? 0 : 0, (2072512 & 16) != 0 ? spannableString.length() : spannableString.length(), (2072512 & 32) != 0 ? p.f17619a.b() : textDirectionHeuristic, (2072512 & 64) != 0 ? p.f17619a.a() : null, (2072512 & 128) != 0 ? Integer.MAX_VALUE : 0, (2072512 & 256) != 0 ? null : null, (2072512 & 512) != 0 ? Integer.MAX_VALUE : 0, (2072512 & 1024) != 0 ? 1.0f : 0.0f, (2072512 & 2048) != 0 ? 0.0f : 0.0f, (2072512 & NotificationCompat.FLAG_BUBBLE) != 0 ? 0 : 0, (2072512 & 8192) != 0 ? false : j0Var.h(), (2072512 & 16384) != 0 ? true : j0Var.e(), (32768 & 2072512) != 0 ? 0 : 0, (65536 & 2072512) != 0 ? 0 : 0, (131072 & 2072512) != 0 ? 0 : 0, (262144 & 2072512) != 0 ? 0 : 0, (524288 & 2072512) != 0 ? null : null, (2072512 & 1048576) != 0 ? null : null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
        fontMetricsInt.top = staticLayoutA.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
        return fontMetricsInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(m3.h[] hVarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (m3.h hVar : hVarArr) {
            if (hVar.getFirstAscentDiff() < 0) {
                iMax = Math.max(iMax, Math.abs(hVar.getFirstAscentDiff()));
            }
            if (hVar.getLastDescentDiff() < 0) {
                iMax2 = Math.max(iMax, Math.abs(hVar.getLastDescentDiff()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f17610b : a(iMax, iMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m3.h[] j(j0 j0Var) {
        if (!(j0Var.G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceG = j0Var.G();
        Intrinsics.checkNotNull(charSequenceG, "null cannot be cast to non-null type android.text.Spanned");
        if (!x.a((Spanned) charSequenceG, m3.h.class) && j0Var.G().length() > 0) {
            return null;
        }
        CharSequence charSequenceG2 = j0Var.G();
        Intrinsics.checkNotNull(charSequenceG2, "null cannot be cast to non-null type android.text.Spanned");
        return (m3.h[]) ((Spanned) charSequenceG2).getSpans(0, j0Var.G().length(), m3.h.class);
    }

    @NotNull
    public static final TextDirectionHeuristic k(int i6) {
        if (i6 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i6 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i6 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i6 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i6 != 4) {
            return i6 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(j0 j0Var) {
        if (j0Var.h() || j0Var.J()) {
            return f17610b;
        }
        TextPaint paint = j0Var.i().getPaint();
        CharSequence text = j0Var.i().getText();
        Rect rectC = w.c(paint, text, j0Var.i().getLineStart(0), j0Var.i().getLineEnd(0));
        int lineAscent = j0Var.i().getLineAscent(0);
        int i6 = rectC.top;
        int topPadding = i6 < lineAscent ? lineAscent - i6 : j0Var.i().getTopPadding();
        if (j0Var.m() != 1) {
            int iM = j0Var.m() - 1;
            rectC = w.c(paint, text, j0Var.i().getLineStart(iM), j0Var.i().getLineEnd(iM));
        }
        int lineDescent = j0Var.i().getLineDescent(j0Var.m() - 1);
        int i7 = rectC.bottom;
        int bottomPadding = i7 > lineDescent ? i7 - lineDescent : j0Var.i().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f17610b : a(topPadding, bottomPadding);
    }

    public static final boolean m(@NotNull Layout layout, int i6) {
        return layout.getEllipsisCount(i6) > 0;
    }
}
