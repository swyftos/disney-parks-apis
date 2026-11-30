package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.NewRelicUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionExperienceElement;", "Landroid/os/Parcelable;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionExperienceDescriptor;", NewRelicUtils.AttributeName.ATTRIBUTE_PARK_NAME, "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommercePark;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionExperienceDescriptor;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommercePark;)V", "getExperience", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionExperienceDescriptor;", "getPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommercePark;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceElement implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionExperienceElement> CREATOR = new Creator();

    @NotNull
    private final OrionExperienceDescriptor experience;

    @NotNull
    private final OrionCommercePark park;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionExperienceElement> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionExperienceElement createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionExperienceElement(OrionExperienceDescriptor.CREATOR.createFromParcel(parcel), OrionCommercePark.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionExperienceElement[] newArray(int i) {
            return new OrionExperienceElement[i];
        }
    }

    public OrionExperienceElement(@NotNull OrionExperienceDescriptor orionExperienceDescriptor, @NotNull OrionCommercePark orionCommercePark) {
        Intrinsics.checkNotNullParameter(orionExperienceDescriptor, "experience");
        Intrinsics.checkNotNullParameter(orionCommercePark, NewRelicUtils.AttributeName.ATTRIBUTE_PARK_NAME);
        this.experience = orionExperienceDescriptor;
        this.park = orionCommercePark;
    }

    public static /* synthetic */ OrionExperienceElement copy$default(OrionExperienceElement orionExperienceElement, OrionExperienceDescriptor orionExperienceDescriptor, OrionCommercePark orionCommercePark, int i, Object obj) {
        if ((i & 1) != 0) {
            orionExperienceDescriptor = orionExperienceElement.experience;
        }
        if ((i & 2) != 0) {
            orionCommercePark = orionExperienceElement.park;
        }
        return orionExperienceElement.copy(orionExperienceDescriptor, orionCommercePark);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionExperienceDescriptor getExperience() {
        return this.experience;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionCommercePark getPark() {
        return this.park;
    }

    @NotNull
    public final OrionExperienceElement copy(@NotNull OrionExperienceDescriptor experience, @NotNull OrionCommercePark park) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(park, NewRelicUtils.AttributeName.ATTRIBUTE_PARK_NAME);
        return new OrionExperienceElement(experience, park);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceElement)) {
            return false;
        }
        OrionExperienceElement orionExperienceElement = (OrionExperienceElement) other;
        return Intrinsics.areEqual(this.experience, orionExperienceElement.experience) && Intrinsics.areEqual(this.park, orionExperienceElement.park);
    }

    @NotNull
    public final OrionExperienceDescriptor getExperience() {
        return this.experience;
    }

    @NotNull
    public final OrionCommercePark getPark() {
        return this.park;
    }

    public int hashCode() {
        return (this.experience.hashCode() * 31) + this.park.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionExperienceElement(experience=" + this.experience + ", park=" + this.park + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.experience.writeToParcel(dest, flags);
        this.park.writeToParcel(dest, flags);
    }
}
