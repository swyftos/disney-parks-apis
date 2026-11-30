package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.api.cms.DscribeApiClient;
import com.disney.wdpro.secommerce.api.cms.DscribeRequestData;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.ImportantDetailsItem;
import com.disney.wdpro.secommerce.util.DScribeStringBuilderUtil;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Policy;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DscribeInteractorImpl implements DscribeInteractor {
    private CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private final SpecialEventCommerceConfiguration configuration;
    private DscribeApiClient dscribeApiClient;
    private SpecialEventCommerceDataManager specialEventCommerceDataManager;
    private SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider;

    @Inject
    public DscribeInteractorImpl(DscribeApiClient dscribeApiClient, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventCommerceDataManager specialEventCommerceDataManager, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        this.dscribeApiClient = dscribeApiClient;
        this.specialEventCommerceResourceProvider = specialEventCommerceResourceProvider;
        this.specialEventCommerceDataManager = specialEventCommerceDataManager;
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
        this.configuration = specialEventCommerceConfiguration;
    }

    private void createPoliciesFromLexicon(Map<String, PolicyItem> map) {
        BrickItem selectedBrickItem = this.specialEventCommerceDataManager.getSelectedBrickItem();
        if (com.disney.wdpro.commons.utils.d.b(selectedBrickItem.getPolicyIdsMap()) || selectedBrickItem.getPolicyIdsMap().get(this.specialEventCommerceDataManager.getCurrentProductInstanceId()) == null) {
            return;
        }
        for (String str : selectedBrickItem.getPolicyIdsMap().get(this.specialEventCommerceDataManager.getCurrentProductInstanceId())) {
            for (Policy policy : selectedBrickItem.getPolicies()) {
                if (str.equals(policy.getId()) && SpecialEventCommerceConstants.SUBGROUP_SPECIAL_EVENTS.equalsIgnoreCase(policy.getSubgroup())) {
                    ImportantDetailsItem importantDetailsItem = new ImportantDetailsItem();
                    importantDetailsItem.setId(policy.getId());
                    Iterator it = policy.getDescriptions().keySet().iterator();
                    while (it.hasNext()) {
                        String text = ((Description) policy.getDescriptions().get((String) it.next())).getText();
                        String policyBody = getPolicyBody(text);
                        importantDetailsItem.setTitle(getPolicyHeader(text));
                        if (!y.b(policyBody) && !policyBody.equals(importantDetailsItem.getDescription())) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(y.b(importantDetailsItem.getDescription()) ? "" : importantDetailsItem.getDescription() + SpecialEventCommerceConstants.HTML_BREAK);
                            sb.append(policyBody);
                            importantDetailsItem.setDescription(sb.toString());
                        }
                        map.put(importantDetailsItem.getId(), new PolicyItem(importantDetailsItem.getTitle(), importantDetailsItem.getDescription(), n1.i()));
                    }
                }
            }
        }
    }

    private String getPolicyBody(String str) {
        if (str.startsWith(SpecialEventCommerceConstants.HTML_BOLD_START_TAG)) {
            Matcher matcher = Pattern.compile(SpecialEventCommerceConstants.POLICY_HEADER_PATTERN).matcher(str);
            if (matcher.find()) {
                return str.substring(matcher.end(), str.length());
            }
        }
        return str;
    }

    private String getPolicyHeader(String str) {
        if (!str.startsWith(SpecialEventCommerceConstants.HTML_BOLD_START_TAG)) {
            return "";
        }
        Matcher matcher = Pattern.compile(SpecialEventCommerceConstants.POLICY_HEADER_PATTERN).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor
    public void buildImportantDetails() {
        String eventID = this.specialEventCommerceDataManager.getSelectedBrickItem().getEventID();
        HashMap mapT = q1.t();
        if (this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().get(eventID) != null && this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().get(eventID).get(SpecialEventCommerceConstants.ADDITIONAL_INFORMATION) != null) {
            mapT.put(SpecialEventCommerceConstants.ADDITIONAL_INFORMATION, this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().get(eventID).get(SpecialEventCommerceConstants.ADDITIONAL_INFORMATION));
        }
        createPoliciesFromLexicon(mapT);
        this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().put(eventID, mapT);
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor
    public DscribeInteractor.DscribeResponseEvent fetchData(String str) {
        DscribeInteractor.DscribeResponseEvent dscribeResponseEvent = new DscribeInteractor.DscribeResponseEvent();
        try {
            dscribeResponseEvent.setResult(this.dscribeApiClient.getDscribeResponse(new DscribeRequestData(str)));
            return dscribeResponseEvent;
        } catch (Exception e) {
            e.getMessage();
            dscribeResponseEvent.setException(e);
            return dscribeResponseEvent;
        }
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor
    public boolean isDscribePolicyMissing(String str) {
        Map<String, PolicyItem> map = this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().get(str);
        if (y.b(str)) {
            return false;
        }
        return map == null || !map.containsKey(SpecialEventCommerceConstants.ADDITIONAL_INFORMATION);
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor
    public void buildImportantDetails(DscribeResponse dscribeResponse) {
        String eventID = this.specialEventCommerceDataManager.getSelectedBrickItem().getEventID();
        HashMap mapT = q1.t();
        String strConstructDescription = DScribeStringBuilderUtil.constructDescription(dscribeResponse);
        if (!y.b(strConstructDescription)) {
            ImportantDetailsItem importantDetailsItem = new ImportantDetailsItem();
            importantDetailsItem.setId(SpecialEventCommerceConstants.ADDITIONAL_INFORMATION);
            importantDetailsItem.setTitle(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.ADDITIONAL_INFORMATION));
            importantDetailsItem.setDescription(strConstructDescription);
            mapT.put(importantDetailsItem.getId(), new PolicyItem(importantDetailsItem.getTitle(), importantDetailsItem.getDescription(), n1.i()));
        }
        createPoliciesFromLexicon(mapT);
        this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().put(eventID, mapT);
    }
}
