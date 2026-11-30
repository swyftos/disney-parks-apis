package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class b implements z9.a {
    public final AppBarLayout appBar;
    public final TextView assignGuestDescriptionTextView;
    public final TextView assignGuestHeaderTextView;
    public final MAIconWithTextCompoundView assignToGuestCompleteCompoundView;
    public final MAHyperionButton continueBtn;
    public final FrameLayout continueButtonContainer;
    public final RecyclerView guestListRecyclerView;
    public final q hawkeyeSectionHeaderAssignGuest;
    public final MALoaderLayout loaderLayout;
    private final CoordinatorLayout rootView;
    public final CollapsingToolbarLayout toolbarLayout;

    private b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, TextView textView, TextView textView2, MAIconWithTextCompoundView mAIconWithTextCompoundView, MAHyperionButton mAHyperionButton, FrameLayout frameLayout, RecyclerView recyclerView, q qVar, MALoaderLayout mALoaderLayout, CollapsingToolbarLayout collapsingToolbarLayout) {
        this.rootView = coordinatorLayout;
        this.appBar = appBarLayout;
        this.assignGuestDescriptionTextView = textView;
        this.assignGuestHeaderTextView = textView2;
        this.assignToGuestCompleteCompoundView = mAIconWithTextCompoundView;
        this.continueBtn = mAHyperionButton;
        this.continueButtonContainer = frameLayout;
        this.guestListRecyclerView = recyclerView;
        this.hawkeyeSectionHeaderAssignGuest = qVar;
        this.loaderLayout = mALoaderLayout;
        this.toolbarLayout = collapsingToolbarLayout;
    }

    public static b a(View view) {
        MAIconWithTextCompoundView mAIconWithTextCompoundViewA;
        MAHyperionButton mAHyperionButtonA;
        RecyclerView recyclerViewA;
        View viewA;
        CollapsingToolbarLayout collapsingToolbarLayoutA;
        int i = gu.l.app_bar;
        AppBarLayout appBarLayoutA = z9.b.a(view, i);
        if (appBarLayoutA != null) {
            i = gu.l.assignGuestDescriptionTextView;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = gu.l.assignGuestHeaderTextView;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null && (mAIconWithTextCompoundViewA = z9.b.a(view, (i = gu.l.assignToGuestCompleteCompoundView))) != null && (mAHyperionButtonA = z9.b.a(view, (i = gu.l.continueBtn))) != null) {
                    i = gu.l.continueButtonContainer;
                    FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
                    if (frameLayout != null && (recyclerViewA = z9.b.a(view, (i = gu.l.guestListRecyclerView))) != null && (viewA = z9.b.a(view, (i = gu.l.hawkeye_section_header_assign_guest))) != null) {
                        q qVarA = q.a(viewA);
                        i = gu.l.loaderLayout;
                        MALoaderLayout mALoaderLayoutA = z9.b.a(view, i);
                        if (mALoaderLayoutA != null && (collapsingToolbarLayoutA = z9.b.a(view, (i = gu.l.toolbar_layout))) != null) {
                            return new b((CoordinatorLayout) view, appBarLayoutA, textView, textView2, mAIconWithTextCompoundViewA, mAHyperionButtonA, frameLayout, recyclerViewA, qVarA, mALoaderLayoutA, collapsingToolbarLayoutA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_assign_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
