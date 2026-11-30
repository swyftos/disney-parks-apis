package b50;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.recommender.ui.common.AdjustableTimeSlider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class j0 implements s9.a {
    public final AdjustableTimeSlider adjustableTimeSlider;
    public final TextView disclaimerIcon;
    public final LinearLayout disclaimerLayout;
    private final FrameLayout rootView;
    public final Group timeSliderAndDisclaimerGroup;
    public final TextView timeSliderComponentDetails;
    public final TextView timeSliderComponentDisclaimer;
    public final TextView timeSliderComponentTitle;
    public final CardView timeSliderContainer;
    public final ConstraintLayout timeSliderContainerLayout;
    public final FrameLayout timeSliderLayout;

    private j0(FrameLayout frameLayout, AdjustableTimeSlider adjustableTimeSlider, TextView textView, LinearLayout linearLayout, Group group, TextView textView2, TextView textView3, TextView textView4, CardView cardView, ConstraintLayout constraintLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.adjustableTimeSlider = adjustableTimeSlider;
        this.disclaimerIcon = textView;
        this.disclaimerLayout = linearLayout;
        this.timeSliderAndDisclaimerGroup = group;
        this.timeSliderComponentDetails = textView2;
        this.timeSliderComponentDisclaimer = textView3;
        this.timeSliderComponentTitle = textView4;
        this.timeSliderContainer = cardView;
        this.timeSliderContainerLayout = constraintLayout;
        this.timeSliderLayout = frameLayout2;
    }

    public static j0 a(View view) {
        Group groupA;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA;
        int i = b40.f.adjustableTimeSlider;
        AdjustableTimeSlider adjustableTimeSlider = (AdjustableTimeSlider) s9.b.a(view, i);
        if (adjustableTimeSlider != null) {
            i = b40.f.disclaimer_icon;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = b40.f.disclaimer_layout;
                LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                if (linearLayout != null && (groupA = s9.b.a(view, (i = b40.f.timeSliderAndDisclaimerGroup))) != null) {
                    i = b40.f.timeSliderComponentDetails;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = b40.f.timeSliderComponentDisclaimer;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = b40.f.timeSliderComponentTitle;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null && (cardViewA = s9.b.a(view, (i = b40.f.timeSliderContainer))) != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.timeSliderContainerLayout))) != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                return new j0(frameLayout, adjustableTimeSlider, textView, linearLayout, groupA, textView2, textView3, textView4, cardViewA, constraintLayoutA, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
