package com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body;

import com.google.common.base.p;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class GroupingRequest {
    private p<Map<String, String>> entitlementMap;
    private List<GroupingEntitlement> entitlements;
    private p<Boolean> includeCMS;
    private p<Boolean> includeGrouping;
    private p<HashSet<String>> originalProductInstance;
    private String originalValidityEndDate;
    private String originalValidityStartDate;
    private GroupingEntitlement selectedEntitlement;
    private String storeId;
    private String swid;
    private p<Integer> version;

    public GroupingRequest(String str, String str2, GroupingEntitlement groupingEntitlement, List<GroupingEntitlement> list, String str3, String str4, p<HashSet<String>> pVar, p<Boolean> pVar2, p<Boolean> pVar3, p<Integer> pVar4, p<Map<String, String>> pVar5) {
        this.swid = str;
        this.storeId = str2;
        this.selectedEntitlement = groupingEntitlement;
        this.entitlements = list;
        this.originalValidityStartDate = str3;
        this.originalValidityEndDate = str4;
        this.originalProductInstance = pVar;
        this.includeGrouping = pVar2;
        this.includeCMS = pVar3;
        this.version = pVar4;
        this.entitlementMap = pVar5;
    }

    public GroupingEntitlement getSelectedEntitlement() {
        return this.selectedEntitlement;
    }
}
