package com.disney.wdpro.ticketcommerce;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.Calendar;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCommerceConfigurationBuilder {
    private IntentNavigationEntry apUpgradeNavigationEntry;
    private String buttonTextForMobileWebUrl;
    private DisneyThemePark disneyThemePark;
    private boolean env2;
    private NavigationEntry fastPassNavigationEntry;
    private boolean newRelicAnalyticsTrackerEnabled;
    private boolean screenRecordingEnabled;
    private NavigationEntry ticketAndPassesNavigationEntry;
    private String ticketCommerceHelpDeskPhoneNumber;
    private String ticketCommerceMobileWebTicketsURL;
    private Calendar ticketSalesSellableDate;

    public TicketCommerceConfiguration build() {
        return new TicketCommerceConfiguration() { // from class: com.disney.wdpro.ticketcommerce.TicketCommerceConfigurationBuilder.1
            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public IntentNavigationEntry getAPUpgradeNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment) {
                return TicketCommerceConfigurationBuilder.this.apUpgradeNavigationEntry;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public String getButtonTextForMobileWebUrl() {
                return TicketCommerceConfigurationBuilder.this.buttonTextForMobileWebUrl;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public NavigationEntry getFastPassNavigationEntry() {
                return TicketCommerceConfigurationBuilder.this.fastPassNavigationEntry;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public DisneyThemePark getThemePark() {
                return TicketCommerceConfigurationBuilder.this.disneyThemePark;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public NavigationEntry getTicketAndPassesNavigationEntry() {
                return TicketCommerceConfigurationBuilder.this.ticketAndPassesNavigationEntry;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public String getTicketCommerceHelpDeskPhoneNumber() {
                return TicketCommerceConfigurationBuilder.this.ticketCommerceHelpDeskPhoneNumber;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public String getTicketCommerceMobileWebTicketsURL() {
                return TicketCommerceConfigurationBuilder.this.ticketCommerceMobileWebTicketsURL;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public Calendar getTicketSalesSellableDate() {
                return TicketCommerceConfigurationBuilder.this.ticketSalesSellableDate;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public boolean isNewRelicAnalyticsTrackerEnabled() {
                return TicketCommerceConfigurationBuilder.this.newRelicAnalyticsTrackerEnabled;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public boolean isScreenRecordingEnabled() {
                return TicketCommerceConfigurationBuilder.this.screenRecordingEnabled;
            }

            @Override // com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration
            public boolean useEnv2() {
                return TicketCommerceConfigurationBuilder.this.env2;
            }
        };
    }

    public TicketCommerceConfigurationBuilder setApUpgradeNavigationEntry(IntentNavigationEntry intentNavigationEntry) {
        this.apUpgradeNavigationEntry = intentNavigationEntry;
        return this;
    }

    public TicketCommerceConfigurationBuilder setButtonTextForMobileWebUrl(String str) {
        this.buttonTextForMobileWebUrl = str;
        return this;
    }

    public TicketCommerceConfigurationBuilder setDisneyThemePark(DisneyThemePark disneyThemePark) {
        this.disneyThemePark = disneyThemePark;
        return this;
    }

    public TicketCommerceConfigurationBuilder setEnv2(boolean z) {
        this.env2 = z;
        return this;
    }

    public TicketCommerceConfigurationBuilder setFastPassNavigationEntry(NavigationEntry navigationEntry) {
        this.fastPassNavigationEntry = navigationEntry;
        return this;
    }

    public TicketCommerceConfigurationBuilder setNewRelicAnalyticsTrackerEnabled(boolean z) {
        this.newRelicAnalyticsTrackerEnabled = z;
        return this;
    }

    public TicketCommerceConfigurationBuilder setScreenRecordingEnabled(boolean z) {
        this.screenRecordingEnabled = z;
        return this;
    }

    public TicketCommerceConfigurationBuilder setTicketAndPassesNavigationEntry(NavigationEntry navigationEntry) {
        this.ticketAndPassesNavigationEntry = navigationEntry;
        return this;
    }

    public TicketCommerceConfigurationBuilder setTicketCommerceHelpDeskPhoneNumber(String str) {
        this.ticketCommerceHelpDeskPhoneNumber = str;
        return this;
    }

    public TicketCommerceConfigurationBuilder setTicketCommerceMobileWebTicketsURL(String str) {
        this.ticketCommerceMobileWebTicketsURL = str;
        return this;
    }

    public TicketCommerceConfigurationBuilder setTicketSalesSellableDate(Calendar calendar) {
        this.ticketSalesSellableDate = calendar;
        return this;
    }
}
