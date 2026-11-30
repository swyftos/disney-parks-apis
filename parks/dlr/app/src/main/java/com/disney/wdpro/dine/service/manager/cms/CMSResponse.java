package com.disney.wdpro.dine.service.manager.cms;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CMSResponse {
    private static final String CMS_KEY_DOWN_FOR_MAINTENANCE_GLOBAL_ERROR_MESSAGE = ".downForMaintenance.dineReservations.global.error";
    private static final String CMS_KEY_DOWN_FOR_MAINTENANCE_GLOBAL_ERROR_TITLE = ".downForMaintenance.dineReservations.global.errorTitle";
    private static final String CMS_KEY_DOWN_FOR_MAINTENANCE_MOBILE_ERROR_MESSAGE = ".downForMaintenance.dineReservations.mobile.error";
    private static final String CMS_KEY_DOWN_FOR_MAINTENANCE_MOBILE_ERROR_TITLE = ".downForMaintenance.dineReservations.mobile.errorTitle";
    public static final String DLR_CMS_RESOURCES_PREFIX = "dlr.site.cmsResourceBundle";
    public static final String WDW_CMS_RESOURCES_PREFIX = "wdw.site.cmsResourceBundle";

    @SerializedName("wdw.site.cmsResourceBundle.downForMaintenance.dineReservations.global.errorTitle")
    private p<String> wdwDownForMaintenanceGlobalErrorTitle = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.downForMaintenance.dineReservations.global.error")
    private p<String> wdwDownForMaintenanceGlobalErrorMessage = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.downForMaintenance.dineReservations.mobile.errorTitle")
    private p<String> wdwDownForMaintenanceMobileErrorTitle = p.a();

    @SerializedName("wdw.site.cmsResourceBundle.downForMaintenance.dineReservations.mobile.error")
    private p<String> wdwDownForMaintenanceMobileErrorMessage = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.downForMaintenance.dineReservations.global.errorTitle")
    private p<String> dlrDownForMaintenanceGlobalErrorTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.downForMaintenance.dineReservations.global.error")
    private p<String> dlrDownForMaintenanceGlobalErrorMessage = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.downForMaintenance.dineReservations.mobile.errorTitle")
    private p<String> dlrDownForMaintenanceMobileErrorTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.downForMaintenance.dineReservations.mobile.error")
    private p<String> dlrDownForMaintenanceMobileErrorMessage = p.a();

    public String getDlrDownForMaintenanceGlobalErrorMessage() {
        return (String) this.dlrDownForMaintenanceGlobalErrorMessage.h();
    }

    public String getDlrDownForMaintenanceGlobalErrorTitle() {
        return (String) this.dlrDownForMaintenanceGlobalErrorTitle.h();
    }

    public String getDlrDownForMaintenanceMobileErrorMessage() {
        return (String) this.dlrDownForMaintenanceMobileErrorMessage.h();
    }

    public String getDlrDownForMaintenanceMobileErrorTitle() {
        return (String) this.dlrDownForMaintenanceMobileErrorTitle.h();
    }

    public String getWdwDownForMaintenanceGlobalErrorMessage() {
        return (String) this.wdwDownForMaintenanceGlobalErrorMessage.h();
    }

    public String getWdwDownForMaintenanceGlobalErrorTitle() {
        return (String) this.wdwDownForMaintenanceGlobalErrorTitle.h();
    }

    public String getWdwDownForMaintenanceMobileErrorMessage() {
        return (String) this.wdwDownForMaintenanceMobileErrorMessage.h();
    }

    public String getWdwDownForMaintenanceMobileErrorTitle() {
        return (String) this.wdwDownForMaintenanceMobileErrorTitle.h();
    }
}
