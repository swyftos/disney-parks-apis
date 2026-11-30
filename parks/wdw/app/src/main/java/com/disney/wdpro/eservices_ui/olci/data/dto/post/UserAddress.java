package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J}\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/UserAddress;", "", "swid", "", CreditCardViewModel.CLIENT_ID, c.GUEST_ID, "", "partyId", "addressLineOne", "addressLineTwo", "city", "state", "country", "postalCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "getClientId", "getGuestId", "()J", "getPartyId", "getAddressLineOne", "getAddressLineTwo", "getCity", "getState", "getCountry", "getPostalCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserAddress {
    public static final int $stable = 0;

    @Nullable
    private final String addressLineOne;

    @Nullable
    private final String addressLineTwo;

    @Nullable
    private final String city;

    @Nullable
    private final String clientId;

    @Nullable
    private final String country;
    private final long guestId;
    private final long partyId;

    @Nullable
    private final String postalCode;

    @Nullable
    private final String state;

    @Nullable
    private final String swid;

    public UserAddress() {
        this(null, null, 0L, 0L, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ UserAddress copy$default(UserAddress userAddress, String str, String str2, long j, long j2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userAddress.swid;
        }
        if ((i & 2) != 0) {
            str2 = userAddress.clientId;
        }
        if ((i & 4) != 0) {
            j = userAddress.guestId;
        }
        if ((i & 8) != 0) {
            j2 = userAddress.partyId;
        }
        if ((i & 16) != 0) {
            str3 = userAddress.addressLineOne;
        }
        if ((i & 32) != 0) {
            str4 = userAddress.addressLineTwo;
        }
        if ((i & 64) != 0) {
            str5 = userAddress.city;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str6 = userAddress.state;
        }
        if ((i & 256) != 0) {
            str7 = userAddress.country;
        }
        if ((i & 512) != 0) {
            str8 = userAddress.postalCode;
        }
        String str9 = str7;
        String str10 = str8;
        long j3 = j2;
        long j4 = j;
        return userAddress.copy(str, str2, j4, j3, str3, str4, str5, str6, str9, str10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getGuestId() {
        return this.guestId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPartyId() {
        return this.partyId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddressLineOne() {
        return this.addressLineOne;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAddressLineTwo() {
        return this.addressLineTwo;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final UserAddress copy(@Nullable String swid, @Nullable String clientId, long guestId, long partyId, @Nullable String addressLineOne, @Nullable String addressLineTwo, @Nullable String city, @Nullable String state, @Nullable String country, @Nullable String postalCode) {
        return new UserAddress(swid, clientId, guestId, partyId, addressLineOne, addressLineTwo, city, state, country, postalCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAddress)) {
            return false;
        }
        UserAddress userAddress = (UserAddress) other;
        return Intrinsics.areEqual(this.swid, userAddress.swid) && Intrinsics.areEqual(this.clientId, userAddress.clientId) && this.guestId == userAddress.guestId && this.partyId == userAddress.partyId && Intrinsics.areEqual(this.addressLineOne, userAddress.addressLineOne) && Intrinsics.areEqual(this.addressLineTwo, userAddress.addressLineTwo) && Intrinsics.areEqual(this.city, userAddress.city) && Intrinsics.areEqual(this.state, userAddress.state) && Intrinsics.areEqual(this.country, userAddress.country) && Intrinsics.areEqual(this.postalCode, userAddress.postalCode);
    }

    @Nullable
    public final String getAddressLineOne() {
        return this.addressLineOne;
    }

    @Nullable
    public final String getAddressLineTwo() {
        return this.addressLineTwo;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    public final long getGuestId() {
        return this.guestId;
    }

    public final long getPartyId() {
        return this.partyId;
    }

    @Nullable
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        String str = this.swid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientId;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.guestId)) * 31) + Long.hashCode(this.partyId)) * 31;
        String str3 = this.addressLineOne;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addressLineTwo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.city;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.state;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.country;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.postalCode;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserAddress(swid=" + this.swid + ", clientId=" + this.clientId + ", guestId=" + this.guestId + ", partyId=" + this.partyId + ", addressLineOne=" + this.addressLineOne + ", addressLineTwo=" + this.addressLineTwo + ", city=" + this.city + ", state=" + this.state + ", country=" + this.country + ", postalCode=" + this.postalCode + ")";
    }

    public UserAddress(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.swid = str;
        this.clientId = str2;
        this.guestId = j;
        this.partyId = j2;
        this.addressLineOne = str3;
        this.addressLineTwo = str4;
        this.city = str5;
        this.state = str6;
        this.country = str7;
        this.postalCode = str8;
    }

    public /* synthetic */ UserAddress(String str, String str2, long j, long j2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0L : j, (i & 8) == 0 ? j2 : 0L, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8);
    }
}
