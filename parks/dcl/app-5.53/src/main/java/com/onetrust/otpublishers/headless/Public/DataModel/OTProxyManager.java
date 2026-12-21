package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.Keep;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.net.URL;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyManager;", "", "getProxyDomain", "Ljava/net/URL;", AnalyticsAttribute.TYPE_ATTRIBUTE, "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyType;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface OTProxyManager {
    @Keep
    URL getProxyDomain(OTProxyType type);
}
