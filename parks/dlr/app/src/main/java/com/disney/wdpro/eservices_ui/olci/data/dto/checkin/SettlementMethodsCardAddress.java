package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardAddress;", "", "addressLineOne", "", "addressLineTwo", "city", "country", "postalCode", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressLineOne", "()Ljava/lang/String;", "setAddressLineOne", "(Ljava/lang/String;)V", "getAddressLineTwo", "setAddressLineTwo", "getCity", "setCity", "getCountry", "setCountry", "getPostalCode", "setPostalCode", "getState", "setState", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SettlementMethodsCardAddress {
    public static final int $stable = 8;

    @Nullable
    private String addressLineOne;

    @Nullable
    private String addressLineTwo;

    @Nullable
    private String city;

    @Nullable
    private String country;

    @Nullable
    private String postalCode;

    @Nullable
    private String state;

    public SettlementMethodsCardAddress() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ SettlementMethodsCardAddress copy$default(SettlementMethodsCardAddress settlementMethodsCardAddress, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = settlementMethodsCardAddress.getAddressLineOne();
        }
        if ((i & 2) != 0) {
            str2 = settlementMethodsCardAddress.getAddressLineTwo();
        }
        if ((i & 4) != 0) {
            str3 = settlementMethodsCardAddress.getCity();
        }
        if ((i & 8) != 0) {
            str4 = settlementMethodsCardAddress.getCountry();
        }
        if ((i & 16) != 0) {
            str5 = settlementMethodsCardAddress.getPostalCode();
        }
        if ((i & 32) != 0) {
            str6 = settlementMethodsCardAddress.getState();
        }
        String str7 = str5;
        String str8 = str6;
        return settlementMethodsCardAddress.copy(str, str2, str3, str4, str7, str8);
    }

    @Nullable
    public final String component1() {
        return getAddressLineOne();
    }

    @Nullable
    public final String component2() {
        return getAddressLineTwo();
    }

    @Nullable
    public final String component3() {
        return getCity();
    }

    @Nullable
    public final String component4() {
        return getCountry();
    }

    @Nullable
    public final String component5() {
        return getPostalCode();
    }

    @Nullable
    public final String component6() {
        return getState();
    }

    @NotNull
    public final SettlementMethodsCardAddress copy(@Nullable String addressLineOne, @Nullable String addressLineTwo, @Nullable String city, @Nullable String country, @Nullable String postalCode, @Nullable String state) {
        return new SettlementMethodsCardAddress(addressLineOne, addressLineTwo, city, country, postalCode, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettlementMethodsCardAddress)) {
            return false;
        }
        SettlementMethodsCardAddress settlementMethodsCardAddress = (SettlementMethodsCardAddress) other;
        return Intrinsics.areEqual(getAddressLineOne(), settlementMethodsCardAddress.getAddressLineOne()) && Intrinsics.areEqual(getAddressLineTwo(), settlementMethodsCardAddress.getAddressLineTwo()) && Intrinsics.areEqual(getCity(), settlementMethodsCardAddress.getCity()) && Intrinsics.areEqual(getCountry(), settlementMethodsCardAddress.getCountry()) && Intrinsics.areEqual(getPostalCode(), settlementMethodsCardAddress.getPostalCode()) && Intrinsics.areEqual(getState(), settlementMethodsCardAddress.getState());
    }

    @Nullable
    public String getAddressLineOne() {
        return this.addressLineOne;
    }

    @Nullable
    public String getAddressLineTwo() {
        return this.addressLineTwo;
    }

    @Nullable
    public String getCity() {
        return this.city;
    }

    @Nullable
    public String getCountry() {
        return this.country;
    }

    @Nullable
    public String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public String getState() {
        return this.state;
    }

    public int hashCode() {
        return ((((((((((getAddressLineOne() == null ? 0 : getAddressLineOne().hashCode()) * 31) + (getAddressLineTwo() == null ? 0 : getAddressLineTwo().hashCode())) * 31) + (getCity() == null ? 0 : getCity().hashCode())) * 31) + (getCountry() == null ? 0 : getCountry().hashCode())) * 31) + (getPostalCode() == null ? 0 : getPostalCode().hashCode())) * 31) + (getState() != null ? getState().hashCode() : 0);
    }

    public void setAddressLineOne(@Nullable String str) {
        this.addressLineOne = str;
    }

    public void setAddressLineTwo(@Nullable String str) {
        this.addressLineTwo = str;
    }

    public void setCity(@Nullable String str) {
        this.city = str;
    }

    public void setCountry(@Nullable String str) {
        this.country = str;
    }

    public void setPostalCode(@Nullable String str) {
        this.postalCode = str;
    }

    public void setState(@Nullable String str) {
        this.state = str;
    }

    @NotNull
    public String toString() {
        return "SettlementMethodsCardAddress(addressLineOne=" + getAddressLineOne() + ", addressLineTwo=" + getAddressLineTwo() + ", city=" + getCity() + ", country=" + getCountry() + ", postalCode=" + getPostalCode() + ", state=" + getState() + ")";
    }

    public SettlementMethodsCardAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.addressLineOne = str;
        this.addressLineTwo = str2;
        this.city = str3;
        this.country = str4;
        this.postalCode = str5;
        this.state = str6;
    }

    public /* synthetic */ SettlementMethodsCardAddress(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
