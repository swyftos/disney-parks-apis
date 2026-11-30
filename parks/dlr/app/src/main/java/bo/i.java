package bo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.DrawerPillButton;

/* JADX INFO: loaded from: classes35.dex */
public final class i implements z9.a {
    public final CoordinatorLayout bottomSheetContainer;
    public final DrawerPillButton buttonShowList;
    public final FragmentContainerView headerFragmentContainerView;
    public final FragmentContainerView listFragmentContainerView;
    public final LoadingView loadingVw;
    public final FragmentContainerView mapFragmentContainerView;
    private final ConstraintLayout rootView;

    private i(ConstraintLayout constraintLayout, CoordinatorLayout coordinatorLayout, DrawerPillButton drawerPillButton, FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2, LoadingView loadingView, FragmentContainerView fragmentContainerView3) {
        this.rootView = constraintLayout;
        this.bottomSheetContainer = coordinatorLayout;
        this.buttonShowList = drawerPillButton;
        this.headerFragmentContainerView = fragmentContainerView;
        this.listFragmentContainerView = fragmentContainerView2;
        this.loadingVw = loadingView;
        this.mapFragmentContainerView = fragmentContainerView3;
    }

    public static i a(View view) {
        DrawerPillButton drawerPillButtonA;
        FragmentContainerView fragmentContainerViewA;
        FragmentContainerView fragmentContainerViewA2;
        LoadingView loadingViewA;
        FragmentContainerView fragmentContainerViewA3;
        int i = j2.bottomSheetContainer;
        CoordinatorLayout coordinatorLayoutA = z9.b.a(view, i);
        if (coordinatorLayoutA == null || (drawerPillButtonA = z9.b.a(view, (i = j2.button_show_list))) == null || (fragmentContainerViewA = z9.b.a(view, (i = j2.headerFragmentContainerView))) == null || (fragmentContainerViewA2 = z9.b.a(view, (i = j2.listFragmentContainerView))) == null || (loadingViewA = z9.b.a(view, (i = j2.loading_vw))) == null || (fragmentContainerViewA3 = z9.b.a(view, (i = j2.mapFragmentContainerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new i((ConstraintLayout) view, coordinatorLayoutA, drawerPillButtonA, fragmentContainerViewA, fragmentContainerViewA2, loadingViewA, fragmentContainerViewA3);
    }

    public static i c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l2.fragment_generic_map_composite, viewGroup, false);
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
