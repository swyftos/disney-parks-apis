package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e0 implements z9.a {
    public final FrameLayout activityWalletUiFrameLayout;
    public final Loader loadingWalletSpinner;
    private final RelativeLayout rootView;

    private e0(RelativeLayout relativeLayout, FrameLayout frameLayout, Loader loader) {
        this.rootView = relativeLayout;
        this.activityWalletUiFrameLayout = frameLayout;
        this.loadingWalletSpinner = loader;
    }

    public static e0 a(View view) {
        Loader loaderA;
        int i = com.disney.wdpro.f.activity_wallet_ui_frame_layout;
        FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
        if (frameLayout == null || (loaderA = z9.b.a(view, (i = com.disney.wdpro.f.loadingWalletSpinner))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new e0((RelativeLayout) view, frameLayout, loaderA);
    }

    public static e0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static e0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.wallet_merge_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
