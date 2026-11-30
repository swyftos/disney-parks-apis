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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001.BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody;", "", "experienceId", "", "parkId", "primaryGuestId", "guestIds", "", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/services/ea/models/IneligibleGuest;", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "selectedTime", "Ljava/time/LocalTime;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;Ljava/time/LocalTime;Ljava/time/LocalDate;)V", "getExperienceId", "()Ljava/lang/String;", "getParkId", "getPrimaryGuestId", "getGuestIds", "()Ljava/util/List;", "getIneligibleGuests", "getModificationType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "getSelectedTime", "()Ljava/time/LocalTime;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "ModificationType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateFlexModificationOfferRequestBody {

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

    @Nullable
    private final LocalTime selectedTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ModificationType {
        TIME,
        EXPERIENCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ModificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateFlexModificationOfferRequestBody(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @NotNull List<IneligibleGuest> list2, @NotNull ModificationType modificationType, @Nullable LocalTime localTime, @Nullable LocalDate localDate) {
        Intrinsics.checkNotNullParameter(str, "experienceId");
        Intrinsics.checkNotNullParameter(str2, "parkId");
        Intrinsics.checkNotNullParameter(str3, "primaryGuestId");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        this.experienceId = str;
        this.parkId = str2;
        this.primaryGuestId = str3;
        this.guestIds = list;
        this.ineligibleGuests = list2;
        this.modificationType = modificationType;
        this.selectedTime = localTime;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateFlexModificationOfferRequestBody copy$default(CreateFlexModificationOfferRequestBody createFlexModificationOfferRequestBody, String str, String str2, String str3, List list, List list2, ModificationType modificationType, LocalTime localTime, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createFlexModificationOfferRequestBody.experienceId;
        }
        if ((i & 2) != 0) {
            str2 = createFlexModificationOfferRequestBody.parkId;
        }
        if ((i & 4) != 0) {
            str3 = createFlexModificationOfferRequestBody.primaryGuestId;
        }
        if ((i & 8) != 0) {
            list = createFlexModificationOfferRequestBody.guestIds;
        }
        if ((i & 16) != 0) {
            list2 = createFlexModificationOfferRequestBody.ineligibleGuests;
        }
        if ((i & 32) != 0) {
            modificationType = createFlexModificationOfferRequestBody.modificationType;
        }
        if ((i & 64) != 0) {
            localTime = createFlexModificationOfferRequestBody.selectedTime;
        }
        if ((i & 128) != 0) {
            localDate = createFlexModificationOfferRequestBody.date;
        }
        LocalTime localTime2 = localTime;
        LocalDate localDate2 = localDate;
        List list3 = list2;
        ModificationType modificationType2 = modificationType;
        return createFlexModificationOfferRequestBody.copy(str, str2, str3, list, list3, modificationType2, localTime2, localDate2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final List<String> component4() {
        return this.guestIds;
    }

    @NotNull
    public final List<IneligibleGuest> component5() {
        return this.ineligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final CreateFlexModificationOfferRequestBody copy(@NotNull String experienceId, @NotNull String parkId, @NotNull String primaryGuestId, @NotNull List<String> guestIds, @NotNull List<IneligibleGuest> ineligibleGuests, @NotNull ModificationType modificationType, @Nullable LocalTime selectedTime, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        return new CreateFlexModificationOfferRequestBody(experienceId, parkId, primaryGuestId, guestIds, ineligibleGuests, modificationType, selectedTime, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateFlexModificationOfferRequestBody)) {
            return false;
        }
        CreateFlexModificationOfferRequestBody createFlexModificationOfferRequestBody = (CreateFlexModificationOfferRequestBody) other;
        return Intrinsics.areEqual(this.experienceId, createFlexModificationOfferRequestBody.experienceId) && Intrinsics.areEqual(this.parkId, createFlexModificationOfferRequestBody.parkId) && Intrinsics.areEqual(this.primaryGuestId, createFlexModificationOfferRequestBody.primaryGuestId) && Intrinsics.areEqual(this.guestIds, createFlexModificationOfferRequestBody.guestIds) && Intrinsics.areEqual(this.ineligibleGuests, createFlexModificationOfferRequestBody.ineligibleGuests) && this.modificationType == createFlexModificationOfferRequestBody.modificationType && Intrinsics.areEqual(this.selectedTime, createFlexModificationOfferRequestBody.selectedTime) && Intrinsics.areEqual(this.date, createFlexModificationOfferRequestBody.date);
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

    @Nullable
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.experienceId.hashCode() * 31) + this.parkId.hashCode()) * 31) + this.primaryGuestId.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.modificationType.hashCode()) * 31;
        LocalTime localTime = this.selectedTime;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateFlexModificationOfferRequestBody(experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", primaryGuestId=" + this.primaryGuestId + ", guestIds=" + this.guestIds + ", ineligibleGuests=" + this.ineligibleGuests + ", modificationType=" + this.modificationType + ", selectedTime=" + this.selectedTime + ", date=" + this.date + ")";
    }
}
