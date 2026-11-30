package g3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.ui.graphics.Shadow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u0014*\u00020\u00112\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ[\u0010&\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J'\u00107\u001a\u0002062\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002002\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010;J)\u0010@\u001a\u00020\u00192\u0006\u0010<\u001a\u0002062\u0006\u0010>\u001a\u00020=2\b\b\u0001\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010E\u001a\u00020D2\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u0002002\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010;J\u0017\u0010H\u001a\u0002062\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bM\u0010LJ\u0017\u0010N\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bN\u0010LJ\u0017\u0010O\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bO\u0010LJ\u0017\u0010P\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bP\u0010LJ\u0017\u0010Q\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bQ\u0010LJ\u0017\u0010R\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u0014H\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\bW\u0010SJ\u001f\u0010Y\u001a\u00020(2\u0006\u00109\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0014H\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020[2\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b^\u0010]JE\u0010i\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010`\u001a\u00020_2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jJM\u0010n\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010l\u001a\u00020k2\u0006\u0010m\u001a\u00020(2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bn\u0010oR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\\\u0010u\u001a\u0004\bx\u0010wR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bN\u0010\u000f\u001a\u0004\by\u0010zR\u0014\u0010|\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010{R\"\u0010%\u001a\u00020$8\u0000X\u0081\u0004¢\u0006\u0014\n\u0004\bH\u0010}\u0012\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0004\b~\u0010\u007fR(\u0010\u0087\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001000\u0082\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008c\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0089\u0001R\u0016\u0010\u008d\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bt\u0010\u0089\u0001R\u0016\u0010\u008e\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bp\u0010\u0089\u0001R\u0017\u0010\u008f\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0089\u0001R\u0017\u0010\u0091\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0089\u0001R\u0017\u0010\u0094\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0096\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010wR \u0010\u009b\u0001\u001a\u00030\u0097\u00018@X\u0081\u0004¢\u0006\u0010\u0012\u0006\b\u009a\u0001\u0010\u0081\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009c\u0001"}, d2 = {"Lg3/b;", "Lg3/w;", "Lo3/e;", "paragraphIntrinsics", "", "maxLines", "Lr3/v;", "overflow", "Lu3/b;", "constraints", "<init>", "(Lo3/e;IIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lh3/j0;", "", "Lq3/g;", "J", "(Lh3/j0;)[Lq3/g;", "Landroid/text/Spanned;", "Ljava/lang/Class;", "clazz", "", "L", "(Landroid/text/Spanned;Ljava/lang/Class;)Z", "Landroidx/compose/ui/graphics/c0;", "canvas", "", "M", "(Landroidx/compose/ui/graphics/c0;)V", "alignment", "justificationMode", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "hyphens", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "", "charSequence", "F", "(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)Lh3/j0;", "", "vertical", "m", "(F)I", "Le2/e;", "position", "i", "(J)I", "Le2/g;", "rect", "Lg3/o2;", "granularity", "Lg3/s2;", "inclusionStrategy", "Lg3/x2;", "h", "(Le2/g;ILg3/s2;)J", "offset", "C", "(I)Le2/g;", "range", "", "array", "arrayStart", "p", "(J[FI)V", "start", "end", "Landroidx/compose/ui/graphics/k1;", "w", "(II)Landroidx/compose/ui/graphics/k1;", "r", "f", "(I)J", "lineIndex", "n", "(I)F", "t", "d", "H", "q", "l", "j", "(I)I", "visibleEnd", "k", "(IZ)I", "A", "usePrimaryDirection", "x", "(IZ)F", "Lr3/i;", "c", "(I)Lr3/i;", "B", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/v1;", "shadow", "Lr3/k;", "textDecoration", "Lg2/g;", "drawStyle", "Landroidx/compose/ui/graphics/x;", "blendMode", "y", "(Landroidx/compose/ui/graphics/c0;JLandroidx/compose/ui/graphics/v1;Lr3/k;Lg2/g;I)V", "Landroidx/compose/ui/graphics/a0;", "brush", "alpha", "e", "(Landroidx/compose/ui/graphics/c0;Landroidx/compose/ui/graphics/a0;FLandroidx/compose/ui/graphics/v1;Lr3/k;Lg2/g;I)V", "a", "Lo3/e;", "getParagraphIntrinsics", "()Lo3/e;", "b", "I", "getMaxLines", "()I", "getOverflow-gIe3tQ8", "getConstraints-msEJaDk", "()J", "Lh3/j0;", "layout", "Ljava/lang/CharSequence;", "getCharSequence$ui_text", "()Ljava/lang/CharSequence;", "getCharSequence$ui_text$annotations", "()V", "", "g", "Ljava/util/List;", "D", "()Ljava/util/List;", "placeholderRects", "getWidth", "()F", "width", "getHeight", "height", "maxIntrinsicWidth", "minIntrinsicWidth", "firstBaseline", "z", "lastBaseline", "v", "()Z", "didExceedMaxLines", "s", "lineCount", "Lo3/i;", "K", "()Lo3/i;", "getTextPaint$ui_text$annotations", "textPaint", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,710:1\n118#2,4:711\n118#2,4:715\n118#2,4:737\n118#2,4:742\n118#2,4:746\n33#3:719\n33#3:723\n33#3:750\n53#4,3:720\n53#4,3:724\n70#4:732\n60#4:735\n53#4,3:751\n11165#5:727\n11500#5,3:728\n69#6:731\n65#6:734\n22#7:733\n22#7:736\n1#8:741\n*S KotlinDebug\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n*L\n139#1:711,4\n143#1:715,4\n389#1:737,4\n430#1:742,4\n440#1:746,4\n255#1:719\n259#1:723\n569#1:750\n255#1:720,3\n259#1:724,3\n361#1:732\n362#1:735\n569#1:751,3\n299#1:727\n299#1:728,3\n361#1:731\n362#1:734\n361#1:733\n362#1:736\n*E\n"})
public final class b implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o3.e paragraphIntrinsics;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int overflow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h3.j0 layout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final CharSequence charSequence;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<e2.g> placeholderRects;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15680a;

        static {
            int[] iArr = new int[r3.i.values().length];
            try {
                iArr[r3.i.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r3.i.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15680a = iArr;
        }
    }

    public /* synthetic */ b(o3.e eVar, int i6, int i7, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, i6, i7, j6);
    }

    private final h3.j0 F(int alignment, int justificationMode, TextUtils.TruncateAt ellipsize, int maxLines, int hyphens, int breakStrategy, int lineBreakStyle, int lineBreakWordStyle, CharSequence charSequence) {
        return new h3.j0(charSequence, getWidth(), K(), alignment, ellipsize, this.paragraphIntrinsics.getTextDirectionHeuristic(), 1.0f, 0.0f, o3.c.b(this.paragraphIntrinsics.getStyle()), true, maxLines, breakStrategy, lineBreakStyle, lineBreakWordStyle, hyphens, justificationMode, null, null, this.paragraphIntrinsics.getLayoutIntrinsics(), 196736, null);
    }

    static /* synthetic */ h3.j0 G(b bVar, int i6, int i7, TextUtils.TruncateAt truncateAt, int i8, int i9, int i10, int i11, int i12, CharSequence charSequence, int i13, Object obj) {
        return bVar.F(i6, i7, truncateAt, i8, i9, i10, i11, i12, (i13 & 256) != 0 ? bVar.charSequence : charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(s2 s2Var, RectF rectF, RectF rectF2) {
        return s2Var.a(androidx.compose.ui.graphics.p1.f(rectF), androidx.compose.ui.graphics.p1.f(rectF2));
    }

    private final q3.g[] J(h3.j0 j0Var) {
        if (!(j0Var.G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceG = j0Var.G();
        Intrinsics.checkNotNull(charSequenceG, "null cannot be cast to non-null type android.text.Spanned");
        if (!L((Spanned) charSequenceG, q3.g.class)) {
            return null;
        }
        CharSequence charSequenceG2 = j0Var.G();
        Intrinsics.checkNotNull(charSequenceG2, "null cannot be cast to non-null type android.text.Spanned");
        return (q3.g[]) ((Spanned) charSequenceG2).getSpans(0, j0Var.G().length(), q3.g.class);
    }

    private final boolean L(Spanned spanned, Class<?> cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void M(androidx.compose.ui.graphics.c0 canvas) {
        Canvas canvasD = androidx.compose.ui.graphics.c.d(canvas);
        if (v()) {
            canvasD.save();
            canvasD.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.layout.L(canvasD);
        if (v()) {
            canvasD.restore();
        }
    }

    @Override // g3.w
    public int A(int offset) {
        return this.layout.q(offset);
    }

    @Override // g3.w
    public r3.i B(int offset) {
        return this.layout.K(offset) ? r3.i.Rtl : r3.i.Ltr;
    }

    @Override // g3.w
    public e2.g C(int offset) {
        boolean z6 = false;
        if (offset >= 0 && offset < this.charSequence.length()) {
            z6 = true;
        }
        if (!z6) {
            m3.a.a("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ')');
        }
        RectF rectFC = this.layout.c(offset);
        return new e2.g(rectFC.left, rectFC.top, rectFC.right, rectFC.bottom);
    }

    @Override // g3.w
    public List<e2.g> D() {
        return this.placeholderRects;
    }

    public float H(int lineIndex) {
        return this.layout.k(lineIndex);
    }

    public final o3.i K() {
        return this.paragraphIntrinsics.getTextPaint();
    }

    @Override // g3.w
    public float a() {
        return this.paragraphIntrinsics.a();
    }

    @Override // g3.w
    public float b() {
        return this.paragraphIntrinsics.b();
    }

    @Override // g3.w
    public r3.i c(int offset) {
        return this.layout.z(this.layout.q(offset)) == 1 ? r3.i.Ltr : r3.i.Rtl;
    }

    @Override // g3.w
    public float d(int lineIndex) {
        return this.layout.w(lineIndex);
    }

    @Override // g3.w
    public void e(androidx.compose.ui.graphics.c0 canvas, androidx.compose.ui.graphics.a0 brush, float alpha, Shadow shadow, r3.k textDecoration, g2.g drawStyle, int blendMode) {
        int backingBlendMode = K().getBackingBlendMode();
        o3.i iVarK = K();
        float width = getWidth();
        iVarK.f(brush, e2.k.d((((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), alpha);
        iVarK.j(shadow);
        iVarK.k(textDecoration);
        iVarK.i(drawStyle);
        iVarK.e(blendMode);
        M(canvas);
        K().e(backingBlendMode);
    }

    @Override // g3.w
    public long f(int offset) {
        i3.g gVarI = this.layout.I();
        return y2.b(i3.f.b(gVarI, offset), i3.f.a(gVarI, offset));
    }

    @Override // g3.w
    public float g() {
        return H(0);
    }

    @Override // g3.w
    public float getHeight() {
        return this.layout.f();
    }

    @Override // g3.w
    public float getWidth() {
        return u3.b.l(this.constraints);
    }

    @Override // g3.w
    public long h(e2.g rect, int granularity, final s2 inclusionStrategy) {
        int[] iArrC = this.layout.C(androidx.compose.ui.graphics.p1.c(rect), c.r(granularity), new Function2() { // from class: g3.a
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(b.I(inclusionStrategy, (RectF) obj, (RectF) obj2));
            }
        });
        return iArrC == null ? x2.INSTANCE.a() : y2.b(iArrC[0], iArrC[1]);
    }

    @Override // g3.w
    public int i(long position) {
        return this.layout.y(this.layout.r((int) Float.intBitsToFloat((int) (4294967295L & position))), Float.intBitsToFloat((int) (position >> 32)));
    }

    @Override // g3.w
    public int j(int lineIndex) {
        return this.layout.v(lineIndex);
    }

    @Override // g3.w
    public int k(int lineIndex, boolean visibleEnd) {
        return visibleEnd ? this.layout.x(lineIndex) : this.layout.p(lineIndex);
    }

    @Override // g3.w
    public float l(int lineIndex) {
        return this.layout.s(lineIndex);
    }

    @Override // g3.w
    public int m(float vertical) {
        return this.layout.r((int) vertical);
    }

    @Override // g3.w
    public float n(int lineIndex) {
        return this.layout.t(lineIndex);
    }

    @Override // g3.w
    public void p(long range, float[] array, int arrayStart) {
        this.layout.a(x2.l(range), x2.k(range), array, arrayStart);
    }

    @Override // g3.w
    public float q(int lineIndex) {
        return this.layout.l(lineIndex);
    }

    @Override // g3.w
    public e2.g r(int offset) {
        if (!(offset >= 0 && offset <= this.charSequence.length())) {
            m3.a.a("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ']');
        }
        float fB = h3.j0.B(this.layout, offset, false, 2, null);
        int iQ = this.layout.q(offset);
        return new e2.g(fB, this.layout.w(iQ), fB, this.layout.l(iQ));
    }

    @Override // g3.w
    public int s() {
        return this.layout.getLineCount();
    }

    @Override // g3.w
    public float t(int lineIndex) {
        return this.layout.u(lineIndex);
    }

    @Override // g3.w
    public boolean v() {
        return this.layout.getDidExceedMaxLines();
    }

    @Override // g3.w
    public androidx.compose.ui.graphics.k1 w(int start, int end) {
        if (!(start >= 0 && start <= end && end <= this.charSequence.length())) {
            m3.a.a("start(" + start + ") or end(" + end + ") is out of range [0.." + this.charSequence.length() + "], or start > end!");
        }
        Path path = new Path();
        this.layout.F(start, end, path);
        return androidx.compose.ui.graphics.s.c(path);
    }

    @Override // g3.w
    public float x(int offset, boolean usePrimaryDirection) {
        return usePrimaryDirection ? h3.j0.B(this.layout, offset, false, 2, null) : h3.j0.E(this.layout, offset, false, 2, null);
    }

    @Override // g3.w
    public void y(androidx.compose.ui.graphics.c0 canvas, long color, Shadow shadow, r3.k textDecoration, g2.g drawStyle, int blendMode) {
        int backingBlendMode = K().getBackingBlendMode();
        o3.i iVarK = K();
        iVarK.h(color);
        iVarK.j(shadow);
        iVarK.k(textDecoration);
        iVarK.i(drawStyle);
        iVarK.e(blendMode);
        M(canvas);
        K().e(backingBlendMode);
    }

    @Override // g3.w
    public float z() {
        return H(s() - 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:104:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:53:0x0188  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cf A[LOOP:0: B:57:0x01c9->B:59:0x01cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0215  */
    /* JADX WARN: Code duplicated, block: B:67:0x022b  */
    /* JADX WARN: Code duplicated, block: B:68:0x022d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0240  */
    /* JADX WARN: Code duplicated, block: B:77:0x0249  */
    /* JADX WARN: Code duplicated, block: B:78:0x024b  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01fe, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v5, types: [g3.b] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    private b(o3.e eVar, int i6, int i7, long j6) throws NoWhenBranchMatchedException {
        TextUtils.TruncateAt truncateAt;
        h3.j0 j0VarG;
        int i8;
        int i9;
        int i10;
        ?? r13;
        ?? r6;
        q3.g[] gVarArrJ;
        CharSequence charSequence;
        Spanned spanned;
        ArrayList arrayList;
        int i11;
        List<e2.g> listEmptyList;
        int spanEnd;
        int iQ;
        ?? r10;
        ?? r11;
        ?? r8;
        e2.g gVar;
        float fX;
        float fK;
        int iB;
        float fW;
        float fB;
        float fK2;
        Iterator it;
        b bVar;
        int i12;
        this.paragraphIntrinsics = eVar;
        this.maxLines = i6;
        this.overflow = i7;
        this.constraints = j6;
        if (!(u3.b.m(j6) == 0 && u3.b.n(j6) == 0)) {
            m3.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (!(i6 >= 1)) {
            m3.a.a("maxLines should be greater than 0");
        }
        TextStyle style = eVar.getStyle();
        r3.v.Companion companion = r3.v.INSTANCE;
        CharSequence charSequenceJ = c.l(style, r3.v.g(i7, companion.b())) ? c.j(eVar.getCharSequence()) : eVar.getCharSequence();
        this.charSequence = charSequenceJ;
        int iM = c.m(style.A());
        boolean zK = r3.j.k(style.A(), r3.j.INSTANCE.c());
        int iO = c.o(style.v().getHyphens());
        int iN = c.n(r3.f.g(style.r()));
        int iP = c.p(r3.f.h(style.r()));
        int iQ2 = c.q(r3.f.i(style.r()));
        if (r3.v.g(i7, companion.b())) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            if (!r3.v.g(i7, companion.c())) {
                if (r3.v.g(i7, companion.d())) {
                    truncateAt = TextUtils.TruncateAt.START;
                } else {
                    truncateAt = null;
                }
                TextUtils.TruncateAt truncateAt2 = truncateAt;
                CharSequence charSequence2 = charSequenceJ;
                j0VarG = G(this, iM, zK, truncateAt2, i6, iO, iN, iP, iQ2, null, 256, null);
                if (Build.VERSION.SDK_INT < 35 || K().getLetterSpacing() == 0.0f || (!(r3.v.g(i7, companion.d()) || r3.v.g(i7, companion.c())) || j0VarG.n(0) <= 0)) {
                    i8 = i6;
                    i9 = 1;
                } else {
                    int iO2 = j0VarG.o(0);
                    i9 = 1;
                    i8 = i6;
                    j0VarG = F(iM, zK, truncateAt2, i8, iO, iN, iP, iQ2, TextUtils.concat(charSequence2.subSequence(0, iO2), "…", charSequence2.subSequence(j0VarG.n(0) + iO2, charSequence2.length())));
                }
                if (r3.v.g(i7, companion.b()) || j0VarG.f() <= u3.b.k(j6) || i8 <= i9) {
                    b bVar2 = this;
                    i10 = 2;
                    r13 = i9;
                    bVar2.layout = j0VarG;
                    r6 = bVar2;
                } else {
                    int iK = c.k(j0VarG, u3.b.k(j6));
                    if (iK < 0 || iK == i8) {
                        bVar = this;
                        i10 = 2;
                        i12 = i9;
                    } else {
                        int iCoerceAtLeast = RangesKt.coerceAtLeast(iK, i9);
                        i10 = 2;
                        i12 = i9;
                        b bVar3 = this;
                        j0VarG = G(bVar3, iM, zK, truncateAt2, iCoerceAtLeast, iO, iN, iP, iQ2, null, 256, null);
                        bVar = bVar3;
                    }
                    bVar.layout = j0VarG;
                    r6 = bVar;
                    r13 = i12;
                }
                r6.K().f(style.g(), e2.k.d((((long) Float.floatToRawIntBits(r6.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r6.getWidth())) << 32)), style.d());
                gVarArrJ = r6.J(r6.layout);
                if (gVarArrJ != null) {
                    it = ArrayIteratorKt.iterator(gVarArrJ);
                    while (it.hasNext()) {
                        ((q3.g) it.next()).c(e2.k.d((((long) Float.floatToRawIntBits(r6.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r6.getWidth())) << 32)));
                    }
                }
                charSequence = r6.charSequence;
                if (charSequence instanceof Spanned) {
                    spanned = (Spanned) charSequence;
                    Object[] spans = spanned.getSpans(0, charSequence.length(), j3.j.class);
                    arrayList = new ArrayList(spans.length);
                    for (Object obj : spans) {
                        j3.j jVar = (j3.j) obj;
                        int spanStart = spanned.getSpanStart(jVar);
                        spanEnd = spanned.getSpanEnd(jVar);
                        iQ = r6.layout.q(spanStart);
                        if (iQ >= r6.maxLines) {
                            r10 = r13;
                        } else {
                            r10 = 0;
                        }
                        if (r6.layout.n(iQ) > 0 || spanEnd <= r6.layout.o(iQ)) {
                            r11 = 0;
                        } else {
                            r11 = r13;
                        }
                        if (spanEnd > r6.layout.p(iQ)) {
                            r8 = r13;
                        } else {
                            r8 = 0;
                        }
                        if (r11 != 0 && r8 == 0 && r10 == 0) {
                            int i13 = a.f15680a[r6.B(spanStart).ordinal()];
                            if (i13 == r13) {
                                fX = r6.x(spanStart, r13);
                            } else {
                                if (i13 != i10) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                fX = r6.x(spanStart, r13) - jVar.d();
                            }
                            float fD = jVar.d() + fX;
                            h3.j0 j0Var = r6.layout;
                            switch (jVar.getVerticalAlign()) {
                                case 0:
                                    fK = j0Var.k(iQ);
                                    iB = jVar.b();
                                    fW = fK - iB;
                                    gVar = new e2.g(fX, fW, fD, jVar.b() + fW);
                                    break;
                                case 1:
                                    fW = j0Var.w(iQ);
                                    gVar = new e2.g(fX, fW, fD, jVar.b() + fW);
                                    break;
                                case 2:
                                    fK = j0Var.l(iQ);
                                    iB = jVar.b();
                                    fW = fK - iB;
                                    gVar = new e2.g(fX, fW, fD, jVar.b() + fW);
                                    break;
                                case 3:
                                    fW = ((j0Var.w(iQ) + j0Var.l(iQ)) - jVar.b()) / i10;
                                    gVar = new e2.g(fX, fW, fD, jVar.b() + fW);
                                    break;
                                case 4:
                                    fB = jVar.a().ascent;
                                    fK2 = j0Var.k(iQ);
                                    fW = fB + fK2;
                                    gVar = new e2.g(fX, fW, fD, jVar.b() + fW);
                                    break;
                                case 5:
                                    fW = (jVar.a().descent + j0Var.k(iQ)) - jVar.b();
                                    gVar = new e2.g(fX, fW, fD, jVar.b() + fW);
                                    break;
                                case 6:
                                    Paint.FontMetricsInt fontMetricsIntA = jVar.a();
                                    fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - jVar.b()) / i10;
                                    fK2 = j0Var.k(iQ);
                                    fW = fB + fK2;
                                    gVar = new e2.g(fX, fW, fD, jVar.b() + fW);
                                    break;
                                default:
                                    throw new IllegalStateException("unexpected verticalAlignment");
                            }
                        } else {
                            gVar = null;
                        }
                        arrayList.add(gVar);
                    }
                    listEmptyList = arrayList;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                r6.placeholderRects = listEmptyList;
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        TextUtils.TruncateAt truncateAt3 = truncateAt;
        CharSequence charSequence3 = charSequenceJ;
        j0VarG = G(this, iM, zK, truncateAt3, i6, iO, iN, iP, iQ2, null, 256, null);
        if (Build.VERSION.SDK_INT < 35) {
            i8 = i6;
            i9 = 1;
        } else {
            i8 = i6;
            i9 = 1;
        }
        if (r3.v.g(i7, companion.b())) {
            b bVar4 = this;
            i10 = 2;
            r13 = i9;
            bVar4.layout = j0VarG;
            r6 = bVar4;
        } else {
            b bVar5 = this;
            i10 = 2;
            r13 = i9;
            bVar5.layout = j0VarG;
            r6 = bVar5;
        }
        r6.K().f(style.g(), e2.k.d((((long) Float.floatToRawIntBits(r6.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r6.getWidth())) << 32)), style.d());
        gVarArrJ = r6.J(r6.layout);
        if (gVarArrJ != null) {
            it = ArrayIteratorKt.iterator(gVarArrJ);
            while (it.hasNext()) {
                ((q3.g) it.next()).c(e2.k.d((((long) Float.floatToRawIntBits(r6.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r6.getWidth())) << 32)));
            }
        }
        charSequence = r6.charSequence;
        if (charSequence instanceof Spanned) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            spanned = (Spanned) charSequence;
            Object[] spans2 = spanned.getSpans(0, charSequence.length(), j3.j.class);
            arrayList = new ArrayList(spans2.length);
            while (i11 < r4) {
                j3.j jVar2 = (j3.j) obj;
                int spanStart2 = spanned.getSpanStart(jVar2);
                spanEnd = spanned.getSpanEnd(jVar2);
                iQ = r6.layout.q(spanStart2);
                if (iQ >= r6.maxLines) {
                    r10 = r13;
                } else {
                    r10 = 0;
                }
                if (r6.layout.n(iQ) > 0) {
                    r11 = 0;
                } else {
                    r11 = 0;
                }
                if (spanEnd > r6.layout.p(iQ)) {
                    r8 = r13;
                } else {
                    r8 = 0;
                }
                if (r11 != 0) {
                    gVar = null;
                } else {
                    gVar = null;
                }
                arrayList.add(gVar);
            }
            listEmptyList = arrayList;
        }
        r6.placeholderRects = listEmptyList;
    }
}
