package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003J]\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemConfiguration;", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestIdentifier;", "validityDate", "Ljava/time/LocalDate;", "experiences", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemConfigurationExperience;", "startDate", "startTime", "Ljava/time/LocalTime;", "endTime", "<init>", "(Ljava/util/List;Ljava/time/LocalDate;Ljava/util/List;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getGuests", "()Ljava/util/List;", "getValidityDate", "()Ljava/time/LocalDate;", "getExperiences", "getStartDate", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Nullable
    private final LocalDate validityDate;

    public OrderItemConfiguration(@Nullable List<GuestIdentifier> list, @Nullable LocalDate localDate, @Nullable List<OrderItemConfigurationExperience> list2, @Nullable LocalDate localDate2, @Nullable LocalTime localTime, @Nullable LocalTime localTime2) {
        this.guests = list;
        this.validityDate = localDate;
        this.experiences = list2;
        this.startDate = localDate2;
        this.startTime = localTime;
        this.endTime = localTime2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderItemConfiguration copy$default(OrderItemConfiguration orderItemConfiguration, List list, LocalDate localDate, List list2, LocalDate localDate2, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orderItemConfiguration.guests;
        }
        if ((i & 2) != 0) {
            localDate = orderItemConfiguration.validityDate;
        }
        if ((i & 4) != 0) {
            list2 = orderItemConfiguration.experiences;
        }
        if ((i & 8) != 0) {
            localDate2 = orderItemConfiguration.startDate;
        }
        if ((i & 16) != 0) {
            localTime = orderItemConfiguration.startTime;
        }
        if ((i & 32) != 0) {
            localTime2 = orderItemConfiguration.endTime;
        }
        LocalTime localTime3 = localTime;
        LocalTime localTime4 = localTime2;
        return orderItemConfiguration.copy(list, localDate, list2, localDate2, localTime3, localTime4);
    }

    @Nullable
    public final List<GuestIdentifier> component1() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getValidityDate() {
        return this.validityDate;
    }

    @Nullable
    public final List<OrderItemConfigurationExperience> component3() {
        return this.experiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final OrderItemConfiguration copy(@Nullable List<GuestIdentifier> guests, @Nullable LocalDate validityDate, @Nullable List<OrderItemConfigurationExperience> experiences, @Nullable LocalDate startDate, @Nullable LocalTime startTime, @Nullable LocalTime endTime) {
        return new OrderItemConfiguration(guests, validityDate, experiences, startDate, startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemConfiguration)) {
            return false;
        }
        OrderItemConfiguration orderItemConfiguration = (OrderItemConfiguration) other;
        return Intrinsics.areEqual(this.guests, orderItemConfiguration.guests) && Intrinsics.areEqual(this.validityDate, orderItemConfiguration.validityDate) && Intrinsics.areEqual(this.experiences, orderItemConfiguration.experiences) && Intrinsics.areEqual(this.startDate, orderItemConfiguration.startDate) && Intrinsics.areEqual(this.startTime, orderItemConfiguration.startTime) && Intrinsics.areEqual(this.endTime, orderItemConfiguration.endTime);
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

    @Nullable
    public final LocalDate getValidityDate() {
        return this.validityDate;
    }

    public int hashCode() {
        List<GuestIdentifier> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LocalDate localDate = this.validityDate;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        List<OrderItemConfigurationExperience> list2 = this.experiences;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LocalDate localDate2 = this.startDate;
        int iHashCode4 = (iHashCode3 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
        LocalTime localTime = this.startTime;
        int iHashCode5 = (iHashCode4 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        return iHashCode5 + (localTime2 != null ? localTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderItemConfiguration(guests=" + this.guests + ", validityDate=" + this.validityDate + ", experiences=" + this.experiences + ", startDate=" + this.startDate + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
