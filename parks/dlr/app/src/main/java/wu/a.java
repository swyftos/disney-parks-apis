package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class a implements z9.a {
    public final MAIconWithTextCompoundView admissionCompleteCompoundView;
    public final LinearLayoutCompat admissionCompleteContainer;
    public final RecyclerView admissionsListRecyclerView;
    public final TextView backgroundErrorMessage;
    public final LinearLayoutCompat errorLayout;
    public final MAAssetView errorLayoutIcon;
    public final MALoaderLayout loaderLayout;
    private final ConstraintLayout rootView;

    private a(ConstraintLayout constraintLayout, MAIconWithTextCompoundView mAIconWithTextCompoundView, LinearLayoutCompat linearLayoutCompat, RecyclerView recyclerView, TextView textView, LinearLayoutCompat linearLayoutCompat2, MAAssetView mAAssetView, MALoaderLayout mALoaderLayout) {
        this.rootView = constraintLayout;
        this.admissionCompleteCompoundView = mAIconWithTextCompoundView;
        this.admissionCompleteContainer = linearLayoutCompat;
        this.admissionsListRecyclerView = recyclerView;
        this.backgroundErrorMessage = textView;
        this.errorLayout = linearLayoutCompat2;
        this.errorLayoutIcon = mAAssetView;
        this.loaderLayout = mALoaderLayout;
    }

    public static a a(View view) {
        LinearLayoutCompat linearLayoutCompatA;
        RecyclerView recyclerViewA;
        LinearLayoutCompat linearLayoutCompatA2;
        MAAssetView mAAssetViewA;
        MALoaderLayout mALoaderLayoutA;
        int i = gu.l.admissionCompleteCompoundView;
        MAIconWithTextCompoundView mAIconWithTextCompoundViewA = z9.b.a(view, i);
        if (mAIconWithTextCompoundViewA != null && (linearLayoutCompatA = z9.b.a(view, (i = gu.l.admissionCompleteContainer))) != null && (recyclerViewA = z9.b.a(view, (i = gu.l.admissionsListRecyclerView))) != null) {
            i = gu.l.backgroundErrorMessage;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (linearLayoutCompatA2 = z9.b.a(view, (i = gu.l.errorLayout))) != null && (mAAssetViewA = z9.b.a(view, (i = gu.l.errorLayoutIcon))) != null && (mALoaderLayoutA = z9.b.a(view, (i = gu.l.loaderLayout))) != null) {
                return new a((ConstraintLayout) view, mAIconWithTextCompoundViewA, linearLayoutCompatA, recyclerViewA, textView, linearLayoutCompatA2, mAAssetViewA, mALoaderLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static a c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_assign_admission, viewGroup, false);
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
