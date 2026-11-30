package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantInformationSectionItem implements g {
    private String calendarLinkText;
    private String calendarLinkUrl;
    private String description;
    private String endDate;
    private String icon;
    private String sku;
    private String startDate;
    private String title;
    private String webBaseUrl;

    public ImportantInformationSectionItem() {
    }

    public String getCalendarLinkText() {
        return this.calendarLinkText;
    }

    public String getCalendarLinkUrl() {
        return this.calendarLinkUrl;
    }

    public String getDescription() {
        return this.description;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getSku() {
        return this.sku;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM;
    }

    public String getWebBaseUrl() {
        return this.webBaseUrl;
    }

    public void setCalendarLinkText(String str) {
        this.calendarLinkText = str;
    }

    public void setCalendarLinkUrl(String str) {
        this.calendarLinkUrl = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setEndDate(String str) {
        this.endDate = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setStartDate(String str) {
        this.startDate = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWebBaseUrl(String str) {
        this.webBaseUrl = str;
    }

    public ImportantInformationSectionItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.icon = str;
        this.title = str2;
        this.description = str3;
        this.calendarLinkText = str4;
        this.calendarLinkUrl = str5;
        this.webBaseUrl = str6;
        this.sku = str7;
        this.startDate = str8;
        this.endDate = str9;
    }
}
