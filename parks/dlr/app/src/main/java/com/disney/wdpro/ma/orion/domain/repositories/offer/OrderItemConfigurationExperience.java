package com.disney.wdpro.ma.orion.domain.repositories.offer;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.NewRelicUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfigurationExperience;", "Landroid/os/Parcelable;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ExperienceIdWrapper;", NewRelicUtils.AttributeName.ATTRIBUTE_PARK_NAME, "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ParkIdWrapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ExperienceIdWrapper;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ParkIdWrapper;)V", "getExperience", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ExperienceIdWrapper;", "getPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/ParkIdWrapper;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemConfigurationExperience implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrderItemConfigurationExperience> CREATOR = new Creator();

    @NotNull
    private final ExperienceIdWrapper experience;

    @NotNull
    private final ParkIdWrapper park;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderItemConfigurationExperience> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderItemConfigurationExperience createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrderItemConfigurationExperience(ExperienceIdWrapper.CREATOR.createFromParcel(parcel), ParkIdWrapper.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderItemConfigurationExperience[] newArray(int i) {
            return new OrderItemConfigurationExperience[i];
        }
    }

    public OrderItemConfigurationExperience(@NotNull ExperienceIdWrapper experienceIdWrapper, @NotNull ParkIdWrapper parkIdWrapper) {
        Intrinsics.checkNotNullParameter(experienceIdWrapper, "experience");
        Intrinsics.checkNotNullParameter(parkIdWrapper, NewRelicUtils.AttributeName.ATTRIBUTE_PARK_NAME);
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExperienceIdWrapper getExperience() {
        return this.experience;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ParkIdWrapper getPark() {
        return this.park;
    }

    @NotNull
    public final OrderItemConfigurationExperience copy(@NotNull ExperienceIdWrapper experience, @NotNull ParkIdWrapper park) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(park, NewRelicUtils.AttributeName.ATTRIBUTE_PARK_NAME);
        return new OrderItemConfigurationExperience(experience, park);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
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

    @NotNull
    public final ExperienceIdWrapper getExperience() {
        return this.experience;
    }

    @NotNull
    public final ParkIdWrapper getPark() {
        return this.park;
    }

    public int hashCode() {
        return (this.experience.hashCode() * 31) + this.park.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderItemConfigurationExperience(experience=" + this.experience + ", park=" + this.park + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.experience.writeToParcel(dest, flags);
        this.park.writeToParcel(dest, flags);
    }
}
