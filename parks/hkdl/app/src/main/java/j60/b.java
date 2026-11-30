package j60;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import s9.m;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lj60/b;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lj60/b$a;", "onViewHolderDetectedListener", "<init>", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lj60/b$a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lj60/b$a;", "", "threshold", "F", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends RecyclerView.v {
    private final LinearLayoutManager linearLayoutManager;
    private final a onViewHolderDetectedListener;
    private float threshold;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lj60/b$a;", "", "", "itemAdapterPosition", "lastVisibleItem", "", "a", "(II)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(int itemAdapterPosition, int lastVisibleItem);
    }

    public b(LinearLayoutManager linearLayoutManager, a aVar) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        Intrinsics.checkNotNullParameter(aVar, "onViewHolderDetectedListener");
        this.linearLayoutManager = linearLayoutManager;
        this.onViewHolderDetectedListener = aVar;
        this.threshold = -1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[LOOP:0: B:7:0x002a->B:17:0x0043, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[EDGE_INSN: B:21:0x0046->B:18:0x0046 BREAK  A[LOOP:0: B:7:0x002a->B:17:0x0043], SYNTHETIC] */
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        int height = this.linearLayoutManager.getHeight();
        if (this.threshold <= 0.0f) {
            this.threshold = height / 2.5f;
        }
        int iFindFirstVisibleItemPosition = this.linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.linearLayoutManager.findLastVisibleItemPosition();
        int i = -1;
        if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            while (true) {
                RecyclerView.f0 f0VarP0 = recyclerView.p0(iFindFirstVisibleItemPosition);
                if (f0VarP0 == null) {
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        break;
                        break;
                    }
                    iFindFirstVisibleItemPosition++;
                } else if (m.a(f0VarP0) < this.threshold) {
                    i = iFindFirstVisibleItemPosition == 1 ? 0 : iFindFirstVisibleItemPosition;
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                } else {
                    break;
                }
            }
        }
        if (i >= 0) {
            this.onViewHolderDetectedListener.a(i, this.linearLayoutManager.findLastVisibleItemPosition());
        }
    }
}
