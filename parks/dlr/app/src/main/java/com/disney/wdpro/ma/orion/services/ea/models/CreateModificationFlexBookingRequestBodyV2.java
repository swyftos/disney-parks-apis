package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2;", "", "disneyInternalUse01", "", "disneyInternalUse02", "disneyInternalUse03", "offerId", "existingEntitlements", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/EntitlementBody;", "guestIdsToExclude", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;Ljava/time/LocalDate;)V", "getDisneyInternalUse01", "()Ljava/lang/String;", "getDisneyInternalUse02", "getDisneyInternalUse03", "getOfferId", "getExistingEntitlements", "()Ljava/util/List;", "getGuestIdsToExclude", "getModificationType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "ModificationType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateModificationFlexBookingRequestBodyV2 {

    @Nullable
    private final LocalDate date;

    @NotNull
    private final String disneyInternalUse01;

    @NotNull
    private final String disneyInternalUse02;

    @NotNull
    private final String disneyInternalUse03;

    @NotNull
    private final List<EntitlementBody> existingEntitlements;

    @NotNull
    private final List<String> guestIdsToExclude;

    @NotNull
    private final ModificationType modificationType;

    @NotNull
    private final String offerId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ModificationType {
        TIME,
        EXPERIENCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ModificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateModificationFlexBookingRequestBodyV2(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<EntitlementBody> list, @NotNull List<String> list2, @NotNull ModificationType modificationType, @Nullable LocalDate localDate) {
        Intrinsics.checkNotNullParameter(str, "disneyInternalUse01");
        Intrinsics.checkNotNullParameter(str2, "disneyInternalUse02");
        Intrinsics.checkNotNullParameter(str3, "disneyInternalUse03");
        Intrinsics.checkNotNullParameter(str4, "offerId");
        Intrinsics.checkNotNullParameter(list, "existingEntitlements");
        Intrinsics.checkNotNullParameter(list2, "guestIdsToExclude");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisneyInternalUse01() {
        return this.disneyInternalUse01;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisneyInternalUse02() {
        return this.disneyInternalUse02;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisneyInternalUse03() {
        return this.disneyInternalUse03;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final List<EntitlementBody> component5() {
        return this.existingEntitlements;
    }

    @NotNull
    public final List<String> component6() {
        return this.guestIdsToExclude;
    }

    @NotNull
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
    public final CreateModificationFlexBookingRequestBodyV2 copy(@NotNull String disneyInternalUse01, @NotNull String disneyInternalUse02, @NotNull String disneyInternalUse03, @NotNull String offerId, @NotNull List<EntitlementBody> existingEntitlements, @NotNull List<String> guestIdsToExclude, @NotNull ModificationType modificationType, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(disneyInternalUse01, "disneyInternalUse01");
        Intrinsics.checkNotNullParameter(disneyInternalUse02, "disneyInternalUse02");
        Intrinsics.checkNotNullParameter(disneyInternalUse03, "disneyInternalUse03");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(existingEntitlements, "existingEntitlements");
        Intrinsics.checkNotNullParameter(guestIdsToExclude, "guestIdsToExclude");
        Intrinsics.checkNotNullParameter(modificationType, "modificationType");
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

    @NotNull
    public final String getDisneyInternalUse01() {
        return this.disneyInternalUse01;
    }

    @NotNull
    public final String getDisneyInternalUse02() {
        return this.disneyInternalUse02;
    }

    @NotNull
    public final String getDisneyInternalUse03() {
        return this.disneyInternalUse03;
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
        int iHashCode = ((((((((((((this.disneyInternalUse01.hashCode() * 31) + this.disneyInternalUse02.hashCode()) * 31) + this.disneyInternalUse03.hashCode()) * 31) + this.offerId.hashCode()) * 31) + this.existingEntitlements.hashCode()) * 31) + this.guestIdsToExclude.hashCode()) * 31) + this.modificationType.hashCode()) * 31;
        LocalDate localDate = this.date;
        return iHashCode + (localDate == null ? 0 : localDate.hashCode());
    }

    @NotNull
    public String toString() {
        return "CreateModificationFlexBookingRequestBodyV2(disneyInternalUse01=" + this.disneyInternalUse01 + ", disneyInternalUse02=" + this.disneyInternalUse02 + ", disneyInternalUse03=" + this.disneyInternalUse03 + ", offerId=" + this.offerId + ", existingEntitlements=" + this.existingEntitlements + ", guestIdsToExclude=" + this.guestIdsToExclude + ", modificationType=" + this.modificationType + ", date=" + this.date + ")";
    }

    public /* synthetic */ CreateModificationFlexBookingRequestBodyV2(String str, String str2, String str3, String str4, List list, List list2, ModificationType modificationType, LocalDate localDate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, str4, list, list2, modificationType, localDate);
    }
}
