package i0;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Li0/e;", "Lj0/n;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)V", "", "a", "()I", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "getState", "()Landroidx/compose/foundation/lazy/grid/LazyGridState;", "getItemCount", "itemCount", "", "d", "()Z", "hasVisibleItems", "b", "firstPlacedIndex", "c", "lastPlacedIndex", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements p006j0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LazyGridState state;

    public e(LazyGridState lazyGridState) {
        this.state = lazyGridState;
    }

    @Override // p006j0.n
    public int a() {
        if (this.state.getLayoutInfo().h().isEmpty()) {
            return 0;
        }
        int iA = d0.e.a(this.state.getLayoutInfo());
        int iB = m0.b(this.state.getLayoutInfo());
        if (iB == 0) {
            return 1;
        }
        return RangesKt.coerceAtLeast(iA / iB, 1);
    }

    @Override // p006j0.n
    public int b() {
        return this.state.getFirstVisibleItemIndex();
    }

    @Override // p006j0.n
    public int c() {
        return ((v) CollectionsKt.last(this.state.getLayoutInfo().h())).getIndex();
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
