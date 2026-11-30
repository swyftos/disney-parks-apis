package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.general_ticket_sales_ui.ui.utils.TicketSalesAvailability;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class ma {
    private static final Map<ProductCategoryType, Integer> GUEST_GROUP_PRODUCT_CATEGORY_PHONE_NUMBER = b();
    protected final Locale originalDeviceLocale;

    private class a implements TicketSalesHostContext {
        private final Context context;
        private final GlobalResourceManager globalResourceManager;

        public String getAPRenewalsHelpDeskPhoneNumber() {
            return this.globalResourceManager.getHelpDeskNumber("annualPasses");
        }

        public int getButtonTextResourceIdForMobileWebUrl(ProductCategoryType productCategoryType) {
            return com.disney.wdpro.dlr.t.disney_land_url;
        }

        public GuestGroup getGuestGroup() {
            return GuestGroup.DLR;
        }

        public String getHelpDeskPhoneNumber(ProductCategoryType productCategoryType) {
            return ma.GUEST_GROUP_PRODUCT_CATEGORY_PHONE_NUMBER.containsKey(productCategoryType) ? this.context.getString(((Integer) ma.GUEST_GROUP_PRODUCT_CATEGORY_PHONE_NUMBER.get(productCategoryType)).intValue()) : this.globalResourceManager.getHelpDeskNumber("tickets");
        }

        public String getMobileWebTicketsUrl(ProductCategoryType productCategoryType) {
            return this.context.getString(com.disney.wdpro.dlr.t.dlr_mobile_web_tickets_url);
        }

        private a(Context context, GlobalResourceManager globalResourceManager) {
            this.context = context;
            this.globalResourceManager = globalResourceManager;
        }
    }

    public ma(Locale locale) {
        this.originalDeviceLocale = locale;
    }

    private static Map<ProductCategoryType, Integer> b() {
        HashMap mapT = com.google.common.collect.q1.t();
        mapT.put(ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS, Integer.valueOf(com.disney.wdpro.dlr.t.ticket_sales_helpdesk_phone_number));
        mapT.put(ProductCategoryType.ANNUAL_PASS_RENEWALS, Integer.valueOf(com.disney.wdpro.dlr.t.ap_renewal_help_desk_phone_number));
        mapT.put(ProductCategoryType.MAX_PASS, Integer.valueOf(com.disney.wdpro.dlr.t.ticket_sales_helpdesk_phone_number));
        mapT.put(ProductCategoryType.MEMORY_MAKER, Integer.valueOf(com.disney.wdpro.dlr.t.ticket_sales_helpdesk_phone_number));
        mapT.put(ProductCategoryType.PHOTO_PASS, Integer.valueOf(com.disney.wdpro.dlr.t.ticket_sales_helpdesk_phone_number));
        return mapT;
    }

    @Singleton
    protected com.disney.wdpro.commons.h c(Context context, com.disney.wdpro.commons.i iVar, RemoteConfiguration remoteConfiguration) {
        return new TicketSalesAvailability(context, iVar, this.originalDeviceLocale, remoteConfiguration);
    }

    @Singleton
    TicketSalesEnvironment d(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    TicketSalesHostContext e(Context context, GlobalResourceManager globalResourceManager) {
        return new a(context, globalResourceManager);
    }
}
