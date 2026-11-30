package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemConfigurationExperience;", "", "experience", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ExperienceIdWrapper;", "park", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ParkIdWrapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/ExperienceIdWrapper;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ParkIdWrapper;)V", "getExperience", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ExperienceIdWrapper;", "getPark", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ParkIdWrapper;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemConfigurationExperience {

    @Nullable
    private final ExperienceIdWrapper experience;

    @Nullable
    private final ParkIdWrapper park;

    public OrderItemConfigurationExperience(@Nullable ExperienceIdWrapper experienceIdWrapper, @Nullable ParkIdWrapper parkIdWrapper) {
        this.experience = experienceIdWrapper;
        this.park = parkIdWrapper;
    }

    public static /* synthetic */ OrderItemConfigurationExperience copy$default(OrderItemConfigurationExperience orderItemConfigurationExperience, ExperienceIdWrapper experienceIdWrapper, ParkIdWrapper parkIdWrapper, int i, Object obj) {
        if ((i & 1) != 0) {
            experienceIdWrapper = orderItemConfigurationExperience.experience;
        }
        if ((i & 2) != 0) {
            parkIdWrapper = orderItemConfigurationExperience.park;
        }
        return orderItemConfigurationExperience.copy(experienceIdWrapper, parkIdWrapper);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExperienceIdWrapper getExperience() {
        return this.experience;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ParkIdWrapper getPark() {
        return this.park;
    }

    @NotNull
    public final OrderItemConfigurationExperience copy(@Nullable ExperienceIdWrapper experience, @Nullable ParkIdWrapper park) {
        return new OrderItemConfigurationExperience(experience, park);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemConfigurationExperience)) {
            return false;
        }
        OrderItemConfigurationExperience orderItemConfigurationExperience = (OrderItemConfigurationExperience) other;
        return Intrinsics.areEqual(this.experience, orderItemConfigurationExperience.experience) && Intrinsics.areEqual(this.park, orderItemConfigurationExperience.park);
    }

    @Nullable
    public final ExperienceIdWrapper getExperience() {
        return this.experience;
    }

    @Nullable
    public final ParkIdWrapper getPark() {
        return this.park;
    }

    public int hashCode() {
        ExperienceIdWrapper experienceIdWrapper = this.experience;
        int iHashCode = (experienceIdWrapper == null ? 0 : experienceIdWrapper.hashCode()) * 31;
        ParkIdWrapper parkIdWrapper = this.park;
        return iHashCode + (parkIdWrapper != null ? parkIdWrapper.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderItemConfigurationExperience(experience=" + this.experience + ", park=" + this.park + ")";
    }
}
