package k3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010!J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b$\u0010!J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b%\u0010!J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b&\u0010!J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b'\u0010!J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b(\u0010!J\u0015\u0010)\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b+\u0010*J\u0015\u0010,\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b,\u0010*J\u0015\u0010-\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b-\u0010*J\u0015\u0010.\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b.\u0010*J\u0015\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u0010*J\u001d\u00102\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020\u00042\u0006\u00104\u001a\u00020\b2\b\b\u0002\u00105\u001a\u00020\u000f¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u00042\u0006\u00104\u001a\u00020\b2\b\b\u0002\u00105\u001a\u00020\u000f¢\u0006\u0004\b8\u00107J\u0015\u00109\u001a\u00020\b2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b9\u0010*J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b<\u0010*J%\u0010B\u001a\u00020A2\u0006\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\b2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bB\u0010CJ9\u0010I\u001a\u0004\u0018\u00010\u00182\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020\b2\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u000f0G¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020A2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010L\u001a\u00020KH\u0000¢\u0006\u0004\bM\u0010NJ-\u0010R\u001a\u00020A2\u0006\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020\b2\u0006\u0010L\u001a\u00020K2\u0006\u0010Q\u001a\u00020\b¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u00020D2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\bT\u0010UJ\u0015\u0010X\u001a\u00020A2\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u000fH\u0000¢\u0006\u0004\bZ\u0010[R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bR\u0010\\\u001a\u0004\b]\u0010^R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010_R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bT\u0010`\u001a\u0004\ba\u0010[R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bb\u0010`\u001a\u0004\bc\u0010[R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010h\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bg\u0010`\u001a\u0004\bb\u0010[R\u0018\u0010k\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010jR \u0010r\u001a\u00020l8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\ba\u0010m\u0012\u0004\bp\u0010q\u001a\u0004\bn\u0010oR\u0017\u0010v\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bn\u0010s\u001a\u0004\bt\u0010uR \u0010z\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bw\u0010s\u0012\u0004\by\u0010q\u001a\u0004\bx\u0010uR \u0010}\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b'\u0010s\u0012\u0004\b|\u0010q\u001a\u0004\b{\u0010uR\u0014\u0010~\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010BR\u0014\u0010\u007f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010BR\u0015\u0010\u0080\u0001\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010`R\u0019\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010\u0082\u0001R\u0015\u0010\u0084\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010sR \u0010\u0088\u0001\u001a\f\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010\u0087\u0001R\u0016\u0010E\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010\u008a\u0001R\u001b\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b(\u0010\u008c\u0001R\u0017\u0010\u008f\u0001\u001a\u00030\u008b\u00018BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bw\u0010\u008e\u0001R\u0013\u0010\u0091\u0001\u001a\u00020i8F¢\u0006\u0007\u001a\u0005\bs\u0010\u0090\u0001R\u0014\u0010\u0094\u0001\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0012\u0010\u0095\u0001\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bg\u0010u¨\u0006\u0096\u0001"}, d2 = {"Lk3/j0;", "", "", "charSequence", "", "width", "Landroid/text/TextPaint;", "textPaint", "", "alignment", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "textDirectionHeuristic", "lineSpacingMultiplier", "lineSpacingExtra", "", "includePadding", "fallbackLineSpacing", "maxLines", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "justificationMode", "", "leftIndents", "rightIndents", "Lk3/t;", "layoutIntrinsics", "<init>", "(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILk3/t;)V", "line", "g", "(I)F", "lineIndex", "t", "u", "w", "l", "k", "s", "v", "(I)I", "p", "x", "o", "n", "vertical", "r", "horizontal", "y", "(IF)I", "offset", "upstream", "A", "(IZ)F", "D", "q", "K", "(I)Z", "z", "start", "end", "Landroid/graphics/Path;", "dest", "", "F", "(IILandroid/graphics/Path;)V", "Landroid/graphics/RectF;", "rect", "granularity", "Lkotlin/Function2;", "inclusionStrategy", "C", "(Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "", "array", "b", "(I[F)V", "startOffset", "endOffset", "arrayStart", "a", "(II[FI)V", "c", "(I)Landroid/graphics/RectF;", "Landroid/graphics/Canvas;", "canvas", "L", "(Landroid/graphics/Canvas;)V", "J", "()Z", "Landroid/text/TextPaint;", "H", "()Landroid/text/TextPaint;", "Landroid/text/TextUtils$TruncateAt;", "Z", "h", "d", "e", "Lk3/t;", "getLayoutIntrinsics", "()Lk3/t;", "f", "didExceedMaxLines", "Ll3/g;", "Ll3/g;", "backingWordIterator", "Landroid/text/Layout;", "Landroid/text/Layout;", "i", "()Landroid/text/Layout;", "getLayout$annotations", "()V", "layout", "I", "m", "()I", "lineCount", "j", "getTopPadding$ui_text", "getTopPadding$ui_text$annotations", "topPadding", "getBottomPadding$ui_text", "getBottomPadding$ui_text$annotations", "bottomPadding", "leftPadding", "rightPadding", "isBoringLayout", "Landroid/graphics/Paint$FontMetricsInt;", "Landroid/graphics/Paint$FontMetricsInt;", "lastLineFontMetrics", "lastLineExtra", "", "Lm3/h;", "[Lm3/h;", "lineHeightSpans", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "Lk3/r;", "Lk3/r;", "backingLayoutHelper", "()Lk3/r;", "layoutHelper", "()Ll3/g;", "wordIterator", "G", "()Ljava/lang/CharSequence;", "text", "height", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1124:1\n1#2:1125\n118#3,4:1126\n118#3,4:1130\n118#3,4:1134\n118#3,4:1138\n118#3,4:1142\n118#3,4:1146\n*S KotlinDebug\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n*L\n604#1:1126,4\n671#1:1130,4\n672#1:1134,4\n675#1:1138,4\n678#1:1142,4\n685#1:1146,4\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final TextPaint textPaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final TextUtils.TruncateAt ellipsize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean includePadding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean fallbackLineSpacing;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t layoutIntrinsics;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean didExceedMaxLines;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private l3.g backingWordIterator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Layout layout;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int lineCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int topPadding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int bottomPadding;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final float leftPadding;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final float rightPadding;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final boolean isBoringLayout;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Paint.FontMetricsInt lastLineFontMetrics;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int lastLineExtra;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final m3.h[] lineHeightSpans;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Rect rect;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private r backingLayoutHelper;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    public j0(@NotNull CharSequence charSequence, float f6, @NotNull TextPaint textPaint, int i6, @Nullable TextUtils.TruncateAt truncateAt, int i7, float f7, float f8, boolean z5, boolean z6, int i8, int i9, int i10, int i11, int i12, int i13, @Nullable int[] iArr, @Nullable int[] iArr2, @NotNull t tVar) {
        int i14;
        boolean z7;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutA;
        TextPaint textPaint2;
        this.textPaint = textPaint;
        this.ellipsize = truncateAt;
        this.includePadding = z5;
        this.fallbackLineSpacing = z6;
        this.layoutIntrinsics = tVar;
        this.rect = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicK = l0.k(i7);
        Layout.Alignment alignmentA = h0.f17582a.a(i6);
        boolean z8 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, m3.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        boolean z9 = z8;
        try {
            BoringLayout.Metrics metricsE = tVar.e();
            double d6 = f6;
            int iCeil = (int) Math.ceil(d6);
            if (metricsE == null || tVar.i() > f6 || z9) {
                this.isBoringLayout = false;
                i14 = i8;
                z7 = false;
                textDirectionHeuristic = textDirectionHeuristicK;
                layoutA = e0.f17555a.a(charSequence, textPaint, iCeil, 0, charSequence.length(), textDirectionHeuristic, alignmentA, i14, truncateAt, (int) Math.ceil(d6), f7, f8, i13, z5, z6, i9, i10, i11, i12, iArr, iArr2);
                textPaint2 = textPaint;
            } else {
                this.isBoringLayout = true;
                textPaint2 = textPaint;
                i14 = i8;
                layoutA = g.f17559a.a(charSequence, textPaint, iCeil, metricsE, alignmentA, z5, z6, truncateAt, iCeil);
                textDirectionHeuristic = textDirectionHeuristicK;
                z7 = false;
            }
            this.layout = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i14);
            this.lineCount = iMin;
            int i15 = iMin - 1;
            this.didExceedMaxLines = (iMin >= i14 && (layoutA.getEllipsisCount(i15) > 0 || layoutA.getLineEnd(i15) != charSequence.length())) ? true : z7;
            long jL = l0.l(this);
            m3.h[] hVarArrJ = l0.j(this);
            this.lineHeightSpans = hVarArrJ;
            long jI = hVarArrJ != null ? l0.i(hVarArrJ) : l0.f17610b;
            this.topPadding = Math.max(m0.c(jL), m0.c(jI));
            this.bottomPadding = Math.max(m0.b(jL), m0.b(jI));
            Paint.FontMetricsInt fontMetricsIntH = l0.h(this, textPaint2, textDirectionHeuristic, hVarArrJ);
            this.lastLineExtra = fontMetricsIntH != null ? fontMetricsIntH.bottom - ((int) s(i15)) : z7;
            this.lastLineFontMetrics = fontMetricsIntH;
            this.leftPadding = m3.d.b(layoutA, i15, null, 2, null);
            this.rightPadding = m3.d.d(layoutA, i15, null, 2, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static /* synthetic */ float B(j0 j0Var, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z5 = false;
        }
        return j0Var.A(i6, z5);
    }

    public static /* synthetic */ float E(j0 j0Var, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z5 = false;
        }
        return j0Var.D(i6, z5);
    }

    private final float g(int line) {
        if (line == this.lineCount - 1) {
            return this.leftPadding + this.rightPadding;
        }
        return 0.0f;
    }

    private final r j() {
        r rVar = this.backingLayoutHelper;
        if (rVar != null) {
            Intrinsics.checkNotNull(rVar);
            return rVar;
        }
        r rVar2 = new r(this.layout);
        this.backingLayoutHelper = rVar2;
        return rVar2;
    }

    public final float A(int offset, boolean upstream) {
        return j().c(offset, true, upstream) + g(q(offset));
    }

    @Nullable
    public final int[] C(@NotNull RectF rect, int granularity, @NotNull Function2<? super RectF, ? super RectF, Boolean> inclusionStrategy) {
        return Build.VERSION.SDK_INT >= 34 ? d.f17553a.c(this, rect, granularity, inclusionStrategy) : k0.d(this, this.layout, j(), rect, granularity, inclusionStrategy);
    }

    public final float D(int offset, boolean upstream) {
        return j().c(offset, false, upstream) + g(q(offset));
    }

    public final void F(int start, int end, @NotNull Path dest) {
        this.layout.getSelectionPath(start, end, dest);
        if (this.topPadding == 0 || dest.isEmpty()) {
            return;
        }
        dest.offset(0.0f, this.topPadding);
    }

    @NotNull
    public final CharSequence G() {
        return this.layout.getText();
    }

    @NotNull
    /* JADX INFO: renamed from: H, reason: from getter */
    public final TextPaint getTextPaint() {
        return this.textPaint;
    }

    @NotNull
    public final l3.g I() {
        l3.g gVar = this.backingWordIterator;
        if (gVar != null) {
            return gVar;
        }
        l3.g gVar2 = new l3.g(this.layout.getText(), 0, this.layout.getText().length(), this.textPaint.getTextLocale());
        this.backingWordIterator = gVar2;
        return gVar2;
    }

    public final boolean J() {
        if (this.isBoringLayout) {
            g gVar = g.f17559a;
            Layout layout = this.layout;
            Intrinsics.checkNotNull(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return gVar.b((BoringLayout) layout);
        }
        e0 e0Var = e0.f17555a;
        Layout layout2 = this.layout;
        Intrinsics.checkNotNull(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return e0Var.c((StaticLayout) layout2, this.fallbackLineSpacing);
    }

    public final boolean K(int offset) {
        return this.layout.isRtlCharAt(offset);
    }

    public final void L(@NotNull Canvas canvas) {
        if (canvas.getClipBounds(this.rect)) {
            int i6 = this.topPadding;
            if (i6 != 0) {
                canvas.translate(0.0f, i6);
            }
            i0 i0Var = l0.f17609a;
            i0Var.a(canvas);
            this.layout.draw(i0Var);
            int i7 = this.topPadding;
            if (i7 != 0) {
                canvas.translate(0.0f, (-1) * i7);
            }
        }
    }

    public final void a(int startOffset, int endOffset, @NotNull float[] array, int arrayStart) {
        float fD;
        float fE;
        int length = G().length();
        if (!(startOffset >= 0)) {
            p3.a.a("startOffset must be > 0");
        }
        if (!(startOffset < length)) {
            p3.a.a("startOffset must be less than text length");
        }
        if (!(endOffset > startOffset)) {
            p3.a.a("endOffset must be greater than startOffset");
        }
        if (!(endOffset <= length)) {
            p3.a.a("endOffset must be smaller or equal to text length");
        }
        if (!(array.length - arrayStart >= (endOffset - startOffset) * 4)) {
            p3.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int iQ = q(startOffset);
        int iQ2 = q(endOffset - 1);
        o oVar = new o(this);
        if (iQ > iQ2) {
            return;
        }
        int i6 = iQ;
        int i7 = arrayStart;
        while (true) {
            int iV = v(i6);
            int iP = p(i6);
            int iMin = Math.min(endOffset, iP);
            float fW = w(i6);
            float fL = l(i6);
            boolean z5 = z(i6) == 1;
            for (int iMax = Math.max(startOffset, iV); iMax < iMin; iMax++) {
                boolean zK = K(iMax);
                if (z5 && !zK) {
                    fD = oVar.b(iMax);
                    fE = oVar.c(iMax + 1);
                } else if (z5 && zK) {
                    fE = oVar.d(iMax);
                    fD = oVar.e(iMax + 1);
                } else if (z5 || !zK) {
                    fD = oVar.d(iMax);
                    fE = oVar.e(iMax + 1);
                } else {
                    fE = oVar.b(iMax);
                    fD = oVar.c(iMax + 1);
                }
                array[i7] = fD;
                array[i7 + 1] = fW;
                array[i7 + 2] = fE;
                array[i7 + 3] = fL;
                i7 += 4;
            }
            if (i6 == iQ2) {
                return;
            } else {
                i6++;
            }
        }
    }

    public final void b(int lineIndex, @NotNull float[] array) {
        float fD;
        float fE;
        int iV = v(lineIndex);
        int iP = p(lineIndex);
        int i6 = 0;
        if (!(array.length >= (iP - iV) * 2)) {
            p3.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        o oVar = new o(this);
        boolean z5 = z(lineIndex) == 1;
        while (iV < iP) {
            boolean zK = K(iV);
            if (z5 && !zK) {
                fD = oVar.b(iV);
                fE = oVar.c(iV + 1);
            } else if (z5 && zK) {
                fE = oVar.d(iV);
                fD = oVar.e(iV + 1);
            } else if (zK) {
                fE = oVar.b(iV);
                fD = oVar.c(iV + 1);
            } else {
                fD = oVar.d(iV);
                fE = oVar.e(iV + 1);
            }
            array[i6] = fD;
            array[i6 + 1] = fE;
            i6 += 2;
            iV++;
        }
    }

    @NotNull
    public final RectF c(int offset) {
        float fD;
        float fD2;
        float fA;
        float fA2;
        int iQ = q(offset);
        float fW = w(iQ);
        float fL = l(iQ);
        boolean z5 = z(iQ) == 1;
        boolean zIsRtlCharAt = this.layout.isRtlCharAt(offset);
        if (!z5 || zIsRtlCharAt) {
            if (z5 && zIsRtlCharAt) {
                fA = D(offset, false);
                fA2 = D(offset + 1, true);
            } else if (zIsRtlCharAt) {
                fA = A(offset, false);
                fA2 = A(offset + 1, true);
            } else {
                fD = D(offset, false);
                fD2 = D(offset + 1, true);
            }
            float f6 = fA;
            fD = fA2;
            fD2 = f6;
        } else {
            fD = A(offset, false);
            fD2 = A(offset + 1, true);
        }
        return new RectF(fD, fW, fD2, fL);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getFallbackLineSpacing() {
        return this.fallbackLineSpacing;
    }

    public final int f() {
        return (this.didExceedMaxLines ? this.layout.getLineBottom(this.lineCount - 1) : this.layout.getHeight()) + this.topPadding + this.bottomPadding + this.lastLineExtra;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIncludePadding() {
        return this.includePadding;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Layout getLayout() {
        return this.layout;
    }

    public final float k(int line) {
        return this.topPadding + ((line != this.lineCount + (-1) || this.lastLineFontMetrics == null) ? this.layout.getLineBaseline(line) : w(line) - this.lastLineFontMetrics.ascent);
    }

    public final float l(int line) {
        if (line != this.lineCount - 1 || this.lastLineFontMetrics == null) {
            return this.topPadding + this.layout.getLineBottom(line) + (line == this.lineCount + (-1) ? this.bottomPadding : 0);
        }
        return this.layout.getLineBottom(line - 1) + this.lastLineFontMetrics.bottom;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getLineCount() {
        return this.lineCount;
    }

    public final int n(int lineIndex) {
        return this.layout.getEllipsisCount(lineIndex);
    }

    public final int o(int lineIndex) {
        return this.layout.getEllipsisStart(lineIndex);
    }

    public final int p(int lineIndex) {
        return (l0.m(this.layout, lineIndex) && this.ellipsize == TextUtils.TruncateAt.END) ? this.layout.getText().length() : this.layout.getLineEnd(lineIndex);
    }

    public final int q(int offset) {
        return this.layout.getLineForOffset(offset);
    }

    public final int r(int vertical) {
        return this.layout.getLineForVertical(vertical - this.topPadding);
    }

    public final float s(int lineIndex) {
        return l(lineIndex) - w(lineIndex);
    }

    public final float t(int lineIndex) {
        return this.layout.getLineLeft(lineIndex) + (lineIndex == this.lineCount + (-1) ? this.leftPadding : 0.0f);
    }

    public final float u(int lineIndex) {
        return this.layout.getLineRight(lineIndex) + (lineIndex == this.lineCount + (-1) ? this.rightPadding : 0.0f);
    }

    public final int v(int lineIndex) {
        return this.layout.getLineStart(lineIndex);
    }

    public final float w(int line) {
        return this.layout.getLineTop(line) + (line == 0 ? 0 : this.topPadding);
    }

    public final int x(int lineIndex) {
        return (l0.m(this.layout, lineIndex) && this.ellipsize == TextUtils.TruncateAt.END) ? this.layout.getLineStart(lineIndex) + this.layout.getEllipsisStart(lineIndex) : j().e(lineIndex);
    }

    public final int y(int line, float horizontal) {
        return this.layout.getOffsetForHorizontal(line, horizontal + ((-1) * g(line)));
    }

    public final int z(int line) {
        return this.layout.getParagraphDirection(line);
    }

    public /* synthetic */ j0(CharSequence charSequence, float f6, TextPaint textPaint, int i6, TextUtils.TruncateAt truncateAt, int i7, float f7, float f8, boolean z5, boolean z6, int i8, int i9, int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2, t tVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        CharSequence charSequence2;
        TextPaint textPaint2;
        t tVar2;
        int i15 = (i14 & 8) != 0 ? 0 : i6;
        TextUtils.TruncateAt truncateAt2 = (i14 & 16) != 0 ? null : truncateAt;
        int i16 = (i14 & 32) != 0 ? 2 : i7;
        float f9 = (i14 & 64) != 0 ? 1.0f : f7;
        float f10 = (i14 & 128) != 0 ? 0.0f : f8;
        boolean z7 = (i14 & 256) != 0 ? false : z5;
        boolean z8 = (i14 & 512) != 0 ? true : z6;
        int i17 = (i14 & 1024) != 0 ? Integer.MAX_VALUE : i8;
        int i18 = (i14 & 2048) != 0 ? 0 : i9;
        int i19 = (i14 & NotificationCompat.FLAG_BUBBLE) != 0 ? 0 : i10;
        int i20 = (i14 & 8192) != 0 ? 0 : i11;
        int i21 = (i14 & 16384) != 0 ? 0 : i12;
        int i22 = (32768 & i14) != 0 ? 0 : i13;
        int[] iArr3 = (65536 & i14) != 0 ? null : iArr;
        int[] iArr4 = (131072 & i14) != 0 ? null : iArr2;
        if ((i14 & 262144) != 0) {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            tVar2 = new t(charSequence2, textPaint2, i16);
        } else {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            tVar2 = tVar;
        }
        this(charSequence2, f6, textPaint2, i15, truncateAt2, i16, f9, f10, z7, z8, i17, i18, i19, i20, i21, i22, iArr3, iArr4, tVar2);
    }
}
