package com.disney.wdpro.opp.dine.common.data.config.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/config/model/MobileOrderNewRelicLogging;", "Ljava/io/Serializable;", "blockList", "", "", "maxAppVersionLegacyEnabled", "minAppVersionEnabled", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getBlockList", "()Ljava/util/List;", "getMaxAppVersionLegacyEnabled", "()Ljava/lang/String;", "getMinAppVersionEnabled", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderNewRelicLogging implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<String> blockList;

    @NotNull
    private final String maxAppVersionLegacyEnabled;

    @NotNull
    private final String minAppVersionEnabled;

    @JsonCreator
    public MobileOrderNewRelicLogging(@JsonProperty("blockList") @NotNull List<String> list, @JsonProperty("maxAppVersionLegacyEnabled") @NotNull String str, @JsonProperty("minAppVersionEnabled") @NotNull String str2) {
        Intrinsics.checkNotNullParameter(list, "blockList");
        Intrinsics.checkNotNullParameter(str, "maxAppVersionLegacyEnabled");
        Intrinsics.checkNotNullParameter(str2, "minAppVersionEnabled");
        this.blockList = list;
        this.maxAppVersionLegacyEnabled = str;
        this.minAppVersionEnabled = str2;
    }

    @NotNull
    public final List<String> getBlockList() {
        return this.blockList;
    }

    @NotNull
    public final String getMaxAppVersionLegacyEnabled() {
        return this.maxAppVersionLegacyEnabled;
    }

    @NotNull
    public final String getMinAppVersionEnabled() {
        return this.minAppVersionEnabled;
    }
}
