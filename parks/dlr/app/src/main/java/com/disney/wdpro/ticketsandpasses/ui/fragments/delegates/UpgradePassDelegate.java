package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class UpgradePassDelegate extends CallToAction implements TicketsAndPassesViewDelegate {
    private k analyticsHelper;
    private CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement currentEntitlement;
    private TicketsAndPassesDelegateCallbackListener delegateCallbackListener;
    private boolean isUpgradePassDuringRenewalWindowEnabled;
    private String labelUpgradePass;
    private TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private String userSwid;

    public UpgradePassDelegate(TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, CouchbaseResourceManager couchbaseResourceManager, String str) {
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.analyticsHelper = kVar;
        this.delegateCallbackListener = ticketsAndPassesDelegateCallbackListener;
        this.userSwid = str;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.labelUpgradePass = couchbaseResourceManager.getActionCtaTrayString("apToAPUpgradeLabel");
        this.isUpgradePassDuringRenewalWindowEnabled = couchbaseResourceManager.isUpgradePassDuringRenewalWindowEnabled();
    }

    private boolean isAnnualPass(Entitlement entitlement) {
        return entitlement instanceof AnnualPassEntitlement;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.UPGRADE_PASS;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int iconStringResource() {
        return this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW ? R.string.icon_wdw_annual_passes_uplift : R.string.icon_dlr_annual_passes_uplift;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isEnabled() {
        return true;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isVisible() {
        List listAsList;
        String config = this.couchbaseResourceManager.getConfig("apUpgradeFilter");
        if (config.isEmpty()) {
            listAsList = n1.i();
        } else {
            listAsList = config.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config);
        }
        if (!y.b(this.labelUpgradePass) && isAnnualPass(this.currentEntitlement)) {
            AnnualPassEntitlement annualPassEntitlement = this.currentEntitlement;
            if (annualPassEntitlement.isCaregiverPass()) {
                return false;
            }
            if (this.isUpgradePassDuringRenewalWindowEnabled && (annualPassEntitlement.isRenewable() || !y.b(annualPassEntitlement.getRenewedDate()))) {
                return false;
            }
            boolean zIsPrimaryGuest = annualPassEntitlement.isPrimaryGuest();
            boolean z = this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR || listAsList.contains(annualPassEntitlement.getProductTypeId());
            if (!"BLOCKED".equals(this.currentEntitlement.getStatus()) && z && ((zIsPrimaryGuest || !this.currentEntitlement.isShared()) && !annualPassEntitlement.isApNonUpgradeable())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public void onClicked() {
        this.analyticsHelper.b("upgradePass", TicketsAndPassesAnalyticsUtils.getActionCtaAnalyticsContextData(this.analyticsHelper, this.currentEntitlement));
        TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener = this.delegateCallbackListener;
        if (ticketsAndPassesDelegateCallbackListener != null) {
            ticketsAndPassesDelegateCallbackListener.onUpgradePassClicked();
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public String text(Context context) {
        return this.labelUpgradePass;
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
