package com.disney.wdpro.commons.deeplink.manager;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.DeepLinkData;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeepLinkManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/manager/DeepLinkManager;", "", "getDeepLinkNavigation", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "deepLinkData", "Lcom/disney/wdpro/commons/deeplink/DeepLinkData;", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface DeepLinkManager {
    @Async
    Future<NavigationEntry<?>> getDeepLinkNavigation(DeepLinkData deepLinkData);
}
