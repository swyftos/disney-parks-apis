package b50;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class e0 implements s9.a {
    public final View acrossProgressBarBackground;
    public final b0 includes;
    public final MotionLayout innerContainer;
    public final View leftProgressBarBackground;
    public final View rightProgressBarBackground;
    private final ConstraintLayout rootView;
    public final ConstraintLayout starBar;

    private e0(ConstraintLayout constraintLayout, View view, b0 b0Var, MotionLayout motionLayout, View view2, View view3, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.acrossProgressBarBackground = view;
        this.includes = b0Var;
        this.innerContainer = motionLayout;
        this.leftProgressBarBackground = view2;
        this.rightProgressBarBackground = view3;
        this.starBar = constraintLayout2;
    }

    public static e0 a(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        int i = b40.f.across_progress_bar_background;
        View viewA4 = s9.b.a(view, i);
        if (viewA4 != null && (viewA = s9.b.a(view, (i = b40.f.includes))) != null) {
            b0 b0VarA = b0.a(viewA);
            i = b40.f.inner_container;
            MotionLayout motionLayoutA = s9.b.a(view, i);
            if (motionLayoutA != null && (viewA2 = s9.b.a(view, (i = b40.f.left_progress_bar_background))) != null && (viewA3 = s9.b.a(view, (i = b40.f.right_progress_bar_background))) != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new e0(constraintLayout, viewA4, b0VarA, motionLayoutA, viewA2, viewA3, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
