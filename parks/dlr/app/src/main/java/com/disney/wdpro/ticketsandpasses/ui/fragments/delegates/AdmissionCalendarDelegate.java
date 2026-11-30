package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.data.ReservationData;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.BlockoutCalendar;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class AdmissionCalendarDelegate extends CallToAction implements TicketsAndPassesViewDelegate {
    private final k analyticsHelper;
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final CalendarData calendarData;
    private final CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement currentEntitlement;
    private final TicketsAndPassesDelegateCallbackListener delegateCallbackListener;
    private boolean isLegacy = false;
    private final boolean isWDW;
    private final String labelHybridOptionAdmissionCalendarCTA;
    private final String labelHybridOptionMEPCalendarCTA;
    private final RemoteConfiguration remoteConfiguration;

    public AdmissionCalendarDelegate(TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CalendarData calendarData, boolean z) {
        this.analyticsHelper = kVar;
        this.delegateCallbackListener = ticketsAndPassesDelegateCallbackListener;
        this.remoteConfiguration = remoteConfiguration;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.appVersionUtils = aVar;
        this.calendarData = calendarData;
        this.isWDW = z;
        this.labelHybridOptionAdmissionCalendarCTA = couchbaseResourceManager.getActionCtaTrayString("admissionCalendarLabel");
        this.labelHybridOptionMEPCalendarCTA = couchbaseResourceManager.getActionCtaTrayString("mepCalendarLabel");
    }

    private List<String> getSelectedAPTypes() {
        ArrayList arrayListI = n1.i();
        arrayListI.add("platinum-annual-pass");
        arrayListI.add("platinum-plus-annual-pass");
        arrayListI.add("epcot-after4-pass");
        arrayListI.add("waterparks-after2-pass");
        arrayListI.add("water-parks-annual");
        return arrayListI;
    }

    private boolean hasBlockOutCalendar(Entitlement entitlement) {
        if (!(entitlement instanceof BlockoutCalendar)) {
            return false;
        }
        BlockoutCalendar blockoutCalendar = (BlockoutCalendar) entitlement;
        if (this.calendarData.getBlockoutDatesMap().get(blockoutCalendar.getCalendarId()) == null) {
            return false;
        }
        return !((List) this.calendarData.getBlockoutDatesMap().get(blockoutCalendar.getCalendarId())).isEmpty();
    }

    private boolean isAdmissionCalendarRequired() {
        boolean zEquals;
        if (this.isWDW && (isAnnualPass(this.currentEntitlement) || isMainEntrancePass(this.currentEntitlement))) {
            return false;
        }
        if (isMainEntrancePass(this.currentEntitlement)) {
            return true;
        }
        if (!isAnnualPass(this.currentEntitlement)) {
            return false;
        }
        boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPHybridBlockoutCalendar", String.class), false);
        boolean zEquals2 = Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAdmissionCalendar", Boolean.class));
        String passType = this.currentEntitlement.getPassType();
        if (zB) {
            zEquals = isSupportedApType(passType);
        } else {
            if (hasBlockOutCalendar(this.currentEntitlement) && (zB || zEquals2)) {
                return true;
            }
            if (!zEquals2 || !isRequireReservation(this.currentEntitlement)) {
                return false;
            }
            zEquals = passType.equals("signature-plus");
        }
        return !zEquals;
    }

    private boolean isAnnualPass(Entitlement entitlement) {
        return entitlement instanceof AnnualPassEntitlement;
    }

    private boolean isMainEntrancePass(Entitlement entitlement) {
        return entitlement instanceof MainEntrancePassEntitlement;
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

    private boolean isSupportedApType(String str) {
        return getSelectedAPTypes().contains(str);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.ADMISSION_CALENDAR;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public int iconStringResource() {
        return R.string.icon_calendar_month;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isEnabled() {
        return true;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public boolean isVisible() {
        return !"BLOCKED".equals(this.currentEntitlement.getStatus()) && isAdmissionCalendarRequired();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public void onClicked() {
        if (this.delegateCallbackListener != null) {
            k kVar = this.analyticsHelper;
            kVar.b("AdmissionCalendar", TicketsAndPassesAnalyticsUtils.getReservationAnalyticsContextData(kVar, this.currentEntitlement));
            if (this.currentEntitlement.getType() == Entitlement.Type.ANNUAL_PASS) {
                this.delegateCallbackListener.onAdmissionCalendarClicked(this.currentEntitlement.getPassType());
            } else if (this.currentEntitlement.getType() == Entitlement.Type.MAIN_ENTRANCE_PASS) {
                this.delegateCallbackListener.onMEPAccessCalendarClicked();
            }
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CallToAction
    public String text(Context context) {
        return (!isMainEntrancePass(this.currentEntitlement) || y.b(this.labelHybridOptionMEPCalendarCTA)) ? this.labelHybridOptionAdmissionCalendarCTA : this.labelHybridOptionMEPCalendarCTA;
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
