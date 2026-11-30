package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class t implements z9.a {
    public final RelativeLayout addressContainer;
    public final TextView addressFirstLine;
    public final RadioButton addressRadioButton;
    public final TextView addressSecondLine;
    public final ImageView addressSelectEditCarrot;
    private final RelativeLayout rootView;

    private t(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, RadioButton radioButton, TextView textView2, ImageView imageView) {
        this.rootView = relativeLayout;
        this.addressContainer = relativeLayout2;
        this.addressFirstLine = textView;
        this.addressRadioButton = radioButton;
        this.addressSecondLine = textView2;
        this.addressSelectEditCarrot = imageView;
    }

    public static t a(View view) {
        int i = com.disney.wdpro.f.addressContainer;
        RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
        if (relativeLayout != null) {
            i = com.disney.wdpro.f.addressFirstLine;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = com.disney.wdpro.f.addressRadioButton;
                RadioButton radioButton = (RadioButton) z9.b.a(view, i);
                if (radioButton != null) {
                    i = com.disney.wdpro.f.addressSecondLine;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null) {
                        i = com.disney.wdpro.f.addressSelectEditCarrot;
                        ImageView imageView = (ImageView) z9.b.a(view, i);
                        if (imageView != null) {
                            return new t((RelativeLayout) view, relativeLayout, textView, radioButton, textView2, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static t c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static t d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.item_address, viewGroup, false);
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
