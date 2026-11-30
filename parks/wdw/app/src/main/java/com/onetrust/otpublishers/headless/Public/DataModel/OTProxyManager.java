package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.Keep;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.net.URL;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyManager;", "", "getProxyDomain", "Ljava/net/URL;", "type", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyType;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
public interface OTProxyManager {
    @Keep
    @Nullable
    URL getProxyDomain(@NotNull OTProxyType type);
}
