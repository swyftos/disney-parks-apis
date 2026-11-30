package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001)BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003J_\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/ModificationAvailableTimesRequestBody;", "", "productId", "", "experienceId", "guestIds", "", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/services/ea/models/IneligibleGuest;", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/ModificationAvailableTimesRequestBody$ModificationType;", "parkId", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/ModificationAvailableTimesRequestBody$ModificationType;Ljava/lang/String;Ljava/time/LocalDate;)V", "getProductId", "()Ljava/lang/String;", "getExperienceId", "getGuestIds", "()Ljava/util/List;", "getIneligibleGuests", "getModificationType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/ModificationAvailableTimesRequestBody$ModificationType;", "getParkId", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ModificationType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModificationAvailableTimesRequestBody {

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

    @Nullable
    private final String parkId;

    @NotNull
    private final String productId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/ModificationAvailableTimesRequestBody$ModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ModificationType {
        TIME,
        EXPERIENCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ModificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public ModificationAvailableTimesRequestBody(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<IneligibleGuest> list2, @NotNull ModificationType modificationType, @Nullable String str3, @Nullable LocalDate localDate) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "experienceId");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        this.productId = str;
        this.experienceId = str2;
        this.guestIds = list;
        this.ineligibleGuests = list2;
        this.modificationType = modificationType;
        this.parkId = str3;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModificationAvailableTimesRequestBody copy$default(ModificationAvailableTimesRequestBody modificationAvailableTimesRequestBody, String str, String str2, List list, List list2, ModificationType modificationType, String str3, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modificationAvailableTimesRequestBody.productId;
        }
        if ((i & 2) != 0) {
            str2 = modificationAvailableTimesRequestBody.experienceId;
        }
        if ((i & 4) != 0) {
            list = modificationAvailableTimesRequestBody.guestIds;
        }
        if ((i & 8) != 0) {
            list2 = modificationAvailableTimesRequestBody.ineligibleGuests;
        }
        if ((i & 16) != 0) {
            modificationType = modificationAvailableTimesRequestBody.modificationType;
        }
        if ((i & 32) != 0) {
            str3 = modificationAvailableTimesRequestBody.parkId;
        }
        if ((i & 64) != 0) {
            localDate = modificationAvailableTimesRequestBody.date;
        }
        String str4 = str3;
        LocalDate localDate2 = localDate;
        ModificationType modificationType2 = modificationType;
        List list3 = list;
        return modificationAvailableTimesRequestBody.copy(str, str2, list3, list2, modificationType2, str4, localDate2);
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
    public final List<String> component3() {
        return this.guestIds;
    }

    @NotNull
    public final List<IneligibleGuest> component4() {
        return this.ineligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final ModificationAvailableTimesRequestBody copy(@NotNull String productId, @NotNull String experienceId, @NotNull List<String> guestIds, @NotNull List<IneligibleGuest> ineligibleGuests, @NotNull ModificationType modificationType, @Nullable String parkId, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        return new ModificationAvailableTimesRequestBody(productId, experienceId, guestIds, ineligibleGuests, modificationType, parkId, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModificationAvailableTimesRequestBody)) {
            return false;
        }
        ModificationAvailableTimesRequestBody modificationAvailableTimesRequestBody = (ModificationAvailableTimesRequestBody) other;
        return Intrinsics.areEqual(this.productId, modificationAvailableTimesRequestBody.productId) && Intrinsics.areEqual(this.experienceId, modificationAvailableTimesRequestBody.experienceId) && Intrinsics.areEqual(this.guestIds, modificationAvailableTimesRequestBody.guestIds) && Intrinsics.areEqual(this.ineligibleGuests, modificationAvailableTimesRequestBody.ineligibleGuests) && this.modificationType == modificationAvailableTimesRequestBody.modificationType && Intrinsics.areEqual(this.parkId, modificationAvailableTimesRequestBody.parkId) && Intrinsics.areEqual(this.date, modificationAvailableTimesRequestBody.date);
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

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.productId.hashCode() * 31) + this.experienceId.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.modificationType.hashCode()) * 31;
        String str = this.parkId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModificationAvailableTimesRequestBody(productId=" + this.productId + ", experienceId=" + this.experienceId + ", guestIds=" + this.guestIds + ", ineligibleGuests=" + this.ineligibleGuests + ", modificationType=" + this.modificationType + ", parkId=" + this.parkId + ", date=" + this.date + ")";
    }
}
