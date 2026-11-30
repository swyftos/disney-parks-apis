package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class ChangeTicketDelegate extends CallToAction implements TicketsAndPassesViewDelegate {
    public static final String EXPIRED_TICKET_TYPE = "expired";
    public static final String THEME_PARK_ENTITLEMENT_TYPE = "ThemePark";
    private final k analyticsHelper;
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement currentEntitlement;
    private final TicketsAndPassesDelegateCallbackListener delegateCallbackListener;
    private boolean enabled;
    private boolean isCombinedApAndTicketUpgradesEnabled;
    private boolean isEntitlementModifiable;
    private boolean isEntitlementUpgradeable;
    private boolean isModifiableAvailable;
    private boolean isModsEnabled;
    private boolean isUpgradesEnabled;
    private final RemoteConfiguration remoteConfiguration;
    private TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private x time;
    private final String userSwid;

    public ChangeTicketDelegate(TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, boolean z, String str, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, x xVar) {
        this.delegateCallbackListener = ticketsAndPassesDelegateCallbackListener;
        this.analyticsHelper = kVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.isModifiableAvailable = z;
        this.userSwid = str;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.time = xVar;
        this.isCombinedApAndTicketUpgradesEnabled = aVar.b((String) remoteConfiguration.getAsType("minAppVersionForCombinedApAndTicketUpgrades", String.class), false);
    }

    private boolean getIsWhollyExpiredTicket(Entitlement entitlement) {
        return (entitlement instanceof TicketEntitlement) && this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR && this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTEP3", String.class), false) && entitlement.getUseCount() == 0 && (TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, this.time) || EXPIRED_TICKET_TYPE.equalsIgnoreCase(entitlement.getStatus()));
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.TICKET_MODIFICATION;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int iconStringResource() {
        if (!this.isCombinedApAndTicketUpgradesEnabled && !this.isEntitlementModifiable) {
            return R.string.icon_tickets;
        }
        return R.string.icon_guest_entered_schedule_item;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isEnabled() {
        return this.enabled;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0062  */
    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isVisible() {
        boolean z;
        Boolean bool = Boolean.TRUE;
        boolean zEquals = bool.equals(this.remoteConfiguration.getAsType("enableTicketMods", Boolean.class));
        boolean zEquals2 = bool.equals(this.remoteConfiguration.getAsType("enableTicketUpgrades", Boolean.class));
        boolean z2 = false;
        boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketModsAndroid", String.class), false);
        boolean zB2 = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketUpgrades", String.class), false);
        if (this.ticketsAndPassesConfiguration.getThemePark() != DisneyThemePark.WDW) {
            if (zB && this.currentEntitlement.isModifiable() && this.userSwid.equals(this.currentEntitlement.getGuestId())) {
                TicketEntitlement ticketEntitlement = this.currentEntitlement;
                if ((ticketEntitlement instanceof TicketEntitlement) && THEME_PARK_ENTITLEMENT_TYPE.equals(ticketEntitlement.getCategory().getId()) && (getIsWhollyExpiredTicket(this.currentEntitlement) || this.currentEntitlement.getUseCount() == 0 || !TicketsAndPassesDateUtils.isEntitlementExpired(this.currentEntitlement, this.time))) {
                    z2 = true;
                }
            }
            this.isEntitlementModifiable = z2;
            return z2;
        }
        if (this.currentEntitlement.isModifiable()) {
            Entitlement entitlement = this.currentEntitlement;
            if (!(entitlement instanceof TicketEntitlement) || TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, this.time)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        this.isEntitlementModifiable = z;
        TicketEntitlement ticketEntitlement2 = this.currentEntitlement;
        boolean z3 = (ticketEntitlement2 instanceof TicketEntitlement) && ticketEntitlement2.isTicketUpgradeable();
        this.isEntitlementUpgradeable = z3;
        boolean z4 = this.isEntitlementModifiable && (zEquals || zB);
        this.isModsEnabled = z4;
        boolean z5 = z3 && (zEquals2 || zB2);
        this.isUpgradesEnabled = z5;
        if (this.isCombinedApAndTicketUpgradesEnabled) {
            return this.isModifiableAvailable && z4;
        }
        return this.isModifiableAvailable && (z4 || z5);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public void onClicked() {
        if (this.delegateCallbackListener != null) {
            if (this.isUpgradesEnabled) {
                k kVar = this.analyticsHelper;
                kVar.b("UpgradeTicket", TicketsAndPassesAnalyticsUtils.getTicketUpgradeAnalyticsContextData(kVar, this.currentEntitlement));
            }
            this.delegateCallbackListener.onTicketCommerceListener(this.currentEntitlement.getEntitlementId(), null);
        }
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public String text(Context context) {
        if (!this.isCombinedApAndTicketUpgradesEnabled && !this.isEntitlementModifiable) {
            return this.couchbaseResourceManager.getActionCtaTrayString("upgradeTicketLabel");
        }
        return this.couchbaseResourceManager.getActionCtaTrayString("changeTicketLabel");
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
