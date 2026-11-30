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
public final class k implements s9.a {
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
        int i = pm.f.addNewAddressButton;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null) {
            i = pm.f.addNewAddressText;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null && (recyclerViewA = s9.b.a(view, (i = pm.f.addressRecyclerView))) != null) {
                i = pm.f.plusIcon;
                ImageView imageView = (ImageView) s9.b.a(view, i);
                if (imageView != null) {
                    i = pm.f.selectAddressButton;
                    Button button = (Button) s9.b.a(view, i);
                    if (button != null) {
                        return new k((LinearLayout) view, linearLayout, textView, recyclerViewA, imageView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static k c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(pm.h.fragment_address_list_compact, viewGroup, false);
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
