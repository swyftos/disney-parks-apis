package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements z9.a {
    public final RelativeLayout addPaymentBtnLayout;
    public final Button addPaymentButton;
    public final TextView amountRemainingToPayMessage;
    public final LinearLayout creditCardContainer;
    public final Button reviewOrderBtn;
    private final LinearLayout rootView;
    public final ImageView walletLogo;

    private n(LinearLayout linearLayout, RelativeLayout relativeLayout, Button button, TextView textView, LinearLayout linearLayout2, Button button2, ImageView imageView) {
        this.rootView = linearLayout;
        this.addPaymentBtnLayout = relativeLayout;
        this.addPaymentButton = button;
        this.amountRemainingToPayMessage = textView;
        this.creditCardContainer = linearLayout2;
        this.reviewOrderBtn = button2;
        this.walletLogo = imageView;
    }

    public static n a(View view) {
        int i = com.disney.wdpro.f.addPaymentBtnLayout;
        RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
        if (relativeLayout != null) {
            i = com.disney.wdpro.f.addPaymentButton;
            Button button = (Button) z9.b.a(view, i);
            if (button != null) {
                i = com.disney.wdpro.f.amountRemainingToPayMessage;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    i = com.disney.wdpro.f.creditCardContainer;
                    LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                    if (linearLayout != null) {
                        i = com.disney.wdpro.f.reviewOrderBtn;
                        Button button2 = (Button) z9.b.a(view, i);
                        if (button2 != null) {
                            i = com.disney.wdpro.f.walletLogo;
                            ImageView imageView = (ImageView) z9.b.a(view, i);
                            if (imageView != null) {
                                return new n((LinearLayout) view, relativeLayout, button, textView, linearLayout, button2, imageView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static n c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_payment_details, viewGroup, false);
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
