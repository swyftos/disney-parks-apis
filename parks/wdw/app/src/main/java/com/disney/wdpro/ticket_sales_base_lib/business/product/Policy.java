package com.disney.wdpro.ticket_sales_base_lib.business.product;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes20.dex */
public interface Policy {
    public static final String TYPE_PREFERRED_MOBILE = "mobileDescription";
    public static final String TYPE_PREFERRED_WEB = "webDescription";

    LinkedHashMap<String, PolicyDescription> getDescriptions();

    PolicyGroup getGroup();

    /* JADX INFO: renamed from: getPolicyDescriptionMap */
    Map<PolicyGroup.PolicyDescriptionKey, String> mo74getPolicyDescriptionMap();

    PolicyGroup.PolicySubGroup getSubGroup();
}
