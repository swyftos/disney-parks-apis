package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements z9.a {
    public final LinearLayout creditCardReviewContainer;
    public final RelativeLayout creditCardReviewLayout;
    public final ImageButton creditCardReviewSlideRightButton;
    public final Loader loadingCardSpinner;
    public final TextView paymentSectionTitle;
    private final LinearLayout rootView;

    private q(LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, ImageButton imageButton, Loader loader, TextView textView) {
        this.rootView = linearLayout;
        this.creditCardReviewContainer = linearLayout2;
        this.creditCardReviewLayout = relativeLayout;
        this.creditCardReviewSlideRightButton = imageButton;
        this.loadingCardSpinner = loader;
        this.paymentSectionTitle = textView;
    }

    public static q a(View view) {
        Loader loaderA;
        int i = com.disney.wdpro.f.creditCardReviewContainer;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = com.disney.wdpro.f.creditCardReviewLayout;
            RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
            if (relativeLayout != null) {
                i = com.disney.wdpro.f.creditCardReviewSlideRightButton;
                ImageButton imageButton = (ImageButton) z9.b.a(view, i);
                if (imageButton != null && (loaderA = z9.b.a(view, (i = com.disney.wdpro.f.loadingCardSpinner))) != null) {
                    i = com.disney.wdpro.f.paymentSectionTitle;
                    TextView textView = (TextView) z9.b.a(view, i);
                    if (textView != null) {
                        return new q((LinearLayout) view, linearLayout, relativeLayout, imageButton, loaderA, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static q c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_payment_shop_disney, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
