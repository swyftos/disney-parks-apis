package j0;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B÷\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u00123\u0010\u001a\u001a/\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0013\u0012!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00050\u0013\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010%\u001a\u00020\u0005\u0012\u0006\u0010&\u001a\u00020\u0005¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u0004\u0018\u00010\u00002\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-H\u0096\u0001¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bB\u0010=\u001a\u0004\bC\u0010?R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b+\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bM\u00105\u001a\u0004\bN\u00107RD\u0010\u001a\u001a/\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u00138\u0006¢\u0006\f\n\u0004\b:\u0010O\u001a\u0004\bP\u0010QR2\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00050\u00138\u0006¢\u0006\f\n\u0004\b>\u0010O\u001a\u0004\bR\u0010QR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010S\u001a\u0004\bF\u0010TR\u001a\u0010\u001f\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u00105\u001a\u0004\b<\u00107R\u001a\u0010 \u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00105\u001a\u0004\b@\u00107R\u001a\u0010!\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\b8\u00107R\u001a\u0010\"\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u00109\u001a\u0004\bV\u0010;R\u001a\u0010$\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010%\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b4\u00107R\u001a\u0010&\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u00105\u001a\u0004\bD\u00107R\u0011\u0010[\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bM\u0010;R\u0014\u0010^\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010]R\u0014\u0010_\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u00107R\u0014\u0010a\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b`\u00107R\u0014\u0010c\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bb\u00107R \u0010g\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u00050d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010fR'\u0010j\u001a\u0015\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020-\u0018\u00010\u0013¢\u0006\u0002\bi8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bW\u0010Q¨\u0006k"}, d2 = {"Lj0/s0;", "Lj0/l0;", "Lx2/e0;", "Lj0/v0;", "firstVisibleLine", "", "firstVisibleLineScrollOffset", "", "canScrollForward", "", "consumedScroll", "measureResult", "scrollBackAmount", "remeasureNeeded", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lx3/d;", "density", "slotsPerLine", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "", "Lkotlin/Pair;", "Lx3/b;", "prefetchInfoRetriever", "itemIndex", "lineIndexProvider", "Lj0/t0;", "visibleItemsInfo", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "Ld0/j1;", "orientation", "afterContentPadding", "mainAxisItemSpacing", "<init>", "(Lj0/v0;IZFLx2/e0;FZLkotlinx/coroutines/p0;Lx3/d;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLd0/j1;II)V", "delta", "updateAnimations", "i", "(IZ)Lj0/s0;", "", "s", "()V", "a", "Lj0/v0;", "o", "()Lj0/v0;", "b", "I", "p", "()I", "c", "Z", "k", "()Z", "d", "F", "l", "()F", "e", "Lx2/e0;", "f", "w", "g", "getRemeasureNeeded", "h", "Lkotlinx/coroutines/p0;", "m", "()Lkotlinx/coroutines/p0;", "Lx3/d;", "n", "()Lx3/d;", "j", "x", "Lkotlin/jvm/functions/Function1;", "u", "()Lkotlin/jvm/functions/Function1;", "t", "Ljava/util/List;", "()Ljava/util/List;", "q", "v", "r", "Ld0/j1;", "getOrientation", "()Ld0/j1;", "canScrollBackward", "Lx3/r;", "()J", "viewportSize", "beforeContentPadding", "getWidth", "width", "getHeight", "height", "", "Lx2/a;", "()Ljava/util/Map;", "alignmentLines", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "rulers", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,165:1\n30#2:166\n80#3:167\n35#4,5:168\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n*L\n78#1:166\n78#1:167\n135#1:168,5\n*E\n"})
public final class s0 implements l0, x2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final v0 firstVisibleLine;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int firstVisibleLineScrollOffset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean canScrollForward;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float consumedScroll;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x2.e0 measureResult;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float scrollBackAmount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean remeasureNeeded;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final kotlinx.coroutines.p0 coroutineScope;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.d density;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int slotsPerLine;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Integer, List<Pair<Integer, x3.b>>> prefetchInfoRetriever;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Integer, Integer> lineIndexProvider;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<t0> visibleItemsInfo;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int viewportStartOffset;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int viewportEndOffset;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int totalItemsCount;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p001d0.j1 orientation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisItemSpacing;

    /* JADX WARN: Multi-variable type inference failed */
    public s0(@Nullable v0 v0Var, int i6, boolean z5, float f6, @NotNull x2.e0 e0Var, float f7, boolean z6, @NotNull kotlinx.coroutines.p0 p0Var, @NotNull x3.d dVar, int i7, @NotNull Function1<? super Integer, ? extends List<Pair<Integer, x3.b>>> function1, @NotNull Function1<? super Integer, Integer> function2, @NotNull List<t0> list, int i8, int i9, int i10, boolean z7, @NotNull p001d0.j1 j1Var, int i11, int i12) {
        this.firstVisibleLine = v0Var;
        this.firstVisibleLineScrollOffset = i6;
        this.canScrollForward = z5;
        this.consumedScroll = f6;
        this.measureResult = e0Var;
        this.scrollBackAmount = f7;
        this.remeasureNeeded = z6;
        this.coroutineScope = p0Var;
        this.density = dVar;
        this.slotsPerLine = i7;
        this.prefetchInfoRetriever = function1;
        this.lineIndexProvider = function2;
        this.visibleItemsInfo = list;
        this.viewportStartOffset = i8;
        this.viewportEndOffset = i9;
        this.totalItemsCount = i10;
        this.reverseLayout = z7;
        this.orientation = j1Var;
        this.afterContentPadding = i11;
        this.mainAxisItemSpacing = i12;
    }

    @Override // j0.l0
    public long a() {
        return x3.r.c((((long) getF5312a()) << 32) | (((long) getF5313b()) & 4294967295L));
    }

    @Override // j0.l0
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // j0.l0
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getTotalItemsCount() {
        return this.totalItemsCount;
    }

    @Override // j0.l0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    @Override // j0.l0
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    @Override // j0.l0
    public int f() {
        return -getViewportStartOffset();
    }

    @Override // j0.l0
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getMainAxisItemSpacing() {
        return this.mainAxisItemSpacing;
    }

    @Override // x2.e0
    /* JADX INFO: renamed from: getHeight */
    public int getF5313b() {
        return this.measureResult.getF5313b();
    }

    @Override // j0.l0
    @NotNull
    public p001d0.j1 getOrientation() {
        return this.orientation;
    }

    @Override // x2.e0
    /* JADX INFO: renamed from: getWidth */
    public int getF5312a() {
        return this.measureResult.getF5312a();
    }

    @Override // j0.l0
    @NotNull
    public List<t0> h() {
        return this.visibleItemsInfo;
    }

    @Nullable
    public final s0 i(int delta, boolean updateAnimations) {
        v0 v0Var;
        if (!this.remeasureNeeded && !h().isEmpty() && (v0Var = this.firstVisibleLine) != null) {
            int mainAxisSizeWithSpacings = v0Var.getMainAxisSizeWithSpacings();
            int i6 = this.firstVisibleLineScrollOffset - delta;
            if (i6 >= 0 && i6 < mainAxisSizeWithSpacings) {
                t0 t0Var = (t0) CollectionsKt.first(h());
                t0 t0Var2 = (t0) CollectionsKt.last(h());
                if (!t0Var.getNonScrollableItem() && !t0Var2.getNonScrollableItem() && (delta >= 0 ? Math.min(getViewportStartOffset() - e0.e.b(t0Var, getOrientation()), getViewportEndOffset() - e0.e.b(t0Var2, getOrientation())) > delta : Math.min((e0.e.b(t0Var, getOrientation()) + t0Var.getMainAxisSizeWithSpacings()) - getViewportStartOffset(), (e0.e.b(t0Var2, getOrientation()) + t0Var2.getMainAxisSizeWithSpacings()) - getViewportEndOffset()) > (-delta))) {
                    List<t0> listH = h();
                    int size = listH.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        listH.get(i7).p(delta, updateAnimations);
                    }
                    return new s0(this.firstVisibleLine, this.firstVisibleLineScrollOffset - delta, this.canScrollForward || delta > 0, delta, this.measureResult, this.scrollBackAmount, this.remeasureNeeded, this.coroutineScope, this.density, this.slotsPerLine, this.prefetchInfoRetriever, this.lineIndexProvider, h(), getViewportStartOffset(), getViewportEndOffset(), getTotalItemsCount(), getReverseLayout(), getOrientation(), getAfterContentPadding(), getMainAxisItemSpacing());
                }
            }
        }
        return null;
    }

    public final boolean j() {
        v0 v0Var = this.firstVisibleLine;
        return ((v0Var != null ? v0Var.getIndex() : 0) == 0 && this.firstVisibleLineScrollOffset == 0) ? false : true;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final float getConsumedScroll() {
        return this.consumedScroll;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final kotlinx.coroutines.p0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final x3.d getDensity() {
        return this.density;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final v0 getFirstVisibleLine() {
        return this.firstVisibleLine;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getFirstVisibleLineScrollOffset() {
        return this.firstVisibleLineScrollOffset;
    }

    @Override // x2.e0
    @NotNull
    public Map<x2.a, Integer> q() {
        return this.measureResult.q();
    }

    @Override // x2.e0
    @Nullable
    public Function1<x2.t0, Unit> r() {
        return this.measureResult.r();
    }

    @Override // x2.e0
    public void s() {
        this.measureResult.s();
    }

    @NotNull
    public final Function1<Integer, Integer> t() {
        return this.lineIndexProvider;
    }

    @NotNull
    public final Function1<Integer, List<Pair<Integer, x3.b>>> u() {
        return this.prefetchInfoRetriever;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public boolean getReverseLayout() {
        return this.reverseLayout;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final float getScrollBackAmount() {
        return this.scrollBackAmount;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getSlotsPerLine() {
        return this.slotsPerLine;
    }
}
