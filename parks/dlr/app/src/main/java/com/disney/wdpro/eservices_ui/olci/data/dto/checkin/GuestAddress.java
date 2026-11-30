package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.olci.utils.AddressUtils;
import com.disney.wdpro.service.model.Address;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0012X\u0093\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\r¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "", "addressLineOne", "", "addressLineTwo", "city", "countryCode", "postalCode", "state", "regionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressLineOne", "()Ljava/lang/String;", "getAddressLineTwo", "getCity", "getPostalCode", "getState", "getRegionName", "country", "getCountry", "toAddress", "Lcom/disney/wdpro/service/model/Address;", "isValid", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class GuestAddress {
    public static final int $stable = 0;

    @Nullable
    private final String addressLineOne;

    @Nullable
    private final String addressLineTwo;

    @Nullable
    private final String city;

    @SerializedName("country")
    @Nullable
    private final String countryCode;

    @Nullable
    private final String postalCode;

    @Nullable
    private final String regionName;

    @Nullable
    private final String state;

    public GuestAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.addressLineOne = str;
        this.addressLineTwo = str2;
        this.city = str3;
        this.countryCode = str4;
        this.postalCode = str5;
        this.state = str6;
        this.regionName = str7;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getCountryCode() {
        return this.countryCode;
    }

    public static /* synthetic */ GuestAddress copy$default(GuestAddress guestAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = guestAddress.getAddressLineOne();
        }
        if ((i & 2) != 0) {
            str2 = guestAddress.getAddressLineTwo();
        }
        if ((i & 4) != 0) {
            str3 = guestAddress.getCity();
        }
        if ((i & 8) != 0) {
            str4 = guestAddress.countryCode;
        }
        if ((i & 16) != 0) {
            str5 = guestAddress.getPostalCode();
        }
        if ((i & 32) != 0) {
            str6 = guestAddress.getState();
        }
        if ((i & 64) != 0) {
            str7 = guestAddress.getRegionName();
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return guestAddress.copy(str, str2, str11, str4, str10, str8, str9);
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
    public final String component5() {
        return getPostalCode();
    }

    @Nullable
    public final String component6() {
        return getState();
    }

    @Nullable
    public final String component7() {
        return getRegionName();
    }

    @NotNull
    public final GuestAddress copy(@Nullable String addressLineOne, @Nullable String addressLineTwo, @Nullable String city, @Nullable String countryCode, @Nullable String postalCode, @Nullable String state, @Nullable String regionName) {
        return new GuestAddress(addressLineOne, addressLineTwo, city, countryCode, postalCode, state, regionName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestAddress)) {
            return false;
        }
        GuestAddress guestAddress = (GuestAddress) other;
        return Intrinsics.areEqual(getAddressLineOne(), guestAddress.getAddressLineOne()) && Intrinsics.areEqual(getAddressLineTwo(), guestAddress.getAddressLineTwo()) && Intrinsics.areEqual(getCity(), guestAddress.getCity()) && Intrinsics.areEqual(this.countryCode, guestAddress.countryCode) && Intrinsics.areEqual(getPostalCode(), guestAddress.getPostalCode()) && Intrinsics.areEqual(getState(), guestAddress.getState()) && Intrinsics.areEqual(getRegionName(), guestAddress.getRegionName());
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
        return AddressUtils.iso3CountryCodeToIso2CountryCode(this.countryCode);
    }

    @Nullable
    public String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public String getRegionName() {
        return this.regionName;
    }

    @Nullable
    public String getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = (((((getAddressLineOne() == null ? 0 : getAddressLineOne().hashCode()) * 31) + (getAddressLineTwo() == null ? 0 : getAddressLineTwo().hashCode())) * 31) + (getCity() == null ? 0 : getCity().hashCode())) * 31;
        String str = this.countryCode;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (getPostalCode() == null ? 0 : getPostalCode().hashCode())) * 31) + (getState() == null ? 0 : getState().hashCode())) * 31) + (getRegionName() != null ? getRegionName().hashCode() : 0);
    }

    public boolean isValid() {
        String city;
        String country;
        String postalCode;
        String state;
        String regionName;
        boolean z = getCountry() == null || !((StringsKt.equals(getCountry(), Constants.ISO_CODE_CA, true) || StringsKt.equals(getCountry(), Constants.ISO_CODE_US, true)) && (((state = getState()) == null || state.length() == 0) && ((regionName = getRegionName()) == null || regionName.length() == 0)));
        String addressLineOne = getAddressLineOne();
        return (addressLineOne == null || addressLineOne.length() == 0 || (city = getCity()) == null || city.length() == 0 || (country = getCountry()) == null || country.length() == 0 || (postalCode = getPostalCode()) == null || postalCode.length() == 0 || !z) ? false : true;
    }

    @NotNull
    public Address toAddress() {
        Address.AddressBuilder addressBuilder = new Address.AddressBuilder();
        addressBuilder.setCity(getCity());
        addressBuilder.setCountry(getCountry());
        addressBuilder.setPostalCode(getPostalCode());
        if (getState() != null) {
            addressBuilder.setStateOrProvince(getState());
        } else {
            addressBuilder.setStateOrProvince(getRegionName());
        }
        addressBuilder.setLine1(getAddressLineOne());
        addressBuilder.setLine2(getAddressLineTwo());
        return addressBuilder.build();
    }

    @NotNull
    public String toString() {
        return "GuestAddress(addressLineOne=" + getAddressLineOne() + ", addressLineTwo=" + getAddressLineTwo() + ", city=" + getCity() + ", countryCode=" + this.countryCode + ", postalCode=" + getPostalCode() + ", state=" + getState() + ", regionName=" + getRegionName() + ")";
    }
}
