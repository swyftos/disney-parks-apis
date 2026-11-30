package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s implements s9.a {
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
        int i = pm.f.graySpace;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null) {
            i = pm.f.selectCardButton;
            Button button = (Button) s9.b.a(view, i);
            if (button != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                i = pm.f.walletLogo;
                ImageView imageView = (ImageView) s9.b.a(view, i);
                if (imageView != null) {
                    i = pm.f.walletPartialFailureIndicator;
                    ImageView imageView2 = (ImageView) s9.b.a(view, i);
                    if (imageView2 != null) {
                        i = pm.f.walletPartialFailureLabel;
                        TextView textView = (TextView) s9.b.a(view, i);
                        if (textView != null) {
                            i = pm.f.walletPartialFailureLayout;
                            LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                            if (linearLayout3 != null && (recyclerViewA = s9.b.a(view, (i = pm.f.walletRecyclerView))) != null) {
                                i = pm.f.walletReloadConfirmLabel;
                                TextView textView2 = (TextView) s9.b.a(view, i);
                                if (textView2 != null) {
                                    i = pm.f.walletReloadIndicator;
                                    LinearLayout linearLayout4 = (LinearLayout) s9.b.a(view, i);
                                    if (linearLayout4 != null) {
                                        i = pm.f.walletSelectionLabel;
                                        TextView textView3 = (TextView) s9.b.a(view, i);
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
        View viewInflate = layoutInflater.inflate(pm.h.fragment_wallet_display_layout, viewGroup, false);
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
