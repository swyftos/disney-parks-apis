package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class s implements z9.a {
    public final LinearLayout graySpace;
    private final LinearLayout rootView;
    public final Button selectCardButton;
    public final LinearLayout walletFragmentLayout;
    public final ImageView walletLogo;
    public final ImageView walletPartialFailureIndicator;
    public final TextView walletPartialFailureLabel;
    public final LinearLayout walletPartialFailureLayout;
    public final RecyclerView walletRecyclerView;
    public final TextView walletReloadConfirmLabel;
    public final LinearLayout walletReloadIndicator;
    public final TextView walletSelectionLabel;

    private s(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, LinearLayout linearLayout3, ImageView imageView, ImageView imageView2, TextView textView, LinearLayout linearLayout4, RecyclerView recyclerView, TextView textView2, LinearLayout linearLayout5, TextView textView3) {
        this.rootView = linearLayout;
        this.graySpace = linearLayout2;
        this.selectCardButton = button;
        this.walletFragmentLayout = linearLayout3;
        this.walletLogo = imageView;
        this.walletPartialFailureIndicator = imageView2;
        this.walletPartialFailureLabel = textView;
        this.walletPartialFailureLayout = linearLayout4;
        this.walletRecyclerView = recyclerView;
        this.walletReloadConfirmLabel = textView2;
        this.walletReloadIndicator = linearLayout5;
        this.walletSelectionLabel = textView3;
    }

    public static s a(View view) {
        RecyclerView recyclerViewA;
        int i = com.disney.wdpro.f.graySpace;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = com.disney.wdpro.f.selectCardButton;
            Button button = (Button) z9.b.a(view, i);
            if (button != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                i = com.disney.wdpro.f.walletLogo;
                ImageView imageView = (ImageView) z9.b.a(view, i);
                if (imageView != null) {
                    i = com.disney.wdpro.f.walletPartialFailureIndicator;
                    ImageView imageView2 = (ImageView) z9.b.a(view, i);
                    if (imageView2 != null) {
                        i = com.disney.wdpro.f.walletPartialFailureLabel;
                        TextView textView = (TextView) z9.b.a(view, i);
                        if (textView != null) {
                            i = com.disney.wdpro.f.walletPartialFailureLayout;
                            LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                            if (linearLayout3 != null && (recyclerViewA = z9.b.a(view, (i = com.disney.wdpro.f.walletRecyclerView))) != null) {
                                i = com.disney.wdpro.f.walletReloadConfirmLabel;
                                TextView textView2 = (TextView) z9.b.a(view, i);
                                if (textView2 != null) {
                                    i = com.disney.wdpro.f.walletReloadIndicator;
                                    LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                    if (linearLayout4 != null) {
                                        i = com.disney.wdpro.f.walletSelectionLabel;
                                        TextView textView3 = (TextView) z9.b.a(view, i);
                                        if (textView3 != null) {
                                            return new s(linearLayout2, linearLayout, button, linearLayout2, imageView, imageView2, textView, linearLayout3, recyclerViewA, textView2, linearLayout4, textView3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static s c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_wallet_display_layout, viewGroup, false);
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
