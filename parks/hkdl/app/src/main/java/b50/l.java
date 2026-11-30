package b50;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class l implements s9.a {
    public final ConstraintLayout continueButtonContainer;
    public final TextView continueLoaderText;
    public final Button itineraryContinueButton;
    public final RecyclerView itineraryRvContent;
    public final LottieAnimationView loaderAnimationView;
    public final FrameLayout loadingAnimation;
    public final PtrDisneyContainer pullToRefreshContainer;
    private final ConstraintLayout rootView;
    public final LinearLayout spinnerAnimationView;

    private l(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, Button button, RecyclerView recyclerView, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, PtrDisneyContainer ptrDisneyContainer, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.continueButtonContainer = constraintLayout2;
        this.continueLoaderText = textView;
        this.itineraryContinueButton = button;
        this.itineraryRvContent = recyclerView;
        this.loaderAnimationView = lottieAnimationView;
        this.loadingAnimation = frameLayout;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.spinnerAnimationView = linearLayout;
    }

    public static l a(View view) {
        RecyclerView recyclerViewA;
        LottieAnimationView lottieAnimationViewA;
        int i = b40.f.continue_button_container;
        ConstraintLayout constraintLayoutA = s9.b.a(view, i);
        if (constraintLayoutA != null) {
            i = b40.f.continue_loader_text;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = b40.f.itinerary_continue_button;
                Button button = (Button) s9.b.a(view, i);
                if (button != null && (recyclerViewA = s9.b.a(view, (i = b40.f.itinerary_rv_content))) != null && (lottieAnimationViewA = s9.b.a(view, (i = b40.f.loader_animation_view))) != null) {
                    i = b40.f.loading_animation;
                    FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
                    if (frameLayout != null) {
                        i = b40.f.pullToRefreshContainer;
                        PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) s9.b.a(view, i);
                        if (ptrDisneyContainer != null) {
                            i = b40.f.spinner_animation_view;
                            LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                            if (linearLayout != null) {
                                return new l((ConstraintLayout) view, constraintLayoutA, textView, button, recyclerViewA, lottieAnimationViewA, frameLayout, ptrDisneyContainer, linearLayout);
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
