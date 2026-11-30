package h0;

import androidx.compose.foundation.lazy.LazyListState;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u0018\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\t¨\u0006\u0019"}, d2 = {"Lh0/k;", "Lj0/n;", "Landroidx/compose/foundation/lazy/LazyListState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "beyondBoundsItemCount", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;I)V", "a", "()I", "Landroidx/compose/foundation/lazy/LazyListState;", "getState", "()Landroidx/compose/foundation/lazy/LazyListState;", "b", "I", "getBeyondBoundsItemCount", "getItemCount", "itemCount", "", "d", "()Z", "hasVisibleItems", "firstPlacedIndex", "c", "lastPlacedIndex", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k implements p006j0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LazyListState state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int beyondBoundsItemCount;

    public k(LazyListState lazyListState, int i6) {
        this.state = lazyListState;
        this.beyondBoundsItemCount = i6;
    }

    @Override // p006j0.n
    public int a() {
        if (this.state.getLayoutInfo().h().isEmpty()) {
            return 0;
        }
        int iD = d0.f.d(this.state.getLayoutInfo());
        int iA = d0.a(this.state.getLayoutInfo());
        if (iA == 0) {
            return 1;
        }
        return RangesKt.coerceAtLeast(iD / iA, 1);
    }

    @Override // p006j0.n
    public int b() {
        return Math.max(0, this.state.getFirstVisibleItemIndex() - this.beyondBoundsItemCount);
    }

    @Override // p006j0.n
    public int c() {
        return Math.min(getItemCount() - 1, ((s) CollectionsKt.last(this.state.getLayoutInfo().h())).getIndex() + this.beyondBoundsItemCount);
    }

    @Override // p006j0.n
    public boolean d() {
        return !this.state.getLayoutInfo().h().isEmpty();
    }

    @Override // p006j0.n
    public int getItemCount() {
        return this.state.getLayoutInfo().getTotalItemsCount();
    }
}
