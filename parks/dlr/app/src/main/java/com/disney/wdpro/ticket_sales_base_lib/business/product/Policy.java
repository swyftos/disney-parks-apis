package com.disney.wdpro.ticket_sales_base_lib.business.product;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface Policy {
    public static final String TYPE_PREFERRED_MOBILE = "mobileDescription";
    public static final String TYPE_PREFERRED_WEB = "webDescription";

    LinkedHashMap<String, PolicyDescription> getDescriptions();

    PolicyGroup getGroup();

    /* JADX INFO: renamed from: getPolicyDescriptionMap */
    Map<PolicyGroup.PolicyDescriptionKey, String> mo98getPolicyDescriptionMap();

    PolicyGroup.PolicySubGroup getSubGroup();
}
