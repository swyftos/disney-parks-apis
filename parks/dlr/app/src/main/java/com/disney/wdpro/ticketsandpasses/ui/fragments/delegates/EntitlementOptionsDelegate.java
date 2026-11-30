package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAProvider;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CTASection;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class EntitlementOptionsDelegate implements TicketsAndPassesViewDelegate {
    private AdmissionCalendarDelegate admissionCalendarDelegate;
    private ChangeTicketDelegate changeTicketDelegate;
    private LinearLayout confirmationContainer;
    private CTASection ctaSection;
    private Entitlement currentEntitlement;
    private DeleteDelegate deleteDelegate;
    private View entitlementOptionsView;
    private boolean footerFinePrintSeparatorVisible;
    private View horizontalSeparator;
    private MagicMobileDelegate magicMobileDelegate;
    private MakeParkReservationDelegate makeParkReservationDelegate;
    private ReassignDelegate reassignDelegate;
    private ReserveDaysDelegate reserveDaysDelegate;
    private final TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private UpgradePassDelegate upgradePassDelegate;

    public EntitlementOptionsDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, List<TicketsAndPassesViewDelegate> list, boolean z, boolean z2, boolean z3, CouchbaseResourceManager couchbaseResourceManager, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, String str, x xVar, CalendarData calendarData, String str2) {
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        View viewInflate = layoutInflater.inflate(R.layout.include_entitlement_options_view, viewGroup, false);
        this.entitlementOptionsView = viewInflate;
        this.ctaSection = (CTASection) viewInflate.findViewById(R.id.entitlement_option);
        this.confirmationContainer = (LinearLayout) this.entitlementOptionsView.findViewById(R.id.confirmation_container);
        this.horizontalSeparator = this.entitlementOptionsView.findViewById(R.id.horizontal_separator);
        viewGroup.addView(this.entitlementOptionsView);
        boolean zB = aVar.b((String) remoteConfiguration.getAsType("minAppVersionForEntitlementDaysClassification", String.class), false);
        this.makeParkReservationDelegate = new MakeParkReservationDelegate(ticketsAndPassesDelegateCallbackListener, kVar, ticketsAndPassesConfiguration, couchbaseResourceManager, xVar, str2);
        this.changeTicketDelegate = new ChangeTicketDelegate(ticketsAndPassesDelegateCallbackListener, kVar, couchbaseResourceManager, remoteConfiguration, aVar, z, str, ticketsAndPassesConfiguration, xVar);
        this.upgradePassDelegate = new UpgradePassDelegate(ticketsAndPassesDelegateCallbackListener, kVar, ticketsAndPassesConfiguration, couchbaseResourceManager, str);
        this.reserveDaysDelegate = new ReserveDaysDelegate(ticketsAndPassesDelegateCallbackListener, kVar, couchbaseResourceManager, remoteConfiguration);
        DisneyThemePark themePark = ticketsAndPassesConfiguration.getThemePark();
        DisneyThemePark disneyThemePark = DisneyThemePark.WDW;
        this.admissionCalendarDelegate = new AdmissionCalendarDelegate(ticketsAndPassesDelegateCallbackListener, kVar, couchbaseResourceManager, remoteConfiguration, aVar, calendarData, themePark == disneyThemePark);
        this.reassignDelegate = new ReassignDelegate(ticketsAndPassesDelegateCallbackListener, kVar, couchbaseResourceManager, z2);
        this.magicMobileDelegate = new MagicMobileDelegate(ticketsAndPassesDelegateCallbackListener, kVar, couchbaseResourceManager, str, xVar, ticketsAndPassesConfiguration.getThemePark() == disneyThemePark && !couchbaseResourceManager.isMediaReadinessModuleEnabled(), zB);
        this.deleteDelegate = new DeleteDelegate(layoutInflater, this.confirmationContainer, ticketsAndPassesDelegateCallbackListener, kVar, str, couchbaseResourceManager, z3);
        list.add(this.changeTicketDelegate);
        list.add(this.upgradePassDelegate);
        list.add(this.makeParkReservationDelegate);
        list.add(this.reserveDaysDelegate);
        list.add(this.admissionCalendarDelegate);
        list.add(this.reassignDelegate);
        list.add(this.magicMobileDelegate);
        list.add(this.deleteDelegate);
    }

    private boolean isAnnualPass(Entitlement entitlement) {
        return entitlement instanceof AnnualPassEntitlement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$update$0(List list) {
        if (this.changeTicketDelegate.isVisible()) {
            list.add(this.changeTicketDelegate);
        }
        if (this.upgradePassDelegate.isVisible()) {
            list.add(this.upgradePassDelegate);
        }
        if (this.makeParkReservationDelegate.isVisible()) {
            list.add(this.makeParkReservationDelegate);
        }
        if (this.reserveDaysDelegate.isVisible()) {
            list.add(this.reserveDaysDelegate);
        }
        if (this.admissionCalendarDelegate.isVisible()) {
            list.add(this.admissionCalendarDelegate);
        }
        if (this.reassignDelegate.isVisible()) {
            list.add(this.reassignDelegate);
        }
        if (this.magicMobileDelegate.isVisible()) {
            list.add(this.magicMobileDelegate);
        }
        if (this.deleteDelegate.isVisible()) {
            list.add(this.deleteDelegate);
        }
        return list;
    }

    public int getDeleteConfirmationHeight() {
        return this.deleteDelegate.getConfirmationHeight();
    }

    public int getEntitlementOptionsHeight() {
        return this.ctaSection.getHeight();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.ENTITLEMENT_OPTION;
    }

    public void hideDeleteConfirmation() {
        this.deleteDelegate.hideConfirmation();
    }

    public void setChangeTicketDelegateEnable(boolean z) {
        this.changeTicketDelegate.setEnabled(z);
        this.ctaSection.forceRedraw();
    }

    public void setFooterFinePrintSeparatorVisible(boolean z) {
        this.footerFinePrintSeparatorVisible = z;
    }

    public void setFriendsList(List<UIFriend> list) {
        MagicMobileDelegate magicMobileDelegate = this.magicMobileDelegate;
        if (magicMobileDelegate != null) {
            magicMobileDelegate.setFriendsList(list);
        }
    }

    public void setProfile(Profile profile) {
        MagicMobileDelegate magicMobileDelegate = this.magicMobileDelegate;
        if (magicMobileDelegate != null) {
            magicMobileDelegate.setProfile(profile);
        }
    }

    public void setViewEnable(boolean z) {
        this.ctaSection.setAlpha(z ? 1.0f : 0.5f);
        this.ctaSection.setEnabled(z);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.currentEntitlement = entitlement;
        final ArrayList arrayListI = n1.i();
        this.ctaSection.setUpCTAs(new CTAProvider() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.a
            @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAProvider
            public final List getCTAs() {
                return this.a.lambda$update$0(arrayListI);
            }
        });
        this.ctaSection.setCtaListener(new CTASection.CTAListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.b
            @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CTASection.CTAListener
            public final void onCallToActionClicked(CallToAction callToAction) {
                callToAction.onClicked();
            }
        });
        this.horizontalSeparator.setVisibility((this.currentEntitlement.getType() != Entitlement.Type.TICKET || this.ticketsAndPassesConfiguration.getThemePark() != DisneyThemePark.WDW) && this.currentEntitlement.getType() != Entitlement.Type.MAIN_ENTRANCE_PASS && !arrayListI.isEmpty() && !this.footerFinePrintSeparatorVisible ? 0 : 8);
        this.entitlementOptionsView.setVisibility(arrayListI.isEmpty() ? 8 : 0);
    }
}
