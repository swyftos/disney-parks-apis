package p007l0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.n0;
import p005k0.y;
import p008n1.e4;
import p008n1.r2;
import p008n1.y1;
import p008n1.z1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u000eJ\u001d\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010\u001dR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010\u001aR\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0017\u00103\u001a\u0002008\u0006¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b+\u00102¨\u00064"}, d2 = {"Ll0/t0;", "", "", "currentPage", "", "currentPageOffsetFraction", "Ll0/d1;", "state", "<init>", "(IFLl0/d1;)V", "page", "offsetFraction", "", "i", "(IF)V", "Ll0/q0;", "measureResult", "k", "(Ll0/q0;)V", "index", "f", "Ll0/h0;", "itemProvider", "e", "(Ll0/h0;I)I", "j", "(F)V", "delta", "a", "(I)V", "Ll0/d1;", "getState", "()Ll0/d1;", "<set-?>", "b", "Ln1/z1;", "()I", "g", "c", "Ln1/y1;", "()F", "h", "", "d", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownCurrentPageKey", "Lk0/n0;", "Lk0/n0;", "()Lk0/n0;", "nearestRangeState", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPositionKt\n*L\n1#1,137:1\n78#2:138\n111#2,2:139\n81#3:141\n114#3,2:142\n127#4,4:144\n*S KotlinDebug\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n*L\n37#1:138\n37#1:139,2\n40#1:141\n40#1:142,2\n106#1:144,4\n*E\n"})
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 currentPage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 currentPageOffsetFraction;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean hadFirstNotEmptyLayout;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Object lastKnownCurrentPageKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n0 nearestRangeState;

    public t0(int i6, float f6, @NotNull d1 d1Var) {
        this.state = d1Var;
        this.currentPage = e4.a(i6);
        this.currentPageOffsetFraction = r2.a(f6);
        this.nearestRangeState = new n0(i6, 30, 100);
    }

    private final void g(int i6) {
        this.currentPage.f(i6);
    }

    private final void h(float f6) {
        this.currentPageOffsetFraction.n(f6);
    }

    private final void i(int page, float offsetFraction) {
        g(page);
        this.nearestRangeState.s(page);
        h(offsetFraction);
    }

    public final void a(int delta) {
        h(c() + (this.state.G() == 0 ? 0.0f : delta / this.state.G()));
    }

    public final int b() {
        return this.currentPage.c();
    }

    public final float c() {
        return this.currentPageOffsetFraction.a();
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final n0 getNearestRangeState() {
        return this.nearestRangeState;
    }

    public final int e(@NotNull h0 itemProvider, int index) {
        int iA = y.a(itemProvider, this.lastKnownCurrentPageKey, index);
        if (index != iA) {
            g(iA);
            this.nearestRangeState.s(index);
        }
        return iA;
    }

    public final void f(int index, float offsetFraction) {
        i(index, offsetFraction);
        this.lastKnownCurrentPageKey = null;
    }

    public final void j(float offsetFraction) {
        h(offsetFraction);
    }

    public final void k(@NotNull q0 measureResult) {
        m currentPage = measureResult.getCurrentPage();
        this.lastKnownCurrentPageKey = currentPage != null ? currentPage.getKey() : null;
        if (this.hadFirstNotEmptyLayout || !measureResult.i().isEmpty()) {
            this.hadFirstNotEmptyLayout = true;
            m currentPage2 = measureResult.getCurrentPage();
            i(currentPage2 != null ? currentPage2.getIndex() : 0, measureResult.getCurrentPageOffsetFraction());
        }
    }
}
