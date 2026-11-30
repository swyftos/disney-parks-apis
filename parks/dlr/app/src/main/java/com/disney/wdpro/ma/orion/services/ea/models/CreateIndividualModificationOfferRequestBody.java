package com.disney.wdpro.ma.orion.services.ea.models;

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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00011B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jq\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateIndividualModificationOfferRequestBody;", "", "productId", "", "experienceId", "parkId", "primaryGuestId", "guestIds", "", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/services/ea/models/IneligibleGuest;", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateIndividualModificationOfferRequestBody$ModificationType;", "selectedTime", "Ljava/time/LocalTime;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateIndividualModificationOfferRequestBody$ModificationType;Ljava/time/LocalTime;Ljava/time/LocalDate;)V", "getProductId", "()Ljava/lang/String;", "getExperienceId", "getParkId", "getPrimaryGuestId", "getGuestIds", "()Ljava/util/List;", "getIneligibleGuests", "getModificationType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/CreateIndividualModificationOfferRequestBody$ModificationType;", "getSelectedTime", "()Ljava/time/LocalTime;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "ModificationType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateIndividualModificationOfferRequestBody {

    @Nullable
    private final LocalDate date;

    @NotNull
    private final String experienceId;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final List<IneligibleGuest> ineligibleGuests;

    @NotNull
    private final ModificationType modificationType;

    @NotNull
    private final String parkId;

    @NotNull
    private final String primaryGuestId;

    @NotNull
    private final String productId;

    @NotNull
    private final LocalTime selectedTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateIndividualModificationOfferRequestBody$ModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ModificationType {
        TIME,
        EXPERIENCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ModificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateIndividualModificationOfferRequestBody(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list, @NotNull List<IneligibleGuest> list2, @NotNull ModificationType modificationType, @NotNull LocalTime localTime, @Nullable LocalDate localDate) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "experienceId");
        Intrinsics.checkNotNullParameter(str3, "parkId");
        Intrinsics.checkNotNullParameter(str4, "primaryGuestId");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        Intrinsics.checkNotNullParameter(localTime, "selectedTime");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final List<String> component5() {
        return this.guestIds;
    }

    @NotNull
    public final List<IneligibleGuest> component6() {
        return this.ineligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @NotNull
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
    public final CreateIndividualModificationOfferRequestBody copy(@NotNull String productId, @NotNull String experienceId, @NotNull String parkId, @NotNull String primaryGuestId, @NotNull List<String> guestIds, @NotNull List<IneligibleGuest> ineligibleGuests, @NotNull ModificationType modificationType, @NotNull LocalTime selectedTime, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        Intrinsics.checkNotNullParameter(selectedTime, "selectedTime");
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

    @NotNull
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final List<IneligibleGuest> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.productId.hashCode() * 31) + this.experienceId.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.primaryGuestId.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.modificationType.hashCode()) * 31) + this.selectedTime.hashCode()) * 31;
        LocalDate localDate = this.date;
        return iHashCode + (localDate == null ? 0 : localDate.hashCode());
    }

    @NotNull
    public String toString() {
        return "CreateIndividualModificationOfferRequestBody(productId=" + this.productId + ", experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", primaryGuestId=" + this.primaryGuestId + ", guestIds=" + this.guestIds + ", ineligibleGuests=" + this.ineligibleGuests + ", modificationType=" + this.modificationType + ", selectedTime=" + this.selectedTime + ", date=" + this.date + ")";
    }
}
