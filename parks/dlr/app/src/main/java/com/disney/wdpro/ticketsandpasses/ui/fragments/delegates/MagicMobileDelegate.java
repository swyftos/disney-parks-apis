package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction;
import com.disney.wdpro.ticketsandpasses.utils.EntitlementOwnershipHelper;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class MagicMobileDelegate extends CallToAction implements TicketsAndPassesViewDelegate {
    private final k analyticsHelper;
    private final CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement currentEntitlement;
    private final TicketsAndPassesDelegateCallbackListener delegateCallbackListener;
    private List<UIFriend> friendsList;
    private final boolean isCertWalletCtaOrModuleEnabled;
    private boolean isEntitlementDaysClassificationEnabled;
    private boolean isMagicMobileAvailable;
    private String labelAddToDevice;
    private int magicMobileBannerDaysFromStart;
    private List<String> magicMobileBannerExcludeList;
    private Profile profile;
    private final x time;
    private final String userSwid;

    public MagicMobileDelegate(TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, CouchbaseResourceManager couchbaseResourceManager, String str, x xVar, boolean z, boolean z2) {
        this.magicMobileBannerDaysFromStart = -1;
        this.delegateCallbackListener = ticketsAndPassesDelegateCallbackListener;
        this.analyticsHelper = kVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.userSwid = str;
        this.time = xVar;
        this.isMagicMobileAvailable = z;
        this.isEntitlementDaysClassificationEnabled = z2;
        this.isCertWalletCtaOrModuleEnabled = couchbaseResourceManager.isCertWalletCtaOrModuleEnabled();
        String config = couchbaseResourceManager.getConfig("magicMobileBannerDaysFromStart");
        try {
            this.magicMobileBannerDaysFromStart = y.b(config) ? -1 : Integer.valueOf(config).intValue();
        } catch (Exception unused) {
            this.magicMobileBannerDaysFromStart = -1;
        }
        String config2 = couchbaseResourceManager.getConfig("magicMobileBannerExcludeList");
        this.magicMobileBannerExcludeList = config2.isEmpty() ? n1.i() : config2.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config2.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config2);
    }

    private boolean isCertificate() {
        if (this.isEntitlementDaysClassificationEnabled) {
            return this.currentEntitlement.isCertificate();
        }
        return this.currentEntitlement.getAlternateIdentifierSku().equals(this.currentEntitlement.getSku()) && this.currentEntitlement.isAddToDeviceHidden();
    }

    private boolean isMagicMobileBannerVisible() {
        Date date;
        Date date2;
        if (this.magicMobileBannerDaysFromStart > -1 && this.currentEntitlement.getUseCount() == 0) {
            String entitlementDaysClassification = this.currentEntitlement.getEntitlementDaysClassification();
            Date time = this.time.x().getTime();
            TicketEntitlement ticketEntitlement = this.currentEntitlement;
            if (ticketEntitlement instanceof TicketEntitlement) {
                date = TicketsAndPassesDateUtils.getDate(this.time, ticketEntitlement.getValidStartDate());
                date2 = TicketsAndPassesDateUtils.getDate(this.time, this.currentEntitlement.getValidEndDate());
            } else if (ticketEntitlement instanceof MainEntrancePassEntitlement) {
                date = TicketsAndPassesDateUtils.getDate(this.time, ((MainEntrancePassEntitlement) ticketEntitlement).getFormattedStartDate());
                date2 = TicketsAndPassesDateUtils.getDate(this.time, this.currentEntitlement.getFormattedDate());
            } else if (ticketEntitlement instanceof AnnualPassEntitlement) {
                date = TicketsAndPassesDateUtils.getDate(this.time, ((AnnualPassEntitlement) ticketEntitlement).getFormattedStartDate());
                date2 = TicketsAndPassesDateUtils.getDate(this.time, this.currentEntitlement.getFormattedDate());
            } else {
                date = null;
                date2 = null;
            }
            if (date != null && date2 != null && !this.magicMobileBannerExcludeList.contains(entitlementDaysClassification) && (TicketsAndPassesDateUtils.isSameDate(date2, time) || date2.after(time))) {
                Date dateA = this.time.a(time, 5, this.magicMobileBannerDaysFromStart);
                if (EntitlementOwnershipHelper.isOwnedOrManagedByLoggedInGuest(this.currentEntitlement, this.userSwid, this.profile, this.friendsList) && !TicketsAndPassesDateUtils.isEntitlementExpired(this.currentEntitlement, this.time) && !this.currentEntitlement.isAddToDeviceHidden() && !"BLOCKED".equals(this.currentEntitlement.getStatus()) && (TicketsAndPassesDateUtils.isSameDate(dateA, date) || dateA.after(date))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isMagicMobileEnabled() {
        return (!EntitlementOwnershipHelper.isOwnedOrManagedByLoggedInGuest(this.currentEntitlement, this.userSwid, this.profile, this.friendsList) || TicketsAndPassesDateUtils.isEntitlementExpired(this.currentEntitlement, this.time) || isCertificate() || this.currentEntitlement.isAddToDeviceHidden() || "BLOCKED".equals(this.currentEntitlement.getStatus())) ? false : true;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.MAGIC_MOBILE;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int iconStringResource() {
        return R.string.icon_magic_mobile;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isEnabled() {
        return isMagicMobileEnabled();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isVisible() {
        return (!isCertificate() || this.isCertWalletCtaOrModuleEnabled) && this.isMagicMobileAvailable && !y.b(this.labelAddToDevice) && !isMagicMobileBannerVisible();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public void onClicked() {
        TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener = this.delegateCallbackListener;
        if (ticketsAndPassesDelegateCallbackListener != null) {
            ticketsAndPassesDelegateCallbackListener.onMagicMobileClicked();
            HashMap mapT = q1.t();
            mapT.put("link.category", "TktsandPass");
            this.analyticsHelper.b("AddToDevice", mapT);
        }
    }

    public void setFriendsList(List<UIFriend> list) {
        this.friendsList = list;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public String text(Context context) {
        return this.labelAddToDevice;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int textResource() {
        return 0;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        CouchbaseResourceManager couchbaseResourceManager;
        String str;
        this.currentEntitlement = entitlement;
        if (entitlement instanceof TicketEntitlement) {
            couchbaseResourceManager = this.couchbaseResourceManager;
            str = "useTicketLabel";
        } else {
            couchbaseResourceManager = this.couchbaseResourceManager;
            str = "usePassLabel";
        }
        this.labelAddToDevice = couchbaseResourceManager.getActionCtaTrayString(str);
    }
}
