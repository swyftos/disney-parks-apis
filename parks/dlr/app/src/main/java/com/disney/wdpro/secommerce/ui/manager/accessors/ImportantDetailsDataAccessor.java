package com.disney.wdpro.secommerce.ui.manager.accessors;

import com.disney.wdpro.bookingservices.model.PolicyItem;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface ImportantDetailsDataAccessor {
    Map<String, Map<String, PolicyItem>> getImportantDetailsItemsMapByEventId();
}
