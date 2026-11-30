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
public final class k implements z9.a {
    public final LinearLayout addNewAddressButton;
    public final TextView addNewAddressText;
    public final RecyclerView addressRecyclerView;
    public final ImageView plusIcon;
    private final LinearLayout rootView;
    public final Button selectAddressButton;

    private k(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, RecyclerView recyclerView, ImageView imageView, Button button) {
        this.rootView = linearLayout;
        this.addNewAddressButton = linearLayout2;
        this.addNewAddressText = textView;
        this.addressRecyclerView = recyclerView;
        this.plusIcon = imageView;
        this.selectAddressButton = button;
    }

    public static k a(View view) {
        RecyclerView recyclerViewA;
        int i = com.disney.wdpro.f.addNewAddressButton;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = com.disney.wdpro.f.addNewAddressText;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (recyclerViewA = z9.b.a(view, (i = com.disney.wdpro.f.addressRecyclerView))) != null) {
                i = com.disney.wdpro.f.plusIcon;
                ImageView imageView = (ImageView) z9.b.a(view, i);
                if (imageView != null) {
                    i = com.disney.wdpro.f.selectAddressButton;
                    Button button = (Button) z9.b.a(view, i);
                    if (button != null) {
                        return new k((LinearLayout) view, linearLayout, textView, recyclerViewA, imageView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static k c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_address_list_compact, viewGroup, false);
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
