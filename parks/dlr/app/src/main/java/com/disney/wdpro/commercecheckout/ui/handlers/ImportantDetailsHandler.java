package com.disney.wdpro.commercecheckout.ui.handlers;

import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.google.common.collect.n1;
import com.google.common.collect.t2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ImportantDetailsHandler {
    public static final String DEFAULT_ID = "DEFAULT_ID";
    private List<ImportantDetails> importantDetailsList = n1.i();

    private ImportantDetails buildImportantDetailsItem(PolicyItem policyItem) {
        ImportantDetails importantDetails = new ImportantDetails(policyItem.getPolicyTitle(), policyItem.getPolicyBody(), DEFAULT_ID);
        if (policyItem.getLinks() != null) {
            ArrayList arrayListI = n1.i();
            for (PolicyItem.Link link : policyItem.getLinks()) {
                arrayListI.add(new GeneralDynamicDescription.DescriptionLinkContent(link.getStartPosition(), link.getEndPosition(), link.getLink(), link.getType()));
            }
            importantDetails.setDescriptionLinkContentList(arrayListI);
        }
        return importantDetails;
    }

    public void addImportantDetailsFromPolicies(TicketOrderItem ticketOrderItem) {
        if (ticketOrderItem == null || ticketOrderItem.getPolicyMap() == null) {
            return;
        }
        loadImportantDetailsFromPolicyMap(ticketOrderItem.getPolicyMap());
    }

    public void clear() {
        this.importantDetailsList.clear();
    }

    public List<ImportantDetails> getImportantDetailsList() {
        return this.importantDetailsList;
    }

    public void loadImportantDetails(List<TicketOrderItem> list) {
        this.importantDetailsList.clear();
        if (list != null) {
            HashSet hashSetG = t2.g();
            for (TicketOrderItem ticketOrderItem : list) {
                if (hashSetG.add(ticketOrderItem.getProductTypeId()) && ticketOrderItem.getPolicyMap() != null) {
                    addImportantDetailsFromPolicies(ticketOrderItem);
                }
            }
        }
    }

    public void loadImportantDetailsFromPolicyMap(Map<String, PolicyItem> map) {
        if (map == null) {
            return;
        }
        Iterator<PolicyItem> it = map.values().iterator();
        while (it.hasNext()) {
            this.importantDetailsList.add(buildImportantDetailsItem(it.next()));
        }
    }
}
