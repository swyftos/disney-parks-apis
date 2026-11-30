package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceOnePlatformListFragmentBinding implements a {
    public final LinearLayout contentView;
    public final View emptyView;
    public final FrameLayout frame;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final CommerceOnePlatformListTabSectionBinding stickyTabSection;
    public final HKDLToolbar toolBar;
    public final HyperionButton viewBasketButton;
    public final ImageView viewBasketIcon;
    public final FrameLayout viewBasketIconContainer;
    public final TextView viewBasketIconRedDot;
    public final View viewBasketSeparator;
    public final LinearLayout viewContainer;

    private CommerceOnePlatformListFragmentBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, View view, FrameLayout frameLayout, RecyclerView recyclerView, CommerceOnePlatformListTabSectionBinding commerceOnePlatformListTabSectionBinding, HKDLToolbar hKDLToolbar, HyperionButton hyperionButton, ImageView imageView, FrameLayout frameLayout2, TextView textView, View view2, LinearLayout linearLayout2) {
        this.rootView = constraintLayout;
        this.contentView = linearLayout;
        this.emptyView = view;
        this.frame = frameLayout;
        this.recyclerView = recyclerView;
        this.stickyTabSection = commerceOnePlatformListTabSectionBinding;
        this.toolBar = hKDLToolbar;
        this.viewBasketButton = hyperionButton;
        this.viewBasketIcon = imageView;
        this.viewBasketIconContainer = frameLayout2;
        this.viewBasketIconRedDot = textView;
        this.viewBasketSeparator = view2;
        this.viewContainer = linearLayout2;
    }

    public static CommerceOnePlatformListFragmentBinding bind(View view) {
        View viewA;
        RecyclerView recyclerViewA;
        View viewA2;
        HyperionButton hyperionButtonA;
        View viewA3;
        int i = R.id.contentView;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (viewA = b.a(view, (i = R.id.emptyView))) != null) {
            i = R.id.frame;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null && (viewA2 = b.a(view, (i = R.id.stickyTabSection))) != null) {
                CommerceOnePlatformListTabSectionBinding commerceOnePlatformListTabSectionBindingBind = CommerceOnePlatformListTabSectionBinding.bind(viewA2);
                i = R.id.toolBar;
                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                if (hKDLToolbar != null && (hyperionButtonA = b.a(view, (i = R.id.viewBasketButton))) != null) {
                    i = R.id.viewBasketIcon;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        i = R.id.viewBasketIconContainer;
                        FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                        if (frameLayout2 != null) {
                            i = R.id.viewBasketIconRedDot;
                            TextView textView = (TextView) b.a(view, i);
                            if (textView != null && (viewA3 = b.a(view, (i = R.id.viewBasketSeparator))) != null) {
                                i = R.id.viewContainer;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                if (linearLayout2 != null) {
                                    return new CommerceOnePlatformListFragmentBinding((ConstraintLayout) view, linearLayout, viewA, frameLayout, recyclerViewA, commerceOnePlatformListTabSectionBindingBind, hKDLToolbar, hyperionButtonA, imageView, frameLayout2, textView, viewA3, linearLayout2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceOnePlatformListFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceOnePlatformListFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_one_platform_list_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
