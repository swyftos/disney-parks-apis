package com.disney.wdpro.secommerce.mvp.presenters;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.h;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.mvp.models.WaitingRoomIds;
import com.disney.wdpro.secommerce.mvp.models.WaitingRoomIdsDeserializer;
import com.disney.wdpro.secommerce.mvp.views.SpecialEventsTicketView;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Bus;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Instrumented
public class SpecialEventsTicketPresenter extends SpecialEventsCommercePresenter<SpecialEventsTicketView> {
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private BrickItem brickItem;
    private boolean enableSpecialEvents;
    private GlobalResourceManager globalResourceManager;
    private String minAppVersion;
    private String productType;
    private RemoteConfiguration remoteConfiguration;
    private int selectedViewYPosition;
    private SpecialEventCommerceConfiguration specialEventCommerceConfiguration;
    private h ticketSalesAvailability;

    @Inject
    protected SpecialEventsTicketPresenter(Bus bus, RemoteConfiguration remoteConfiguration, h hVar, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, com.disney.wdpro.commons.utils.a aVar, GlobalResourceManager globalResourceManager) {
        super(bus);
        this.remoteConfiguration = remoteConfiguration;
        this.ticketSalesAvailability = hVar;
        this.specialEventCommerceConfiguration = specialEventCommerceConfiguration;
        this.appVersionUtils = aVar;
        this.globalResourceManager = globalResourceManager;
    }

    private void handleNavigation() {
        ((SpecialEventsTicketView) this.view).hideErrorBanner();
        if (this.specialEventCommerceConfiguration.getThemePark() == DisneyThemePark.WDW && !this.ticketSalesAvailability.isTicketSalesAvailable()) {
            ((SpecialEventsTicketView) this.view).navigateToBrowser(SpecialEventCommerceConstants.DISNEY_WORLD_EVENT_TOURS, true);
            return;
        }
        if (!this.enableSpecialEvents) {
            ((SpecialEventsTicketView) this.view).navigateToDownScreen();
            return;
        }
        if (!this.appVersionUtils.b(this.minAppVersion, false)) {
            ((SpecialEventsTicketView) this.view).navigateToDownScreen();
            return;
        }
        if (this.productType == null) {
            this.productType = SpecialEventCommerceConstants.LISTING;
        }
        if (needsToQueue()) {
            ((SpecialEventsTicketView) this.view).initializeQueueIt(this.productType);
        } else {
            loadPage();
        }
    }

    public String getWaitingRoomByProductTypeId(String str) {
        if (y.b((String) this.remoteConfiguration.getAsType("specialEventsWaitingRoomIds", String.class))) {
            return "";
        }
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(WaitingRoomIds.class, new WaitingRoomIdsDeserializer()).create();
        String str2 = (String) this.remoteConfiguration.getAsType("specialEventsWaitingRoomIds", String.class);
        WaitingRoomIds waitingRoomIds = (WaitingRoomIds) (gsonCreate == null ? gsonCreate.fromJson(str2, WaitingRoomIds.class) : GsonInstrumentation.fromJson(gsonCreate, str2, WaitingRoomIds.class));
        return (!waitingRoomIds.containsKey(str) || y.b(waitingRoomIds.get(str))) ? "" : waitingRoomIds.get(str);
    }

    public void init(Context context, String str) {
        this.productType = str;
        this.enableSpecialEvents = Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableSpecialEventTickets", Boolean.class));
        this.minAppVersion = (String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEvents", String.class);
        handleNavigation();
    }

    public void loadPage() {
        if (this.view == 0) {
            return;
        }
        String str = this.productType;
        if (str == null || str.equals(SpecialEventCommerceConstants.LISTING)) {
            ((SpecialEventsTicketView) this.view).navigateToSpecialEventTicketsListing();
            return;
        }
        BrickItem brickItem = this.brickItem;
        if (brickItem == null) {
            ((SpecialEventsTicketView) this.view).navigateToSpecialEventsConfiguration(this.productType);
        } else {
            ((SpecialEventsTicketView) this.view).navigateToSpecialEventsConfiguration(brickItem, this.selectedViewYPosition);
        }
    }

    public boolean needsToQueue() {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsWaitingRoom", String.class), false) && !y.b(getWaitingRoomByProductTypeId(this.productType));
    }

    public void setBrickItem(BrickItem brickItem) {
        this.brickItem = brickItem;
    }

    public void setProductType(String str) {
        this.productType = str;
    }

    public void setSelectedViewYPosition(int i) {
        this.selectedViewYPosition = i;
    }
}
