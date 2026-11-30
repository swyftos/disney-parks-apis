package p007l0;

import e0.o;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import x2.a;
import x2.e0;
import x2.t0;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BÁ\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u0004\u0018\u00010\u00002\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b%\u0010&R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b+\u0010.R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b1\u0010.R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b2\u0010.R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u00108\u001a\u0004\b7\u00109R\u001a\u0010\u0010\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b:\u0010.R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b>\u0010=R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\"\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bB\u0010,\u001a\u0004\bC\u0010.R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bD\u00108\u001a\u0004\bD\u00109R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b/\u0010GR\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010HR\u0017\u0010\u001a\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bI\u00108\u001a\u0004\bJ\u00109R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\bK\u0010(\u001a\u0004\bL\u0010*R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\bM\u0010*R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b@\u0010N\u001a\u0004\bE\u0010OR\u0014\u0010R\u001a\u00020P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010QR\u0014\u0010S\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010.R\u0011\u0010T\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bB\u00109R\u0014\u0010V\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010.R\u0014\u0010X\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bW\u0010.R \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00060Y8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bI\u0010[R'\u0010a\u001a\u0015\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020$\u0018\u00010]¢\u0006\u0002\b_8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010`¨\u0006b"}, d2 = {"Ll0/q0;", "Ll0/d0;", "Lx2/e0;", "", "Ll0/m;", "visiblePagesInfo", "", "pageSize", "pageSpacing", "afterContentPadding", "Ld0/j1;", "orientation", "viewportStartOffset", "viewportEndOffset", "", "reverseLayout", "beyondViewportPageCount", "firstVisiblePage", "currentPage", "", "currentPageOffsetFraction", "firstVisiblePageScrollOffset", "canScrollForward", "Le0/o;", "snapPosition", "measureResult", "remeasureNeeded", "extraPagesBefore", "extraPagesAfter", "Lkotlinx/coroutines/p0;", "coroutineScope", "<init>", "(Ljava/util/List;IIILd0/j1;IIZILl0/m;Ll0/m;FIZLe0/o;Lx2/e0;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/p0;)V", "delta", "l", "(I)Ll0/q0;", "", "s", "()V", "a", "Ljava/util/List;", "i", "()Ljava/util/List;", "b", "I", "h", "()I", "c", "j", "d", "e", "Ld0/j1;", "getOrientation", "()Ld0/j1;", "f", "g", "Z", "()Z", "k", "Ll0/m;", "u", "()Ll0/m;", "p", "F", "t", "()F", "m", "v", "n", "o", "Le0/o;", "()Le0/o;", "Lx2/e0;", "q", "getRemeasureNeeded", "r", "getExtraPagesBefore", "getExtraPagesAfter", "Lkotlinx/coroutines/p0;", "()Lkotlinx/coroutines/p0;", "Lx3/r;", "()J", "viewportSize", "beforeContentPadding", "canScrollBackward", "getWidth", "width", "getHeight", "height", "", "Lx2/a;", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "()Lkotlin/jvm/functions/Function1;", "rulers", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,148:1\n30#2:149\n80#3:150\n35#4,5:151\n35#4,5:156\n35#4,5:161\n*S KotlinDebug\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n*L\n50#1:149\n50#1:150\n115#1:151,5\n116#1:156,5\n117#1:161,5\n*E\n"})
public final class q0 implements d0, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<m> visiblePagesInfo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int pageSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int pageSpacing;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j1 orientation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int viewportStartOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int viewportEndOffset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int beyondViewportPageCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final m firstVisiblePage;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final m currentPage;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final float currentPageOffsetFraction;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final int firstVisiblePageScrollOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final boolean canScrollForward;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o snapPosition;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e0 measureResult;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean remeasureNeeded;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<m> extraPagesBefore;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<m> extraPagesAfter;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 coroutineScope;

    public q0(@NotNull List<m> list, int i6, int i7, int i8, @NotNull j1 j1Var, int i9, int i10, boolean z5, int i11, @Nullable m mVar, @Nullable m mVar2, float f6, int i12, boolean z6, @NotNull o oVar, @NotNull e0 e0Var, boolean z7, @NotNull List<m> list2, @NotNull List<m> list3, @NotNull p0 p0Var) {
        this.visiblePagesInfo = list;
        this.pageSize = i6;
        this.pageSpacing = i7;
        this.afterContentPadding = i8;
        this.orientation = j1Var;
        this.viewportStartOffset = i9;
        this.viewportEndOffset = i10;
        this.reverseLayout = z5;
        this.beyondViewportPageCount = i11;
        this.firstVisiblePage = mVar;
        this.currentPage = mVar2;
        this.currentPageOffsetFraction = f6;
        this.firstVisiblePageScrollOffset = i12;
        this.canScrollForward = z6;
        this.snapPosition = oVar;
        this.measureResult = e0Var;
        this.remeasureNeeded = z7;
        this.extraPagesBefore = list2;
        this.extraPagesAfter = list3;
        this.coroutineScope = p0Var;
    }

    @Override // p007l0.d0
    public long a() {
        return r.c((((long) getWidth()) << 32) | (((long) getHeight()) & 4294967295L));
    }

    @Override // p007l0.d0
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // p007l0.d0
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public o getSnapPosition() {
        return this.snapPosition;
    }

    @Override // p007l0.d0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    @Override // p007l0.d0
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    @Override // p007l0.d0
    public int f() {
        return -getViewportStartOffset();
    }

    @Override // p007l0.d0
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getReverseLayout() {
        return this.reverseLayout;
    }

    @Override // x2.e0
    public int getHeight() {
        return this.measureResult.getHeight();
    }

    @Override // p007l0.d0
    @NotNull
    public j1 getOrientation() {
        return this.orientation;
    }

    @Override // x2.e0
    public int getWidth() {
        return this.measureResult.getWidth();
    }

    @Override // p007l0.d0
    /* JADX INFO: renamed from: h, reason: from getter */
    public int getPageSize() {
        return this.pageSize;
    }

    @Override // p007l0.d0
    @NotNull
    public List<m> i() {
        return this.visiblePagesInfo;
    }

    @Override // p007l0.d0
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getPageSpacing() {
        return this.pageSpacing;
    }

    @Override // p007l0.d0
    /* JADX INFO: renamed from: k, reason: from getter */
    public int getBeyondViewportPageCount() {
        return this.beyondViewportPageCount;
    }

    @Nullable
    public final q0 l(int delta) {
        int i6;
        int pageSize = getPageSize() + getPageSpacing();
        if (!this.remeasureNeeded && !i().isEmpty() && this.firstVisiblePage != null && (i6 = this.firstVisiblePageScrollOffset - delta) >= 0 && i6 < pageSize) {
            float f6 = pageSize != 0 ? delta / pageSize : 0.0f;
            float f7 = this.currentPageOffsetFraction - f6;
            if (this.currentPage != null && f7 < 0.5f && f7 > -0.5f) {
                m mVar = (m) CollectionsKt.first(i());
                m mVar2 = (m) CollectionsKt.last(i());
                if (delta >= 0 ? Math.min(getViewportStartOffset() - mVar.getOffset(), getViewportEndOffset() - mVar2.getOffset()) > delta : Math.min((mVar.getOffset() + pageSize) - getViewportStartOffset(), (mVar2.getOffset() + pageSize) - getViewportEndOffset()) > (-delta)) {
                    List<m> listI = i();
                    int size = listI.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        listI.get(i7).a(delta);
                    }
                    List<m> list = this.extraPagesBefore;
                    int size2 = list.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        list.get(i8).a(delta);
                    }
                    List<m> list2 = this.extraPagesAfter;
                    int size3 = list2.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        list2.get(i9).a(delta);
                    }
                    return new q0(i(), getPageSize(), getPageSpacing(), getAfterContentPadding(), getOrientation(), getViewportStartOffset(), getViewportEndOffset(), getReverseLayout(), getBeyondViewportPageCount(), this.firstVisiblePage, this.currentPage, this.currentPageOffsetFraction - f6, this.firstVisiblePageScrollOffset - delta, this.canScrollForward || delta > 0, getSnapPosition(), this.measureResult, this.remeasureNeeded, this.extraPagesBefore, this.extraPagesAfter, this.coroutineScope);
                }
            }
        }
        return null;
    }

    public final boolean m() {
        m mVar = this.firstVisiblePage;
        return ((mVar != null ? mVar.getIndex() : 0) == 0 && this.firstVisiblePageScrollOffset == 0) ? false : true;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final p0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final m getCurrentPage() {
        return this.currentPage;
    }

    @Override // x2.e0
    @NotNull
    public Map<a, Integer> q() {
        return this.measureResult.q();
    }

    @Override // x2.e0
    @Nullable
    public Function1<t0, Unit> r() {
        return this.measureResult.r();
    }

    @Override // x2.e0
    public void s() {
        this.measureResult.s();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final float getCurrentPageOffsetFraction() {
        return this.currentPageOffsetFraction;
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final m getFirstVisiblePage() {
        return this.firstVisiblePage;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final int getFirstVisiblePageScrollOffset() {
        return this.firstVisiblePageScrollOffset;
    }

    public /* synthetic */ q0(List list, int i6, int i7, int i8, j1 j1Var, int i9, int i10, boolean z5, int i11, m mVar, m mVar2, float f6, int i12, boolean z6, o oVar, e0 e0Var, boolean z7, List list2, List list3, p0 p0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i6, i7, i8, j1Var, i9, i10, z5, i11, mVar, mVar2, f6, i12, z6, oVar, e0Var, z7, (i13 & 131072) != 0 ? CollectionsKt.emptyList() : list2, (i13 & 262144) != 0 ? CollectionsKt.emptyList() : list3, p0Var);
    }
}
