package b50;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class k implements s9.a {
    public final ConstraintLayout bounds;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final TextView continueLoaderText;
    public final CardView interestsCardview;
    public final VistaRadialLoader loader;
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;
    public final Group selectionGroup;
    public final LinearLayout spinnerAnimationView;
    public final View tabMenuGradient;
    public final TabMenuView tabMenuList;

    private k(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, ConstraintLayout constraintLayout3, View view, TextView textView, CardView cardView, VistaRadialLoader vistaRadialLoader, RecyclerView recyclerView, Group group, LinearLayout linearLayout, View view2, TabMenuView tabMenuView) {
        this.rootView = constraintLayout;
        this.bounds = constraintLayout2;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout3;
        this.continueButtonContainerElevationGradient = view;
        this.continueLoaderText = textView;
        this.interestsCardview = cardView;
        this.loader = vistaRadialLoader;
        this.rvContent = recyclerView;
        this.selectionGroup = group;
        this.spinnerAnimationView = linearLayout;
        this.tabMenuGradient = view2;
        this.tabMenuList = tabMenuView;
    }

    public static k a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        CardView cardViewA;
        RecyclerView recyclerViewA;
        Group groupA;
        View viewA2;
        int i = b40.f.bounds;
        ConstraintLayout constraintLayoutA2 = s9.b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = b40.f.continue_button;
            Button button = (Button) s9.b.a(view, i);
            if (button != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.continue_button_container))) != null && (viewA = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient))) != null) {
                i = b40.f.continue_loader_text;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null && (cardViewA = s9.b.a(view, (i = b40.f.interests_cardview))) != null) {
                    i = b40.f.loader;
                    VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) s9.b.a(view, i);
                    if (vistaRadialLoader != null && (recyclerViewA = s9.b.a(view, (i = b40.f.rv_content))) != null && (groupA = s9.b.a(view, (i = b40.f.selection_group))) != null) {
                        i = b40.f.spinner_animation_view;
                        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                        if (linearLayout != null && (viewA2 = s9.b.a(view, (i = b40.f.tab_menu_gradient))) != null) {
                            i = b40.f.tab_menu_list;
                            TabMenuView tabMenuView = (TabMenuView) s9.b.a(view, i);
                            if (tabMenuView != null) {
                                return new k((ConstraintLayout) view, constraintLayoutA2, button, constraintLayoutA, viewA, textView, cardViewA, vistaRadialLoader, recyclerViewA, groupA, linearLayout, viewA2, tabMenuView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
