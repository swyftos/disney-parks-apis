package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractor;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.AddOn;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ModificationProduct;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class EligibleProductListResponse {
    private ImportantDetailsInteractor importantDetailsInteractor;

    public EligibleProductListResponse(ImportantDetailsInteractor importantDetailsInteractor) {
        this.importantDetailsInteractor = importantDetailsInteractor;
    }

    private ProductPricing buildProductPricing(Pricing pricing) {
        ProductPricing.Builder builder = new ProductPricing.Builder();
        builder.setCurrency(pricing.getCurrency());
        builder.setSubtotal(new BigDecimal(pricing.getSubtotal()));
        builder.setTax(new BigDecimal(pricing.getTax()));
        builder.setTotal(new BigDecimal(pricing.getTotal()));
        if (pricing.getPartySelectMap().d()) {
            builder.setPartySelectMap((Map) pricing.getPartySelectMap().c());
        }
        return builder.build();
    }

    public List<EligibleProduct> buildEligibleProductList(List<ModificationProduct> list, String str, x xVar, String str2, Map<String, MobilePolicy> map, String str3) throws ParseException {
        s.s(list);
        ArrayList arrayListI = q1.i();
        for (ModificationProduct modificationProduct : list) {
            EligibleProduct eligibleProduct = new EligibleProduct();
            eligibleProduct.setProductInstanceId((String) modificationProduct.getEntitlementMap().get(str2));
            eligibleProduct.setName(modificationProduct.getName());
            eligibleProduct.setFacilityId(modificationProduct.getFacilityId());
            eligibleProduct.setAffiliationKey(str3);
            eligibleProduct.setNumberOfDays(modificationProduct.getNumberOfDays());
            eligibleProduct.setValidityEndDate(new SimpleDateFormat("yyyy-MM-dd").parse(modificationProduct.getValidityEndDate()));
            eligibleProduct.setValidityStartDate(new SimpleDateFormat("yyyy-MM-dd").parse(str));
            eligibleProduct.setFlex(modificationProduct.isFlex());
            eligibleProduct.setMaxPass(modificationProduct.isMaxPass());
            eligibleProduct.setEntitlementMap(modificationProduct.getEntitlementMap());
            eligibleProduct.setModificationPricing(buildProductPricing(modificationProduct.getPartySelectModificationPrice()));
            eligibleProduct.setFacilityId(modificationProduct.getFacilityId());
            eligibleProduct.setStopSale(modificationProduct.isStopSale());
            eligibleProduct.setTicketTypeName(modificationProduct.getTicketTypeName());
            if (modificationProduct.getPolicyIds().d()) {
                eligibleProduct.setPolicyIds((List) modificationProduct.getPolicyIds().c());
            }
            eligibleProduct.setImportantDetailsList(buildImportantDetailsList(eligibleProduct, map));
            eligibleProduct.setSku(modificationProduct.getSku());
            AddOn addon = modificationProduct.getAddon();
            if (addon != null) {
                eligibleProduct.setAddOn(new EligibleProduct.AddOn(addon.getId(), addon.getName(), addon.getDescription(), addon.getTrackName(), addon.getDisclaimer()));
            }
            arrayListI.add(eligibleProduct);
        }
        return arrayListI;
    }

    public List<ImportantDetails> buildImportantDetailsList(EligibleProduct eligibleProduct, Map<String, MobilePolicy> map) {
        ArrayList arrayListI = q1.i();
        if (map == null || eligibleProduct == null || eligibleProduct.getPolicyIds() == null) {
            return arrayListI;
        }
        return this.importantDetailsInteractor.getImportantDetails(eligibleProduct.getPolicyIds(), new ImportantDetailsData.Builder().setMobilePolicyMap(map).setNumberOfDays(eligibleProduct.getNumberOfDays()).setEndDate(eligibleProduct.getValidityEndDate()).setStartDate(eligibleProduct.getValidityStartDate()).build());
    }
}
