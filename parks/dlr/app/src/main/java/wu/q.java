package wu;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class q implements z9.a {
    public final TextView assignGuestBandID;
    public final MAAssetView backgroundAssetView;
    public final FrameLayout backgroundContainer;
    public final View bottomOfBackgroundContainer;
    public final MAAssetView magicBandPlusAssetView;
    private final ConstraintLayout rootView;

    private q(ConstraintLayout constraintLayout, TextView textView, MAAssetView mAAssetView, FrameLayout frameLayout, View view, MAAssetView mAAssetView2) {
        this.rootView = constraintLayout;
        this.assignGuestBandID = textView;
        this.backgroundAssetView = mAAssetView;
        this.backgroundContainer = frameLayout;
        this.bottomOfBackgroundContainer = view;
        this.magicBandPlusAssetView = mAAssetView2;
    }

    public static q a(View view) {
        MAAssetView mAAssetViewA;
        View viewA;
        MAAssetView mAAssetViewA2;
        int i = gu.l.assignGuestBandID;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null && (mAAssetViewA = z9.b.a(view, (i = gu.l.backgroundAssetView))) != null) {
            i = gu.l.backgroundContainer;
            FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
            if (frameLayout != null && (viewA = z9.b.a(view, (i = gu.l.bottomOfBackgroundContainer))) != null && (mAAssetViewA2 = z9.b.a(view, (i = gu.l.magicBandPlusAssetView))) != null) {
                return new q((ConstraintLayout) view, textView, mAAssetViewA, frameLayout, viewA, mAAssetViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
