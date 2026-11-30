package b50;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.ui.widget.AlternateItineraryItemsCarousel;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class z implements s9.a {
    public final ConstraintLayout checkAvailabilityContainer;
    public final ConstraintLayout failureContainer;
    public final TextView failureDetails;
    public final TextView failureHeader;
    public final LinearLayout failureHeaderContainer;
    public final Button goBackButton;
    private final ConstraintLayout rootView;
    public final View swapExperiencesBg;
    public final ConstraintLayout swapExperiencesBottomSheet;
    public final AlternateItineraryItemsCarousel swapExperiencesCarousel;
    public final TextView swapExperiencesCounter;
    public final TextView swapExperiencesDetails;
    public final LinearLayout swapExperiencesDetailsContainer;
    public final LinearLayout swapExperiencesHeaderContainer;
    public final TextView swapExperiencesHeaderTitle;
    public final FrameLayout swapLoader;
    public final Button tryAgainButton;

    private z(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, LinearLayout linearLayout, Button button, View view, ConstraintLayout constraintLayout4, AlternateItineraryItemsCarousel alternateItineraryItemsCarousel, TextView textView3, TextView textView4, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView5, FrameLayout frameLayout, Button button2) {
        this.rootView = constraintLayout;
        this.checkAvailabilityContainer = constraintLayout2;
        this.failureContainer = constraintLayout3;
        this.failureDetails = textView;
        this.failureHeader = textView2;
        this.failureHeaderContainer = linearLayout;
        this.goBackButton = button;
        this.swapExperiencesBg = view;
        this.swapExperiencesBottomSheet = constraintLayout4;
        this.swapExperiencesCarousel = alternateItineraryItemsCarousel;
        this.swapExperiencesCounter = textView3;
        this.swapExperiencesDetails = textView4;
        this.swapExperiencesDetailsContainer = linearLayout2;
        this.swapExperiencesHeaderContainer = linearLayout3;
        this.swapExperiencesHeaderTitle = textView5;
        this.swapLoader = frameLayout;
        this.tryAgainButton = button2;
    }

    public static z a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        int i = b40.f.check_availability_container;
        ConstraintLayout constraintLayoutA2 = s9.b.a(view, i);
        if (constraintLayoutA2 != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.failure_container))) != null) {
            i = b40.f.failure_details;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = b40.f.failure_header;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = b40.f.failure_header_container;
                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                    if (linearLayout != null) {
                        i = b40.f.go_back_button;
                        Button button = (Button) s9.b.a(view, i);
                        if (button != null && (viewA = s9.b.a(view, (i = b40.f.swap_experiences_bg))) != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = b40.f.swap_experiences_carousel;
                            AlternateItineraryItemsCarousel alternateItineraryItemsCarousel = (AlternateItineraryItemsCarousel) s9.b.a(view, i);
                            if (alternateItineraryItemsCarousel != null) {
                                i = b40.f.swap_experiences_counter;
                                TextView textView3 = (TextView) s9.b.a(view, i);
                                if (textView3 != null) {
                                    i = b40.f.swap_experiences_details;
                                    TextView textView4 = (TextView) s9.b.a(view, i);
                                    if (textView4 != null) {
                                        i = b40.f.swap_experiences_details_container;
                                        LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                                        if (linearLayout2 != null) {
                                            i = b40.f.swap_experiences_header_container;
                                            LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                            if (linearLayout3 != null) {
                                                i = b40.f.swap_experiences_header_title;
                                                TextView textView5 = (TextView) s9.b.a(view, i);
                                                if (textView5 != null) {
                                                    i = b40.f.swap_loader;
                                                    FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
                                                    if (frameLayout != null) {
                                                        i = b40.f.try_again_button;
                                                        Button button2 = (Button) s9.b.a(view, i);
                                                        if (button2 != null) {
                                                            return new z(constraintLayout, constraintLayoutA2, constraintLayoutA, textView, textView2, linearLayout, button, viewA, constraintLayout, alternateItineraryItemsCarousel, textView3, textView4, linearLayout2, linearLayout3, textView5, frameLayout, button2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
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
