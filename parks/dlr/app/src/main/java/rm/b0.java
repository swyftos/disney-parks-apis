package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b0 implements z9.a {
    public final TextView addNewAddressText;
    public final LinearLayout addNewCardButton;
    public final ImageView plusIcon;
    private final LinearLayout rootView;

    private b0(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ImageView imageView) {
        this.rootView = linearLayout;
        this.addNewAddressText = textView;
        this.addNewCardButton = linearLayout2;
        this.plusIcon = imageView;
    }

    public static b0 a(View view) {
        int i = com.disney.wdpro.f.addNewAddressText;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = com.disney.wdpro.f.plusIcon;
            ImageView imageView = (ImageView) z9.b.a(view, i2);
            if (imageView != null) {
                return new b0(linearLayout, textView, linearLayout, imageView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static b0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static b0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_wallet_footer_button, viewGroup, false);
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
