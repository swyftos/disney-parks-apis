package b50;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class c0 implements s9.a {
    public final LottieAnimationView animationView;
    public final e0 includes;
    private final ConstraintLayout rootView;

    private c0(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, e0 e0Var) {
        this.rootView = constraintLayout;
        this.animationView = lottieAnimationView;
        this.includes = e0Var;
    }

    public static c0 a(View view) {
        View viewA;
        int i = b40.f.animation_view;
        LottieAnimationView lottieAnimationViewA = s9.b.a(view, i);
        if (lottieAnimationViewA == null || (viewA = s9.b.a(view, (i = b40.f.includes))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new c0((ConstraintLayout) view, lottieAnimationViewA, e0.a(viewA));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
