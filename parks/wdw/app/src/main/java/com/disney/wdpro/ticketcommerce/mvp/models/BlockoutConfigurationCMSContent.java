package com.disney.wdpro.ticketcommerce.mvp.models;

import java.io.Serializable;

/* JADX INFO: loaded from: classes28.dex */
public class BlockoutConfigurationCMSContent implements Serializable {
    private String blockoutCalendarDatesNotAvailableHeader;
    private String blockoutCalendarDatesNotAvailableMessage;
    private String blockoutCalendarDatesNotAvailableNotice;
    private String blockoutNotificationButtonText;
    private String blockoutNotificationDescription;
    private String blockoutNotificationTitle;
    private String blockoutNotificationUrl;

    public BlockoutConfigurationCMSContent(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.blockoutNotificationTitle = str;
        this.blockoutNotificationDescription = str2;
        this.blockoutNotificationUrl = str3;
        this.blockoutNotificationButtonText = str4;
        this.blockoutCalendarDatesNotAvailableNotice = str5;
        this.blockoutCalendarDatesNotAvailableMessage = str6;
        this.blockoutCalendarDatesNotAvailableHeader = str7;
    }

    public String getBlockoutCalendarDatesNotAvailableHeader() {
        return this.blockoutCalendarDatesNotAvailableHeader;
    }

    public String getBlockoutCalendarDatesNotAvailableMessage() {
        return this.blockoutCalendarDatesNotAvailableMessage;
    }

    public String getBlockoutCalendarDatesNotAvailableNotice() {
        return this.blockoutCalendarDatesNotAvailableNotice;
    }

    public String getBlockoutNotificationButtonText() {
        return this.blockoutNotificationButtonText;
    }

    public String getBlockoutNotificationDescription() {
        return this.blockoutNotificationDescription;
    }

    public String getBlockoutNotificationTitle() {
        return this.blockoutNotificationTitle;
    }

    public String getBlockoutNotificationUrl() {
        return this.blockoutNotificationUrl;
    }
}
