package com.disney.wdpro.commons.deeplink.manager;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.DeepLinkConfig;
import com.disney.wdpro.commons.deeplink.DeepLinkData;
import com.google.common.util.concurrent.Futures;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkManagerImpl.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/manager/DeepLinkManagerImpl;", "Lcom/disney/wdpro/commons/deeplink/manager/DeepLinkManager;", "deepLinkConfig", "Lcom/disney/wdpro/commons/deeplink/DeepLinkConfig;", "(Lcom/disney/wdpro/commons/deeplink/DeepLinkConfig;)V", "getDeepLinkNavigation", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "deepLinkData", "Lcom/disney/wdpro/commons/deeplink/DeepLinkData;", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DeepLinkManagerImpl implements DeepLinkManager {
    private final DeepLinkConfig deepLinkConfig;

    @Inject
    public DeepLinkManagerImpl(DeepLinkConfig deepLinkConfig) {
        Intrinsics.checkNotNullParameter(deepLinkConfig, "deepLinkConfig");
        this.deepLinkConfig = deepLinkConfig;
    }

    @Override // com.disney.wdpro.commons.deeplink.manager.DeepLinkManager
    public Future<NavigationEntry<?>> getDeepLinkNavigation(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return Futures.immediateFuture(this.deepLinkConfig.getNavigationEntry(deepLinkData.getUri()));
    }
}
