package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020 R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceOrderConfiguration;", "Landroid/os/Parcelable;", "guests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionGuest;", "validityDate", "Ljava/time/LocalDate;", "experiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionExperienceElement;", "startDate", "startTime", "Ljava/time/LocalTime;", "endTime", "<init>", "(Ljava/util/List;Ljava/time/LocalDate;Ljava/util/List;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getGuests", "()Ljava/util/List;", "getValidityDate", "()Ljava/time/LocalDate;", "getExperiences", "getStartDate", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCommerceOrderConfiguration implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionCommerceOrderConfiguration> CREATOR = new Creator();

    @NotNull
    private final LocalTime endTime;

    @NotNull
    private final List<OrionExperienceElement> experiences;

    @NotNull
    private final List<OrionGuest> guests;

    @NotNull
    private final LocalDate startDate;

    @NotNull
    private final LocalTime startTime;

    @NotNull
    private final LocalDate validityDate;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionCommerceOrderConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionCommerceOrderConfiguration createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OrionGuest.CREATOR.createFromParcel(parcel));
            }
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(OrionExperienceElement.CREATOR.createFromParcel(parcel));
            }
            return new OrionCommerceOrderConfiguration(arrayList, localDate, arrayList2, (LocalDate) parcel.readSerializable(), (LocalTime) parcel.readSerializable(), (LocalTime) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionCommerceOrderConfiguration[] newArray(int i) {
            return new OrionCommerceOrderConfiguration[i];
        }
    }

    public OrionCommerceOrderConfiguration(@NotNull List<OrionGuest> list, @NotNull LocalDate localDate, @NotNull List<OrionExperienceElement> list2, @NotNull LocalDate localDate2, @NotNull LocalTime localTime, @NotNull LocalTime localTime2) {
        Intrinsics.checkNotNullParameter(list, "guests");
        Intrinsics.checkNotNullParameter(localDate, "validityDate");
        Intrinsics.checkNotNullParameter(list2, "experiences");
        Intrinsics.checkNotNullParameter(localDate2, "startDate");
        Intrinsics.checkNotNullParameter(localTime, "startTime");
        Intrinsics.checkNotNullParameter(localTime2, "endTime");
        this.guests = list;
        this.validityDate = localDate;
        this.experiences = list2;
        this.startDate = localDate2;
        this.startTime = localTime;
        this.endTime = localTime2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionCommerceOrderConfiguration copy$default(OrionCommerceOrderConfiguration orionCommerceOrderConfiguration, List list, LocalDate localDate, List list2, LocalDate localDate2, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orionCommerceOrderConfiguration.guests;
        }
        if ((i & 2) != 0) {
            localDate = orionCommerceOrderConfiguration.validityDate;
        }
        if ((i & 4) != 0) {
            list2 = orionCommerceOrderConfiguration.experiences;
        }
        if ((i & 8) != 0) {
            localDate2 = orionCommerceOrderConfiguration.startDate;
        }
        if ((i & 16) != 0) {
            localTime = orionCommerceOrderConfiguration.startTime;
        }
        if ((i & 32) != 0) {
            localTime2 = orionCommerceOrderConfiguration.endTime;
        }
        LocalTime localTime3 = localTime;
        LocalTime localTime4 = localTime2;
        return orionCommerceOrderConfiguration.copy(list, localDate, list2, localDate2, localTime3, localTime4);
    }

    @NotNull
    public final List<OrionGuest> component1() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getValidityDate() {
        return this.validityDate;
    }

    @NotNull
    public final List<OrionExperienceElement> component3() {
        return this.experiences;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final OrionCommerceOrderConfiguration copy(@NotNull List<OrionGuest> guests, @NotNull LocalDate validityDate, @NotNull List<OrionExperienceElement> experiences, @NotNull LocalDate startDate, @NotNull LocalTime startTime, @NotNull LocalTime endTime) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(validityDate, "validityDate");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new OrionCommerceOrderConfiguration(guests, validityDate, experiences, startDate, startTime, endTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCommerceOrderConfiguration)) {
            return false;
        }
        OrionCommerceOrderConfiguration orionCommerceOrderConfiguration = (OrionCommerceOrderConfiguration) other;
        return Intrinsics.areEqual(this.guests, orionCommerceOrderConfiguration.guests) && Intrinsics.areEqual(this.validityDate, orionCommerceOrderConfiguration.validityDate) && Intrinsics.areEqual(this.experiences, orionCommerceOrderConfiguration.experiences) && Intrinsics.areEqual(this.startDate, orionCommerceOrderConfiguration.startDate) && Intrinsics.areEqual(this.startTime, orionCommerceOrderConfiguration.startTime) && Intrinsics.areEqual(this.endTime, orionCommerceOrderConfiguration.endTime);
    }

    @NotNull
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final List<OrionExperienceElement> getExperiences() {
        return this.experiences;
    }

    @NotNull
    public final List<OrionGuest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final LocalDate getValidityDate() {
        return this.validityDate;
    }

    public int hashCode() {
        return (((((((((this.guests.hashCode() * 31) + this.validityDate.hashCode()) * 31) + this.experiences.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCommerceOrderConfiguration(guests=" + this.guests + ", validityDate=" + this.validityDate + ", experiences=" + this.experiences + ", startDate=" + this.startDate + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<OrionGuest> list = this.guests;
        dest.writeInt(list.size());
        Iterator<OrionGuest> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.validityDate);
        List<OrionExperienceElement> list2 = this.experiences;
        dest.writeInt(list2.size());
        Iterator<OrionExperienceElement> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.startDate);
        dest.writeSerializable(this.startTime);
        dest.writeSerializable(this.endTime);
    }
}
