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
public final class VqFragmentConfirmationBinding implements a {
    public final TextView bullet1;
    public final LinearLayout bullet1Container;
    public final TextView bullet1Icon;
    public final TextView bullet2;
    public final LinearLayout bullet2Container;
    public final TextView bullet2Icon;
    public final ScrollView confirmationScrollview;
    public final VistaRadialLoader loader;
    public final FrameLayout loaderOverlay;
    public final RecyclerView queueList;
    private final ConstraintLayout rootView;
    public final Button viewLines;
    public final ConstraintLayout vqConfirmationContainer;
    public final LinearLayout vqConfirmationDetails;
    public final FrameLayout vqConfirmationDetailsContinue;
    public final LinearLayout vqConfirmationScrollContainer;
    public final TextView whatsNext;

    private VqFragmentConfirmationBinding(ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, TextView textView2, TextView textView3, LinearLayout linearLayout2, TextView textView4, ScrollView scrollView, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout, RecyclerView recyclerView, Button button, ConstraintLayout constraintLayout2, LinearLayout linearLayout3, FrameLayout frameLayout2, LinearLayout linearLayout4, TextView textView5) {
        this.rootView = constraintLayout;
        this.bullet1 = textView;
        this.bullet1Container = linearLayout;
        this.bullet1Icon = textView2;
        this.bullet2 = textView3;
        this.bullet2Container = linearLayout2;
        this.bullet2Icon = textView4;
        this.confirmationScrollview = scrollView;
        this.loader = vistaRadialLoader;
        this.loaderOverlay = frameLayout;
        this.queueList = recyclerView;
        this.viewLines = button;
        this.vqConfirmationContainer = constraintLayout2;
        this.vqConfirmationDetails = linearLayout3;
        this.vqConfirmationDetailsContinue = frameLayout2;
        this.vqConfirmationScrollContainer = linearLayout4;
        this.whatsNext = textView5;
    }

    public static VqFragmentConfirmationBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.bullet1;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.bullet1Container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.bullet1Icon;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.bullet2;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.bullet2Container;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.bullet2Icon;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.confirmationScrollview;
                                ScrollView scrollView = (ScrollView) b.a(view, i);
                                if (scrollView != null) {
                                    i = R.id.loader;
                                    VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) b.a(view, i);
                                    if (vistaRadialLoader != null) {
                                        i = R.id.loaderOverlay;
                                        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                                        if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.queueList))) != null) {
                                            i = R.id.viewLines;
                                            Button button = (Button) b.a(view, i);
                                            if (button != null) {
                                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                i = R.id.vq_confirmation_details;
                                                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.vq_confirmation_details_continue;
                                                    FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                                                    if (frameLayout2 != null) {
                                                        i = R.id.vq_confirmation_scroll_container;
                                                        LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                        if (linearLayout4 != null) {
                                                            i = R.id.whatsNext;
                                                            TextView textView5 = (TextView) b.a(view, i);
                                                            if (textView5 != null) {
                                                                return new VqFragmentConfirmationBinding(constraintLayout, textView, linearLayout, textView2, textView3, linearLayout2, textView4, scrollView, vistaRadialLoader, frameLayout, recyclerViewA, button, constraintLayout, linearLayout3, frameLayout2, linearLayout4, textView5);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqFragmentConfirmationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentConfirmationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_confirmation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
