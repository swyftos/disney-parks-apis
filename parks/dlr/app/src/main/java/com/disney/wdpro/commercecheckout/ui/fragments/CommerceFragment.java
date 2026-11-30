package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.Collections;
import javax.inject.Inject;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CommerceFragment extends com.disney.wdpro.commons.f implements CommerceAnalytics {

    @Inject
    CheckoutResourceManager checkoutResourceManager;
    protected VistaRadialLoader vistaRadialLoader;

    public abstract String getScreenTitle();

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        setScreenTitle();
        if (getActivity() instanceof CheckoutActivity) {
            CheckoutActivity activity = getActivity();
            if (getScreenTitle() != null) {
                activity.announceScreenName(getScreenTitle());
            }
        }
    }

    protected void setScreenTitle() {
        String screenTitle = getScreenTitle();
        if (getActivity() instanceof com.disney.wdpro.support.accessibility.a) {
            getActivity().setScreenTitleContentDescription(screenTitle);
        } else if (getActivity() instanceof com.disney.wdpro.support.activities.f) {
            getActivity().getStackComponent().setTitleAndContentDescription(screenTitle, screenTitle);
        }
    }

    protected void setVistaRadialLoaderVisibility(int i) {
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader == null) {
            return;
        }
        vistaRadialLoader.setVisibility(i);
    }

    protected void setupRadialLoader(VistaRadialLoader vistaRadialLoader, String str, String str2) {
        if (vistaRadialLoader == null) {
            return;
        }
        this.vistaRadialLoader = vistaRadialLoader;
        this.vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", (String) null, (Integer) null), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP));
    }

    protected void startVistaRadialLoader() {
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader == null) {
            return;
        }
        vistaRadialLoader.u();
    }

    protected void stopVistaRadialLoader() {
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader == null) {
            return;
        }
        vistaRadialLoader.stop();
    }

    protected void updateVistaRadialLaoderLabel(String str) {
        if (this.vistaRadialLoader == null) {
            return;
        }
        this.vistaRadialLoader.x(new com.disney.wdpro.support.radial_spinner.i(str, (String) null, (Integer) null));
    }
}
