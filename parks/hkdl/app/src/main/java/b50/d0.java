package b50;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class d0 implements s9.a {
    public final f0 parkNotSelected;
    public final g0 parkSelected;
    public final ConstraintLayout parkSelectorContainer;
    private final ConstraintLayout rootView;

    private d0(ConstraintLayout constraintLayout, f0 f0Var, g0 g0Var, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.parkNotSelected = f0Var;
        this.parkSelected = g0Var;
        this.parkSelectorContainer = constraintLayout2;
    }

    public static d0 a(View view) {
        int i = b40.f.parkNotSelected;
        View viewA = s9.b.a(view, i);
        if (viewA != null) {
            f0 f0VarA = f0.a(viewA);
            int i2 = b40.f.parkSelected;
            View viewA2 = s9.b.a(view, i2);
            if (viewA2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new d0(constraintLayout, f0VarA, g0.a(viewA2), constraintLayout);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
