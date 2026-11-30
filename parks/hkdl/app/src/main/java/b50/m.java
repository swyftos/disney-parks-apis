package b50;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class m implements s9.a {
    public final ConstraintLayout bounds;
    public final CardView conflictCardview;
    public final FrameLayout conflictContinueButtonWrapper;
    public final View conflictContinueLine;
    public final Button continueButton;
    public final View continueButtonContainerElevationGradient;
    public final RecyclerView itemList;
    private final ConstraintLayout rootView;

    private m(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CardView cardView, FrameLayout frameLayout, View view, Button button, View view2, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.bounds = constraintLayout2;
        this.conflictCardview = cardView;
        this.conflictContinueButtonWrapper = frameLayout;
        this.conflictContinueLine = view;
        this.continueButton = button;
        this.continueButtonContainerElevationGradient = view2;
        this.itemList = recyclerView;
    }

    public static m a(View view) {
        CardView cardViewA;
        View viewA;
        View viewA2;
        RecyclerView recyclerViewA;
        int i = b40.f.bounds;
        ConstraintLayout constraintLayoutA = s9.b.a(view, i);
        if (constraintLayoutA != null && (cardViewA = s9.b.a(view, (i = b40.f.conflict_cardview))) != null) {
            i = b40.f.conflict_continue_button_wrapper;
            FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
            if (frameLayout != null && (viewA = s9.b.a(view, (i = b40.f.conflict_continue_line))) != null) {
                i = b40.f.continueButton;
                Button button = (Button) s9.b.a(view, i);
                if (button != null && (viewA2 = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient))) != null && (recyclerViewA = s9.b.a(view, (i = b40.f.itemList))) != null) {
                    return new m((ConstraintLayout) view, constraintLayoutA, cardViewA, frameLayout, viewA, button, viewA2, recyclerViewA);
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
