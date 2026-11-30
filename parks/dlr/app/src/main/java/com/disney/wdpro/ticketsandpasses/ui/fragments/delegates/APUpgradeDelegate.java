package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class APUpgradeDelegate implements TicketsAndPassesViewDelegate {
    private final k analyticsHelper;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private String cmsContentRestrictedEligibleDesc;
    private String cmsContentRestrictedEligibleTitle;
    private String cmsContentRestrictedPlaceholder;
    private String cmsContentUpgradeButton;
    private String cmsContentUpgradeDescription1;
    private String cmsContentUpgradeDescription2;
    private String cmsContentUpgradeTitle;
    private CouchbaseResourceManager couchbaseResourceManager;
    private final DisneyThemePark disneyThemePark;
    private final TextView eligibleRestrictedButtonPlaceHolder;
    private Entitlement entitlement;
    private boolean isCombinedApAndTicketUpgradesEnabled;
    private final TicketsAndPassesDelegateCallbackListener listener;
    private final TextView offerDetails;
    private RemoteConfiguration remoteConfiguration;
    private final Button upgradeButton;
    private final View.OnClickListener upgradeOnClickListener;
    private final TextView upgradePassDescription;
    private final TextView upgradePassTitle;
    private final View upgradeView;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.APUpgradeDelegate$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$evas$EntitlementData$UpgradeStatus;

        static {
            int[] iArr = new int[EntitlementData.UpgradeStatus.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$evas$EntitlementData$UpgradeStatus = iArr;
            try {
                iArr[EntitlementData.UpgradeStatus.INELIGIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$evas$EntitlementData$UpgradeStatus[EntitlementData.UpgradeStatus.ELIGIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$evas$EntitlementData$UpgradeStatus[EntitlementData.UpgradeStatus.ELIGIBLE_RESTRICTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Entitlement.Type.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type = iArr2;
            try {
                iArr2[Entitlement.Type.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public APUpgradeDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, DisneyThemePark disneyThemePark, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.APUpgradeDelegate.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                APUpgradeDelegate.this.analyticsHelper.b("UpgradeAP", TicketsAndPassesAnalyticsUtils.getAPUpgradeAnalyticsContextData(APUpgradeDelegate.this.analyticsHelper));
                if (APUpgradeDelegate.this.listener != null) {
                    if (APUpgradeDelegate.this.isCombinedApAndTicketUpgradesEnabled && APUpgradeDelegate.this.entitlement.isTicketUpgradeable()) {
                        APUpgradeDelegate.this.listener.onTicketCommerceListener(APUpgradeDelegate.this.entitlement.getEntitlementId(), null);
                    } else {
                        APUpgradeDelegate.this.listener.onAPUpgradeListener(APUpgradeDelegate.this.entitlement.getEntitlementId());
                    }
                }
            }
        };
        this.upgradeOnClickListener = onClickListener;
        this.listener = ticketsAndPassesDelegateCallbackListener;
        this.analyticsHelper = kVar;
        this.disneyThemePark = disneyThemePark;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        View viewInflate = layoutInflater.inflate(R.layout.include_ticket_upgrade_view, viewGroup, false);
        this.upgradeView = viewInflate;
        Button button = (Button) viewInflate.findViewById(R.id.ticket_upgrade_button);
        this.upgradeButton = button;
        this.upgradePassTitle = (TextView) viewInflate.findViewById(R.id.ticket_upgrade_title);
        this.upgradePassDescription = (TextView) viewInflate.findViewById(R.id.ticket_upgrade_description);
        this.eligibleRestrictedButtonPlaceHolder = (TextView) viewInflate.findViewById(R.id.eligible_restricted_text);
        this.offerDetails = (TextView) viewInflate.findViewById(R.id.link_offer_details);
        button.setOnClickListener(onClickListener);
        viewGroup.addView(viewInflate);
        this.isCombinedApAndTicketUpgradesEnabled = aVar.b((String) remoteConfiguration.getAsType("minAppVersionForCombinedApAndTicketUpgrades", String.class), false);
    }

    private void setCBStrings(boolean z) {
        if (this.isCombinedApAndTicketUpgradesEnabled && z) {
            this.cmsContentUpgradeTitle = this.couchbaseResourceManager.getCombinedApAndTicketUpgradeBanner("header");
            this.cmsContentUpgradeDescription1 = this.couchbaseResourceManager.getCombinedApAndTicketUpgradeBanner("description");
            this.cmsContentUpgradeDescription2 = null;
            this.cmsContentUpgradeButton = this.couchbaseResourceManager.getCombinedApAndTicketUpgradeBanner("buttonLabel");
            this.cmsContentRestrictedEligibleTitle = this.couchbaseResourceManager.getCombinedApAndTicketUpgradeRestrictedBanner("header");
            this.cmsContentRestrictedEligibleDesc = this.couchbaseResourceManager.getCombinedApAndTicketUpgradeRestrictedBanner("description");
            this.cmsContentRestrictedPlaceholder = "";
            return;
        }
        this.cmsContentUpgradeTitle = this.couchbaseResourceManager.getApUpgradeCTAString("apUpgradeCTATitle");
        this.cmsContentUpgradeDescription1 = this.couchbaseResourceManager.getApUpgradeCTAString("apUpgradeCTADescription1");
        this.cmsContentUpgradeDescription2 = this.couchbaseResourceManager.getApUpgradeCTAString("apUpgradeCTADescription2");
        this.cmsContentUpgradeButton = this.couchbaseResourceManager.getApUpgradeCTAString("apUpgradeCTAButtonLabel");
        this.cmsContentRestrictedEligibleTitle = this.couchbaseResourceManager.getApUpgradeCTAString("apUpgradeAdvisorTitle");
        this.cmsContentRestrictedEligibleDesc = this.couchbaseResourceManager.getApUpgradeCTAString("apUpgradeAdvisorDescription");
        this.cmsContentRestrictedPlaceholder = this.couchbaseResourceManager.getApUpgradeCTAString("apUpgradeAdvisorMessage");
    }

    private void setTicketUpgradeView(EntitlementData.UpgradeStatus upgradeStatus, boolean z) {
        this.offerDetails.setVisibility(8);
        setCBStrings(z);
        boolean zEquals = Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableTicketUpgrades", Boolean.class));
        boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketUpgrades", String.class), false);
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$evas$EntitlementData$UpgradeStatus[upgradeStatus.ordinal()];
        if (i == 1) {
            if (this.isCombinedApAndTicketUpgradesEnabled && zEquals && zB && z) {
                showUpgradeButton();
                return;
            } else {
                this.upgradeView.setVisibility(8);
                return;
            }
        }
        if (i == 2) {
            showUpgradeButton();
            return;
        }
        if (i != 3) {
            return;
        }
        this.upgradeView.setVisibility(0);
        if (this.isCombinedApAndTicketUpgradesEnabled && zEquals && zB && z) {
            this.upgradeButton.setVisibility(0);
            this.upgradeButton.setText(this.couchbaseResourceManager.getCombinedApAndTicketUpgradeRestrictedBanner("buttonLabel"));
        } else {
            this.upgradeButton.setVisibility(8);
        }
        this.upgradePassTitle.setText(this.cmsContentRestrictedEligibleTitle);
        this.upgradePassDescription.setText(this.cmsContentRestrictedEligibleDesc);
        if (y.b(this.cmsContentRestrictedPlaceholder)) {
            this.eligibleRestrictedButtonPlaceHolder.setVisibility(8);
        } else {
            this.eligibleRestrictedButtonPlaceHolder.setVisibility(0);
            this.eligibleRestrictedButtonPlaceHolder.setText(this.cmsContentRestrictedPlaceholder);
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.upgradeView.getContext());
        dVar.f(this.upgradePassTitle.getText().toString());
        dVar.m(this.upgradePassDescription.getText().toString());
        dVar.m(this.eligibleRestrictedButtonPlaceHolder.getText().toString());
        this.upgradeView.setContentDescription(dVar.toString());
    }

    private void showUpgradeButton() {
        this.upgradeView.setVisibility(0);
        this.upgradeButton.setVisibility(0);
        this.eligibleRestrictedButtonPlaceHolder.setVisibility(8);
        this.upgradePassTitle.setText(this.cmsContentUpgradeTitle);
        if (y.b(this.cmsContentUpgradeDescription1) || y.b(this.cmsContentUpgradeDescription2)) {
            this.upgradePassDescription.setText(this.cmsContentUpgradeDescription1);
        } else {
            this.upgradePassDescription.setText(this.cmsContentUpgradeDescription1 + "\n\n" + this.cmsContentUpgradeDescription2);
        }
        this.upgradeButton.setText(this.cmsContentUpgradeButton);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.upgradeView.getContext());
        dVar.f(this.upgradePassTitle.getText().toString());
        dVar.m(this.upgradePassDescription.getText().toString());
        this.upgradeView.setContentDescription(dVar.toString());
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.UPGRADE;
    }

    public void setButtonEnable(boolean z) {
        this.upgradeButton.setEnabled(z);
    }

    public void setViewEnable(boolean z) {
        this.upgradeView.setAlpha(z ? 1.0f : 0.5f);
        this.upgradeView.setEnabled(z);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.entitlement = entitlement;
        if (AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[entitlement.getType().ordinal()] != 1) {
            this.upgradeView.setVisibility(8);
        } else if (!ChangeTicketDelegate.THEME_PARK_ENTITLEMENT_TYPE.equals(entitlement.getCategory().getId())) {
            this.upgradeView.setVisibility(8);
        } else {
            TicketEntitlement ticketEntitlement = (TicketEntitlement) entitlement;
            setTicketUpgradeView(ticketEntitlement.getUpgradeStatus(), ticketEntitlement.isTicketUpgradeable());
        }
    }
}
