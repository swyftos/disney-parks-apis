package t3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.x1;
import h2.k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016Jw\u0010'\u001a\u00020&2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105¨\u00069"}, d2 = {"Lt3/c;", "Landroid/text/style/LeadingMarginSpan;", "Landroidx/compose/ui/graphics/x1;", "shape", "", "bulletWidthPx", "bulletHeightPx", "gapWidthPx", "Landroidx/compose/ui/graphics/a0;", "brush", "alpha", "Lj2/g;", "drawStyle", "Lx3/d;", "density", "textIndentPx", "<init>", "(Landroidx/compose/ui/graphics/x1;FFFLandroidx/compose/ui/graphics/a0;FLj2/g;Lx3/d;F)V", "", "first", "", "getLeadingMargin", "(Z)I", "Landroid/graphics/Canvas;", "c", "Landroid/graphics/Paint;", "p", "x", "dir", "top", "baseline", "bottom", "", "text", "start", "end", "Landroid/text/Layout;", "layout", "", "drawLeadingMargin", "(Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIIILjava/lang/CharSequence;IIZLandroid/text/Layout;)V", "a", "Landroidx/compose/ui/graphics/x1;", "b", "F", "d", "Landroidx/compose/ui/graphics/a0;", "e", "f", "Lj2/g;", "g", "Lx3/d;", "h", "I", "minimumRequiredIndent", "i", "diff", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBulletSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/CustomBulletSpan\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,206:1\n33#2:207\n53#3,3:208\n*S KotlinDebug\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/CustomBulletSpan\n*L\n90#1:207\n90#1:208,3\n*E\n"})
public final class c implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x1 shape;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float bulletWidthPx;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float bulletHeightPx;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final a0 brush;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float alpha;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j2.g drawStyle;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.d density;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int minimumRequiredIndent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int diff;

    public c(@NotNull x1 x1Var, float f6, float f7, float f8, @Nullable a0 a0Var, float f9, @NotNull j2.g gVar, @NotNull x3.d dVar, float f10) {
        this.shape = x1Var;
        this.bulletWidthPx = f6;
        this.bulletHeightPx = f7;
        this.brush = a0Var;
        this.alpha = f9;
        this.drawStyle = gVar;
        this.density = dVar;
        int iRoundToInt = MathKt.roundToInt(f6 + f8);
        this.minimumRequiredIndent = iRoundToInt;
        this.diff = MathKt.roundToInt(f10) - iRoundToInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit b(c cVar, long j6, int i6, Canvas canvas, Paint paint, int i7, float f6) throws NoWhenBranchMatchedException {
        a.d(cVar.shape.a(j6, i6 > 0 ? t.Ltr : t.Rtl, cVar.density), canvas, paint, i7, f6, i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(@Nullable final Canvas c6, @Nullable final Paint p6, int x5, final int dir, int top, int baseline, int bottom, @Nullable CharSequence text, int start, int end, boolean first, @Nullable Layout layout) throws NoWhenBranchMatchedException {
        if (c6 == null) {
            return;
        }
        final float f6 = (top + bottom) / 2.0f;
        final int iCoerceAtLeast = RangesKt.coerceAtLeast(x5 - this.minimumRequiredIndent, 0);
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
        if (((Spanned) text).getSpanStart(this) != start || p6 == null) {
            return;
        }
        Paint.Style style = p6.getStyle();
        a.f(p6, this.drawStyle);
        float f7 = this.bulletWidthPx;
        final long jD = k.d((((long) Float.floatToRawIntBits(this.bulletHeightPx)) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32));
        a.e(p6, this.brush, this.alpha, jD, new Function0() { // from class: t3.b
            public final Object invoke() {
                return c.b(this.f21907a, jD, dir, c6, p6, iCoerceAtLeast, f6);
            }
        });
        p6.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean first) {
        int i6 = this.diff;
        if (i6 >= 0) {
            return 0;
        }
        return Math.abs(i6);
    }
}
