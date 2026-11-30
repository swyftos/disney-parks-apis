package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JU\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfileAddress;", "", "addressLineOne", "", "addressLineTwo", "city", "state", "country", "province", "zip", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressLineOne", "()Ljava/lang/String;", "getAddressLineTwo", "getCity", "getState", "getCountry", "getProvince", "getZip", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PaymentUserProfileAddress {
    public static final int $stable = 0;

    @NotNull
    private final String addressLineOne;

    @Nullable
    private final String addressLineTwo;

    @NotNull
    private final String city;

    @NotNull
    private final String country;

    @Nullable
    private final String province;

    @Nullable
    private final String state;

    @NotNull
    private final String zip;

    public PaymentUserProfileAddress(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @NotNull String str5, @Nullable String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "addressLineOne");
        Intrinsics.checkNotNullParameter(str3, "city");
        Intrinsics.checkNotNullParameter(str5, "country");
        Intrinsics.checkNotNullParameter(str7, "zip");
        this.addressLineOne = str;
        this.addressLineTwo = str2;
        this.city = str3;
        this.state = str4;
        this.country = str5;
        this.province = str6;
        this.zip = str7;
    }

    public static /* synthetic */ PaymentUserProfileAddress copy$default(PaymentUserProfileAddress paymentUserProfileAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = paymentUserProfileAddress.getAddressLineOne();
        }
        if ((i & 2) != 0) {
            str2 = paymentUserProfileAddress.getAddressLineTwo();
        }
        if ((i & 4) != 0) {
            str3 = paymentUserProfileAddress.getCity();
        }
        if ((i & 8) != 0) {
            str4 = paymentUserProfileAddress.getState();
        }
        if ((i & 16) != 0) {
            str5 = paymentUserProfileAddress.getCountry();
        }
        if ((i & 32) != 0) {
            str6 = paymentUserProfileAddress.getProvince();
        }
        if ((i & 64) != 0) {
            str7 = paymentUserProfileAddress.getZip();
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return paymentUserProfileAddress.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @NotNull
    public final String component1() {
        return getAddressLineOne();
    }

    @Nullable
    public final String component2() {
        return getAddressLineTwo();
    }

    @NotNull
    public final String component3() {
        return getCity();
    }

    @Nullable
    public final String component4() {
        return getState();
    }

    @NotNull
    public final String component5() {
        return getCountry();
    }

    @Nullable
    public final String component6() {
        return getProvince();
    }

    @NotNull
    public final String component7() {
        return getZip();
    }

    @NotNull
    public final PaymentUserProfileAddress copy(@NotNull String addressLineOne, @Nullable String addressLineTwo, @NotNull String city, @Nullable String state, @NotNull String country, @Nullable String province, @NotNull String zip) {
        Intrinsics.checkNotNullParameter(addressLineOne, "addressLineOne");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(zip, "zip");
        return new PaymentUserProfileAddress(addressLineOne, addressLineTwo, city, state, country, province, zip);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentUserProfileAddress)) {
            return false;
        }
        PaymentUserProfileAddress paymentUserProfileAddress = (PaymentUserProfileAddress) other;
        return Intrinsics.areEqual(getAddressLineOne(), paymentUserProfileAddress.getAddressLineOne()) && Intrinsics.areEqual(getAddressLineTwo(), paymentUserProfileAddress.getAddressLineTwo()) && Intrinsics.areEqual(getCity(), paymentUserProfileAddress.getCity()) && Intrinsics.areEqual(getState(), paymentUserProfileAddress.getState()) && Intrinsics.areEqual(getCountry(), paymentUserProfileAddress.getCountry()) && Intrinsics.areEqual(getProvince(), paymentUserProfileAddress.getProvince()) && Intrinsics.areEqual(getZip(), paymentUserProfileAddress.getZip());
    }

    @NotNull
    public String getAddressLineOne() {
        return this.addressLineOne;
    }

    @Nullable
    public String getAddressLineTwo() {
        return this.addressLineTwo;
    }

    @NotNull
    public String getCity() {
        return this.city;
    }

    @NotNull
    public String getCountry() {
        return this.country;
    }

    @Nullable
    public String getProvince() {
        return this.province;
    }

    @Nullable
    public String getState() {
        return this.state;
    }

    @NotNull
    public String getZip() {
        return this.zip;
    }

    public int hashCode() {
        return (((((((((((getAddressLineOne().hashCode() * 31) + (getAddressLineTwo() == null ? 0 : getAddressLineTwo().hashCode())) * 31) + getCity().hashCode()) * 31) + (getState() == null ? 0 : getState().hashCode())) * 31) + getCountry().hashCode()) * 31) + (getProvince() != null ? getProvince().hashCode() : 0)) * 31) + getZip().hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentUserProfileAddress(addressLineOne=" + getAddressLineOne() + ", addressLineTwo=" + getAddressLineTwo() + ", city=" + getCity() + ", state=" + getState() + ", country=" + getCountry() + ", province=" + getProvince() + ", zip=" + getZip() + ")";
    }
}
