package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticketsandpasses.data.ReservationData;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class ReserveDaysDelegate extends CallToAction implements TicketsAndPassesViewDelegate {
    private final k analyticsHelper;
    private Entitlement currentEntitlement;
    private final TicketsAndPassesDelegateCallbackListener delegateCallbackListener;
    private final String labelHybridOptionReserveDaysCTA;
    private final RemoteConfiguration remoteConfiguration;

    public ReserveDaysDelegate(TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration) {
        this.analyticsHelper = kVar;
        this.delegateCallbackListener = ticketsAndPassesDelegateCallbackListener;
        this.remoteConfiguration = remoteConfiguration;
        this.labelHybridOptionReserveDaysCTA = couchbaseResourceManager.getActionCtaTrayString("reserveDaysLabel");
    }

    private boolean isAnnualPass(Entitlement entitlement) {
        return entitlement instanceof AnnualPassEntitlement;
    }

    private boolean isRequireReservation(Entitlement entitlement) {
        if (!isAnnualPass(entitlement)) {
            return false;
        }
        ReservationData reservationData = ((AnnualPassEntitlement) entitlement).getReservationData();
        if (reservationData.isReservationDataPresent()) {
            return reservationData.isReservationAllowed();
        }
        return false;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.RESERVE_DAYS;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int iconStringResource() {
        return R.string.icon_compose_message;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isEnabled() {
        ReservationData reservationData = this.currentEntitlement.getReservationData();
        if (reservationData.isEligible()) {
            return com.disney.wdpro.commons.utils.d.a(reservationData.getReservationItems()) || reservationData.getValidReservationCount() < reservationData.getMaxAllowed();
        }
        return false;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isVisible() {
        return isRequireReservation(this.currentEntitlement) && Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableFlexPassReservationsAndroid", Boolean.class));
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public void onClicked() {
        if (this.delegateCallbackListener != null) {
            k kVar = this.analyticsHelper;
            kVar.b("ReserveDays", TicketsAndPassesAnalyticsUtils.getReservationAnalyticsContextData(kVar, this.currentEntitlement));
            this.delegateCallbackListener.onReserveDaysClicked(this.currentEntitlement.getEntitlementId());
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public String text(Context context) {
        return this.labelHybridOptionReserveDaysCTA;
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
