package com.disney.wdpro.commons.config.api;

import com.disney.wdpro.commons.config.model.RemoteConfig;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Deprecated(message = "This will be removed with Vendomatic")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commons/config/api/RemoteConfigProvider;", "", "useCouchbaseConfig", "", "getRemoteConfig", "Lcom/disney/wdpro/commons/config/model/RemoteConfig;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RemoteConfigProvider {
    @Nullable
    RemoteConfig getRemoteConfig();

    boolean useCouchbaseConfig();
}
