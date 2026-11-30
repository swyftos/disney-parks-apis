package com.go.disney.disneycruise.athome.messaging;

import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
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
