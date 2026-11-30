package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t implements s9.a {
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
        int i = pm.f.addressContainer;
        RelativeLayout relativeLayout = (RelativeLayout) s9.b.a(view, i);
        if (relativeLayout != null) {
            i = pm.f.addressFirstLine;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = pm.f.addressRadioButton;
                RadioButton radioButton = (RadioButton) s9.b.a(view, i);
                if (radioButton != null) {
                    i = pm.f.addressSecondLine;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = pm.f.addressSelectEditCarrot;
                        ImageView imageView = (ImageView) s9.b.a(view, i);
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
        View viewInflate = layoutInflater.inflate(pm.h.item_address, viewGroup, false);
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
