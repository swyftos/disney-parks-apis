package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.utils.EntitlementOwnershipHelper;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class MagicMobileBannerDelegate implements TicketsAndPassesViewDelegate {
    private static final String WALLET_LABEL_KEY = "[walletLabel]";
    private final k analyticsHelper;
    private final DisneyThemePark disneyThemePark;
    private Entitlement entitlement;
    private List<UIFriend> friendsList;
    private final boolean isCertWalletCtaOrModuleEnabled;
    private final boolean isMediaReadinessModuleEnabled;
    private final TicketsAndPassesDelegateCallbackListener listener;
    private String magicMobileBannerButtonLabel;
    private String magicMobileBannerButtonUrl;
    private int magicMobileBannerDaysFromStart;
    private String magicMobileBannerDescriptionLabel;
    private final TextView magicMobileBannerDescriptionTv;
    private List<String> magicMobileBannerExcludeList;
    private String magicMobileBannerFooterLabel;
    private String magicMobileBannerHeaderLabel;
    private final TextView magicMobileBannerHeaderTv;
    private final View magicMobileBannerView;
    private final Button magicMobileButton;
    private final View.OnClickListener magicMobileCtaOnClickListener;
    private final TextView magicMobileFooterTv;
    private Profile profile;
    private x time;
    private String userSwid;
    private String walletLabelAndroid;

    public MagicMobileBannerDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, x xVar, TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, DisneyThemePark disneyThemePark, CouchbaseResourceManager couchbaseResourceManager, String str) {
        this.magicMobileBannerDaysFromStart = -1;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.MagicMobileBannerDelegate.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (y.b(MagicMobileBannerDelegate.this.magicMobileBannerButtonUrl)) {
                    return;
                }
                MagicMobileBannerDelegate.this.analyticsHelper.b("SetUpMagicMobile", TicketsAndPassesAnalyticsUtils.getActionCtaAnalyticsContextData(MagicMobileBannerDelegate.this.analyticsHelper, MagicMobileBannerDelegate.this.entitlement));
                MagicMobileBannerDelegate.this.listener.onMagicMobileClicked(MagicMobileBannerDelegate.this.magicMobileBannerButtonUrl);
            }
        };
        this.magicMobileCtaOnClickListener = onClickListener;
        this.time = xVar;
        this.listener = ticketsAndPassesDelegateCallbackListener;
        this.analyticsHelper = kVar;
        this.disneyThemePark = disneyThemePark;
        this.userSwid = str;
        this.isCertWalletCtaOrModuleEnabled = couchbaseResourceManager.isCertWalletCtaOrModuleEnabled();
        this.isMediaReadinessModuleEnabled = couchbaseResourceManager.isMediaReadinessModuleEnabled();
        View viewInflate = layoutInflater.inflate(R.layout.include_magic_mobile_banner_view, viewGroup, false);
        this.magicMobileBannerView = viewInflate;
        Button button = (Button) viewInflate.findViewById(R.id.magic_mobile_banner_button);
        this.magicMobileButton = button;
        this.magicMobileBannerHeaderTv = (TextView) viewInflate.findViewById(R.id.magic_mobile_banner_title);
        this.magicMobileBannerDescriptionTv = (TextView) viewInflate.findViewById(R.id.magic_mobile_banner_description);
        this.magicMobileFooterTv = (TextView) viewInflate.findViewById(R.id.magic_mobile_banner_footer);
        button.setOnClickListener(onClickListener);
        viewGroup.addView(viewInflate);
        this.magicMobileBannerHeaderLabel = couchbaseResourceManager.getMobileBannerString("header");
        this.magicMobileBannerDescriptionLabel = couchbaseResourceManager.getMobileBannerString("description");
        this.magicMobileBannerButtonLabel = couchbaseResourceManager.getMobileBannerString("buttonLabel");
        this.magicMobileBannerButtonUrl = couchbaseResourceManager.getMobileBannerString("buttonUrl");
        this.magicMobileBannerFooterLabel = couchbaseResourceManager.getMobileBannerString("footer");
        String mobileBannerString = couchbaseResourceManager.getMobileBannerString("walletLabelAndroid");
        this.walletLabelAndroid = mobileBannerString;
        this.magicMobileBannerFooterLabel = this.magicMobileBannerFooterLabel.replace(WALLET_LABEL_KEY, mobileBannerString);
        this.magicMobileBannerDescriptionLabel = this.magicMobileBannerDescriptionLabel.replace(WALLET_LABEL_KEY, this.walletLabelAndroid);
        String config = couchbaseResourceManager.getConfig("magicMobileBannerDaysFromStart");
        try {
            this.magicMobileBannerDaysFromStart = y.b(config) ? -1 : Integer.valueOf(config).intValue();
        } catch (Exception unused) {
            this.magicMobileBannerDaysFromStart = -1;
        }
        String config2 = couchbaseResourceManager.getConfig("magicMobileBannerExcludeList");
        this.magicMobileBannerExcludeList = config2.isEmpty() ? n1.i() : config2.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config2.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config2);
        if (y.b(this.magicMobileBannerHeaderLabel)) {
            this.magicMobileBannerHeaderTv.setVisibility(8);
        } else {
            this.magicMobileBannerHeaderTv.setVisibility(0);
            this.magicMobileBannerHeaderTv.setText(this.magicMobileBannerHeaderLabel);
        }
        if (y.b(this.magicMobileBannerDescriptionLabel)) {
            this.magicMobileBannerDescriptionTv.setVisibility(8);
        } else {
            this.magicMobileBannerDescriptionTv.setVisibility(0);
            this.magicMobileBannerDescriptionTv.setText(this.magicMobileBannerDescriptionLabel);
        }
        if (y.b(this.magicMobileBannerButtonLabel)) {
            this.magicMobileButton.setVisibility(8);
        } else {
            this.magicMobileButton.setVisibility(0);
            this.magicMobileButton.setText(this.magicMobileBannerButtonLabel);
        }
        if (y.b(this.magicMobileBannerFooterLabel)) {
            this.magicMobileFooterTv.setVisibility(8);
        } else {
            this.magicMobileFooterTv.setVisibility(0);
            this.magicMobileFooterTv.setText(this.magicMobileBannerFooterLabel);
        }
    }

    private boolean isVisible() {
        return (this.disneyThemePark != DisneyThemePark.WDW || !EntitlementOwnershipHelper.isOwnedOrManagedByLoggedInGuest(this.entitlement, this.userSwid, this.profile, this.friendsList) || TicketsAndPassesDateUtils.isEntitlementExpired(this.entitlement, this.time) || this.entitlement.isAddToDeviceHidden() || "BLOCKED".equals(this.entitlement.getStatus())) ? false : true;
    }

    private void setMagicMobileBannerView(Entitlement entitlement) {
        Date date;
        Date date2;
        this.magicMobileBannerView.setVisibility(8);
        if (entitlement instanceof TicketEntitlement) {
            TicketEntitlement ticketEntitlement = (TicketEntitlement) entitlement;
            date = TicketsAndPassesDateUtils.getDate(this.time, ticketEntitlement.getValidStartDate());
            date2 = TicketsAndPassesDateUtils.getDate(this.time, ticketEntitlement.getValidEndDate());
        } else if (entitlement instanceof MainEntrancePassEntitlement) {
            MainEntrancePassEntitlement mainEntrancePassEntitlement = (MainEntrancePassEntitlement) entitlement;
            date = TicketsAndPassesDateUtils.getDate(this.time, mainEntrancePassEntitlement.getFormattedStartDate());
            date2 = TicketsAndPassesDateUtils.getDate(this.time, mainEntrancePassEntitlement.getFormattedDate());
        } else if (entitlement instanceof AnnualPassEntitlement) {
            AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) entitlement;
            date = TicketsAndPassesDateUtils.getDate(this.time, annualPassEntitlement.getFormattedStartDate());
            date2 = TicketsAndPassesDateUtils.getDate(this.time, annualPassEntitlement.getFormattedDate());
        } else {
            date = null;
            date2 = null;
        }
        if (date == null || date2 == null) {
            return;
        }
        setupLayout(date, date2);
    }

    private void setupLayout(Date date, Date date2) {
        if (this.isMediaReadinessModuleEnabled) {
            return;
        }
        if (!this.entitlement.isCertificate() || this.isCertWalletCtaOrModuleEnabled) {
            String entitlementDaysClassification = this.entitlement.getEntitlementDaysClassification();
            Date time = this.time.x().getTime();
            if (this.magicMobileBannerDaysFromStart <= -1 || this.entitlement.getUseCount() != 0) {
                return;
            }
            if (!(this.entitlement.isCertificate() && this.isCertWalletCtaOrModuleEnabled) && this.magicMobileBannerExcludeList.contains(entitlementDaysClassification)) {
                return;
            }
            if (TicketsAndPassesDateUtils.isSameDate(date2, time) || date2.after(time)) {
                Date dateA = this.time.a(time, 5, this.magicMobileBannerDaysFromStart);
                if (TicketsAndPassesDateUtils.isSameDate(dateA, date) || dateA.after(date)) {
                    this.magicMobileBannerView.setVisibility(isVisible() ? 0 : 8);
                }
            }
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.MAGIC_MOBILE_BANNER;
    }

    public void setFriendsList(List<UIFriend> list) {
        this.friendsList = list;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public void setViewEnable(boolean z) {
        this.magicMobileBannerView.setAlpha(z ? 1.0f : 0.5f);
        this.magicMobileBannerView.setEnabled(z);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.entitlement = entitlement;
        setMagicMobileBannerView(entitlement);
    }
}
