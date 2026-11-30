package k3;

import android.graphics.RectF;
import android.text.Layout;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\r\u001aO\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a]\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001am\u0010\u001e\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001am\u0010 \u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b \u0010\u001f\u001a'\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010#\u001a#\u0010'\u001a\u00020\n*\u00020\u00052\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lk3/j0;", "Landroid/text/Layout;", "layout", "Lk3/r;", "layoutHelper", "Landroid/graphics/RectF;", "rect", "", "granularity", "Lkotlin/Function2;", "", "inclusionStrategy", "", "d", "(Lk3/j0;Landroid/text/Layout;Lk3/r;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "lineIndex", "Ll3/d;", "segmentFinder", "getStart", "f", "(Lk3/j0;Landroid/text/Layout;Lk3/r;ILandroid/graphics/RectF;Ll3/d;Lkotlin/jvm/functions/Function2;Z)I", "Lk3/r$a;", "lineStart", "lineTop", "lineBottom", "", "runLeft", "runRight", "", "horizontalBounds", "e", "(Lk3/r$a;Landroid/graphics/RectF;IIIFF[FLl3/d;Lkotlin/jvm/functions/Function2;)I", "c", "offset", "a", "(II[F)F", "b", "left", "right", "g", "(Landroid/graphics/RectF;FF)Z", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k0 {
    private static final float a(int i6, int i7, float[] fArr) {
        return fArr[(i6 - i7) * 2];
    }

    private static final float b(int i6, int i7, float[] fArr) {
        return fArr[((i6 - i7) * 2) + 1];
    }

    private static final int c(r.BidiRun bidiRun, RectF rectF, int i6, int i7, int i8, float f6, float f7, float[] fArr, l3.d dVar, Function2<? super RectF, ? super RectF, Boolean> function2) {
        int start;
        int iD;
        if (!g(rectF, f6, f7)) {
            return -1;
        }
        if ((bidiRun.getIsRtl() || rectF.right < f7) && (!bidiRun.getIsRtl() || rectF.left > f6)) {
            start = bidiRun.getStart();
            int end = bidiRun.getEnd();
            while (end - start > 1) {
                int i9 = (end + start) / 2;
                float fA = a(i9, i6, fArr);
                if ((bidiRun.getIsRtl() || fA <= rectF.right) && (!bidiRun.getIsRtl() || fA >= rectF.left)) {
                    start = i9;
                } else {
                    end = i9;
                }
            }
            if (bidiRun.getIsRtl()) {
                start = end;
            }
        } else {
            start = bidiRun.getEnd() - 1;
        }
        int iC = dVar.c(start + 1);
        if (iC == -1 || (iD = dVar.d(iC)) <= bidiRun.getStart()) {
            return -1;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iC, bidiRun.getStart());
        int iCoerceAtMost = RangesKt.coerceAtMost(iD, bidiRun.getEnd());
        RectF rectF2 = new RectF(0.0f, i7, 0.0f, i8);
        while (true) {
            rectF2.left = bidiRun.getIsRtl() ? a(iCoerceAtMost - 1, i6, fArr) : a(iCoerceAtLeast, i6, fArr);
            rectF2.right = bidiRun.getIsRtl() ? b(iCoerceAtLeast, i6, fArr) : b(iCoerceAtMost - 1, i6, fArr);
            if (((Boolean) function2.invoke(rectF2, rectF)).booleanValue()) {
                return iCoerceAtMost;
            }
            iCoerceAtMost = dVar.a(iCoerceAtMost);
            if (iCoerceAtMost == -1 || iCoerceAtMost <= bidiRun.getStart()) {
                return -1;
            }
            iCoerceAtLeast = RangesKt.coerceAtLeast(dVar.c(iCoerceAtMost), bidiRun.getStart());
        }
    }

    @Nullable
    public static final int[] d(@NotNull j0 j0Var, @NotNull Layout layout, @NotNull r rVar, @NotNull RectF rectF, int i6, @NotNull Function2<? super RectF, ? super RectF, Boolean> function2) {
        int i7;
        l3.d hVar = i6 == 1 ? new l3.h(j0Var.G(), j0Var.I()) : l3.e.a(j0Var.G(), j0Var.getTextPaint());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > j0Var.l(lineForVertical) && (lineForVertical = lineForVertical + 1) >= j0Var.getLineCount()) {
            return null;
        }
        int i8 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < j0Var.w(0)) {
            return null;
        }
        int iF = f(j0Var, layout, rVar, i8, rectF, hVar, function2, true);
        while (true) {
            i7 = i8;
            if (iF != -1 || i7 >= lineForVertical2) {
                break;
            }
            i8 = i7 + 1;
            iF = f(j0Var, layout, rVar, i8, rectF, hVar, function2, true);
        }
        if (iF == -1) {
            return null;
        }
        int iF2 = f(j0Var, layout, rVar, lineForVertical2, rectF, hVar, function2, false);
        while (iF2 == -1 && i7 < lineForVertical2) {
            int i9 = lineForVertical2 - 1;
            iF2 = f(j0Var, layout, rVar, i9, rectF, hVar, function2, false);
            lineForVertical2 = i9;
        }
        if (iF2 == -1) {
            return null;
        }
        return new int[]{hVar.c(iF + 1), hVar.d(iF2 - 1)};
    }

    private static final int e(r.BidiRun bidiRun, RectF rectF, int i6, int i7, int i8, float f6, float f7, float[] fArr, l3.d dVar, Function2<? super RectF, ? super RectF, Boolean> function2) {
        int start;
        int iC;
        if (!g(rectF, f6, f7)) {
            return -1;
        }
        if ((bidiRun.getIsRtl() || rectF.left > f6) && (!bidiRun.getIsRtl() || rectF.right < f7)) {
            start = bidiRun.getStart();
            int end = bidiRun.getEnd();
            while (end - start > 1) {
                int i9 = (end + start) / 2;
                float fA = a(i9, i6, fArr);
                if ((bidiRun.getIsRtl() || fA <= rectF.left) && (!bidiRun.getIsRtl() || fA >= rectF.right)) {
                    start = i9;
                } else {
                    end = i9;
                }
            }
            if (bidiRun.getIsRtl()) {
                start = end;
            }
        } else {
            start = bidiRun.getStart();
        }
        int iD = dVar.d(start);
        if (iD == -1 || (iC = dVar.c(iD)) >= bidiRun.getEnd()) {
            return -1;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iC, bidiRun.getStart());
        int iCoerceAtMost = RangesKt.coerceAtMost(iD, bidiRun.getEnd());
        RectF rectF2 = new RectF(0.0f, i7, 0.0f, i8);
        while (true) {
            rectF2.left = bidiRun.getIsRtl() ? a(iCoerceAtMost - 1, i6, fArr) : a(iCoerceAtLeast, i6, fArr);
            rectF2.right = bidiRun.getIsRtl() ? b(iCoerceAtLeast, i6, fArr) : b(iCoerceAtMost - 1, i6, fArr);
            if (((Boolean) function2.invoke(rectF2, rectF)).booleanValue()) {
                return iCoerceAtLeast;
            }
            iCoerceAtLeast = dVar.b(iCoerceAtLeast);
            if (iCoerceAtLeast == -1 || iCoerceAtLeast >= bidiRun.getEnd()) {
                return -1;
            }
            iCoerceAtMost = RangesKt.coerceAtMost(dVar.d(iCoerceAtLeast), bidiRun.getEnd());
        }
    }

    private static final int f(j0 j0Var, Layout layout, r rVar, int i6, RectF rectF, l3.d dVar, Function2<? super RectF, ? super RectF, Boolean> function2, boolean z5) {
        int lineTop = layout.getLineTop(i6);
        int lineBottom = layout.getLineBottom(i6);
        int lineStart = layout.getLineStart(i6);
        int lineEnd = layout.getLineEnd(i6);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        j0Var.b(i6, fArr);
        r.BidiRun[] bidiRunArrD = rVar.d(i6);
        IntRange indices = z5 ? ArraysKt.getIndices(bidiRunArrD) : RangesKt.downTo(ArraysKt.getLastIndex(bidiRunArrD), 0);
        int first = indices.getFirst();
        int last = indices.getLast();
        int step = indices.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            int i7 = first;
            while (true) {
                r.BidiRun bidiRun = bidiRunArrD[i7];
                float fA = bidiRun.getIsRtl() ? a(bidiRun.getEnd() - 1, lineStart, fArr) : a(bidiRun.getStart(), lineStart, fArr);
                float fB = bidiRun.getIsRtl() ? b(bidiRun.getStart(), lineStart, fArr) : b(bidiRun.getEnd() - 1, lineStart, fArr);
                int iE = z5 ? e(bidiRun, rectF, lineStart, lineTop, lineBottom, fA, fB, fArr, dVar, function2) : c(bidiRun, rectF, lineStart, lineTop, lineBottom, fA, fB, fArr, dVar, function2);
                if (iE >= 0) {
                    return iE;
                }
                if (i7 != last) {
                    i7 += step;
                }
            }
        }
        return -1;
    }

    private static final boolean g(RectF rectF, float f6, float f7) {
        return f7 >= rectF.left && f6 <= rectF.right;
    }
}
