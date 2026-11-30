package com.disney.wdpro.general_ticket_sales_ui.ui.utils;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.h;
import com.disney.wdpro.commons.i;
import com.google.common.base.y;
import java.util.Locale;
import java.util.MissingResourceException;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class TicketSalesAvailability implements h {
    private Context context;
    private Locale originalDeviceLocale;
    private RemoteConfiguration remoteConfiguration;
    private i ticketSalesGeolocationConfiguration;

    public TicketSalesAvailability(Context context, i iVar, Locale locale, RemoteConfiguration remoteConfiguration) {
        this.context = context;
        this.ticketSalesGeolocationConfiguration = iVar;
        this.originalDeviceLocale = locale;
        this.remoteConfiguration = remoteConfiguration;
    }

    private boolean isCurrentLocationAllowed() {
        String strC = com.disney.wdpro.commons.monitor.h.c(this.context);
        if (!y.b(strC)) {
            return this.ticketSalesGeolocationConfiguration.isTicketSalesAllowedInCountryCode(strC);
        }
        try {
            return this.ticketSalesGeolocationConfiguration.isTicketSalesAllowedInCountryCode(this.originalDeviceLocale.getCountry());
        } catch (MissingResourceException unused) {
            return false;
        }
    }

    public String getCountryCode() {
        String strC = com.disney.wdpro.commons.monitor.h.c(this.context);
        return y.b(strC) ? this.originalDeviceLocale.getCountry() : strC;
    }

    public boolean isAPCommerceAvailable() {
        return isCurrentLocationAllowed() && Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAnnualPassportCommerce", Boolean.class));
    }

    public boolean isBuyAnnualPassesAvailable() {
        return isAPCommerceAvailable() && Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAnnualPassportSales", Boolean.class));
    }

    public boolean isTicketSalesAvailable() {
        return isCurrentLocationAllowed();
    }
}
