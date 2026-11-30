package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Context;
import android.webkit.URLUtil;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class MakeParkReservationDelegate extends CallToAction implements TicketsAndPassesViewDelegate {
    private final k analyticsHelper;
    private final CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement currentEntitlement;
    private final TicketsAndPassesDelegateCallbackListener delegateCallbackListener;
    private final String makeParkReservationLabel;
    private final String makeParkReservationUrl;
    private final TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private final x time;
    private final String webBaseUrl;

    public MakeParkReservationDelegate(TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, CouchbaseResourceManager couchbaseResourceManager, x xVar, String str) {
        this.analyticsHelper = kVar;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.delegateCallbackListener = ticketsAndPassesDelegateCallbackListener;
        this.time = xVar;
        this.webBaseUrl = str;
        this.makeParkReservationLabel = couchbaseResourceManager.getActionCtaTrayString("makeParkReservationLabel");
        this.makeParkReservationUrl = couchbaseResourceManager.getActionCtaTrayString("makeParkReservationUrl");
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.MAKE_PARK_RESERVATION;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int iconStringResource() {
        return R.string.icon_calendar_month;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isEnabled() {
        return !TicketsAndPassesDateUtils.isEntitlementExpired(this.currentEntitlement, this.time);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isVisible() {
        return ("BLOCKED".equals(this.currentEntitlement.getStatus()) || y.b(this.makeParkReservationLabel) || (!this.currentEntitlement.isReservationRequired() && !((this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW) && !this.currentEntitlement.isReservationNotRequired()))) ? false : true;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public void onClicked() {
        String str;
        if (this.delegateCallbackListener == null || y.b(this.makeParkReservationUrl)) {
            return;
        }
        this.analyticsHelper.b("MakeParkReservation", TicketsAndPassesAnalyticsUtils.getActionCtaAnalyticsContextData(this.analyticsHelper, this.currentEntitlement));
        if (URLUtil.isValidUrl(this.makeParkReservationUrl) || StringUtils.isDeepLinkValid(this.makeParkReservationUrl)) {
            str = this.makeParkReservationUrl;
        } else {
            str = this.webBaseUrl + this.makeParkReservationUrl;
        }
        this.delegateCallbackListener.onMakeParkReservationClicked(str);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public String text(Context context) {
        return this.makeParkReservationLabel;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int textResource() {
        return 0;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.currentEntitlement = entitlement;
    }
}
