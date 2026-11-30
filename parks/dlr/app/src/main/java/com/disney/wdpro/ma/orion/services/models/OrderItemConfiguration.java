package com.disney.wdpro.ma.orion.services.models;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/OrderItemConfiguration;", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/models/GuestIdentifier;", "experiences", "Lcom/disney/wdpro/ma/orion/services/models/OrderItemConfigurationExperience;", "startDate", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getGuests", "()Ljava/util/List;", "getExperiences", "getStartDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemConfiguration {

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

    public OrderItemConfiguration(@NotNull List<GuestIdentifier> list, @NotNull List<OrderItemConfigurationExperience> list2, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2) {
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
    public static /* synthetic */ OrderItemConfiguration copy$default(OrderItemConfiguration orderItemConfiguration, List list, List list2, LocalDate localDate, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orderItemConfiguration.guests;
        }
        if ((i & 2) != 0) {
            list2 = orderItemConfiguration.experiences;
        }
        if ((i & 4) != 0) {
            localDate = orderItemConfiguration.startDate;
        }
        if ((i & 8) != 0) {
            localTime = orderItemConfiguration.startTime;
        }
        if ((i & 16) != 0) {
            localTime2 = orderItemConfiguration.endTime;
        }
        LocalTime localTime3 = localTime2;
        LocalDate localDate2 = localDate;
        return orderItemConfiguration.copy(list, list2, localDate2, localTime, localTime3);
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
    public final OrderItemConfiguration copy(@NotNull List<GuestIdentifier> guests, @NotNull List<OrderItemConfigurationExperience> experiences, @NotNull LocalDate startDate, @NotNull LocalTime startTime, @NotNull LocalTime endTime) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new OrderItemConfiguration(guests, experiences, startDate, startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemConfiguration)) {
            return false;
        }
        OrderItemConfiguration orderItemConfiguration = (OrderItemConfiguration) other;
        return Intrinsics.areEqual(this.guests, orderItemConfiguration.guests) && Intrinsics.areEqual(this.experiences, orderItemConfiguration.experiences) && Intrinsics.areEqual(this.startDate, orderItemConfiguration.startDate) && Intrinsics.areEqual(this.startTime, orderItemConfiguration.startTime) && Intrinsics.areEqual(this.endTime, orderItemConfiguration.endTime);
    }

    @NotNull
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final List<OrderItemConfigurationExperience> getExperiences() {
        return this.experiences;
    }

    @NotNull
    public final List<GuestIdentifier> getGuests() {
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
        return "OrderItemConfiguration(guests=" + this.guests + ", experiences=" + this.experiences + ", startDate=" + this.startDate + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
