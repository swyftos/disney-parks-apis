package b50;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class g implements s9.a {
    public final CardView conflictCardview;
    public final ConstraintLayout conflictContent;
    public final TextView conflictDescription;
    public final TextView conflictHeader;
    public final ScrollView conflictScrollview;
    public final ConstraintLayout conflictScrollviewContainer;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    private final ConstraintLayout rootView;

    private g(ConstraintLayout constraintLayout, CardView cardView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, ScrollView scrollView, ConstraintLayout constraintLayout3, Button button, ConstraintLayout constraintLayout4, View view) {
        this.rootView = constraintLayout;
        this.conflictCardview = cardView;
        this.conflictContent = constraintLayout2;
        this.conflictDescription = textView;
        this.conflictHeader = textView2;
        this.conflictScrollview = scrollView;
        this.conflictScrollviewContainer = constraintLayout3;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout4;
        this.continueButtonContainerElevationGradient = view;
    }

    public static g a(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        View viewA;
        int i = b40.f.conflict_cardview;
        CardView cardViewA = s9.b.a(view, i);
        if (cardViewA != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.conflict_content))) != null) {
            i = b40.f.conflict_description;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = b40.f.conflict_header;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = b40.f.conflict_scrollview;
                    ScrollView scrollView = (ScrollView) s9.b.a(view, i);
                    if (scrollView != null && (constraintLayoutA2 = s9.b.a(view, (i = b40.f.conflict_scrollview_container))) != null) {
                        i = b40.f.continue_button;
                        Button button = (Button) s9.b.a(view, i);
                        if (button != null && (constraintLayoutA3 = s9.b.a(view, (i = b40.f.continue_button_container))) != null && (viewA = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient))) != null) {
                            return new g((ConstraintLayout) view, cardViewA, constraintLayoutA, textView, textView2, scrollView, constraintLayoutA2, button, constraintLayoutA3, viewA);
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
