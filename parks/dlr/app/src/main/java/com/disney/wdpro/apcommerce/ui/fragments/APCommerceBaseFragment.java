package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.apcommerce.couchbase.CommercePassesRepository;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.listeners.APCommerceDataManagerProvider;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APCommerceBaseFragment extends com.disney.wdpro.commons.f {
    public static final String NO_HEADER_CONTENT_DESCRIPTION = "NO_HEADER_CONTENT_DESCRIPTION";
    protected com.disney.wdpro.support.accessibility.a accessibilityListener;
    protected k analyticsHelper;

    @Inject
    APCommerceConfiguration apCommerceConfiguration;
    protected APCommerceDataManagerProvider apCommerceDataManagerProvider;
    protected APCommerceResourceProvider apCommerceResourceProvider;

    @Inject
    com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    protected CommerceGlobalRepository commerceGlobalRepository;

    @Inject
    CommercePassesRepository commercePassesRepository;

    @Inject
    j commonsEnvironment;

    @Inject
    CommerceHybridEnvironment environment;

    @Inject
    protected GlobalResourceManager globalResourceManager;

    @Inject
    n parkAppConfiguration;

    @Inject
    PassesResourceManager passesResourceManager;

    @Inject
    RemoteConfiguration remoteConfiguration;

    @Inject
    x time;

    public String getAnalyticsPageDetailName() {
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public String getPageStem() {
        return "ignore";
    }

    public Error getSalesChatErrorInformation() {
        return null;
    }

    public String getScreenContentDescription() {
        return NO_HEADER_CONTENT_DESCRIPTION;
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        com.disney.wdpro.support.accessibility.a aVar = this.accessibilityListener;
        if (aVar != null) {
            aVar.announceScreenName(getScreenContentDescription());
            this.accessibilityListener.setScreenTitleContentDescription(getScreenContentDescription());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        ((APCommerceUIComponentProvider) getActivity().getApplication()).getAPCommerceComponent().inject(this);
        this.analyticsHelper = getActivity().getApplication().u().getAnalyticsHelper();
        this.apCommerceResourceProvider = ((APCommerceUIComponentProvider) getActivity().getApplication()).getAPCommerceComponent().getApCommerceResourceProvider();
        if (!getScreenContentDescription().equals(NO_HEADER_CONTENT_DESCRIPTION)) {
            try {
                this.accessibilityListener = getActivity();
            } catch (ClassCastException unused) {
                throw new ClassCastException(getClass().getName() + "must implements AccessibilityListener interface");
            }
        }
        try {
            this.apCommerceDataManagerProvider = (APCommerceDataManagerProvider) context;
        } catch (ClassCastException unused2) {
            throw new ClassCastException(context.toString() + " must implement APCommerceDataManagerProvider");
        }
    }
}
