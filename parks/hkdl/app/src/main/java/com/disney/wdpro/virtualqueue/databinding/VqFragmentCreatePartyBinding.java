package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqFragmentCreatePartyBinding implements a {
    public final Button continueButton;
    public final FrameLayout continueButtonWrapper;
    public final RecyclerView itemList;
    public final LinearLayout launchingContainer;
    public final VistaRadialLoader launchingLoader;
    public final TextView launchingMessage;
    public final PtrDisneyContainer pullToRefreshContainer;
    public final Button refreshButton;
    public final TextView refreshMessage;
    public final LinearLayout reviewDetailsScrollContainer;
    public final NestedScrollView reviewDetailsScrollview;
    private final ConstraintLayout rootView;
    public final LinearLayout totalGuestsWarningContainer;
    public final TextView totalGuestsWarningIcon;
    public final TextView totalGuestsWarningText;
    public final ConstraintLayout updateScreenContainer;
    public final TextView updateScreenWarningIcon;
    public final TextView updateScreenWarningText;
    public final TextView updateScreenWarningTitle;
    public final ConstraintLayout vqCreatePartyContainer;

    private VqFragmentCreatePartyBinding(ConstraintLayout constraintLayout, Button button, FrameLayout frameLayout, RecyclerView recyclerView, LinearLayout linearLayout, VistaRadialLoader vistaRadialLoader, TextView textView, PtrDisneyContainer ptrDisneyContainer, Button button2, TextView textView2, LinearLayout linearLayout2, NestedScrollView nestedScrollView, LinearLayout linearLayout3, TextView textView3, TextView textView4, ConstraintLayout constraintLayout2, TextView textView5, TextView textView6, TextView textView7, ConstraintLayout constraintLayout3) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.continueButtonWrapper = frameLayout;
        this.itemList = recyclerView;
        this.launchingContainer = linearLayout;
        this.launchingLoader = vistaRadialLoader;
        this.launchingMessage = textView;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.refreshButton = button2;
        this.refreshMessage = textView2;
        this.reviewDetailsScrollContainer = linearLayout2;
        this.reviewDetailsScrollview = nestedScrollView;
        this.totalGuestsWarningContainer = linearLayout3;
        this.totalGuestsWarningIcon = textView3;
        this.totalGuestsWarningText = textView4;
        this.updateScreenContainer = constraintLayout2;
        this.updateScreenWarningIcon = textView5;
        this.updateScreenWarningText = textView6;
        this.updateScreenWarningTitle = textView7;
        this.vqCreatePartyContainer = constraintLayout3;
    }

    public static VqFragmentCreatePartyBinding bind(View view) {
        RecyclerView recyclerViewA;
        NestedScrollView nestedScrollViewA;
        ConstraintLayout constraintLayoutA;
        int i = R.id.continueButton;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.continueButtonWrapper;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.itemList))) != null) {
                i = R.id.launchingContainer;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.launchingLoader;
                    VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) b.a(view, i);
                    if (vistaRadialLoader != null) {
                        i = R.id.launchingMessage;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.pullToRefreshContainer;
                            PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) b.a(view, i);
                            if (ptrDisneyContainer != null) {
                                i = R.id.refreshButton;
                                Button button2 = (Button) b.a(view, i);
                                if (button2 != null) {
                                    i = R.id.refreshMessage;
                                    TextView textView2 = (TextView) b.a(view, i);
                                    if (textView2 != null) {
                                        i = R.id.reviewDetailsScrollContainer;
                                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                        if (linearLayout2 != null && (nestedScrollViewA = b.a(view, (i = R.id.reviewDetailsScrollview))) != null) {
                                            i = R.id.totalGuestsWarningContainer;
                                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.totalGuestsWarningIcon;
                                                TextView textView3 = (TextView) b.a(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.totalGuestsWarningText;
                                                    TextView textView4 = (TextView) b.a(view, i);
                                                    if (textView4 != null && (constraintLayoutA = b.a(view, (i = R.id.updateScreenContainer))) != null) {
                                                        i = R.id.updateScreenWarningIcon;
                                                        TextView textView5 = (TextView) b.a(view, i);
                                                        if (textView5 != null) {
                                                            i = R.id.updateScreenWarningText;
                                                            TextView textView6 = (TextView) b.a(view, i);
                                                            if (textView6 != null) {
                                                                i = R.id.updateScreenWarningTitle;
                                                                TextView textView7 = (TextView) b.a(view, i);
                                                                if (textView7 != null) {
                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                                    return new VqFragmentCreatePartyBinding(constraintLayout, button, frameLayout, recyclerViewA, linearLayout, vistaRadialLoader, textView, ptrDisneyContainer, button2, textView2, linearLayout2, nestedScrollViewA, linearLayout3, textView3, textView4, constraintLayoutA, textView5, textView6, textView7, constraintLayout);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqFragmentCreatePartyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentCreatePartyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_create_party, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
