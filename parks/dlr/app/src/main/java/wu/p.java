package wu;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class p implements z9.a {
    public final TextView estimatedTimeTv;
    public final LottieAnimationView loaderUpdateLottie;
    public final TextView mbPlusUpdateTitleTv;
    public final TextView mbpIdTv;
    public final TextView mbpReleaseNotesTv;
    public final MAAssetView mbpUpdateFailedAssetView;
    public final LottieAnimationView mbpUpdateLottieView;
    private final ConstraintLayout rootView;
    public final TextView updateStepTv;

    private p(ConstraintLayout constraintLayout, TextView textView, LottieAnimationView lottieAnimationView, TextView textView2, TextView textView3, TextView textView4, MAAssetView mAAssetView, LottieAnimationView lottieAnimationView2, TextView textView5) {
        this.rootView = constraintLayout;
        this.estimatedTimeTv = textView;
        this.loaderUpdateLottie = lottieAnimationView;
        this.mbPlusUpdateTitleTv = textView2;
        this.mbpIdTv = textView3;
        this.mbpReleaseNotesTv = textView4;
        this.mbpUpdateFailedAssetView = mAAssetView;
        this.mbpUpdateLottieView = lottieAnimationView2;
        this.updateStepTv = textView5;
    }

    public static p a(View view) {
        LottieAnimationView lottieAnimationViewA;
        MAAssetView mAAssetViewA;
        LottieAnimationView lottieAnimationViewA2;
        int i = gu.l.estimatedTimeTv;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null && (lottieAnimationViewA = z9.b.a(view, (i = gu.l.loaderUpdateLottie))) != null) {
            i = gu.l.mbPlusUpdateTitleTv;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = gu.l.mbpIdTv;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    i = gu.l.mbpReleaseNotesTv;
                    TextView textView4 = (TextView) z9.b.a(view, i);
                    if (textView4 != null && (mAAssetViewA = z9.b.a(view, (i = gu.l.mbpUpdateFailedAssetView))) != null && (lottieAnimationViewA2 = z9.b.a(view, (i = gu.l.mbpUpdateLottieView))) != null) {
                        i = gu.l.updateStepTv;
                        TextView textView5 = (TextView) z9.b.a(view, i);
                        if (textView5 != null) {
                            return new p((ConstraintLayout) view, textView, lottieAnimationViewA, textView2, textView3, textView4, mAAssetViewA, lottieAnimationViewA2, textView5);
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
