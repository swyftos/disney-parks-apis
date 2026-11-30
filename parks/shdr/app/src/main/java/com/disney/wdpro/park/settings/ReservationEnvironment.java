package com.disney.wdpro.park.settings;

import android.content.Context;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import com.disney.wdpro.shdr_binding_lib.BindingEnvironment;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ReservationEnvironment extends Environment implements HybridWebViewEnvironment, FacialPassEnvironment, BindingEnvironment {
    private String entitlementViewAssemblyServiceUrl;
    private String facialAcsUrl;
    private String facialEntitlementViewAssemblyServiceUrl;
    private String facialHtmlBaseUrl;
    private String facialPassServiceBaseUrl;
    private String facialPassServiceBaseUrlV2;
    private String scanBindingServiceUrl;
    private String staticBaseUrl;
    private String ticketAndPasServiceBaseUrl;
    private String ticketSalesPaymentMiddleWareNewTransactionUrl;

    public ReservationEnvironment() {
    }

    public ReservationEnvironment(ReservationEnvironment reservationEnvironment, DisneyLocale disneyLocale) {
        super(reservationEnvironment, disneyLocale);
        this.ticketSalesPaymentMiddleWareNewTransactionUrl = getUrlByRegExpression(reservationEnvironment.getTicketSalesPaymentMiddleWareNewTransactionUrl(), getServiceBaseUrl());
        this.facialEntitlementViewAssemblyServiceUrl = getUrlByFormat(reservationEnvironment.getFacialEntitlementViewAssemblyServiceUrl());
        this.facialPassServiceBaseUrl = getUrlByFormat(reservationEnvironment.getFacialPassServiceBaseUrl());
        this.facialPassServiceBaseUrlV2 = getUrlByFormat(reservationEnvironment.getFacialPassServiceBaseUrlV2());
        this.facialAcsUrl = getUrlByFormat(reservationEnvironment.getFacialAcsUrl());
        this.facialHtmlBaseUrl = getUrlByFormat(reservationEnvironment.getFacialHtmlBaseUrl());
        this.staticBaseUrl = getUrlByFormat(reservationEnvironment.getStaticBaseUrl());
        this.scanBindingServiceUrl = getUrlByFormat(reservationEnvironment.getScanBindingServiceUrl());
        this.entitlementViewAssemblyServiceUrl = getUrlByFormat(reservationEnvironment.getEntitlementViewAssemblyServiceUrl());
        this.ticketAndPasServiceBaseUrl = reservationEnvironment.getTicketAndPasServiceBaseUrl();
    }

    public static Settings createSettings(Context context, final DisneyLocale disneyLocale) {
        return new Settings<ReservationEnvironment>(context, disneyLocale) { // from class: com.disney.wdpro.park.settings.ReservationEnvironment.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.disney.wdpro.park.settings.Settings
            public ReservationEnvironment createNewEnvironment(Environment environment) {
                return new ReservationEnvironment((ReservationEnvironment) environment, disneyLocale);
            }

            @Override // com.disney.wdpro.park.settings.Settings
            protected Type getMapType() {
                return new TypeToken<HashMap<String, ReservationEnvironment>>() { // from class: com.disney.wdpro.park.settings.ReservationEnvironment.1.1
                }.getType();
            }
        };
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getEntitlementViewAssemblyServiceUrl() {
        return this.entitlementViewAssemblyServiceUrl;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getFacialAcsUrl() {
        return this.facialAcsUrl;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getFacialEntitlementViewAssemblyServiceUrl() {
        return this.facialEntitlementViewAssemblyServiceUrl;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getFacialHtmlBaseUrl() {
        return this.facialHtmlBaseUrl;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getFacialPassServiceBaseUrl() {
        return this.facialPassServiceBaseUrl;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getFacialPassServiceBaseUrlV2() {
        return this.facialPassServiceBaseUrlV2;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getRedeemSuccessBindingServiceUrl() {
        return this.scanBindingServiceUrl;
    }

    @Override // com.disney.wdpro.shdr_binding_lib.BindingEnvironment
    public String getScanBindingServiceUrl() {
        return this.scanBindingServiceUrl;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getStaticBaseUrl() {
        return this.staticBaseUrl;
    }

    @Override // com.disney.wdpro.facialpass.service.FacialPassEnvironment
    public String getTicketAndPasServiceBaseUrl() {
        return this.ticketAndPasServiceBaseUrl;
    }

    @Override // com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment
    public String getTicketSalesPaymentMiddleWareNewTransactionUrl() {
        return this.ticketSalesPaymentMiddleWareNewTransactionUrl;
    }

    public void setFacialEntitlementViewAssemblyServiceUrl(String str) {
        this.facialEntitlementViewAssemblyServiceUrl = str;
    }

    public void setFacialPassServiceBaseUrlV2(String str) {
        this.facialPassServiceBaseUrlV2 = str;
    }

    public void setScanBindingServiceUrl(String str) {
        this.scanBindingServiceUrl = str;
    }
}
