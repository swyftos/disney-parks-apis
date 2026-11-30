package b50;

import android.view.View;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class q implements s9.a {
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient2;
    public final CardView parkTimeCardview;
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;

    private q(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, View view, CardView cardView, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout2;
        this.continueButtonContainerElevationGradient2 = view;
        this.parkTimeCardview = cardView;
        this.rvContent = recyclerView;
    }

    public static q a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        CardView cardViewA;
        RecyclerView recyclerViewA;
        int i = b40.f.continue_button;
        Button button = (Button) s9.b.a(view, i);
        if (button == null || (constraintLayoutA = s9.b.a(view, (i = b40.f.continue_button_container))) == null || (viewA = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient2))) == null || (cardViewA = s9.b.a(view, (i = b40.f.park_time_cardview))) == null || (recyclerViewA = s9.b.a(view, (i = b40.f.rv_content))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new q((ConstraintLayout) view, button, constraintLayoutA, viewA, cardViewA, recyclerViewA);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
