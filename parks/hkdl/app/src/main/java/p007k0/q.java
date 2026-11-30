package p007k0;

import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import p006j0.n;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lk0/q;", "Lj0/n;", "Lk0/d1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "beyondViewportPageCount", "<init>", "(Lk0/d1;I)V", "a", "()I", "Lk0/d1;", "b", "I", "getItemCount", "itemCount", "", "d", "()Z", "hasVisibleItems", "firstPlacedIndex", "c", "lastPlacedIndex", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int beyondViewportPageCount;

    public q(d1 d1Var, int i6) {
        this.state = d1Var;
        this.beyondViewportPageCount = i6;
    }

    @Override // p006j0.n
    public int a() {
        if (this.state.y().i().size() == 0) {
            return 0;
        }
        int iA = e0.a(this.state.y());
        int pageSize = this.state.y().getPageSize() + this.state.y().getPageSpacing();
        if (pageSize == 0) {
            return 1;
        }
        return RangesKt.coerceAtLeast(iA / pageSize, 1);
    }

    @Override // p006j0.n
    public int b() {
        return Math.max(0, this.state.getFirstVisiblePage() - this.beyondViewportPageCount);
    }

    @Override // p006j0.n
    public int c() {
        return Math.min(getItemCount() - 1, ((n) CollectionsKt.last(this.state.y().i())).getIndex() + this.beyondViewportPageCount);
    }

    @Override // p006j0.n
    public boolean d() {
        return !this.state.y().i().isEmpty();
    }

    @Override // p006j0.n
    public int getItemCount() {
        return this.state.D();
    }
}
