package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class TicketSalesContentData implements Serializable {
    private CMSContent cmsContent;
    private Map<String, Map<String, List<MobileDescription>>> mobileDescriptions;
    private Map<String, MobilePolicy> mobilePolicyMap;
    private List<ThemeParkData> themeParkDataList;

    public CMSContent getCmsContent() {
        return this.cmsContent;
    }

    public Map<String, Map<String, List<MobileDescription>>> getMobileDescriptions() {
        return this.mobileDescriptions;
    }

    public Map<String, MobilePolicy> getMobilePolicyMap() {
        return this.mobilePolicyMap;
    }

    public List<ThemeParkData> getThemeParkDataList() {
        return this.themeParkDataList;
    }

    public void setCmsContent(CMSContent cMSContent) {
        this.cmsContent = cMSContent;
    }

    public void setMobileDescriptions(Map<String, Map<String, List<MobileDescription>>> map) {
        this.mobileDescriptions = map;
    }

    public void setMobilePolicyMap(Map<String, MobilePolicy> map) {
        this.mobilePolicyMap = map;
    }

    public void setThemeParkDataList(List<ThemeParkData> list) {
        this.themeParkDataList = list;
    }
}
