package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineProductCustomizationsHeaderItemBinding implements a {
    public final OppDineIncludeViewDividerBinding customizationHeaderBottomDivider;
    public final ImageView expandableViewArrow;
    public final TextView productCustomizationHeader;
    private final LinearLayout rootView;

    private OppDineProductCustomizationsHeaderItemBinding(LinearLayout linearLayout, OppDineIncludeViewDividerBinding oppDineIncludeViewDividerBinding, ImageView imageView, TextView textView) {
        this.rootView = linearLayout;
        this.customizationHeaderBottomDivider = oppDineIncludeViewDividerBinding;
        this.expandableViewArrow = imageView;
        this.productCustomizationHeader = textView;
    }

    public static OppDineProductCustomizationsHeaderItemBinding bind(View view) {
        int i = R.id.customization_header_bottom_divider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            OppDineIncludeViewDividerBinding oppDineIncludeViewDividerBindingBind = OppDineIncludeViewDividerBinding.bind(viewA);
            int i2 = R.id.expandable_view_arrow;
            ImageView imageView = (ImageView) b.a(view, i2);
            if (imageView != null) {
                i2 = R.id.product_customization_header;
                TextView textView = (TextView) b.a(view, i2);
                if (textView != null) {
                    return new OppDineProductCustomizationsHeaderItemBinding((LinearLayout) view, oppDineIncludeViewDividerBindingBind, imageView, textView);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineProductCustomizationsHeaderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineProductCustomizationsHeaderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_product_customizations_header_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
