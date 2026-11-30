package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.BadgeTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FragmentCarouselBinding implements ViewBinding {
    public final RecyclerView carouselPager;
    public final TextView carouselTextView;
    public final TextView iconShoppingCart;
    private final RelativeLayout rootView;
    public final View searchGradient;
    public final TextView searchTextView;
    public final View shoppingCartGradient;
    public final BadgeTextView shoppingCartUnreadNumber;
    public final RelativeLayout shoppingCartView;

    private FragmentCarouselBinding(RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2, View view, TextView textView3, View view2, BadgeTextView badgeTextView, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.carouselPager = recyclerView;
        this.carouselTextView = textView;
        this.iconShoppingCart = textView2;
        this.searchGradient = view;
        this.searchTextView = textView3;
        this.shoppingCartGradient = view2;
        this.shoppingCartUnreadNumber = badgeTextView;
        this.shoppingCartView = relativeLayout2;
    }

    public static FragmentCarouselBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.carousel_pager;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.carousel_text_view;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.icon_shopping_cart;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.search_gradient))) != null) {
                    i = R.id.search_text_view;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.shopping_cart_gradient))) != null) {
                        i = R.id.shopping_cart_unread_number;
                        BadgeTextView badgeTextView = (BadgeTextView) ViewBindings.findChildViewById(view, i);
                        if (badgeTextView != null) {
                            i = R.id.shoppingCartView;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                return new FragmentCarouselBinding((RelativeLayout) view, recyclerView, textView, textView2, viewFindChildViewById, textView3, viewFindChildViewById2, badgeTextView, relativeLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentCarouselBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_carousel, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
