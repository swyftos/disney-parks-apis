package com.disney.wdpro.support.acp.model;

import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyLandingPageHost;", "Ljava/io/Serializable;", "<init>", "()V", ConfigurationName.TCP_PING_HOST, "", "getHost", "()Ljava/lang/String;", "url", "getUrl", "remoteContentUrl", "getRemoteContentUrl", "offlineEnable", "", "getOfflineEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyLandingPageHost implements Serializable {
    private final String host;
    private final Boolean offlineEnable = Boolean.FALSE;
    private final String remoteContentUrl;
    private final String url;

    public final String getHost() {
        return this.host;
    }

    public final Boolean getOfflineEnable() {
        return this.offlineEnable;
    }

    public final String getRemoteContentUrl() {
        return this.remoteContentUrl;
    }

    public final String getUrl() {
        return this.url;
    }
}
