package b50;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class n implements s9.a {
    public final ConstraintLayout bounds;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final TextView continueLoaderText;
    public final Group joinQueueGroup;
    public final CardView joinVqCardview;
    public final LottieAnimationView loaderAnimationView;
    public final PtrDisneyContainer pullToRefreshContainer;
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;
    public final LinearLayout spinnerAnimationView;

    private n(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, ConstraintLayout constraintLayout3, View view, TextView textView, Group group, CardView cardView, LottieAnimationView lottieAnimationView, PtrDisneyContainer ptrDisneyContainer, RecyclerView recyclerView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.bounds = constraintLayout2;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout3;
        this.continueButtonContainerElevationGradient = view;
        this.continueLoaderText = textView;
        this.joinQueueGroup = group;
        this.joinVqCardview = cardView;
        this.loaderAnimationView = lottieAnimationView;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.rvContent = recyclerView;
        this.spinnerAnimationView = linearLayout;
    }

    public static n a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        Group groupA;
        CardView cardViewA;
        LottieAnimationView lottieAnimationViewA;
        RecyclerView recyclerViewA;
        int i = b40.f.bounds;
        ConstraintLayout constraintLayoutA2 = s9.b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = b40.f.continue_button;
            Button button = (Button) s9.b.a(view, i);
            if (button != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.continue_button_container))) != null && (viewA = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient))) != null) {
                i = b40.f.continue_loader_text;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null && (groupA = s9.b.a(view, (i = b40.f.join_queue_group))) != null && (cardViewA = s9.b.a(view, (i = b40.f.join_vq_cardview))) != null && (lottieAnimationViewA = s9.b.a(view, (i = b40.f.loader_animation_view))) != null) {
                    i = b40.f.pullToRefreshContainer;
                    PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) s9.b.a(view, i);
                    if (ptrDisneyContainer != null && (recyclerViewA = s9.b.a(view, (i = b40.f.rv_content))) != null) {
                        i = b40.f.spinner_animation_view;
                        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                        if (linearLayout != null) {
                            return new n((ConstraintLayout) view, constraintLayoutA2, button, constraintLayoutA, viewA, textView, groupA, cardViewA, lottieAnimationViewA, ptrDisneyContainer, recyclerViewA, linearLayout);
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
