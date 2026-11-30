package wu;

import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class o implements z9.a {
    public final MAAssetView generalErrorAssetView;
    public final TextView productDidNotLoadTv;
    private final View rootView;

    private o(View view, MAAssetView mAAssetView, TextView textView) {
        this.rootView = view;
        this.generalErrorAssetView = mAAssetView;
        this.productDidNotLoadTv = textView;
    }

    public static o a(View view) {
        int i = gu.l.generalErrorAssetView;
        MAAssetView mAAssetViewA = z9.b.a(view, i);
        if (mAAssetViewA != null) {
            i = gu.l.productDidNotLoadTv;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                return new o(view, mAAssetViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public View getRoot() {
        return this.rootView;
    }
}
