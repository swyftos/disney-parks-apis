package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClientImpl;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum ProductCategoryType {
    THEME_PARK_GENERAL_ADMISSIONS("ThemePark", "Theme Parks", "TktSales"),
    MEMORY_MAKER("MemoryMaker", "Memory Maker", "MemoryMaker"),
    PHOTO_PASS("PhotoPass", "Photo Pass", "PhotoPass"),
    MAX_PASS("MaxPass", "Max Pass", "FPDigitalBundle"),
    ANNUAL_PASS_RENEWALS("AnnualPassRenewal", "Annual Pass Renewals Category", "APRenewal"),
    ANNUAL_PASS_UPGRADE("AnnualPass", "AnnualPass Category", "APUpgrade"),
    ANNUAL_PASS_SALES("AnnualPass", "AnnualPass Category", "APSales");

    private static final String JSON_KEY = "category";
    private static final Map<String, ProductCategoryType> LOOKUP = q1.t();
    private static final String REQUEST_KEY = "category";
    private String analyticsLinkCategory;
    private String id;
    private String name;

    static {
        for (ProductCategoryType productCategoryType : EnumSet.allOf(ProductCategoryType.class)) {
            if (LOOKUP.put(productCategoryType.getId(), productCategoryType) != null) {
                s.z(productCategoryType == ANNUAL_PASS_SALES || productCategoryType == ANNUAL_PASS_UPGRADE, "A previous productCategoryType is associated with product id[" + productCategoryType.getId() + "]. This is acceptable for only. Annual pass upgrades and Annual pass salesproducts.");
            }
        }
    }

    ProductCategoryType(String str, String str2, String str3) {
        this.id = str;
        this.name = str2;
        this.analyticsLinkCategory = str3;
    }

    public static ProductCategoryType findById(String str) {
        return LOOKUP.get(str);
    }

    public static String getJsonKey() {
        return SpecialEventsApiClientImpl.PARAM_CATEGORY;
    }

    public static String getRequestKey() {
        return SpecialEventsApiClientImpl.PARAM_CATEGORY;
    }

    public String getAnalyticsLinkCategory() {
        return this.analyticsLinkCategory;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }
}
