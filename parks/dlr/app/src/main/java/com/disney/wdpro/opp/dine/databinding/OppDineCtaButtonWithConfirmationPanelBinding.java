package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.CallToActionView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineCtaButtonWithConfirmationPanelBinding implements a {
    public final CallToActionView oppDineCtaButtonConfirmationPanel;
    public final Button oppDineCtaButtonWithConfirmationPanel;
    public final FrameLayout oppDineCtaButtonWithConfirmationPanelContainer;
    private final FrameLayout rootView;

    private OppDineCtaButtonWithConfirmationPanelBinding(FrameLayout frameLayout, CallToActionView callToActionView, Button button, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.oppDineCtaButtonConfirmationPanel = callToActionView;
        this.oppDineCtaButtonWithConfirmationPanel = button;
        this.oppDineCtaButtonWithConfirmationPanelContainer = frameLayout2;
    }

    public static OppDineCtaButtonWithConfirmationPanelBinding bind(View view) {
        int i = R.id.opp_dine_cta_button_confirmation_panel;
        CallToActionView callToActionViewA = b.a(view, i);
        if (callToActionViewA != null) {
            i = R.id.opp_dine_cta_button_with_confirmation_panel;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                return new OppDineCtaButtonWithConfirmationPanelBinding(frameLayout, callToActionViewA, button, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineCtaButtonWithConfirmationPanelBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineCtaButtonWithConfirmationPanelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_cta_button_with_confirmation_panel, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
