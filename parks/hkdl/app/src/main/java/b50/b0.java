package b50;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b0 implements s9.a {
    public final LottieAnimationView lottieProgressStar;
    private final ConstraintLayout rootView;

    private b0(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView) {
        this.rootView = constraintLayout;
        this.lottieProgressStar = lottieAnimationView;
    }

    public static b0 a(View view) {
        int i = b40.f.lottie_progress_star;
        LottieAnimationView lottieAnimationViewA = s9.b.a(view, i);
        if (lottieAnimationViewA != null) {
            return new b0((ConstraintLayout) view, lottieAnimationViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
