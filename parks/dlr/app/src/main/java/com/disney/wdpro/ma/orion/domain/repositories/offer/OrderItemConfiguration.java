package com.disney.wdpro.ma.orion.domain.repositories.offer;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration;", "Landroid/os/Parcelable;", "<init>", "()V", "guests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/GuestIdentifier;", "getGuests", "()Ljava/util/List;", "EaOrderItemConfiguration", "GpOrderItemConfiguration", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration$EaOrderItemConfiguration;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration$GpOrderItemConfiguration;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrderItemConfiguration implements Parcelable {

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001dHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001dR\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration$EaOrderItemConfiguration;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration;", "guests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/GuestIdentifier;", "experiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfigurationExperience;", "startDate", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getGuests", "()Ljava/util/List;", "getExperiences", "getStartDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EaOrderItemConfiguration extends OrderItemConfiguration {

        @NotNull
        public static final Parcelable.Creator<EaOrderItemConfiguration> CREATOR = new Creator();

        @NotNull
        private final LocalTime endTime;

        @NotNull
        private final List<OrderItemConfigurationExperience> experiences;

        @NotNull
        private final List<GuestIdentifier> guests;

        @NotNull
        private final LocalDate startDate;

        @NotNull
        private final LocalTime startTime;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<EaOrderItemConfiguration> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EaOrderItemConfiguration createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(GuestIdentifier.CREATOR.createFromParcel(parcel));
                }
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(OrderItemConfigurationExperience.CREATOR.createFromParcel(parcel));
                }
                return new EaOrderItemConfiguration(arrayList, arrayList2, (LocalDate) parcel.readSerializable(), (LocalTime) parcel.readSerializable(), (LocalTime) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EaOrderItemConfiguration[] newArray(int i) {
                return new EaOrderItemConfiguration[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EaOrderItemConfiguration(@NotNull List<GuestIdentifier> list, @NotNull List<OrderItemConfigurationExperience> list2, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "guests");
            Intrinsics.checkNotNullParameter(list2, "experiences");
            Intrinsics.checkNotNullParameter(localDate, "startDate");
            Intrinsics.checkNotNullParameter(localTime, "startTime");
            Intrinsics.checkNotNullParameter(localTime2, "endTime");
            this.guests = list;
            this.experiences = list2;
            this.startDate = localDate;
            this.startTime = localTime;
            this.endTime = localTime2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EaOrderItemConfiguration copy$default(EaOrderItemConfiguration eaOrderItemConfiguration, List list, List list2, LocalDate localDate, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = eaOrderItemConfiguration.guests;
            }
            if ((i & 2) != 0) {
                list2 = eaOrderItemConfiguration.experiences;
            }
            if ((i & 4) != 0) {
                localDate = eaOrderItemConfiguration.startDate;
            }
            if ((i & 8) != 0) {
                localTime = eaOrderItemConfiguration.startTime;
            }
            if ((i & 16) != 0) {
                localTime2 = eaOrderItemConfiguration.endTime;
            }
            LocalTime localTime3 = localTime2;
            LocalDate localDate2 = localDate;
            return eaOrderItemConfiguration.copy(list, list2, localDate2, localTime, localTime3);
        }

        @NotNull
        public final List<GuestIdentifier> component1() {
            return this.guests;
        }

        @NotNull
        public final List<OrderItemConfigurationExperience> component2() {
            return this.experiences;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final EaOrderItemConfiguration copy(@NotNull List<GuestIdentifier> guests, @NotNull List<OrderItemConfigurationExperience> experiences, @NotNull LocalDate startDate, @NotNull LocalTime startTime, @NotNull LocalTime endTime) {
            Intrinsics.checkNotNullParameter(guests, "guests");
            Intrinsics.checkNotNullParameter(experiences, "experiences");
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return new EaOrderItemConfiguration(guests, experiences, startDate, startTime, endTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EaOrderItemConfiguration)) {
                return false;
            }
            EaOrderItemConfiguration eaOrderItemConfiguration = (EaOrderItemConfiguration) other;
            return Intrinsics.areEqual(this.guests, eaOrderItemConfiguration.guests) && Intrinsics.areEqual(this.experiences, eaOrderItemConfiguration.experiences) && Intrinsics.areEqual(this.startDate, eaOrderItemConfiguration.startDate) && Intrinsics.areEqual(this.startTime, eaOrderItemConfiguration.startTime) && Intrinsics.areEqual(this.endTime, eaOrderItemConfiguration.endTime);
        }

        @NotNull
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final List<OrderItemConfigurationExperience> getExperiences() {
            return this.experiences;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.OrderItemConfiguration
        @NotNull
        public List<GuestIdentifier> getGuests() {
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

        public int hashCode() {
            return (((((((this.guests.hashCode() * 31) + this.experiences.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "EaOrderItemConfiguration(guests=" + this.guests + ", experiences=" + this.experiences + ", startDate=" + this.startDate + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<GuestIdentifier> list = this.guests;
            dest.writeInt(list.size());
            Iterator<GuestIdentifier> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            List<OrderItemConfigurationExperience> list2 = this.experiences;
            dest.writeInt(list2.size());
            Iterator<OrderItemConfigurationExperience> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.startDate);
            dest.writeSerializable(this.startTime);
            dest.writeSerializable(this.endTime);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration$GpOrderItemConfiguration;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItemConfiguration;", "guests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/GuestIdentifier;", "validityDate", "Ljava/time/LocalDate;", "<init>", "(Ljava/util/List;Ljava/time/LocalDate;)V", "getGuests", "()Ljava/util/List;", "getValidityDate", "()Ljava/time/LocalDate;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GpOrderItemConfiguration extends OrderItemConfiguration {

        @NotNull
        public static final Parcelable.Creator<GpOrderItemConfiguration> CREATOR = new Creator();

        @NotNull
        private final List<GuestIdentifier> guests;

        @NotNull
        private final LocalDate validityDate;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GpOrderItemConfiguration> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GpOrderItemConfiguration createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(GuestIdentifier.CREATOR.createFromParcel(parcel));
                }
                return new GpOrderItemConfiguration(arrayList, (LocalDate) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GpOrderItemConfiguration[] newArray(int i) {
                return new GpOrderItemConfiguration[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GpOrderItemConfiguration(@NotNull List<GuestIdentifier> list, @NotNull LocalDate localDate) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "guests");
            Intrinsics.checkNotNullParameter(localDate, "validityDate");
            this.guests = list;
            this.validityDate = localDate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GpOrderItemConfiguration copy$default(GpOrderItemConfiguration gpOrderItemConfiguration, List list, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                list = gpOrderItemConfiguration.guests;
            }
            if ((i & 2) != 0) {
                localDate = gpOrderItemConfiguration.validityDate;
            }
            return gpOrderItemConfiguration.copy(list, localDate);
        }

        @NotNull
        public final List<GuestIdentifier> component1() {
            return this.guests;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getValidityDate() {
            return this.validityDate;
        }

        @NotNull
        public final GpOrderItemConfiguration copy(@NotNull List<GuestIdentifier> guests, @NotNull LocalDate validityDate) {
            Intrinsics.checkNotNullParameter(guests, "guests");
            Intrinsics.checkNotNullParameter(validityDate, "validityDate");
            return new GpOrderItemConfiguration(guests, validityDate);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GpOrderItemConfiguration)) {
                return false;
            }
            GpOrderItemConfiguration gpOrderItemConfiguration = (GpOrderItemConfiguration) other;
            return Intrinsics.areEqual(this.guests, gpOrderItemConfiguration.guests) && Intrinsics.areEqual(this.validityDate, gpOrderItemConfiguration.validityDate);
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.OrderItemConfiguration
        @NotNull
        public List<GuestIdentifier> getGuests() {
            return this.guests;
        }

        @NotNull
        public final LocalDate getValidityDate() {
            return this.validityDate;
        }

        public int hashCode() {
            return (this.guests.hashCode() * 31) + this.validityDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "GpOrderItemConfiguration(guests=" + this.guests + ", validityDate=" + this.validityDate + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<GuestIdentifier> list = this.guests;
            dest.writeInt(list.size());
            Iterator<GuestIdentifier> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.validityDate);
        }
    }

    public /* synthetic */ OrderItemConfiguration(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract List<GuestIdentifier> getGuests();

    private OrderItemConfiguration() {
    }
}
