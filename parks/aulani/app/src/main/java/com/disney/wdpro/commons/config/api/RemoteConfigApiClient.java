package com.disney.wdpro.commons.config.api;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: RemoteConfigApiClient.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/commons/config/api/RemoteConfigApiClient;", "", "fetchConfiguration", "Lcom/disney/wdpro/commons/config/model/RemoteConfig;", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface RemoteConfigApiClient {
    @Cacheable
    RemoteConfig fetchConfiguration() throws IOException;
}
