package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.r0;
import com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.util.EntitlementErrorHelper;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.y;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBaseFragment extends SalesFragment implements CommerceAnalytics {

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    protected com.disney.wdpro.commons.j commonsEnvironment;

    @Inject
    protected CouchbaseResourceManager couchbaseResourceManager;
    private p errorBannerFragment;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Inject
    protected RemoteConfiguration remoteConfiguration;
    private Error salesChatErrorInformation;

    @Inject
    public TicketCommerceConfiguration ticketCommerceConfiguration;

    public interface NavigationListener {
        void navigateToSalesChatScreen();
    }

    private void applyToolbarTitleAccessibility(com.disney.wdpro.support.activities.f fVar) {
        TextSwitcher headerViewTitle = fVar.getStackComponent().getToolbar().getHeaderViewTitle();
        if (headerViewTitle != null) {
            r0.v0(headerViewTitle, 1);
            r0.C0(headerViewTitle, true);
        }
    }

    public String getAnalyticsPageDetailName() {
        return "";
    }

    public Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public abstract String getScreenTitle();

    /* JADX INFO: Access modifiers changed from: protected */
    public void hideErrorBanner() {
        p pVar = this.errorBannerFragment;
        if (pVar == null || pVar.getContext() == null) {
            return;
        }
        this.errorBannerFragment.dismiss();
    }

    protected void hideHeaderNoAnimation() {
        if (getActivity() != null) {
            getActivity().getStackComponent().hideHeaderNoAnimation();
        }
    }

    protected boolean isErrorBannerDismissed() {
        p pVar = this.errorBannerFragment;
        return pVar == null || !pVar.isAdded();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setScreenTitle() {
        if (getActivity() instanceof com.disney.wdpro.support.activities.f) {
            com.disney.wdpro.support.activities.f fVar = (com.disney.wdpro.support.activities.f) getActivity();
            fVar.getStackComponent().setTitleAndContentDescription(getScreenTitle(), getScreenTitle());
            applyToolbarTitleAccessibility(fVar);
        }
    }

    protected void showErrorBanner(String str, Throwable th, p.d dVar) {
        if (this.ticketCommerceConfiguration == null || getActivity() == null) {
            return;
        }
        String serviceErrorsString = this.couchbaseResourceManager.getServiceErrorsString(CouchbaseResourceConstants.STANDARD_MESSAGE);
        p pVarF = new EntitlementErrorHelper(this.ticketCommerceConfiguration.getTicketCommerceHelpDeskPhoneNumber(), str, getActivity()).getBuilderForThrowableWithMessage(th, serviceErrorsString).c(dVar).f();
        this.errorBannerFragment = pVarF;
        pVarF.show(getChildFragmentManager(), str);
        this.salesChatErrorInformation = new Error(serviceErrorsString);
    }

    protected void showErrorBannerWithCustomMessage(String str, String str2, String str3, boolean z, boolean z2, p.d dVar) {
        if (this.ticketCommerceConfiguration == null || getActivity() == null) {
            return;
        }
        Banner.b bVarC = new EntitlementErrorHelper(this.ticketCommerceConfiguration.getTicketCommerceHelpDeskPhoneNumber(), str, getActivity()).getBuilderWithCustomMessage(str3).c(dVar);
        if (!y.b(str2)) {
            bVarC.C(str2);
        }
        if (z) {
            bVarC.B();
        }
        if (z2) {
            bVarC.z();
        }
        p pVarF = bVarC.f();
        this.errorBannerFragment = pVarF;
        pVarF.show(getChildFragmentManager(), str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showHeader() {
        if (getActivity() != null) {
            getActivity().getStackComponent().showHeaderNoAnimation(true);
            int dimension = (int) getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize}).getDimension(0, 0.0f);
            AppBarLayout appBarLayoutFindViewById = getActivity().findViewById(R.id.toolbar_container);
            if (appBarLayoutFindViewById != null) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) appBarLayoutFindViewById.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) fVar).height = dimension;
                appBarLayoutFindViewById.setLayoutParams(fVar);
                TextSwitcher headerViewTitle = getActivity().getStackComponent().getToolbar().getHeaderViewTitle();
                if (headerViewTitle != null) {
                    headerViewTitle.setMeasureAllChildren(false);
                }
            }
        }
    }
}
