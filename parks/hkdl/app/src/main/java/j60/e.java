package j60;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lj60/e;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lj60/f;", "thresholdCalculator", "Lj60/d;", "visibilityChangeListener", "<init>", "(Lj60/f;Lj60/d;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lj60/f;", "Lj60/d;", "", "isShown", "Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends RecyclerView.v {
    private boolean isShown;
    private final f thresholdCalculator;
    private final d visibilityChangeListener;

    public e(f fVar, d dVar) {
        Intrinsics.checkNotNullParameter(fVar, "thresholdCalculator");
        Intrinsics.checkNotNullParameter(dVar, "visibilityChangeListener");
        this.thresholdCalculator = fVar;
        this.visibilityChangeListener = dVar;
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iA = this.thresholdCalculator.a();
        if (iA == -1 || iFindFirstVisibleItemPosition == -1) {
            return;
        }
        if (!this.isShown && iFindFirstVisibleItemPosition >= iA) {
            this.visibilityChangeListener.b();
            this.isShown = true;
        }
        if (!this.isShown || iFindFirstVisibleItemPosition >= iA) {
            return;
        }
        this.visibilityChangeListener.a();
        this.isShown = false;
    }
}
