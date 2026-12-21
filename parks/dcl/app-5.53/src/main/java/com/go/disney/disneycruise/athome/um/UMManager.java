package com.go.disney.disneycruise.athome.um;

import com.disney.wdpro.midichlorian.annotations.Async;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import java.util.Collection;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: compiled from: UMManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u0005H'J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u0005H'J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/um/UMManager;", "", "fetchNotificationPreferencesByTag", "Ljava/util/concurrent/Future;", "", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "tag", "", "enableSubscriptionList", "", "subscriptionList", "disableSubscriptionList", "subscribeToSwidRecipientLists", "", "unsubscribeSwid", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface UMManager {
    @Async
    Future<Boolean> disableSubscriptionList(SubscriptionList subscriptionList);

    @Async
    Future<Boolean> enableSubscriptionList(SubscriptionList subscriptionList);

    @Async
    Future<Collection<SubscriptionList>> fetchNotificationPreferencesByTag(String tag);

    void subscribeToSwidRecipientLists();

    void unsubscribeSwid();
}
