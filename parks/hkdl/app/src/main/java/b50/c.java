package b50;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class c implements s9.a {
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final ConstraintLayout dateAndParkContainer;
    public final ConstraintLayout dateParkContent;
    public final ScrollView dateParkScrollview;
    public final ConstraintLayout dateParkScrollviewContainer;
    public final CardView dateParkSelectorCardview;
    public final ConstraintLayout dateSegment;
    public final FragmentContainerView dateSelector;
    private final ConstraintLayout rootView;
    public final TextView selectDateDetails;
    public final TextView selectDateTitle;
    public final TextView selectParkDetails;
    public final TextView selectParkTitle;

    private c(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, View view, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ScrollView scrollView, ConstraintLayout constraintLayout5, CardView cardView, ConstraintLayout constraintLayout6, FragmentContainerView fragmentContainerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout2;
        this.continueButtonContainerElevationGradient = view;
        this.dateAndParkContainer = constraintLayout3;
        this.dateParkContent = constraintLayout4;
        this.dateParkScrollview = scrollView;
        this.dateParkScrollviewContainer = constraintLayout5;
        this.dateParkSelectorCardview = cardView;
        this.dateSegment = constraintLayout6;
        this.dateSelector = fragmentContainerView;
        this.selectDateDetails = textView;
        this.selectDateTitle = textView2;
        this.selectParkDetails = textView3;
        this.selectParkTitle = textView4;
    }

    public static c a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA3;
        FragmentContainerView fragmentContainerViewA;
        int i = b40.f.continue_button;
        Button button = (Button) s9.b.a(view, i);
        if (button != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.continue_button_container))) != null && (viewA = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = b40.f.date_park_content;
            ConstraintLayout constraintLayoutA4 = s9.b.a(view, i);
            if (constraintLayoutA4 != null) {
                i = b40.f.date_park_scrollview;
                ScrollView scrollView = (ScrollView) s9.b.a(view, i);
                if (scrollView != null && (constraintLayoutA2 = s9.b.a(view, (i = b40.f.date_park_scrollview_container))) != null && (cardViewA = s9.b.a(view, (i = b40.f.date_park_selector_cardview))) != null && (constraintLayoutA3 = s9.b.a(view, (i = b40.f.dateSegment))) != null && (fragmentContainerViewA = s9.b.a(view, (i = b40.f.dateSelector))) != null) {
                    i = b40.f.selectDateDetails;
                    TextView textView = (TextView) s9.b.a(view, i);
                    if (textView != null) {
                        i = b40.f.selectDateTitle;
                        TextView textView2 = (TextView) s9.b.a(view, i);
                        if (textView2 != null) {
                            i = b40.f.selectParkDetails;
                            TextView textView3 = (TextView) s9.b.a(view, i);
                            if (textView3 != null) {
                                i = b40.f.selectParkTitle;
                                TextView textView4 = (TextView) s9.b.a(view, i);
                                if (textView4 != null) {
                                    return new c(constraintLayout, button, constraintLayoutA, viewA, constraintLayout, constraintLayoutA4, scrollView, constraintLayoutA2, cardViewA, constraintLayoutA3, fragmentContainerViewA, textView, textView2, textView3, textView4);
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
