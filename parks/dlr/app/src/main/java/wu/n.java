package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class n implements z9.a {
    public final RecyclerView itemRecyclerView;
    private final ConstraintLayout rootView;
    public final MAHyperionButton scanMediaBtn;
    public final MAWarningView warningMessage;

    private n(ConstraintLayout constraintLayout, RecyclerView recyclerView, MAHyperionButton mAHyperionButton, MAWarningView mAWarningView) {
        this.rootView = constraintLayout;
        this.itemRecyclerView = recyclerView;
        this.scanMediaBtn = mAHyperionButton;
        this.warningMessage = mAWarningView;
    }

    public static n a(View view) {
        MAHyperionButton mAHyperionButtonA;
        MAWarningView mAWarningViewA;
        int i = gu.l.itemRecyclerView;
        RecyclerView recyclerViewA = z9.b.a(view, i);
        if (recyclerViewA == null || (mAHyperionButtonA = z9.b.a(view, (i = gu.l.scanMediaBtn))) == null || (mAWarningViewA = z9.b.a(view, (i = gu.l.warningMessage))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new n((ConstraintLayout) view, recyclerViewA, mAHyperionButtonA, mAWarningViewA);
    }

    public static n c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_scan_tab, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
