package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqFragmentRedeemBinding implements a {
    public final Button doneButton;
    public final LinearLayout doneContainer;
    public final LinearLayout errorContainer;
    public final TextView errorDetail;
    public final TextView errorTitle;
    public final VistaRadialLoader loader;
    public final FrameLayout loaderOverlay;
    public final ConstraintLayout redeemContainer;
    private final ConstraintLayout rootView;
    public final ScrollView scroller;
    public final ConstraintLayout ticketContainer;
    public final TextView ticketCountIndicator;
    public final RecyclerView ticketRecycler;

    private VqFragmentRedeemBinding(ConstraintLayout constraintLayout, Button button, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout, ConstraintLayout constraintLayout2, ScrollView scrollView, ConstraintLayout constraintLayout3, TextView textView3, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.doneButton = button;
        this.doneContainer = linearLayout;
        this.errorContainer = linearLayout2;
        this.errorDetail = textView;
        this.errorTitle = textView2;
        this.loader = vistaRadialLoader;
        this.loaderOverlay = frameLayout;
        this.redeemContainer = constraintLayout2;
        this.scroller = scrollView;
        this.ticketContainer = constraintLayout3;
        this.ticketCountIndicator = textView3;
        this.ticketRecycler = recyclerView;
    }

    public static VqFragmentRedeemBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        RecyclerView recyclerViewA;
        int i = R.id.doneButton;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.doneContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.errorContainer;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null) {
                    i = R.id.errorDetail;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.errorTitle;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.loader;
                            VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) b.a(view, i);
                            if (vistaRadialLoader != null) {
                                i = R.id.loaderOverlay;
                                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                                if (frameLayout != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    i = R.id.scroller;
                                    ScrollView scrollView = (ScrollView) b.a(view, i);
                                    if (scrollView != null && (constraintLayoutA = b.a(view, (i = R.id.ticketContainer))) != null) {
                                        i = R.id.ticketCountIndicator;
                                        TextView textView3 = (TextView) b.a(view, i);
                                        if (textView3 != null && (recyclerViewA = b.a(view, (i = R.id.ticketRecycler))) != null) {
                                            return new VqFragmentRedeemBinding(constraintLayout, button, linearLayout, linearLayout2, textView, textView2, vistaRadialLoader, frameLayout, constraintLayout, scrollView, constraintLayoutA, textView3, recyclerViewA);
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

    public static VqFragmentRedeemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentRedeemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_redeem, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
