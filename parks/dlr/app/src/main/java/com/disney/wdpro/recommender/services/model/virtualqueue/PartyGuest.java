package com.disney.wdpro.recommender.services.model.virtualqueue;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.model.GuestMetadata;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001:\u0001.Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001dJz\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000eHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\n\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest;", "", "guestId", "", GuestMetadata.FIRST_NAME, GuestMetadata.LAST_NAME, "suffix", "type", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest$PartyGuestType;", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "isPrimaryGuest", "", "avatarImageUrl", "mepSerialNumber", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest$PartyGuestType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)V", "getGuestId", "()Ljava/lang/String;", "getFirstName", "getLastName", "getSuffix", "getType", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest$PartyGuestType;", "getSku", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvatarImageUrl", "getMepSerialNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest$PartyGuestType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest;", "equals", "other", "hashCode", "toString", "PartyGuestType", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PartyGuest {

    @Nullable
    private final String avatarImageUrl;

    @Nullable
    private final String firstName;

    @Nullable
    private final String guestId;

    @Nullable
    private final Boolean isPrimaryGuest;

    @Nullable
    private final String lastName;

    @Nullable
    private final Integer mepSerialNumber;

    @Nullable
    private final String sku;

    @Nullable
    private final String suffix;

    @Nullable
    private final PartyGuestType type;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest$PartyGuestType;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TICKET", "PASS", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum PartyGuestType {
        TICKET("TICKET"),
        PASS("PASS");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        PartyGuestType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<PartyGuestType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public PartyGuest() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ PartyGuest copy$default(PartyGuest partyGuest, String str, String str2, String str3, String str4, PartyGuestType partyGuestType, String str5, Boolean bool, String str6, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partyGuest.guestId;
        }
        if ((i & 2) != 0) {
            str2 = partyGuest.firstName;
        }
        if ((i & 4) != 0) {
            str3 = partyGuest.lastName;
        }
        if ((i & 8) != 0) {
            str4 = partyGuest.suffix;
        }
        if ((i & 16) != 0) {
            partyGuestType = partyGuest.type;
        }
        if ((i & 32) != 0) {
            str5 = partyGuest.sku;
        }
        if ((i & 64) != 0) {
            bool = partyGuest.isPrimaryGuest;
        }
        if ((i & 128) != 0) {
            str6 = partyGuest.avatarImageUrl;
        }
        if ((i & 256) != 0) {
            num = partyGuest.mepSerialNumber;
        }
        String str7 = str6;
        Integer num2 = num;
        String str8 = str5;
        Boolean bool2 = bool;
        PartyGuestType partyGuestType2 = partyGuestType;
        String str9 = str3;
        return partyGuest.copy(str, str2, str9, str4, partyGuestType2, str8, bool2, str7, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PartyGuestType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    @NotNull
    public final PartyGuest copy(@Nullable String guestId, @Nullable String firstName, @Nullable String lastName, @Nullable String suffix, @Nullable PartyGuestType type, @Nullable String sku, @Nullable Boolean isPrimaryGuest, @Nullable String avatarImageUrl, @Nullable Integer mepSerialNumber) {
        return new PartyGuest(guestId, firstName, lastName, suffix, type, sku, isPrimaryGuest, avatarImageUrl, mepSerialNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyGuest)) {
            return false;
        }
        PartyGuest partyGuest = (PartyGuest) other;
        return Intrinsics.areEqual(this.guestId, partyGuest.guestId) && Intrinsics.areEqual(this.firstName, partyGuest.firstName) && Intrinsics.areEqual(this.lastName, partyGuest.lastName) && Intrinsics.areEqual(this.suffix, partyGuest.suffix) && this.type == partyGuest.type && Intrinsics.areEqual(this.sku, partyGuest.sku) && Intrinsics.areEqual(this.isPrimaryGuest, partyGuest.isPrimaryGuest) && Intrinsics.areEqual(this.avatarImageUrl, partyGuest.avatarImageUrl) && Intrinsics.areEqual(this.mepSerialNumber, partyGuest.mepSerialNumber);
    }

    @Nullable
    public final String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final Integer getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    @Nullable
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    public final String getSuffix() {
        return this.suffix;
    }

    @Nullable
    public final PartyGuestType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.guestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.suffix;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PartyGuestType partyGuestType = this.type;
        int iHashCode5 = (iHashCode4 + (partyGuestType == null ? 0 : partyGuestType.hashCode())) * 31;
        String str5 = this.sku;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isPrimaryGuest;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.avatarImageUrl;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.mepSerialNumber;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    @Nullable
    public final Boolean isPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    @NotNull
    public String toString() {
        return "PartyGuest(guestId=" + this.guestId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", suffix=" + this.suffix + ", type=" + this.type + ", sku=" + this.sku + ", isPrimaryGuest=" + this.isPrimaryGuest + ", avatarImageUrl=" + this.avatarImageUrl + ", mepSerialNumber=" + this.mepSerialNumber + ")";
    }

    public PartyGuest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable PartyGuestType partyGuestType, @Nullable String str5, @Nullable Boolean bool, @Nullable String str6, @Nullable Integer num) {
        this.guestId = str;
        this.firstName = str2;
        this.lastName = str3;
        this.suffix = str4;
        this.type = partyGuestType;
        this.sku = str5;
        this.isPrimaryGuest = bool;
        this.avatarImageUrl = str6;
        this.mepSerialNumber = num;
    }

    public /* synthetic */ PartyGuest(String str, String str2, String str3, String str4, PartyGuestType partyGuestType, String str5, Boolean bool, String str6, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : partyGuestType, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : num);
    }
}
