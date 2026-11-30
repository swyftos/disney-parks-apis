package i0;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u009f\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u0004\u0018\u00010\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b;\u00100\u001a\u0004\b<\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\"\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010H\u001a\u0004\b=\u0010IR\u001a\u0010\u0016\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010,\u001a\u0004\b3\u0010.R\u001a\u0010\u0017\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b7\u0010.R\u001a\u0010\u0018\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010,\u001a\u0004\b/\u0010.R\u001a\u0010\u0019\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u00100\u001a\u0004\bJ\u00102R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u001c\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010,\u001a\u0004\b+\u0010.R\u001a\u0010\u001d\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010,\u001a\u0004\b;\u0010.R\u0011\u0010P\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bD\u00102R\u0014\u0010R\u001a\u00020Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010GR\u0014\u0010S\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010.R\u0014\u0010U\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bT\u0010.R\u0014\u0010W\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bV\u0010.R \u0010[\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u00050X8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bN\u0010ZR'\u0010`\u001a\u0015\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020$\u0018\u00010\\¢\u0006\u0002\b^8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bO\u0010_¨\u0006a"}, d2 = {"Li0/j0;", "Li0/c0;", "Lx2/e0;", "Li0/k0;", "firstVisibleItem", "", "firstVisibleItemScrollOffset", "", "canScrollForward", "", "consumedScroll", "measureResult", "scrollBackAmount", "remeasureNeeded", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lx3/d;", "density", "Lx3/b;", "childConstraints", "", "visibleItemsInfo", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "Ld0/j1;", "orientation", "afterContentPadding", "mainAxisItemSpacing", "<init>", "(Li0/k0;IZFLx2/e0;FZLkotlinx/coroutines/p0;Lx3/d;JLjava/util/List;IIIZLd0/j1;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "delta", "updateAnimations", "i", "(IZ)Li0/j0;", "", "s", "()V", "a", "Li0/k0;", "p", "()Li0/k0;", "b", "I", "t", "()I", "c", "Z", "k", "()Z", "d", "F", "m", "()F", "e", "Lx2/e0;", "f", "v", "g", "getRemeasureNeeded", "h", "Lkotlinx/coroutines/p0;", "n", "()Lkotlinx/coroutines/p0;", "Lx3/d;", "o", "()Lx3/d;", "j", "J", "l", "()J", "Ljava/util/List;", "()Ljava/util/List;", "u", "Ld0/j1;", "getOrientation", "()Ld0/j1;", "q", "r", "canScrollBackward", "Lx3/r;", "viewportSize", "beforeContentPadding", "getWidth", "width", "getHeight", "height", "", "Lx2/a;", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "()Lkotlin/jvm/functions/Function1;", "rulers", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,152:1\n30#2:153\n80#3:154\n35#4,5:155\n*S KotlinDebug\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n*L\n73#1:153\n73#1:154\n124#1:155,5\n*E\n"})
public final class j0 implements c0, x2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final k0 firstVisibleItem;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int firstVisibleItemScrollOffset;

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
    private final long childConstraints;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<k0> visibleItemsInfo;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int viewportStartOffset;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final int viewportEndOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int totalItemsCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j1 orientation;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisItemSpacing;

    public /* synthetic */ j0(k0 k0Var, int i6, boolean z5, float f6, x2.e0 e0Var, float f7, boolean z6, kotlinx.coroutines.p0 p0Var, x3.d dVar, long j6, List list, int i7, int i8, int i9, boolean z7, j1 j1Var, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, i6, z5, f6, e0Var, f7, z6, p0Var, dVar, j6, list, i7, i8, i9, z7, j1Var, i10, i11);
    }

    @Override // i0.c0
    public long a() {
        return x3.r.c((((long) getF5387a()) << 32) | (((long) getF5388b()) & 4294967295L));
    }

    @Override // i0.c0
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // i0.c0
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getTotalItemsCount() {
        return this.totalItemsCount;
    }

    @Override // i0.c0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    @Override // i0.c0
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    @Override // i0.c0
    public int f() {
        return -getViewportStartOffset();
    }

    @Override // i0.c0
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getMainAxisItemSpacing() {
        return this.mainAxisItemSpacing;
    }

    @Override // x2.e0
    /* JADX INFO: renamed from: getHeight */
    public int getF5388b() {
        return this.measureResult.getF5388b();
    }

    @Override // i0.c0
    @NotNull
    public j1 getOrientation() {
        return this.orientation;
    }

    @Override // x2.e0
    /* JADX INFO: renamed from: getWidth */
    public int getF5387a() {
        return this.measureResult.getF5387a();
    }

    @Override // i0.c0
    @NotNull
    public List<k0> h() {
        return this.visibleItemsInfo;
    }

    @Nullable
    public final j0 i(int delta, boolean updateAnimations) {
        k0 k0Var;
        if (!this.remeasureNeeded && !h().isEmpty() && (k0Var = this.firstVisibleItem) != null) {
            int mainAxisSizeWithSpacings = k0Var.getMainAxisSizeWithSpacings();
            int i6 = this.firstVisibleItemScrollOffset - delta;
            if (i6 >= 0 && i6 < mainAxisSizeWithSpacings) {
                k0 k0Var2 = (k0) CollectionsKt.first(h());
                k0 k0Var3 = (k0) CollectionsKt.last(h());
                if (!k0Var2.getNonScrollableItem() && !k0Var3.getNonScrollableItem() && (delta >= 0 ? Math.min(getViewportStartOffset() - k0Var2.getOffset(), getViewportEndOffset() - k0Var3.getOffset()) > delta : Math.min((k0Var2.getOffset() + k0Var2.getMainAxisSizeWithSpacings()) - getViewportStartOffset(), (k0Var3.getOffset() + k0Var3.getMainAxisSizeWithSpacings()) - getViewportEndOffset()) > (-delta))) {
                    List<k0> listH = h();
                    int size = listH.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        listH.get(i7).a(delta, updateAnimations);
                    }
                    return new j0(this.firstVisibleItem, this.firstVisibleItemScrollOffset - delta, this.canScrollForward || delta > 0, delta, this.measureResult, this.scrollBackAmount, this.remeasureNeeded, this.coroutineScope, this.density, this.childConstraints, h(), getViewportStartOffset(), getViewportEndOffset(), getTotalItemsCount(), getReverseLayout(), getOrientation(), getAfterContentPadding(), getMainAxisItemSpacing(), null);
                }
            }
        }
        return null;
    }

    public final boolean j() {
        k0 k0Var = this.firstVisibleItem;
        return ((k0Var != null ? k0Var.getIndex() : 0) == 0 && this.firstVisibleItemScrollOffset == 0) ? false : true;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getChildConstraints() {
        return this.childConstraints;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final float getConsumedScroll() {
        return this.consumedScroll;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final kotlinx.coroutines.p0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final x3.d getDensity() {
        return this.density;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final k0 getFirstVisibleItem() {
        return this.firstVisibleItem;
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

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getFirstVisibleItemScrollOffset() {
        return this.firstVisibleItemScrollOffset;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public boolean getReverseLayout() {
        return this.reverseLayout;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final float getScrollBackAmount() {
        return this.scrollBackAmount;
    }

    private j0(k0 k0Var, int i6, boolean z5, float f6, x2.e0 e0Var, float f7, boolean z6, kotlinx.coroutines.p0 p0Var, x3.d dVar, long j6, List<k0> list, int i7, int i8, int i9, boolean z7, j1 j1Var, int i10, int i11) {
        this.firstVisibleItem = k0Var;
        this.firstVisibleItemScrollOffset = i6;
        this.canScrollForward = z5;
        this.consumedScroll = f6;
        this.measureResult = e0Var;
        this.scrollBackAmount = f7;
        this.remeasureNeeded = z6;
        this.coroutineScope = p0Var;
        this.density = dVar;
        this.childConstraints = j6;
        this.visibleItemsInfo = list;
        this.viewportStartOffset = i7;
        this.viewportEndOffset = i8;
        this.totalItemsCount = i9;
        this.reverseLayout = z7;
        this.orientation = j1Var;
        this.afterContentPadding = i10;
        this.mainAxisItemSpacing = i11;
    }
}
