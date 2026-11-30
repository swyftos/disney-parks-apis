package com.disney.wdpro.zootopia_ui_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.mailbox.component.ZootopiaMailboxNavigationTabComponent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaActivityMailboxListBinding implements ViewBinding {
    public final View backView;
    public final ZootopiaMailboxNavigationTabComponent cpCouponTab;
    public final ZootopiaMailboxNavigationTabComponent cpMailTab;
    public final AppCompatImageView ivBack;
    public final ImageView ivBackground;
    public final LinearLayout llNavigationTabContainer;
    private final ConstraintLayout rootView;
    public final ViewPager2 vpCategoryContainer;

    private ZootopiaActivityMailboxListBinding(ConstraintLayout constraintLayout, View view, ZootopiaMailboxNavigationTabComponent zootopiaMailboxNavigationTabComponent, ZootopiaMailboxNavigationTabComponent zootopiaMailboxNavigationTabComponent2, AppCompatImageView appCompatImageView, ImageView imageView, LinearLayout linearLayout, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.backView = view;
        this.cpCouponTab = zootopiaMailboxNavigationTabComponent;
        this.cpMailTab = zootopiaMailboxNavigationTabComponent2;
        this.ivBack = appCompatImageView;
        this.ivBackground = imageView;
        this.llNavigationTabContainer = linearLayout;
        this.vpCategoryContainer = viewPager2;
    }

    public static ZootopiaActivityMailboxListBinding bind(View view) {
        int i = R.id.backView;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.cpCouponTab;
            ZootopiaMailboxNavigationTabComponent zootopiaMailboxNavigationTabComponent = (ZootopiaMailboxNavigationTabComponent) ViewBindings.findChildViewById(view, i);
            if (zootopiaMailboxNavigationTabComponent != null) {
                i = R.id.cpMailTab;
                ZootopiaMailboxNavigationTabComponent zootopiaMailboxNavigationTabComponent2 = (ZootopiaMailboxNavigationTabComponent) ViewBindings.findChildViewById(view, i);
                if (zootopiaMailboxNavigationTabComponent2 != null) {
                    i = R.id.ivBack;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null) {
                        i = R.id.ivBackground;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.llNavigationTabContainer;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.vpCategoryContainer;
                                ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                                if (viewPager2 != null) {
                                    return new ZootopiaActivityMailboxListBinding((ConstraintLayout) view, viewFindChildViewById, zootopiaMailboxNavigationTabComponent, zootopiaMailboxNavigationTabComponent2, appCompatImageView, imageView, linearLayout, viewPager2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ZootopiaActivityMailboxListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ZootopiaActivityMailboxListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.zootopia_activity_mailbox_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
