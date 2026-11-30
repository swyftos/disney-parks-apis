package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003Ji\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateFlexOfferRequestBodyV2;", "", "experienceId", "", "parkId", "primaryGuestId", "guestIds", "", "selectedTime", "Ljava/time/LocalTime;", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/IneligibleGuest;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalTime;Ljava/util/List;Ljava/time/LocalDate;)V", "getExperienceId", "()Ljava/lang/String;", "getParkId", "getPrimaryGuestId", "getGuestIds", "()Ljava/util/List;", "getSelectedTime", "()Ljava/time/LocalTime;", "getIneligibleGuests", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateFlexOfferRequestBodyV2 {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String experienceId;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final List<IneligibleGuest> ineligibleGuests;

    @Nullable
    private final String parkId;

    @Nullable
    private final String primaryGuestId;

    @Nullable
    private final LocalTime selectedTime;

    public CreateFlexOfferRequestBodyV2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable LocalTime localTime, @Nullable List<IneligibleGuest> list2, @Nullable LocalDate localDate) {
        this.experienceId = str;
        this.parkId = str2;
        this.primaryGuestId = str3;
        this.guestIds = list;
        this.selectedTime = localTime;
        this.ineligibleGuests = list2;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateFlexOfferRequestBodyV2 copy$default(CreateFlexOfferRequestBodyV2 createFlexOfferRequestBodyV2, String str, String str2, String str3, List list, LocalTime localTime, List list2, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createFlexOfferRequestBodyV2.experienceId;
        }
        if ((i & 2) != 0) {
            str2 = createFlexOfferRequestBodyV2.parkId;
        }
        if ((i & 4) != 0) {
            str3 = createFlexOfferRequestBodyV2.primaryGuestId;
        }
        if ((i & 8) != 0) {
            list = createFlexOfferRequestBodyV2.guestIds;
        }
        if ((i & 16) != 0) {
            localTime = createFlexOfferRequestBodyV2.selectedTime;
        }
        if ((i & 32) != 0) {
            list2 = createFlexOfferRequestBodyV2.ineligibleGuests;
        }
        if ((i & 64) != 0) {
            localDate = createFlexOfferRequestBodyV2.date;
        }
        List list3 = list2;
        LocalDate localDate2 = localDate;
        LocalTime localTime2 = localTime;
        String str4 = str3;
        return createFlexOfferRequestBodyV2.copy(str, str2, str4, list, localTime2, list3, localDate2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final List<String> component4() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    @Nullable
    public final List<IneligibleGuest> component6() {
        return this.ineligibleGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final CreateFlexOfferRequestBodyV2 copy(@Nullable String experienceId, @Nullable String parkId, @Nullable String primaryGuestId, @Nullable List<String> guestIds, @Nullable LocalTime selectedTime, @Nullable List<IneligibleGuest> ineligibleGuests, @Nullable LocalDate date) {
        return new CreateFlexOfferRequestBodyV2(experienceId, parkId, primaryGuestId, guestIds, selectedTime, ineligibleGuests, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateFlexOfferRequestBodyV2)) {
            return false;
        }
        CreateFlexOfferRequestBodyV2 createFlexOfferRequestBodyV2 = (CreateFlexOfferRequestBodyV2) other;
        return Intrinsics.areEqual(this.experienceId, createFlexOfferRequestBodyV2.experienceId) && Intrinsics.areEqual(this.parkId, createFlexOfferRequestBodyV2.parkId) && Intrinsics.areEqual(this.primaryGuestId, createFlexOfferRequestBodyV2.primaryGuestId) && Intrinsics.areEqual(this.guestIds, createFlexOfferRequestBodyV2.guestIds) && Intrinsics.areEqual(this.selectedTime, createFlexOfferRequestBodyV2.selectedTime) && Intrinsics.areEqual(this.ineligibleGuests, createFlexOfferRequestBodyV2.ineligibleGuests) && Intrinsics.areEqual(this.date, createFlexOfferRequestBodyV2.date);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final List<IneligibleGuest> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    public int hashCode() {
        String str = this.experienceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parkId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryGuestId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        LocalTime localTime = this.selectedTime;
        int iHashCode5 = (iHashCode4 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        List<IneligibleGuest> list2 = this.ineligibleGuests;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode6 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateFlexOfferRequestBodyV2(experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", primaryGuestId=" + this.primaryGuestId + ", guestIds=" + this.guestIds + ", selectedTime=" + this.selectedTime + ", ineligibleGuests=" + this.ineligibleGuests + ", date=" + this.date + ")";
    }
}
