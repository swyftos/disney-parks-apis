package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class APBlockoutConfigurationCMSContent implements Serializable {

    @SerializedName("passes-blockout-dates.shared.blockoutNotification.title")
    private p<String> blockoutNotificationTitle = p.a();

    @SerializedName("passes-blockout-dates.shared.blockoutNotification.description")
    private p<String> blockoutNotificationDescription = p.a();

    @SerializedName("passes-blockout-dates.shared.blockoutNotification.url")
    private p<String> blockoutNotificationUrl = p.a();

    @SerializedName("passes-blockout-dates.shared.blockoutNotification.button.text")
    private p<String> blockoutNotificationButtonText = p.a();

    public String getBlockoutNotificationButtonText() {
        p<String> pVar = this.blockoutNotificationButtonText;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getBlockoutNotificationDescription() {
        p<String> pVar = this.blockoutNotificationDescription;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getBlockoutNotificationTitle() {
        p<String> pVar = this.blockoutNotificationTitle;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getBlockoutNotificationUrl() {
        p<String> pVar = this.blockoutNotificationUrl;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }
}
