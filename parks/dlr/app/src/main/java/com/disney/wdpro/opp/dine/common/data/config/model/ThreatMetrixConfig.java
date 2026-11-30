package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/config/model/ThreatMetrixConfig;", "Ljava/io/Serializable;", "minAppVersion", "", "<init>", "(Ljava/lang/String;)V", "getMinAppVersion", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ThreatMetrixConfig implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final String minAppVersion;

    public ThreatMetrixConfig(@Nullable String str) {
        this.minAppVersion = str;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }
}
