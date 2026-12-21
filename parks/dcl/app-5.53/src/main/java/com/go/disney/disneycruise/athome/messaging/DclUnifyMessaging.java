package com.go.disney.disneycruise.athome.messaging;

import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface DclUnifyMessaging {
    @CacheEvict
    void disableList(String swid, String listId) throws Exception;

    @CacheEvict
    void enableList(String swid, String listId, String name) throws Exception;

    @Cacheable(blockingRefresh = true)
    Collection<SubscriptionList> fetchAllListDataByTag(String swid, String tag, boolean includeProperties) throws Exception;

    @Cacheable(blockingRefresh = true)
    SubscriptionList fetchListData(String swid, String listId) throws Exception;

    @CacheEvict
    void subscribeToSwidRecipientLists(String swid);

    @CacheEvict
    void unsubscribeSwid();
}
