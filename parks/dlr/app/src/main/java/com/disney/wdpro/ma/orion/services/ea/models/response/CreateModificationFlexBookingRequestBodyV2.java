package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ju\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateModificationFlexBookingRequestBodyV2;", "", "disneyInternalUse01", "", "disneyInternalUse02", "disneyInternalUse03", "offerId", "existingEntitlements", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/EntitlementBody;", "guestIdsToExclude", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateModificationFlexBookingRequestBodyV2$ModificationType;Ljava/time/LocalDate;)V", "getDisneyInternalUse01", "()Ljava/lang/String;", "getDisneyInternalUse02", "getDisneyInternalUse03", "getOfferId", "getExistingEntitlements", "()Ljava/util/List;", "getGuestIdsToExclude", "getModificationType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "ModificationType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateModificationFlexBookingRequestBodyV2 {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String disneyInternalUse01;

    @Nullable
    private final String disneyInternalUse02;

    @Nullable
    private final String disneyInternalUse03;

    @Nullable
    private final List<EntitlementBody> existingEntitlements;

    @Nullable
    private final List<String> guestIdsToExclude;

    @Nullable
    private final ModificationType modificationType;

    @Nullable
    private final String offerId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ModificationType {
        TIME,
        EXPERIENCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ModificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateModificationFlexBookingRequestBodyV2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<EntitlementBody> list, @Nullable List<String> list2, @Nullable ModificationType modificationType, @Nullable LocalDate localDate) {
        this.disneyInternalUse01 = str;
        this.disneyInternalUse02 = str2;
        this.disneyInternalUse03 = str3;
        this.offerId = str4;
        this.existingEntitlements = list;
        this.guestIdsToExclude = list2;
        this.modificationType = modificationType;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateModificationFlexBookingRequestBodyV2 copy$default(CreateModificationFlexBookingRequestBodyV2 createModificationFlexBookingRequestBodyV2, String str, String str2, String str3, String str4, List list, List list2, ModificationType modificationType, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createModificationFlexBookingRequestBodyV2.disneyInternalUse01;
        }
        if ((i & 2) != 0) {
            str2 = createModificationFlexBookingRequestBodyV2.disneyInternalUse02;
        }
        if ((i & 4) != 0) {
            str3 = createModificationFlexBookingRequestBodyV2.disneyInternalUse03;
        }
        if ((i & 8) != 0) {
            str4 = createModificationFlexBookingRequestBodyV2.offerId;
        }
        if ((i & 16) != 0) {
            list = createModificationFlexBookingRequestBodyV2.existingEntitlements;
        }
        if ((i & 32) != 0) {
            list2 = createModificationFlexBookingRequestBodyV2.guestIdsToExclude;
        }
        if ((i & 64) != 0) {
            modificationType = createModificationFlexBookingRequestBodyV2.modificationType;
        }
        if ((i & 128) != 0) {
            localDate = createModificationFlexBookingRequestBodyV2.date;
        }
        ModificationType modificationType2 = modificationType;
        LocalDate localDate2 = localDate;
        List list3 = list;
        List list4 = list2;
        return createModificationFlexBookingRequestBodyV2.copy(str, str2, str3, str4, list3, list4, modificationType2, localDate2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisneyInternalUse01() {
        return this.disneyInternalUse01;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisneyInternalUse02() {
        return this.disneyInternalUse02;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisneyInternalUse03() {
        return this.disneyInternalUse03;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final List<EntitlementBody> component5() {
        return this.existingEntitlements;
    }

    @Nullable
    public final List<String> component6() {
        return this.guestIdsToExclude;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final CreateModificationFlexBookingRequestBodyV2 copy(@Nullable String disneyInternalUse01, @Nullable String disneyInternalUse02, @Nullable String disneyInternalUse03, @Nullable String offerId, @Nullable List<EntitlementBody> existingEntitlements, @Nullable List<String> guestIdsToExclude, @Nullable ModificationType modificationType, @Nullable LocalDate date) {
        return new CreateModificationFlexBookingRequestBodyV2(disneyInternalUse01, disneyInternalUse02, disneyInternalUse03, offerId, existingEntitlements, guestIdsToExclude, modificationType, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateModificationFlexBookingRequestBodyV2)) {
            return false;
        }
        CreateModificationFlexBookingRequestBodyV2 createModificationFlexBookingRequestBodyV2 = (CreateModificationFlexBookingRequestBodyV2) other;
        return Intrinsics.areEqual(this.disneyInternalUse01, createModificationFlexBookingRequestBodyV2.disneyInternalUse01) && Intrinsics.areEqual(this.disneyInternalUse02, createModificationFlexBookingRequestBodyV2.disneyInternalUse02) && Intrinsics.areEqual(this.disneyInternalUse03, createModificationFlexBookingRequestBodyV2.disneyInternalUse03) && Intrinsics.areEqual(this.offerId, createModificationFlexBookingRequestBodyV2.offerId) && Intrinsics.areEqual(this.existingEntitlements, createModificationFlexBookingRequestBodyV2.existingEntitlements) && Intrinsics.areEqual(this.guestIdsToExclude, createModificationFlexBookingRequestBodyV2.guestIdsToExclude) && this.modificationType == createModificationFlexBookingRequestBodyV2.modificationType && Intrinsics.areEqual(this.date, createModificationFlexBookingRequestBodyV2.date);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getDisneyInternalUse01() {
        return this.disneyInternalUse01;
    }

    @Nullable
    public final String getDisneyInternalUse02() {
        return this.disneyInternalUse02;
    }

    @Nullable
    public final String getDisneyInternalUse03() {
        return this.disneyInternalUse03;
    }

    @Nullable
    public final List<EntitlementBody> getExistingEntitlements() {
        return this.existingEntitlements;
    }

    @Nullable
    public final List<String> getGuestIdsToExclude() {
        return this.guestIdsToExclude;
    }

    @Nullable
    public final ModificationType getModificationType() {
        return this.modificationType;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    public int hashCode() {
        String str = this.disneyInternalUse01;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.disneyInternalUse02;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disneyInternalUse03;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<EntitlementBody> list = this.existingEntitlements;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.guestIdsToExclude;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ModificationType modificationType = this.modificationType;
        int iHashCode7 = (iHashCode6 + (modificationType == null ? 0 : modificationType.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode7 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateModificationFlexBookingRequestBodyV2(disneyInternalUse01=" + this.disneyInternalUse01 + ", disneyInternalUse02=" + this.disneyInternalUse02 + ", disneyInternalUse03=" + this.disneyInternalUse03 + ", offerId=" + this.offerId + ", existingEntitlements=" + this.existingEntitlements + ", guestIdsToExclude=" + this.guestIdsToExclude + ", modificationType=" + this.modificationType + ", date=" + this.date + ")";
    }
}
