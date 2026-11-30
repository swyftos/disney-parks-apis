package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00011Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0081\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateIndividualModificationOfferRequestBody;", "", "productId", "", "experienceId", "parkId", "primaryGuestId", "guestIds", "", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/IneligibleGuest;", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateIndividualModificationOfferRequestBody$ModificationType;", "selectedTime", "Ljava/time/LocalTime;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateIndividualModificationOfferRequestBody$ModificationType;Ljava/time/LocalTime;Ljava/time/LocalDate;)V", "getProductId", "()Ljava/lang/String;", "getExperienceId", "getParkId", "getPrimaryGuestId", "getGuestIds", "()Ljava/util/List;", "getIneligibleGuests", "getModificationType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateIndividualModificationOfferRequestBody$ModificationType;", "getSelectedTime", "()Ljava/time/LocalTime;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "ModificationType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateIndividualModificationOfferRequestBody {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String experienceId;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final List<IneligibleGuest> ineligibleGuests;

    @Nullable
    private final ModificationType modificationType;

    @Nullable
    private final String parkId;

    @Nullable
    private final String primaryGuestId;

    @Nullable
    private final String productId;

    @Nullable
    private final LocalTime selectedTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateIndividualModificationOfferRequestBody$ModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ModificationType {
        TIME,
        EXPERIENCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ModificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateIndividualModificationOfferRequestBody(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<String> list, @Nullable List<IneligibleGuest> list2, @Nullable ModificationType modificationType, @Nullable LocalTime localTime, @Nullable LocalDate localDate) {
        this.productId = str;
        this.experienceId = str2;
        this.parkId = str3;
        this.primaryGuestId = str4;
        this.guestIds = list;
        this.ineligibleGuests = list2;
        this.modificationType = modificationType;
        this.selectedTime = localTime;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateIndividualModificationOfferRequestBody copy$default(CreateIndividualModificationOfferRequestBody createIndividualModificationOfferRequestBody, String str, String str2, String str3, String str4, List list, List list2, ModificationType modificationType, LocalTime localTime, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createIndividualModificationOfferRequestBody.productId;
        }
        if ((i & 2) != 0) {
            str2 = createIndividualModificationOfferRequestBody.experienceId;
        }
        if ((i & 4) != 0) {
            str3 = createIndividualModificationOfferRequestBody.parkId;
        }
        if ((i & 8) != 0) {
            str4 = createIndividualModificationOfferRequestBody.primaryGuestId;
        }
        if ((i & 16) != 0) {
            list = createIndividualModificationOfferRequestBody.guestIds;
        }
        if ((i & 32) != 0) {
            list2 = createIndividualModificationOfferRequestBody.ineligibleGuests;
        }
        if ((i & 64) != 0) {
            modificationType = createIndividualModificationOfferRequestBody.modificationType;
        }
        if ((i & 128) != 0) {
            localTime = createIndividualModificationOfferRequestBody.selectedTime;
        }
        if ((i & 256) != 0) {
            localDate = createIndividualModificationOfferRequestBody.date;
        }
        LocalTime localTime2 = localTime;
        LocalDate localDate2 = localDate;
        List list3 = list2;
        ModificationType modificationType2 = modificationType;
        List list4 = list;
        String str5 = str3;
        return createIndividualModificationOfferRequestBody.copy(str, str2, str5, str4, list4, list3, modificationType2, localTime2, localDate2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final List<String> component5() {
        return this.guestIds;
    }

    @Nullable
    public final List<IneligibleGuest> component6() {
        return this.ineligibleGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final CreateIndividualModificationOfferRequestBody copy(@Nullable String productId, @Nullable String experienceId, @Nullable String parkId, @Nullable String primaryGuestId, @Nullable List<String> guestIds, @Nullable List<IneligibleGuest> ineligibleGuests, @Nullable ModificationType modificationType, @Nullable LocalTime selectedTime, @Nullable LocalDate date) {
        return new CreateIndividualModificationOfferRequestBody(productId, experienceId, parkId, primaryGuestId, guestIds, ineligibleGuests, modificationType, selectedTime, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateIndividualModificationOfferRequestBody)) {
            return false;
        }
        CreateIndividualModificationOfferRequestBody createIndividualModificationOfferRequestBody = (CreateIndividualModificationOfferRequestBody) other;
        return Intrinsics.areEqual(this.productId, createIndividualModificationOfferRequestBody.productId) && Intrinsics.areEqual(this.experienceId, createIndividualModificationOfferRequestBody.experienceId) && Intrinsics.areEqual(this.parkId, createIndividualModificationOfferRequestBody.parkId) && Intrinsics.areEqual(this.primaryGuestId, createIndividualModificationOfferRequestBody.primaryGuestId) && Intrinsics.areEqual(this.guestIds, createIndividualModificationOfferRequestBody.guestIds) && Intrinsics.areEqual(this.ineligibleGuests, createIndividualModificationOfferRequestBody.ineligibleGuests) && this.modificationType == createIndividualModificationOfferRequestBody.modificationType && Intrinsics.areEqual(this.selectedTime, createIndividualModificationOfferRequestBody.selectedTime) && Intrinsics.areEqual(this.date, createIndividualModificationOfferRequestBody.date);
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
    public final ModificationType getModificationType() {
        return this.modificationType;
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
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.experienceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.parkId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryGuestId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<IneligibleGuest> list2 = this.ineligibleGuests;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ModificationType modificationType = this.modificationType;
        int iHashCode7 = (iHashCode6 + (modificationType == null ? 0 : modificationType.hashCode())) * 31;
        LocalTime localTime = this.selectedTime;
        int iHashCode8 = (iHashCode7 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode8 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateIndividualModificationOfferRequestBody(productId=" + this.productId + ", experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", primaryGuestId=" + this.primaryGuestId + ", guestIds=" + this.guestIds + ", ineligibleGuests=" + this.ineligibleGuests + ", modificationType=" + this.modificationType + ", selectedTime=" + this.selectedTime + ", date=" + this.date + ")";
    }
}
