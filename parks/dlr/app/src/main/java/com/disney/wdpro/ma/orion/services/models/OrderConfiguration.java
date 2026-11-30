package com.disney.wdpro.ma.orion.services.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/OrderConfiguration;", "", "ea", "Lcom/disney/wdpro/ma/orion/services/models/EaOrderConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/models/EaOrderConfiguration;)V", "getEa", "()Lcom/disney/wdpro/ma/orion/services/models/EaOrderConfiguration;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderConfiguration {

    @NotNull
    private final EaOrderConfiguration ea;

    public OrderConfiguration(@NotNull EaOrderConfiguration eaOrderConfiguration) {
        Intrinsics.checkNotNullParameter(eaOrderConfiguration, "ea");
        this.ea = eaOrderConfiguration;
    }

    public static /* synthetic */ OrderConfiguration copy$default(OrderConfiguration orderConfiguration, EaOrderConfiguration eaOrderConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            eaOrderConfiguration = orderConfiguration.ea;
        }
        return orderConfiguration.copy(eaOrderConfiguration);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EaOrderConfiguration getEa() {
        return this.ea;
    }

    @NotNull
    public final OrderConfiguration copy(@NotNull EaOrderConfiguration ea) {
        Intrinsics.checkNotNullParameter(ea, "ea");
        return new OrderConfiguration(ea);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrderConfiguration) && Intrinsics.areEqual(this.ea, ((OrderConfiguration) other).ea);
    }

    @NotNull
    public final EaOrderConfiguration getEa() {
        return this.ea;
    }

    public int hashCode() {
        return this.ea.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderConfiguration(ea=" + this.ea + ")";
    }
}
