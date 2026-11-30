package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.BadgeTextView;
import com.pnikosis.materialishprogress.ProgressWheel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DashboardSlidingHeaderBinding implements ViewBinding {
    public final TextView iconShoppingCart;
    public final ImageView imgAvatar;
    public final FrameLayout imgAvatarContainer;
    public final ImageView imgAvatarDynamicBackground;
    public final ProgressWheel imgAvatarSpinner;
    private final FrameLayout rootView;
    public final BadgeTextView shoppingCartUnreadNumber;
    public final RelativeLayout shoppingCartView;
    public final FrameLayout slidingLayoutHeader;

    private DashboardSlidingHeaderBinding(FrameLayout frameLayout, TextView textView, ImageView imageView, FrameLayout frameLayout2, ImageView imageView2, ProgressWheel progressWheel, BadgeTextView badgeTextView, RelativeLayout relativeLayout, FrameLayout frameLayout3) {
        this.rootView = frameLayout;
        this.iconShoppingCart = textView;
        this.imgAvatar = imageView;
        this.imgAvatarContainer = frameLayout2;
        this.imgAvatarDynamicBackground = imageView2;
        this.imgAvatarSpinner = progressWheel;
        this.shoppingCartUnreadNumber = badgeTextView;
        this.shoppingCartView = relativeLayout;
        this.slidingLayoutHeader = frameLayout3;
    }

    public static DashboardSlidingHeaderBinding bind(View view) {
        int i = R.id.icon_shopping_cart;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.img_avatar;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.img_avatar_container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.img_avatar_dynamic_background;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.img_avatar_spinner;
                        ProgressWheel progressWheel = (ProgressWheel) ViewBindings.findChildViewById(view, i);
                        if (progressWheel != null) {
                            i = R.id.shopping_cart_unread_number;
                            BadgeTextView badgeTextView = (BadgeTextView) ViewBindings.findChildViewById(view, i);
                            if (badgeTextView != null) {
                                i = R.id.shoppingCartView;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                if (relativeLayout != null) {
                                    FrameLayout frameLayout2 = (FrameLayout) view;
                                    return new DashboardSlidingHeaderBinding(frameLayout2, textView, imageView, frameLayout, imageView2, progressWheel, badgeTextView, relativeLayout, frameLayout2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DashboardSlidingHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DashboardSlidingHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dashboard_sliding_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
