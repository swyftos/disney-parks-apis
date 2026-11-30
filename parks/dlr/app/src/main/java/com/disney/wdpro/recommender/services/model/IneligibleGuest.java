package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/IneligibleGuest;", "", "guestId", "", "missingEntitlement", "Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;)V", "getGuestId", "()Ljava/lang/String;", "getMissingEntitlement", "()Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MissingEntitlement", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final /* data */ class IneligibleGuest {

    @Nullable
    private final String guestId;

    @Nullable
    private final MissingEntitlement missingEntitlement;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DAS_VOUCHER", "PARK_HOPPING_ADMISSION", "PARK_PASS", "PARK_PASS_TIME", "TICKET", "TICKET_PARK", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum MissingEntitlement {
        DAS_VOUCHER("DAS_VOUCHER"),
        PARK_HOPPING_ADMISSION("PARK_HOPPING_ADMISSION"),
        PARK_PASS("PARK_PASS"),
        PARK_PASS_TIME("PARK_PASS_TIME"),
        TICKET("TICKET"),
        TICKET_PARK("TICKET_PARK");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        MissingEntitlement(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<MissingEntitlement> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IneligibleGuest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ IneligibleGuest copy$default(IneligibleGuest ineligibleGuest, String str, MissingEntitlement missingEntitlement, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ineligibleGuest.guestId;
        }
        if ((i & 2) != 0) {
            missingEntitlement = ineligibleGuest.missingEntitlement;
        }
        return ineligibleGuest.copy(str, missingEntitlement);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MissingEntitlement getMissingEntitlement() {
        return this.missingEntitlement;
    }

    @NotNull
    public final IneligibleGuest copy(@Nullable String guestId, @Nullable MissingEntitlement missingEntitlement) {
        return new IneligibleGuest(guestId, missingEntitlement);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IneligibleGuest)) {
            return false;
        }
        IneligibleGuest ineligibleGuest = (IneligibleGuest) other;
        return Intrinsics.areEqual(this.guestId, ineligibleGuest.guestId) && this.missingEntitlement == ineligibleGuest.missingEntitlement;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final MissingEntitlement getMissingEntitlement() {
        return this.missingEntitlement;
    }

    public int hashCode() {
        String str = this.guestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MissingEntitlement missingEntitlement = this.missingEntitlement;
        return iHashCode + (missingEntitlement != null ? missingEntitlement.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IneligibleGuest(guestId=" + this.guestId + ", missingEntitlement=" + this.missingEntitlement + ")";
    }

    public IneligibleGuest(@Nullable String str, @Nullable MissingEntitlement missingEntitlement) {
        this.guestId = str;
        this.missingEntitlement = missingEntitlement;
    }

    public /* synthetic */ IneligibleGuest(String str, MissingEntitlement missingEntitlement, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : missingEntitlement);
    }
}
