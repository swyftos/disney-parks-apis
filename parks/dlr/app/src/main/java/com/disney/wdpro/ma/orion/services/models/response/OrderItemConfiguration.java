package com.disney.wdpro.ma.orion.services.models.response;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/OrderItemConfiguration;", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/models/response/GuestIdentifier;", "experiences", "Lcom/disney/wdpro/ma/orion/services/models/response/OrderItemConfigurationExperience;", "startDate", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getGuests", "()Ljava/util/List;", "getExperiences", "getStartDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemConfiguration {

    @Nullable
    private final LocalTime endTime;

    @Nullable
    private final List<OrderItemConfigurationExperience> experiences;

    @Nullable
    private final List<GuestIdentifier> guests;

    @Nullable
    private final LocalDate startDate;

    @Nullable
    private final LocalTime startTime;

    public OrderItemConfiguration(@Nullable List<GuestIdentifier> list, @Nullable List<OrderItemConfigurationExperience> list2, @Nullable LocalDate localDate, @Nullable LocalTime localTime, @Nullable LocalTime localTime2) {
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

    @Nullable
    public final List<GuestIdentifier> component1() {
        return this.guests;
    }

    @Nullable
    public final List<OrderItemConfigurationExperience> component2() {
        return this.experiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final OrderItemConfiguration copy(@Nullable List<GuestIdentifier> guests, @Nullable List<OrderItemConfigurationExperience> experiences, @Nullable LocalDate startDate, @Nullable LocalTime startTime, @Nullable LocalTime endTime) {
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

    @Nullable
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final List<OrderItemConfigurationExperience> getExperiences() {
        return this.experiences;
    }

    @Nullable
    public final List<GuestIdentifier> getGuests() {
        return this.guests;
    }

    @Nullable
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        List<GuestIdentifier> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<OrderItemConfigurationExperience> list2 = this.experiences;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        LocalDate localDate = this.startDate;
        int iHashCode3 = (iHashCode2 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalTime localTime = this.startTime;
        int iHashCode4 = (iHashCode3 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        return iHashCode4 + (localTime2 != null ? localTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderItemConfiguration(guests=" + this.guests + ", experiences=" + this.experiences + ", startDate=" + this.startDate + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
