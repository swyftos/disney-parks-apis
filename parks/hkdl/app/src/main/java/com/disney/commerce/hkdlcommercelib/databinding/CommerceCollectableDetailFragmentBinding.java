package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceCollectableDetailFragmentBinding implements a {
    public final ConstraintLayout bottomSheetContainer;
    public final View bottomSpace;
    public final HyperionButton buttonBottom;
    public final HyperionButton buttonPlay;
    public final CardView cardViewBadge;
    public final ImageView imageViewBack;
    public final ImageView imageViewBackground;
    public final ConstraintLayout layoutBadge;
    public final LinearLayout layoutBadgeHeader;
    public final ConstraintLayout layoutBottom;
    public final LinearLayout layoutHeader;
    public final RecyclerView recyclerViewBadge;
    public final SwipeRefreshLayout refresher;
    private final ConstraintLayout rootView;
    public final NestedScrollView scrollViewMain;
    public final TextView textViewCompletion;
    public final TextView textViewDesc;
    public final TextView textViewMemories;
    public final TextView textViewPercentage;
    public final TextView textViewTitle;
    public final HKDLToolbar toolBar;
    public final View topSpace;

    private CommerceCollectableDetailFragmentBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, HyperionButton hyperionButton, HyperionButton hyperionButton2, CardView cardView, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, ConstraintLayout constraintLayout4, LinearLayout linearLayout2, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, NestedScrollView nestedScrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, HKDLToolbar hKDLToolbar, View view2) {
        this.rootView = constraintLayout;
        this.bottomSheetContainer = constraintLayout2;
        this.bottomSpace = view;
        this.buttonBottom = hyperionButton;
        this.buttonPlay = hyperionButton2;
        this.cardViewBadge = cardView;
        this.imageViewBack = imageView;
        this.imageViewBackground = imageView2;
        this.layoutBadge = constraintLayout3;
        this.layoutBadgeHeader = linearLayout;
        this.layoutBottom = constraintLayout4;
        this.layoutHeader = linearLayout2;
        this.recyclerViewBadge = recyclerView;
        this.refresher = swipeRefreshLayout;
        this.scrollViewMain = nestedScrollView;
        this.textViewCompletion = textView;
        this.textViewDesc = textView2;
        this.textViewMemories = textView3;
        this.textViewPercentage = textView4;
        this.textViewTitle = textView5;
        this.toolBar = hKDLToolbar;
        this.topSpace = view2;
    }

    public static CommerceCollectableDetailFragmentBinding bind(View view) {
        View viewA;
        HyperionButton hyperionButtonA;
        HyperionButton hyperionButtonA2;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        RecyclerView recyclerViewA;
        SwipeRefreshLayout swipeRefreshLayoutA;
        NestedScrollView nestedScrollViewA;
        View viewA2;
        int i = R.id.bottomSheetContainer;
        ConstraintLayout constraintLayoutA3 = b.a(view, i);
        if (constraintLayoutA3 != null && (viewA = b.a(view, (i = R.id.bottomSpace))) != null && (hyperionButtonA = b.a(view, (i = R.id.buttonBottom))) != null && (hyperionButtonA2 = b.a(view, (i = R.id.buttonPlay))) != null && (cardViewA = b.a(view, (i = R.id.cardViewBadge))) != null) {
            i = R.id.imageViewBack;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.imageViewBackground;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null && (constraintLayoutA = b.a(view, (i = R.id.layoutBadge))) != null) {
                    i = R.id.layoutBadgeHeader;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null && (constraintLayoutA2 = b.a(view, (i = R.id.layoutBottom))) != null) {
                        i = R.id.layoutHeader;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null && (recyclerViewA = b.a(view, (i = R.id.recyclerViewBadge))) != null && (swipeRefreshLayoutA = b.a(view, (i = R.id.refresher))) != null && (nestedScrollViewA = b.a(view, (i = R.id.scrollViewMain))) != null) {
                            i = R.id.textViewCompletion;
                            TextView textView = (TextView) b.a(view, i);
                            if (textView != null) {
                                i = R.id.textViewDesc;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    i = R.id.textViewMemories;
                                    TextView textView3 = (TextView) b.a(view, i);
                                    if (textView3 != null) {
                                        i = R.id.textViewPercentage;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            i = R.id.textViewTitle;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                i = R.id.toolBar;
                                                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                                                if (hKDLToolbar != null && (viewA2 = b.a(view, (i = R.id.topSpace))) != null) {
                                                    return new CommerceCollectableDetailFragmentBinding((ConstraintLayout) view, constraintLayoutA3, viewA, hyperionButtonA, hyperionButtonA2, cardViewA, imageView, imageView2, constraintLayoutA, linearLayout, constraintLayoutA2, linearLayout2, recyclerViewA, swipeRefreshLayoutA, nestedScrollViewA, textView, textView2, textView3, textView4, textView5, hKDLToolbar, viewA2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceCollectableDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceCollectableDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_collectable_detail_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
