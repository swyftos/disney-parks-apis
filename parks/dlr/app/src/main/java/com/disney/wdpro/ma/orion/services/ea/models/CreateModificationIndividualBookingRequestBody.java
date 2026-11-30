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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationIndividualBookingRequestBody;", "", "offerId", "", "existingEntitlements", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/EntitlementBody;", "guestIdsToExclude", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationIndividualBookingRequestBody$ModificationType;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationIndividualBookingRequestBody$ModificationType;Ljava/time/LocalDate;)V", "getOfferId", "()Ljava/lang/String;", "getExistingEntitlements", "()Ljava/util/List;", "getGuestIdsToExclude", "getModificationType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationIndividualBookingRequestBody$ModificationType;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ModificationType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateModificationIndividualBookingRequestBody {

    @Nullable
    private final LocalDate date;

    @NotNull
    private final List<EntitlementBody> existingEntitlements;

    @NotNull
    private final List<String> guestIdsToExclude;

    @NotNull
    private final ModificationType modificationType;

    @NotNull
    private final String offerId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationIndividualBookingRequestBody$ModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ModificationType {
        TIME,
        EXPERIENCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ModificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateModificationIndividualBookingRequestBody(@NotNull String str, @NotNull List<EntitlementBody> list, @NotNull List<String> list2, @NotNull ModificationType modificationType, @Nullable LocalDate localDate) {
        Intrinsics.checkNotNullParameter(str, "offerId");
        Intrinsics.checkNotNullParameter(list, "existingEntitlements");
        Intrinsics.checkNotNullParameter(list2, "guestIdsToExclude");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        this.offerId = str;
        this.existingEntitlements = list;
        this.guestIdsToExclude = list2;
        this.modificationType = modificationType;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateModificationIndividualBookingRequestBody copy$default(CreateModificationIndividualBookingRequestBody createModificationIndividualBookingRequestBody, String str, List list, List list2, ModificationType modificationType, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createModificationIndividualBookingRequestBody.offerId;
        }
        if ((i & 2) != 0) {
            list = createModificationIndividualBookingRequestBody.existingEntitlements;
        }
        if ((i & 4) != 0) {
            list2 = createModificationIndividualBookingRequestBody.guestIdsToExclude;
        }
        if ((i & 8) != 0) {
            modificationType = createModificationIndividualBookingRequestBody.modificationType;
        }
        if ((i & 16) != 0) {
            localDate = createModificationIndividualBookingRequestBody.date;
        }
        LocalDate localDate2 = localDate;
        List list3 = list2;
        return createModificationIndividualBookingRequestBody.copy(str, list, list3, modificationType, localDate2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final List<EntitlementBody> component2() {
        return this.existingEntitlements;
    }

    @NotNull
    public final List<String> component3() {
        return this.guestIdsToExclude;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final CreateModificationIndividualBookingRequestBody copy(@NotNull String offerId, @NotNull List<EntitlementBody> existingEntitlements, @NotNull List<String> guestIdsToExclude, @NotNull ModificationType modificationType, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(existingEntitlements, "existingEntitlements");
        Intrinsics.checkNotNullParameter(guestIdsToExclude, "guestIdsToExclude");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
        return new CreateModificationIndividualBookingRequestBody(offerId, existingEntitlements, guestIdsToExclude, modificationType, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateModificationIndividualBookingRequestBody)) {
            return false;
        }
        CreateModificationIndividualBookingRequestBody createModificationIndividualBookingRequestBody = (CreateModificationIndividualBookingRequestBody) other;
        return Intrinsics.areEqual(this.offerId, createModificationIndividualBookingRequestBody.offerId) && Intrinsics.areEqual(this.existingEntitlements, createModificationIndividualBookingRequestBody.existingEntitlements) && Intrinsics.areEqual(this.guestIdsToExclude, createModificationIndividualBookingRequestBody.guestIdsToExclude) && this.modificationType == createModificationIndividualBookingRequestBody.modificationType && Intrinsics.areEqual(this.date, createModificationIndividualBookingRequestBody.date);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<EntitlementBody> getExistingEntitlements() {
        return this.existingEntitlements;
    }

    @NotNull
    public final List<String> getGuestIdsToExclude() {
        return this.guestIdsToExclude;
    }

    @NotNull
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.offerId.hashCode() * 31) + this.existingEntitlements.hashCode()) * 31) + this.guestIdsToExclude.hashCode()) * 31) + this.modificationType.hashCode()) * 31;
        LocalDate localDate = this.date;
        return iHashCode + (localDate == null ? 0 : localDate.hashCode());
    }

    @NotNull
    public String toString() {
        return "CreateModificationIndividualBookingRequestBody(offerId=" + this.offerId + ", existingEntitlements=" + this.existingEntitlements + ", guestIdsToExclude=" + this.guestIdsToExclude + ", modificationType=" + this.modificationType + ", date=" + this.date + ")";
    }
}
