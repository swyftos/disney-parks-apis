package com.go.disney.disneycruise.deeplink.manager;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeepLinkManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "", "getDeepLinkNavigation", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "deepLinkData", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DeepLinkManager {
    @Async
    Future<IntentNavigationEntry> getDeepLinkNavigation(DeepLinkData deepLinkData);
}
