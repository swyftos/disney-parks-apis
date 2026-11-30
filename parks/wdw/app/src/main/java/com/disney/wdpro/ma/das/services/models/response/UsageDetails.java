package com.disney.wdpro.ma.das.services.models.response;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001*BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019Jb\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000bHÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/UsageDetails;", _UrlKt.FRAGMENT_ENCODE_SET, "status", "Lcom/disney/wdpro/ma/das/services/models/response/UsageDetails$Status;", "redeemable", _UrlKt.FRAGMENT_ENCODE_SET, "modifiable", "validityStartDate", "Ljava/time/LocalDate;", "validityEndDate", "usesAllowed", _UrlKt.FRAGMENT_ENCODE_SET, "usesRemaining", "<init>", "(Lcom/disney/wdpro/ma/das/services/models/response/UsageDetails$Status;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getStatus", "()Lcom/disney/wdpro/ma/das/services/models/response/UsageDetails$Status;", "getRedeemable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getModifiable", "getValidityStartDate", "()Ljava/time/LocalDate;", "getValidityEndDate", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUsesRemaining", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/disney/wdpro/ma/das/services/models/response/UsageDetails$Status;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/das/services/models/response/UsageDetails;", "equals", "other", "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "Status", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UsageDetails {

    @Nullable
    private final Boolean modifiable;

    @Nullable
    private final Boolean redeemable;

    @Nullable
    private final Status status;

    @Nullable
    private final Integer usesAllowed;

    @Nullable
    private final Integer usesRemaining;

    @Nullable
    private final LocalDate validityEndDate;

    @Nullable
    private final LocalDate validityStartDate;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/UsageDetails$Status;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "BOOKED", "CANCELLED", "EXPIRED", "REDEEMED", "IN_QUEUE", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        BOOKED,
        CANCELLED,
        EXPIRED,
        REDEEMED,
        IN_QUEUE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public UsageDetails(@Nullable Status status, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable LocalDate localDate, @Nullable LocalDate localDate2, @Nullable Integer num, @Nullable Integer num2) {
        this.status = status;
        this.redeemable = bool;
        this.modifiable = bool2;
        this.validityStartDate = localDate;
        this.validityEndDate = localDate2;
        this.usesAllowed = num;
        this.usesRemaining = num2;
    }

    public static /* synthetic */ UsageDetails copy$default(UsageDetails usageDetails, Status status, Boolean bool, Boolean bool2, LocalDate localDate, LocalDate localDate2, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            status = usageDetails.status;
        }
        if ((i & 2) != 0) {
            bool = usageDetails.redeemable;
        }
        if ((i & 4) != 0) {
            bool2 = usageDetails.modifiable;
        }
        if ((i & 8) != 0) {
            localDate = usageDetails.validityStartDate;
        }
        if ((i & 16) != 0) {
            localDate2 = usageDetails.validityEndDate;
        }
        if ((i & 32) != 0) {
            num = usageDetails.usesAllowed;
        }
        if ((i & 64) != 0) {
            num2 = usageDetails.usesRemaining;
        }
        Integer num3 = num;
        Integer num4 = num2;
        LocalDate localDate3 = localDate2;
        Boolean bool3 = bool2;
        return usageDetails.copy(status, bool, bool3, localDate, localDate3, num3, num4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getRedeemable() {
        return this.redeemable;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getValidityStartDate() {
        return this.validityStartDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getValidityEndDate() {
        return this.validityEndDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    @NotNull
    public final UsageDetails copy(@Nullable Status status, @Nullable Boolean redeemable, @Nullable Boolean modifiable, @Nullable LocalDate validityStartDate, @Nullable LocalDate validityEndDate, @Nullable Integer usesAllowed, @Nullable Integer usesRemaining) {
        return new UsageDetails(status, redeemable, modifiable, validityStartDate, validityEndDate, usesAllowed, usesRemaining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageDetails)) {
            return false;
        }
        UsageDetails usageDetails = (UsageDetails) other;
        return this.status == usageDetails.status && Intrinsics.areEqual(this.redeemable, usageDetails.redeemable) && Intrinsics.areEqual(this.modifiable, usageDetails.modifiable) && Intrinsics.areEqual(this.validityStartDate, usageDetails.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, usageDetails.validityEndDate) && Intrinsics.areEqual(this.usesAllowed, usageDetails.usesAllowed) && Intrinsics.areEqual(this.usesRemaining, usageDetails.usesRemaining);
    }

    @Nullable
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    @Nullable
    public final Boolean getRedeemable() {
        return this.redeemable;
    }

    @Nullable
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    @Nullable
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    @Nullable
    public final LocalDate getValidityEndDate() {
        return this.validityEndDate;
    }

    @Nullable
    public final LocalDate getValidityStartDate() {
        return this.validityStartDate;
    }

    public int hashCode() {
        Status status = this.status;
        int iHashCode = (status == null ? 0 : status.hashCode()) * 31;
        Boolean bool = this.redeemable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.modifiable;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LocalDate localDate = this.validityStartDate;
        int iHashCode4 = (iHashCode3 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.validityEndDate;
        int iHashCode5 = (iHashCode4 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
        Integer num = this.usesAllowed;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.usesRemaining;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UsageDetails(status=" + this.status + ", redeemable=" + this.redeemable + ", modifiable=" + this.modifiable + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", usesAllowed=" + this.usesAllowed + ", usesRemaining=" + this.usesRemaining + ")";
    }
}
