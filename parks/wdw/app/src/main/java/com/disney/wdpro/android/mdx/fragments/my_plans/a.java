package com.disney.wdpro.android.mdx.fragments.my_plans;

import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;

/* JADX INFO: loaded from: classes33.dex */
public enum a {
    NONE(AnalyticsContextDataConstants.NONE_ASSET_ID),
    CREATED("Created"),
    ACTIVE("Active"),
    CONSUMED("Consumed"),
    CANCELLED("Cancelled"),
    RESERVED("Reserved");

    private final String statusName;

    a(String str) {
        this.statusName = str;
    }

    public String getStatusName() {
        return this.statusName;
    }
}
