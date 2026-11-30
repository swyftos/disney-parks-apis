package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.BlockoutCalendar;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class NoBlockOutDelegate implements TicketsAndPassesViewDelegate {
    private final k analyticsHelper;
    private AnnualPassEntitlement annualPassEntitlement;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private Map<String, String> blockoutMessagingLabelMap;
    private CalendarData calendarData;
    private CouchbaseResourceManager couchbaseResourceManager;
    private boolean isAPHybridBlockoutCalendarEnabled;
    private TextView noBlockOutDatesLabel;
    private View noBlockoutView;
    private RemoteConfiguration remoteConfiguration;

    public NoBlockOutDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarData calendarData, k kVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CouchbaseResourceManager couchbaseResourceManager) {
        this.analyticsHelper = kVar;
        this.calendarData = calendarData;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.noBlockoutView = layoutInflater.inflate(R.layout.include_no_blockout_date_message, viewGroup, false);
        initBlockoutMessagingLabelMap();
        this.noBlockOutDatesLabel = (TextView) this.noBlockoutView.findViewById(R.id.txt_rubik_no_block_out_dates);
        viewGroup.addView(this.noBlockoutView);
        this.isAPHybridBlockoutCalendarEnabled = aVar.b((String) remoteConfiguration.getAsType("minAppVersionForAPHybridBlockoutCalendar", String.class), false);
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

    private void initBlockoutMessagingLabelMap() {
        HashMap map = new HashMap();
        this.blockoutMessagingLabelMap = map;
        map.put("signature-plus", this.couchbaseResourceManager.getReservationsNoBlockoutDatesString("signaturePlus"));
        this.blockoutMessagingLabelMap.put("platinum-annual-pass", this.couchbaseResourceManager.getReservationsNoBlockoutDatesString("platinum"));
        this.blockoutMessagingLabelMap.put("platinum-plus-annual-pass", this.couchbaseResourceManager.getReservationsNoBlockoutDatesString("platinumPlus"));
        this.blockoutMessagingLabelMap.put("epcot-after4-pass", this.couchbaseResourceManager.getReservationsNoBlockoutDatesString("epcotAfter4"));
        this.blockoutMessagingLabelMap.put("waterparks-after2-pass", this.couchbaseResourceManager.getReservationsNoBlockoutDatesString("waterParksAfter2"));
        this.blockoutMessagingLabelMap.put("water-parks-annual", this.couchbaseResourceManager.getReservationsNoBlockoutDatesString("waterParks"));
    }

    private boolean isHybridToggleEnabled() {
        return Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAdmissionCalendar", Boolean.class)) || this.isAPHybridBlockoutCalendarEnabled;
    }

    private boolean isSupportedApType(String str) {
        return getSelectedAPTypes().contains(str);
    }

    private void updateNoBlockOutDatesLabel(String str) {
        if (this.blockoutMessagingLabelMap.containsKey(str)) {
            this.noBlockOutDatesLabel.setText(this.blockoutMessagingLabelMap.get(str));
        } else {
            this.noBlockOutDatesLabel.setText(this.couchbaseResourceManager.getReservationsString("noBlockoutDatesOrReservations"));
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.NO_BLOCK_OUT;
    }

    public boolean isNoBlockOutViewRequired(Entitlement entitlement) {
        if (!(entitlement instanceof AnnualPassEntitlement)) {
            return false;
        }
        this.annualPassEntitlement = (AnnualPassEntitlement) entitlement;
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableNoBlockoutMessaging", Boolean.class)) && this.isAPHybridBlockoutCalendarEnabled) {
            return isSupportedApType(this.annualPassEntitlement.getPassType());
        }
        if (!this.annualPassEntitlement.getPassType().equals("signature-plus")) {
            return false;
        }
        BlockoutCalendar blockoutCalendar = (BlockoutCalendar) entitlement;
        if (this.calendarData.getBlockoutDatesMap().get(blockoutCalendar.getCalendarId()) == null || ((List) this.calendarData.getBlockoutDatesMap().get(blockoutCalendar.getCalendarId())).isEmpty()) {
            return isHybridToggleEnabled();
        }
        return false;
    }

    public void setViewState(boolean z) {
        this.noBlockOutDatesLabel.setAlpha(z ? 1.0f : 0.5f);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.noBlockoutView.setVisibility(isNoBlockOutViewRequired(entitlement) ? 0 : 8);
        if (entitlement instanceof AnnualPassEntitlement) {
            AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) entitlement;
            this.annualPassEntitlement = annualPassEntitlement;
            updateNoBlockOutDatesLabel(annualPassEntitlement.getPassType());
        }
    }
}
