package s3;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.t1;
import j3.Bullet;
import j3.SpanStyle;
import j3.TextStyle;
import j3.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import m3.h;
import m3.l;
import m3.n;
import m3.o;
import n3.FontWeight;
import n3.a0;
import n3.m;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;
import u3.LineHeightStyle;
import u3.TextGeometricTransform;
import u3.TextIndent;
import u3.k;
import x3.v;
import x3.w;
import x3.x;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u0015\u001a\u00020\u0006*\u00020\u00002\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001e\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b \u0010!\u001a'\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u001a\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%\u001aa\u0010/\u001a\u00020\u0006*\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u000e\u001a\u00020\r2&\u0010.\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0(H\u0000¢\u0006\u0004\b/\u00100\u001a3\u00103\u001a\u00020\u0006*\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u00104\u001aY\u00105\u001a\u00020\u0006*\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112&\u0010.\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0(H\u0002¢\u0006\u0004\b5\u00106\u001aM\u0010;\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u0001012\u0012\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00120\u00112\u001e\u0010:\u001a\u001a\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000609H\u0000¢\u0006\u0004\b;\u0010<\u001a!\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010@\u001a-\u0010C\u001a\u00020\u0006*\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bC\u0010D\u001a-\u0010G\u001a\u00020\u0006*\u00020\u00002\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bG\u0010H\u001a+\u0010K\u001a\u00020\u0006*\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bK\u0010L\u001a-\u0010O\u001a\u00020\u0006*\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bO\u0010P\u001a-\u0010S\u001a\u00020\u0006*\u00020\u00002\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bS\u0010T\u001a-\u0010W\u001a\u00020\u0006*\u00020\u00002\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bW\u0010X\u001a3\u0010Z\u001a\u00020\u0006*\u00020\u00002\u0006\u0010Y\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bZ\u0010[\u001a-\u0010^\u001a\u00020\u0006*\u00020\u00002\b\u0010]\u001a\u0004\u0018\u00010\\2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b^\u0010_\u001a+\u0010`\u001a\u00020\u0006*\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b`\u0010L\u001a-\u0010c\u001a\u00020\u0006*\u00020\u00002\b\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bc\u0010d\u001a5\u0010h\u001a\u00020\u0006*\u00020\u00002\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bh\u0010i\u001a\u0013\u0010j\u001a\u00020#*\u00020&H\u0002¢\u0006\u0004\bj\u0010k\u001a\u001d\u0010m\u001a\u000201*\u0004\u0018\u0001012\u0006\u0010l\u001a\u000201H\u0002¢\u0006\u0004\bm\u0010n\"\u0018\u0010q\u001a\u00020#*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Landroid/text/Spannable;", "", "span", "", "start", "end", "", "y", "(Landroid/text/Spannable;Ljava/lang/Object;II)V", "Lu3/s;", "textIndent", "", "contextFontSize", "Lx3/d;", "density", "C", "(Landroid/text/Spannable;Lu3/s;FLx3/d;)V", "", "Lj3/e$d;", "Lj3/e$a;", "annotations", "m", "(Landroid/text/Spannable;Ljava/util/List;FLx3/d;Lu3/s;)V", "Lx3/v;", "size", "h", "(JFLx3/d;)F", "lineHeight", "Lu3/h;", "lineHeightStyle", "u", "(Landroid/text/Spannable;JFLx3/d;Lu3/h;)V", "v", "(Landroid/text/Spannable;JFLx3/d;)V", "i", "", "f", "(Lx3/d;)Z", "Lj3/g3;", "contextTextStyle", "Lkotlin/Function4;", "Ln3/m;", "Ln3/e0;", "Ln3/z;", "Ln3/a0;", "Landroid/graphics/Typeface;", "resolveTypeface", "A", "(Landroid/text/Spannable;Lj3/g3;Ljava/util/List;Lx3/d;Lkotlin/jvm/functions/Function4;)V", "Lj3/p2;", "style", "z", "(Landroid/text/Spannable;Lj3/p2;IILx3/d;)V", "p", "(Landroid/text/Spannable;Lj3/g3;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V", "contextFontSpanStyle", "spanStyles", "Lkotlin/Function3;", "block", "c", "(Lj3/p2;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "letterSpacing", "Landroid/text/style/MetricAffectingSpan;", "b", "(JLx3/d;)Landroid/text/style/MetricAffectingSpan;", "Landroidx/compose/ui/graphics/v1;", "shadow", "x", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/v1;II)V", "Lj2/g;", "drawStyle", "o", "(Landroid/text/Spannable;Lj2/g;II)V", "Landroidx/compose/ui/graphics/i0;", "color", "j", "(Landroid/text/Spannable;JII)V", "Lq3/e;", "localeList", "w", "(Landroid/text/Spannable;Lq3/e;II)V", "Lu3/q;", "textGeometricTransform", "t", "(Landroid/text/Spannable;Lu3/q;II)V", "", "fontFeatureSettings", "r", "(Landroid/text/Spannable;Ljava/lang/String;II)V", "fontSize", "s", "(Landroid/text/Spannable;JLx3/d;II)V", "Lu3/k;", "textDecoration", "B", "(Landroid/text/Spannable;Lu3/k;II)V", "n", "Lu3/a;", "baselineShift", "k", "(Landroid/text/Spannable;Lu3/a;II)V", "Landroidx/compose/ui/graphics/a0;", "brush", "alpha", "l", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/a0;FII)V", "e", "(Lj3/g3;)Z", "spanStyle", "g", "(Lj3/p2;Lj3/p2;)Lj3/p2;", "d", "(Lj3/p2;)Z", "needsLetterSpacingSpan", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpannableExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/SpannableExtensions_androidKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,604:1\n252#2:605\n35#3,5:606\n251#3,2:612\n35#3,5:614\n253#3:619\n71#3,5:620\n35#3,5:625\n1#4:611\n65#5:630\n69#5:633\n60#6:631\n70#6:634\n22#7:632\n22#7:635\n635#8:636\n635#8:637\n*S KotlinDebug\n*F\n+ 1 SpannableExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/SpannableExtensions_androidKt\n*L\n92#1:605\n139#1:606,5\n347#1:612,2\n347#1:614,5\n347#1:619\n416#1:620,5\n436#1:625,5\n483#1:630\n484#1:633\n483#1:631\n484#1:634\n483#1:632\n484#1:635\n499#1:636\n567#1:637\n*E\n"})
public final class d {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void A(@NotNull Spannable spannable, @NotNull TextStyle textStyle, @NotNull List<? extends j3.e.Range<? extends j3.e.a>> list, @NotNull x3.d dVar, @NotNull Function4<? super m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> function4) throws NoWhenBranchMatchedException {
        MetricAffectingSpan metricAffectingSpanB;
        p(spannable, textStyle, list, function4);
        List<? extends j3.e.Range<? extends j3.e.a>> list2 = list;
        int size = list2.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            j3.e.Range<? extends j3.e.a> range = list.get(i6);
            if (range.g() instanceof SpanStyle) {
                int iH = range.h();
                int iF = range.f();
                if (iH >= 0 && iH < spannable.length() && iF > iH && iF <= spannable.length()) {
                    z(spannable, (SpanStyle) range.g(), iH, iF, dVar);
                    if (d((SpanStyle) range.g())) {
                        z5 = true;
                    }
                }
            }
        }
        if (z5) {
            int size2 = list2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                j3.e.Range<? extends j3.e.a> range2 = list.get(i7);
                j3.e.a aVarG = range2.g();
                if (aVarG instanceof SpanStyle) {
                    int iH2 = range2.h();
                    int iF2 = range2.f();
                    if (iH2 >= 0 && iH2 < spannable.length() && iF2 > iH2 && iF2 <= spannable.length() && (metricAffectingSpanB = b(((SpanStyle) aVarG).getLetterSpacing(), dVar)) != null) {
                        y(spannable, metricAffectingSpanB, iH2, iF2);
                    }
                }
            }
        }
    }

    public static final void B(@NotNull Spannable spannable, @Nullable k kVar, int i6, int i7) {
        if (kVar != null) {
            k.Companion companion = k.INSTANCE;
            y(spannable, new n(kVar.d(companion.d()), kVar.d(companion.b())), i6, i7);
        }
    }

    public static final void C(@NotNull Spannable spannable, @Nullable TextIndent textIndent, float f6, @NotNull x3.d dVar) {
        float fH;
        if (textIndent != null) {
            if ((v.e(textIndent.getFirstLine(), w.i(0)) && v.e(textIndent.getRestLine(), w.i(0))) || v.f(textIndent.getFirstLine()) == 0 || v.f(textIndent.getRestLine()) == 0) {
                return;
            }
            long jG = v.g(textIndent.getFirstLine());
            x.Companion companion = x.INSTANCE;
            float fH2 = 0.0f;
            if (x.g(jG, companion.b())) {
                fH = dVar.v1(textIndent.getFirstLine());
            } else {
                fH = x.g(jG, companion.a()) ? v.h(textIndent.getFirstLine()) * f6 : 0.0f;
            }
            long jG2 = v.g(textIndent.getRestLine());
            if (x.g(jG2, companion.b())) {
                fH2 = dVar.v1(textIndent.getRestLine());
            } else if (x.g(jG2, companion.a())) {
                fH2 = v.h(textIndent.getRestLine()) * f6;
            }
            y(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fH), (int) Math.ceil(fH2)), 0, spannable.length());
        }
    }

    private static final MetricAffectingSpan b(long j6, x3.d dVar) {
        long jG = v.g(j6);
        x.Companion companion = x.INSTANCE;
        if (x.g(jG, companion.b())) {
            return new m3.f(dVar.v1(j6));
        }
        if (x.g(jG, companion.a())) {
            return new m3.e(v.h(j6));
        }
        return null;
    }

    public static final void c(@Nullable SpanStyle spanStyle, @NotNull List<j3.e.Range<SpanStyle>> list, @NotNull Function3<? super SpanStyle, ? super Integer, ? super Integer, Unit> function3) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            function3.invoke(g(spanStyle, list.get(0).g()), Integer.valueOf(list.get(0).h()), Integer.valueOf(list.get(0).f()));
            return;
        }
        int size = list.size();
        int i6 = size * 2;
        int[] iArr = new int[i6];
        List<j3.e.Range<SpanStyle>> list2 = list;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            j3.e.Range<SpanStyle> range = list.get(i7);
            iArr[i7] = range.h();
            iArr[i7 + size] = range.f();
        }
        ArraysKt.sort(iArr);
        int iFirst = ArraysKt.first(iArr);
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = iArr[i8];
            if (i9 != iFirst) {
                int size3 = list2.size();
                SpanStyle spanStyleG = spanStyle;
                for (int i10 = 0; i10 < size3; i10++) {
                    j3.e.Range<SpanStyle> range2 = list.get(i10);
                    if (range2.h() != range2.f() && g.j(iFirst, i9, range2.h(), range2.f())) {
                        spanStyleG = g(spanStyleG, range2.g());
                    }
                }
                if (spanStyleG != null) {
                    function3.invoke(spanStyleG, Integer.valueOf(iFirst), Integer.valueOf(i9));
                }
                iFirst = i9;
            }
        }
    }

    private static final boolean d(SpanStyle spanStyle) {
        long jG = v.g(spanStyle.getLetterSpacing());
        x.Companion companion = x.INSTANCE;
        return x.g(jG, companion.b()) || x.g(v.g(spanStyle.getLetterSpacing()), companion.a());
    }

    private static final boolean e(TextStyle textStyle) {
        return e.d(textStyle.getSpanStyle()) || textStyle.n() != null;
    }

    private static final boolean f(x3.d dVar) {
        return ((double) dVar.getFontScale()) > 1.05d;
    }

    private static final SpanStyle g(SpanStyle spanStyle, SpanStyle spanStyle2) {
        return spanStyle == null ? spanStyle2 : spanStyle.x(spanStyle2);
    }

    private static final float h(long j6, float f6, x3.d dVar) {
        if (v.e(j6, v.INSTANCE.a())) {
            return f6;
        }
        long jG = v.g(j6);
        x.Companion companion = x.INSTANCE;
        if (x.g(jG, companion.b())) {
            return dVar.v1(j6);
        }
        if (x.g(jG, companion.a())) {
            return v.h(j6) * f6;
        }
        return Float.NaN;
    }

    private static final float i(long j6, float f6, x3.d dVar) {
        float fH;
        long jG = v.g(j6);
        x.Companion companion = x.INSTANCE;
        if (x.g(jG, companion.b())) {
            if (!f(dVar)) {
                return dVar.v1(j6);
            }
            fH = v.h(j6) / v.h(dVar.V(f6));
        } else {
            if (!x.g(jG, companion.a())) {
                return Float.NaN;
            }
            fH = v.h(j6);
        }
        return fH * f6;
    }

    public static final void j(@NotNull Spannable spannable, long j6, int i6, int i7) {
        if (j6 != 16) {
            y(spannable, new BackgroundColorSpan(k0.j(j6)), i6, i7);
        }
    }

    private static final void k(Spannable spannable, u3.a aVar, int i6, int i7) {
        if (aVar != null) {
            y(spannable, new m3.a(aVar.getMultiplier()), i6, i7);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void l(Spannable spannable, androidx.compose.ui.graphics.a0 a0Var, float f6, int i6, int i7) throws NoWhenBranchMatchedException {
        if (a0Var != null) {
            if (a0Var instanceof SolidColor) {
                n(spannable, ((SolidColor) a0Var).getValue(), i6, i7);
            } else {
                if (!(a0Var instanceof t1)) {
                    throw new NoWhenBranchMatchedException();
                }
                y(spannable, new t3.g((t1) a0Var, f6), i6, i7);
            }
        }
    }

    public static final void m(@NotNull Spannable spannable, @NotNull List<? extends j3.e.Range<? extends j3.e.a>> list, float f6, @NotNull x3.d dVar, @Nullable TextIndent textIndent) {
        x3.d dVar2 = dVar;
        float fH = 0.0f;
        if (textIndent != null) {
            long jG = v.g(textIndent.getFirstLine());
            x.Companion companion = x.INSTANCE;
            if (x.g(jG, companion.b())) {
                fH = dVar2.v1(textIndent.getFirstLine());
            } else if (x.g(jG, companion.a())) {
                fH = v.h(textIndent.getFirstLine()) * f6;
            }
        }
        float f7 = fH;
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            j3.e.Range<? extends j3.e.a> range = list.get(i6);
            j3.e.a aVarG = range.g();
            Bullet bullet = aVarG instanceof Bullet ? (Bullet) aVarG : null;
            if (bullet != null) {
                float fH2 = h(bullet.getSize(), f6, dVar2);
                float fH3 = h(bullet.getHeight(), f6, dVar2);
                float fH4 = h(bullet.getPadding(), f6, dVar2);
                if (!Float.isNaN(fH2) && !Float.isNaN(fH3) && !Float.isNaN(fH4)) {
                    y(spannable, new t3.c(bullet.getShape(), fH2, fH3, fH4, bullet.getBrush(), bullet.getAlpha(), bullet.getDrawStyle(), dVar2, f7), range.h(), range.f());
                }
            }
            i6++;
            dVar2 = dVar;
        }
    }

    public static final void n(@NotNull Spannable spannable, long j6, int i6, int i7) {
        if (j6 != 16) {
            y(spannable, new ForegroundColorSpan(k0.j(j6)), i6, i7);
        }
    }

    private static final void o(Spannable spannable, j2.g gVar, int i6, int i7) {
        if (gVar != null) {
            y(spannable, new t3.d(gVar), i6, i7);
        }
    }

    private static final void p(final Spannable spannable, TextStyle textStyle, List<? extends j3.e.Range<? extends j3.e.a>> list, final Function4<? super m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> function4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            j3.e.Range<? extends j3.e.a> range = list.get(i6);
            if ((range.g() instanceof SpanStyle) && (e.d((SpanStyle) range.g()) || ((SpanStyle) range.g()).getFontSynthesis() != null)) {
                Intrinsics.checkNotNull(range, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                arrayList.add(range);
            }
        }
        c(e(textStyle) ? new SpanStyle(0L, 0L, textStyle.o(), textStyle.m(), textStyle.n(), textStyle.j(), null, 0L, null, null, null, 0L, null, null, null, null, 65475, null) : null, arrayList, new Function3() { // from class: s3.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return d.q(spannable, function4, (SpanStyle) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Spannable spannable, Function4 function4, SpanStyle spanStyle, int i6, int i7) {
        m fontFamily = spanStyle.getFontFamily();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        z fontStyle = spanStyle.getFontStyle();
        z zVarC = z.c(fontStyle != null ? fontStyle.getValue() : z.INSTANCE.b());
        a0 fontSynthesis = spanStyle.getFontSynthesis();
        spannable.setSpan(new o((Typeface) function4.invoke(fontFamily, fontWeight, zVarC, a0.e(fontSynthesis != null ? fontSynthesis.getValue() : a0.INSTANCE.a()))), i6, i7, 33);
        return Unit.INSTANCE;
    }

    private static final void r(Spannable spannable, String str, int i6, int i7) {
        if (str != null) {
            y(spannable, new m3.b(str), i6, i7);
        }
    }

    public static final void s(@NotNull Spannable spannable, long j6, @NotNull x3.d dVar, int i6, int i7) {
        long jG = v.g(j6);
        x.Companion companion = x.INSTANCE;
        if (x.g(jG, companion.b())) {
            y(spannable, new AbsoluteSizeSpan(MathKt.roundToInt(dVar.v1(j6)), false), i6, i7);
        } else if (x.g(jG, companion.a())) {
            y(spannable, new RelativeSizeSpan(v.h(j6)), i6, i7);
        }
    }

    private static final void t(Spannable spannable, TextGeometricTransform textGeometricTransform, int i6, int i7) {
        if (textGeometricTransform != null) {
            y(spannable, new ScaleXSpan(textGeometricTransform.getScaleX()), i6, i7);
            y(spannable, new m3.m(textGeometricTransform.getSkewX()), i6, i7);
        }
    }

    public static final void u(@NotNull Spannable spannable, long j6, float f6, @NotNull x3.d dVar, @NotNull LineHeightStyle lineHeightStyle) {
        float fI = i(j6, f6, dVar);
        if (Float.isNaN(fI)) {
            return;
        }
        y(spannable, new h(fI, 0, (spannable.length() == 0 || StringsKt.last(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), LineHeightStyle.d.h(lineHeightStyle.getTrim()), LineHeightStyle.d.i(lineHeightStyle.getTrim()), lineHeightStyle.getAlignment(), LineHeightStyle.c.f(lineHeightStyle.getMode(), LineHeightStyle.c.INSTANCE.b())), 0, spannable.length());
    }

    public static final void v(@NotNull Spannable spannable, long j6, float f6, @NotNull x3.d dVar) {
        float fI = i(j6, f6, dVar);
        if (Float.isNaN(fI)) {
            return;
        }
        y(spannable, new m3.g(fI), 0, spannable.length());
    }

    public static final void w(@NotNull Spannable spannable, @Nullable LocaleList localeList, int i6, int i7) {
        if (localeList != null) {
            y(spannable, a.f21721a.a(localeList), i6, i7);
        }
    }

    private static final void x(Spannable spannable, Shadow shadow, int i6, int i7) {
        if (shadow != null) {
            y(spannable, new l(k0.j(shadow.getColor()), Float.intBitsToFloat((int) (shadow.getOffset() >> 32)), Float.intBitsToFloat((int) (shadow.getOffset() & 4294967295L)), e.b(shadow.getBlurRadius())), i6, i7);
        }
    }

    public static final void y(@NotNull Spannable spannable, @NotNull Object obj, int i6, int i7) {
        spannable.setSpan(obj, i6, i7, 33);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void z(Spannable spannable, SpanStyle spanStyle, int i6, int i7, x3.d dVar) throws NoWhenBranchMatchedException {
        k(spannable, spanStyle.getBaselineShift(), i6, i7);
        n(spannable, spanStyle.g(), i6, i7);
        l(spannable, spanStyle.f(), spanStyle.c(), i6, i7);
        B(spannable, spanStyle.getTextDecoration(), i6, i7);
        s(spannable, spanStyle.getFontSize(), dVar, i6, i7);
        r(spannable, spanStyle.getFontFeatureSettings(), i6, i7);
        t(spannable, spanStyle.getTextGeometricTransform(), i6, i7);
        w(spannable, spanStyle.getLocaleList(), i6, i7);
        j(spannable, spanStyle.getBackground(), i6, i7);
        x(spannable, spanStyle.getShadow(), i6, i7);
        o(spannable, spanStyle.getDrawStyle(), i6, i7);
    }
}
