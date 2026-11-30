package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/config/model/OrderHistoryNavigationConfig;", "Ljava/io/Serializable;", "minAppVersion", "", "<init>", "(Ljava/lang/String;)V", "getMinAppVersion", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderHistoryNavigationConfig implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String minAppVersion;

    public OrderHistoryNavigationConfig(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "minAppVersion");
        this.minAppVersion = str;
    }

    public static /* synthetic */ OrderHistoryNavigationConfig copy$default(OrderHistoryNavigationConfig orderHistoryNavigationConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderHistoryNavigationConfig.minAppVersion;
        }
        return orderHistoryNavigationConfig.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @NotNull
    public final OrderHistoryNavigationConfig copy(@NotNull String minAppVersion) {
        Intrinsics.checkNotNullParameter(minAppVersion, "minAppVersion");
        return new OrderHistoryNavigationConfig(minAppVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrderHistoryNavigationConfig) && Intrinsics.areEqual(this.minAppVersion, ((OrderHistoryNavigationConfig) other).minAppVersion);
    }

    @NotNull
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public int hashCode() {
        return this.minAppVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderHistoryNavigationConfig(minAppVersion=" + this.minAppVersion + ")";
    }
}
