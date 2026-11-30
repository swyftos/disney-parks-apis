package j3;

import androidx.compose.ui.graphics.Shadow;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJM\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 JU\u0010%\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020#¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J%\u0010:\u001a\u0002092\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=J'\u0010B\u001a\u00020?2\u0006\u0010>\u001a\u0002092\u0006\u0010@\u001a\u00020?2\b\b\u0001\u0010A\u001a\u00020\u0006¢\u0006\u0004\bB\u0010CJ\u001d\u0010F\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020H2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020H2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bK\u0010JJ\u0015\u0010L\u001a\u0002092\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bN\u0010=J\u0015\u0010O\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bS\u0010RJ\u0015\u0010T\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bT\u0010RJ\u0015\u0010U\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bU\u0010RJ\u0015\u0010V\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bV\u0010RJ\u0015\u0010W\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bW\u0010PJ\u001f\u0010Y\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010X\u001a\u00020D¢\u0006\u0004\bY\u0010ZR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b_\u0010L\u001a\u0004\b`\u0010aR\u0017\u0010e\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bB\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010j\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010m\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bk\u0010g\u001a\u0004\bl\u0010iR\u0017\u0010o\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bn\u0010aR\u001f\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030p8\u0006¢\u0006\f\n\u0004\b<\u0010q\u001a\u0004\bg\u0010rR \u0010v\u001a\b\u0012\u0004\u0012\u00020t0p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010q\u001a\u0004\bu\u0010rR\u0014\u0010y\u001a\u00020w8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010xR\u0011\u0010{\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\bz\u0010iR\u0011\u0010}\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b|\u0010i¨\u0006~"}, d2 = {"Lj3/t;", "", "Lj3/w;", "intrinsics", "Lx3/b;", "constraints", "", "maxLines", "Lu3/v;", "overflow", "<init>", "(Lj3/w;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "offset", "", "N", "(I)V", "O", "lineIndex", "P", "Landroidx/compose/ui/graphics/c0;", "canvas", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/v1;", "shadow", "Lu3/k;", "decoration", "Lj2/g;", "drawStyle", "Landroidx/compose/ui/graphics/x;", "blendMode", "J", "(Landroidx/compose/ui/graphics/c0;JLandroidx/compose/ui/graphics/v1;Lu3/k;Lj2/g;I)V", "Landroidx/compose/ui/graphics/a0;", "brush", "", "alpha", "L", "(Landroidx/compose/ui/graphics/c0;Landroidx/compose/ui/graphics/a0;FLandroidx/compose/ui/graphics/v1;Lu3/k;Lj2/g;I)V", "start", "end", "Landroidx/compose/ui/graphics/k1;", "D", "(II)Landroidx/compose/ui/graphics/k1;", "vertical", "t", "(F)I", "Lh2/e;", "position", "A", "(J)I", "Lh2/g;", "rect", "Lj3/v2;", "granularity", "Lj3/z2;", "inclusionStrategy", "Lj3/e3;", "G", "(Lh2/g;ILj3/z2;)J", "g", "(I)Lh2/g;", "range", "", "array", "arrayStart", "c", "(J[FI)[F", "", "usePrimaryDirection", "l", "(IZ)F", "Lu3/i;", "B", "(I)Lu3/i;", "f", "I", "(I)J", "h", "s", "(I)I", "v", "(I)F", "w", "y", "o", "u", "x", "visibleEnd", "q", "(IZ)I", "a", "Lj3/w;", "m", "()Lj3/w;", "b", "z", "()I", "Z", "i", "()Z", "didExceedMaxLines", "d", "F", "H", "()F", "width", "e", "k", "height", "p", "lineCount", "", "Ljava/util/List;", "()Ljava/util/List;", "placeholderRects", "Lj3/c0;", "C", "paragraphInfoList", "Lj3/e;", "()Lj3/e;", "annotatedString", "j", "firstBaseline", "n", "lastBaseline", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1227:1\n118#2,4:1228\n118#2,4:1261\n118#2,4:1268\n118#2,4:1272\n118#2,4:1276\n530#3,2:1232\n35#3,3:1234\n532#3:1237\n151#3,2:1239\n35#3,5:1241\n153#3:1246\n533#3,2:1247\n39#3:1249\n535#3:1250\n35#3,5:1251\n35#3,5:1256\n1#4:1238\n69#5:1265\n70#6:1266\n22#7:1267\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n*L\n389#1:1228,4\n522#1:1261,4\n988#1:1268,4\n994#1:1272,4\n1000#1:1276,4\n455#1:1232,2\n455#1:1234,3\n455#1:1237\n456#1:1239,2\n456#1:1241,5\n456#1:1246\n455#1:1247,2\n455#1:1249\n455#1:1250\n483#1:1251,5\n500#1:1256,5\n564#1:1265\n564#1:1266\n564#1:1267\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final w intrinsics;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean didExceedMaxLines;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float width;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float height;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int lineCount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<h2.g> placeholderRects;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<ParagraphInfo> paragraphInfoList;

    public /* synthetic */ t(w wVar, long j6, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(wVar, j6, i6, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(androidx.compose.ui.graphics.k1 k1Var, int i6, int i7, ParagraphInfo paragraphInfo) {
        androidx.compose.ui.graphics.k1.l(k1Var, paragraphInfo.i(paragraphInfo.getParagraph().v(paragraphInfo.r(i6), paragraphInfo.r(i7))), 0L, 2, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void M(t tVar, androidx.compose.ui.graphics.c0 c0Var, androidx.compose.ui.graphics.a0 a0Var, float f6, Shadow v1Var, u3.k kVar, j2.g gVar, int i6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f6 = Float.NaN;
        }
        tVar.L(c0Var, a0Var, f6, (i7 & 8) != 0 ? null : v1Var, (i7 & 16) != 0 ? null : kVar, (i7 & 32) != 0 ? null : gVar, (i7 & 64) != 0 ? j2.f.INSTANCE.a() : i6);
    }

    private final void N(int offset) {
        boolean z5 = false;
        if (offset >= 0 && offset < e().getText().length()) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        p3.a.a("offset(" + offset + ") is out of bounds [0, " + e().length() + ')');
    }

    private final void O(int offset) {
        boolean z5 = false;
        if (offset >= 0 && offset <= e().getText().length()) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        p3.a.a("offset(" + offset + ") is out of bounds [0, " + e().length() + ']');
    }

    private final void P(int lineIndex) {
        boolean z5 = false;
        if (lineIndex >= 0 && lineIndex < this.lineCount) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        p3.a.a("lineIndex(" + lineIndex + ") is out of bounds [0, " + this.lineCount + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(long j6, float[] fArr, Ref.IntRef intRef, Ref.FloatRef floatRef, ParagraphInfo paragraphInfo) {
        long jB = f3.b(paragraphInfo.r(paragraphInfo.getStartIndex() > e3.l(j6) ? paragraphInfo.getStartIndex() : e3.l(j6)), paragraphInfo.r(paragraphInfo.getEndIndex() < e3.k(j6) ? paragraphInfo.getEndIndex() : e3.k(j6)));
        paragraphInfo.getParagraph().m(jB, fArr, intRef.element);
        int iJ = intRef.element + (e3.j(jB) * 4);
        for (int i6 = intRef.element; i6 < iJ; i6 += 4) {
            int i7 = i6 + 1;
            float f6 = fArr[i7];
            float f7 = floatRef.element;
            fArr[i7] = f6 + f7;
            int i8 = i6 + 3;
            fArr[i8] = fArr[i8] + f7;
        }
        intRef.element = iJ;
        floatRef.element += paragraphInfo.getParagraph().getHeight();
        return Unit.INSTANCE;
    }

    private final e e() {
        return this.intrinsics.getAnnotatedString();
    }

    public static /* synthetic */ int r(t tVar, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z5 = false;
        }
        return tVar.q(i6, z5);
    }

    public final int A(long position) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.e(this.paragraphInfoList, Float.intBitsToFloat((int) (4294967295L & position))));
        return paragraphInfo.d() == 0 ? paragraphInfo.getStartIndex() : paragraphInfo.m(paragraphInfo.getParagraph().g(paragraphInfo.q(position)));
    }

    @NotNull
    public final u3.i B(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? CollectionsKt.getLastIndex(this.paragraphInfoList) : z.b(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().c(paragraphInfo.r(offset));
    }

    @NotNull
    public final List<ParagraphInfo> C() {
        return this.paragraphInfoList;
    }

    @NotNull
    public final androidx.compose.ui.graphics.k1 D(final int start, final int end) {
        if (!(start >= 0 && start <= end && end <= e().getText().length())) {
            p3.a.a("Start(" + start + ") or End(" + end + ") is out of range [0.." + e().getText().length() + "), or start > end!");
        }
        if (start == end) {
            return androidx.compose.ui.graphics.s.a();
        }
        final androidx.compose.ui.graphics.k1 k1VarA = androidx.compose.ui.graphics.s.a();
        z.f(this.paragraphInfoList, f3.b(start, end), new Function1() { // from class: j3.s
            public final Object invoke(Object obj) {
                return t.E(k1VarA, start, end, (ParagraphInfo) obj);
            }
        });
        return k1VarA;
    }

    @NotNull
    public final List<h2.g> F() {
        return this.placeholderRects;
    }

    public final long G(@NotNull h2.g rect, int granularity, @NotNull z2 inclusionStrategy) {
        e3.Companion companion;
        e3.Companion companion2;
        int iE = z.e(this.paragraphInfoList, rect.getTop());
        if (this.paragraphInfoList.get(iE).getBottom() >= rect.getBottom() || iE == CollectionsKt.getLastIndex(this.paragraphInfoList)) {
            ParagraphInfo paragraphInfo = this.paragraphInfoList.get(iE);
            return ParagraphInfo.l(paragraphInfo, paragraphInfo.getParagraph().u(paragraphInfo.p(rect), granularity, inclusionStrategy), false, 1, null);
        }
        int iE2 = z.e(this.paragraphInfoList, rect.getBottom());
        long jA = e3.INSTANCE.a();
        while (true) {
            companion = e3.INSTANCE;
            if (!e3.g(jA, companion.a()) || iE > iE2) {
                break;
            }
            ParagraphInfo paragraphInfo2 = this.paragraphInfoList.get(iE);
            jA = ParagraphInfo.l(paragraphInfo2, paragraphInfo2.getParagraph().u(paragraphInfo2.p(rect), granularity, inclusionStrategy), false, 1, null);
            iE++;
        }
        if (e3.g(jA, companion.a())) {
            return companion.a();
        }
        long jA2 = companion.a();
        while (true) {
            companion2 = e3.INSTANCE;
            if (!e3.g(jA2, companion2.a()) || iE > iE2) {
                break;
            }
            ParagraphInfo paragraphInfo3 = this.paragraphInfoList.get(iE2);
            jA2 = ParagraphInfo.l(paragraphInfo3, paragraphInfo3.getParagraph().u(paragraphInfo3.p(rect), granularity, inclusionStrategy), false, 1, null);
            iE2--;
        }
        return e3.g(jA2, companion2.a()) ? jA : f3.b(e3.n(jA), e3.i(jA2));
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public final long I(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? CollectionsKt.getLastIndex(this.paragraphInfoList) : z.b(this.paragraphInfoList, offset));
        return paragraphInfo.k(paragraphInfo.getParagraph().e(paragraphInfo.r(offset)), false);
    }

    public final void J(@NotNull androidx.compose.ui.graphics.c0 canvas, long color, @Nullable Shadow shadow, @Nullable u3.k decoration, @Nullable j2.g drawStyle, int blendMode) {
        canvas.u();
        List<ParagraphInfo> list = this.paragraphInfoList;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ParagraphInfo paragraphInfo = list.get(i6);
            paragraphInfo.getParagraph().p(canvas, color, shadow, decoration, drawStyle, blendMode);
            canvas.d(0.0f, paragraphInfo.getParagraph().getHeight());
        }
        canvas.o();
    }

    public final void L(@NotNull androidx.compose.ui.graphics.c0 canvas, @NotNull androidx.compose.ui.graphics.a0 brush, float alpha, @Nullable Shadow shadow, @Nullable u3.k decoration, @Nullable j2.g drawStyle, int blendMode) {
        r3.b.a(this, canvas, brush, alpha, shadow, decoration, drawStyle, blendMode);
    }

    @NotNull
    public final float[] c(final long range, @NotNull final float[] array, int arrayStart) {
        N(e3.l(range));
        O(e3.k(range));
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = arrayStart;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        z.f(this.paragraphInfoList, range, new Function1() { // from class: j3.r
            public final Object invoke(Object obj) {
                return t.d(range, array, intRef, floatRef, (ParagraphInfo) obj);
            }
        });
        return array;
    }

    @NotNull
    public final u3.i f(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? CollectionsKt.getLastIndex(this.paragraphInfoList) : z.b(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().B(paragraphInfo.r(offset));
    }

    @NotNull
    public final h2.g g(int offset) {
        N(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.b(this.paragraphInfoList, offset));
        return paragraphInfo.j(paragraphInfo.getParagraph().C(paragraphInfo.r(offset)));
    }

    @NotNull
    public final h2.g h(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? CollectionsKt.getLastIndex(this.paragraphInfoList) : z.b(this.paragraphInfoList, offset));
        return paragraphInfo.j(paragraphInfo.getParagraph().q(paragraphInfo.r(offset)));
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    public final float j() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        return this.paragraphInfoList.get(0).getParagraph().f();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    public final float l(int offset, boolean usePrimaryDirection) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? CollectionsKt.getLastIndex(this.paragraphInfoList) : z.b(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().w(paragraphInfo.r(offset), usePrimaryDirection);
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final w getIntrinsics() {
        return this.intrinsics;
    }

    public final float n() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) CollectionsKt.last(this.paragraphInfoList);
        return paragraphInfo.o(paragraphInfo.getParagraph().z());
    }

    public final float o(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.o(paragraphInfo.getParagraph().n(paragraphInfo.s(lineIndex)));
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getLineCount() {
        return this.lineCount;
    }

    public final int q(int lineIndex, boolean visibleEnd) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m(paragraphInfo.getParagraph().i(paragraphInfo.s(lineIndex), visibleEnd));
    }

    public final int s(int offset) {
        int iB;
        if (offset >= e().length()) {
            iB = CollectionsKt.getLastIndex(this.paragraphInfoList);
        } else {
            iB = offset < 0 ? 0 : z.b(this.paragraphInfoList, offset);
        }
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(iB);
        return paragraphInfo.n(paragraphInfo.getParagraph().A(paragraphInfo.r(offset)));
    }

    public final int t(float vertical) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.e(this.paragraphInfoList, vertical));
        return paragraphInfo.d() == 0 ? paragraphInfo.getStartLineIndex() : paragraphInfo.n(paragraphInfo.getParagraph().k(paragraphInfo.t(vertical)));
    }

    public final float u(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().j(paragraphInfo.s(lineIndex));
    }

    public final float v(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().l(paragraphInfo.s(lineIndex));
    }

    public final float w(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().s(paragraphInfo.s(lineIndex));
    }

    public final int x(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m(paragraphInfo.getParagraph().h(paragraphInfo.s(lineIndex)));
    }

    public final float y(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(z.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.o(paragraphInfo.getParagraph().d(paragraphInfo.s(lineIndex)));
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    private t(w wVar, long j6, int i6, int i7) {
        this.intrinsics = wVar;
        this.maxLines = i6;
        boolean z5 = true;
        if (!(x3.b.n(j6) == 0 && x3.b.m(j6) == 0)) {
            p3.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List<ParagraphIntrinsicInfo> listH = wVar.h();
        int size = listH.size();
        int i8 = 0;
        float f6 = 0.0f;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                z5 = false;
                break;
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = listH.get(i9);
            b0 b0VarC = g0.c(paragraphIntrinsicInfo.getIntrinsics(), x3.c.b(0, x3.b.l(j6), 0, x3.b.g(j6) ? RangesKt.coerceAtLeast(x3.b.k(j6) - g0.d(f6), 0) : x3.b.k(j6), 5, null), this.maxLines - i8, i7);
            float height = f6 + b0VarC.getHeight();
            int iR = i8 + b0VarC.r();
            arrayList.add(new ParagraphInfo(b0VarC, paragraphIntrinsicInfo.getStartIndex(), paragraphIntrinsicInfo.getEndIndex(), i8, iR, f6, height));
            if (b0VarC.t() || (iR == this.maxLines && i9 != CollectionsKt.getLastIndex(this.intrinsics.h()))) {
                i8 = iR;
                f6 = height;
                break;
            } else {
                i9++;
                i8 = iR;
                f6 = height;
            }
        }
        this.height = f6;
        this.lineCount = i8;
        this.didExceedMaxLines = z5;
        this.paragraphInfoList = arrayList;
        this.width = x3.b.l(j6);
        List<h2.g> arrayList2 = new ArrayList<>(arrayList.size());
        int size2 = arrayList.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i10);
            List<h2.g> listD = paragraphInfo.getParagraph().D();
            ArrayList arrayList3 = new ArrayList(listD.size());
            int size3 = listD.size();
            for (int i11 = 0; i11 < size3; i11++) {
                h2.g gVar = listD.get(i11);
                arrayList3.add(gVar != null ? paragraphInfo.j(gVar) : null);
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.intrinsics.i().size()) {
            int size4 = this.intrinsics.i().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i12 = 0; i12 < size4; i12++) {
                arrayList4.add(null);
            }
            arrayList2 = CollectionsKt.plus(arrayList2, arrayList4);
        }
        this.placeholderRects = arrayList2;
    }
}
