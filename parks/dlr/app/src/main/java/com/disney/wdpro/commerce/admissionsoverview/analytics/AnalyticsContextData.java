package com.disney.wdpro.commerce.admissionsoverview.analytics;

import java.util.AbstractMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R-\u0010\u000b\u001a\u001e\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00050\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR-\u0010\u0010\u001a\u001e\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00050\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/analytics/AnalyticsContextData;", "", "<init>", "()V", "AFFILIATIONS", "", "PROMO", "LINK_CATEGORY", "STORE", "TKT_SALES_ADMISSIONS_OVERVIEW", "CONSUMER", "STORE_ENTRY", "Ljava/util/AbstractMap$SimpleImmutableEntry;", "kotlin.jvm.PlatformType", "getSTORE_ENTRY", "()Ljava/util/AbstractMap$SimpleImmutableEntry;", "LINK_CATEGORY_ADMISSIONS_OVERVIEW", "getLINK_CATEGORY_ADMISSIONS_OVERVIEW", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsContextData {

    @NotNull
    public static final String AFFILIATIONS = "affiliation";

    @NotNull
    private static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String PROMO = "promo";

    @NotNull
    public static final AnalyticsContextData INSTANCE = new AnalyticsContextData();

    @NotNull
    private static final String STORE = "store";

    @NotNull
    private static final String CONSUMER = "Consumer";

    @NotNull
    private static final AbstractMap.SimpleImmutableEntry<String, String> STORE_ENTRY = new AbstractMap.SimpleImmutableEntry<>(STORE, CONSUMER);

    @NotNull
    private static final String TKT_SALES_ADMISSIONS_OVERVIEW = "TktSalesLanding";

    @NotNull
    private static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_ADMISSIONS_OVERVIEW = new AbstractMap.SimpleImmutableEntry<>("link.category", TKT_SALES_ADMISSIONS_OVERVIEW);

    private AnalyticsContextData() {
    }

    @NotNull
    public final AbstractMap.SimpleImmutableEntry<String, String> getLINK_CATEGORY_ADMISSIONS_OVERVIEW() {
        return LINK_CATEGORY_ADMISSIONS_OVERVIEW;
    }

    @NotNull
    public final AbstractMap.SimpleImmutableEntry<String, String> getSTORE_ENTRY() {
        return STORE_ENTRY;
    }
}
