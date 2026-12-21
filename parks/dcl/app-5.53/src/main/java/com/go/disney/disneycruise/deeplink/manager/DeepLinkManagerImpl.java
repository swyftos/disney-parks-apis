package com.go.disney.disneycruise.deeplink.manager;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManagerImpl;", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "deepLinkConfig", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;)V", "getDeepLinkNavigation", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "deepLinkData", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DeepLinkManagerImpl implements DeepLinkManager {
    private final BrazeNewRelicAnalytics brazeNewRelicAnalytics;
    private final DeepLinkConfig deepLinkConfig;

    @Inject
    public DeepLinkManagerImpl(DeepLinkConfig deepLinkConfig, BrazeNewRelicAnalytics brazeNewRelicAnalytics) {
        Intrinsics.checkNotNullParameter(deepLinkConfig, "deepLinkConfig");
        Intrinsics.checkNotNullParameter(brazeNewRelicAnalytics, "brazeNewRelicAnalytics");
        this.deepLinkConfig = deepLinkConfig;
        this.brazeNewRelicAnalytics = brazeNewRelicAnalytics;
    }

    @Override // com.go.disney.disneycruise.deeplink.manager.DeepLinkManager
    public Future<IntentNavigationEntry> getDeepLinkNavigation(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        IntentNavigationEntry navigationEntry = this.deepLinkConfig.getNavigationEntry(deepLinkData.getUri());
        if (navigationEntry == null) {
            BrazeNewRelicAnalytics brazeNewRelicAnalytics = this.brazeNewRelicAnalytics;
            String string = deepLinkData.getUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            brazeNewRelicAnalytics.trackInvalidURL(string);
        }
        ListenableFuture listenableFutureImmediateFuture = Futures.immediateFuture(navigationEntry);
        Intrinsics.checkNotNullExpressionValue(listenableFutureImmediateFuture, "immediateFuture(...)");
        return listenableFutureImmediateFuture;
    }
}
