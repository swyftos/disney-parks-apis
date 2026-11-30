package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class k implements z9.a {
    public final MALoaderLayout connectionLoaderLayout;
    public final MAWarningView informationMessage;
    public final MAHyperionButton mbPlusUpdateCta;
    public final p normalViewGroup;
    public final MAHyperionButton otaUpdateSkipBtn;
    private final ConstraintLayout rootView;
    public final RecyclerView troubleshootingGuideRv;
    public final LinearLayout updateCtasContainerLl;

    private k(ConstraintLayout constraintLayout, MALoaderLayout mALoaderLayout, MAWarningView mAWarningView, MAHyperionButton mAHyperionButton, p pVar, MAHyperionButton mAHyperionButton2, RecyclerView recyclerView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.connectionLoaderLayout = mALoaderLayout;
        this.informationMessage = mAWarningView;
        this.mbPlusUpdateCta = mAHyperionButton;
        this.normalViewGroup = pVar;
        this.otaUpdateSkipBtn = mAHyperionButton2;
        this.troubleshootingGuideRv = recyclerView;
        this.updateCtasContainerLl = linearLayout;
    }

    public static k a(View view) {
        MAWarningView mAWarningViewA;
        MAHyperionButton mAHyperionButtonA;
        View viewA;
        RecyclerView recyclerViewA;
        int i = gu.l.connectionLoaderLayout;
        MALoaderLayout mALoaderLayoutA = z9.b.a(view, i);
        if (mALoaderLayoutA != null && (mAWarningViewA = z9.b.a(view, (i = gu.l.informationMessage))) != null && (mAHyperionButtonA = z9.b.a(view, (i = gu.l.mbPlusUpdateCta))) != null && (viewA = z9.b.a(view, (i = gu.l.normalViewGroup))) != null) {
            p pVarA = p.a(viewA);
            i = gu.l.otaUpdateSkipBtn;
            MAHyperionButton mAHyperionButtonA2 = z9.b.a(view, i);
            if (mAHyperionButtonA2 != null && (recyclerViewA = z9.b.a(view, (i = gu.l.troubleshootingGuideRv))) != null) {
                i = gu.l.updateCtasContainerLl;
                LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                if (linearLayout != null) {
                    return new k((ConstraintLayout) view, mALoaderLayoutA, mAWarningViewA, mAHyperionButtonA, pVarA, mAHyperionButtonA2, recyclerViewA, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static k c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_mbp_update, viewGroup, false);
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
