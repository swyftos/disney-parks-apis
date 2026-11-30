package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006."}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressErrors;", "", "requiredFields", "", "addressLine1Required", "selectCountry", "selectProvince", "selectState", "postalCodeInvalid", "postcodeInvalid", "cityInvalid", "townOrCityInvalid", "zipCodeInvalid", "zipCodeRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRequiredFields", "()Ljava/lang/String;", "getAddressLine1Required", "getSelectCountry", "getSelectProvince", "getSelectState", "getPostalCodeInvalid", "getPostcodeInvalid", "getCityInvalid", "getTownOrCityInvalid", "getZipCodeInvalid", "getZipCodeRequired", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AddressErrors {
    public static final int $stable = 0;

    @Nullable
    private final String addressLine1Required;

    @Nullable
    private final String cityInvalid;

    @Nullable
    private final String postalCodeInvalid;

    @Nullable
    private final String postcodeInvalid;

    @Nullable
    private final String requiredFields;

    @Nullable
    private final String selectCountry;

    @Nullable
    private final String selectProvince;

    @Nullable
    private final String selectState;

    @Nullable
    private final String townOrCityInvalid;

    @Nullable
    private final String zipCodeInvalid;

    @Nullable
    private final String zipCodeRequired;

    public AddressErrors(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this.requiredFields = str;
        this.addressLine1Required = str2;
        this.selectCountry = str3;
        this.selectProvince = str4;
        this.selectState = str5;
        this.postalCodeInvalid = str6;
        this.postcodeInvalid = str7;
        this.cityInvalid = str8;
        this.townOrCityInvalid = str9;
        this.zipCodeInvalid = str10;
        this.zipCodeRequired = str11;
    }

    public static /* synthetic */ AddressErrors copy$default(AddressErrors addressErrors, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addressErrors.requiredFields;
        }
        if ((i & 2) != 0) {
            str2 = addressErrors.addressLine1Required;
        }
        if ((i & 4) != 0) {
            str3 = addressErrors.selectCountry;
        }
        if ((i & 8) != 0) {
            str4 = addressErrors.selectProvince;
        }
        if ((i & 16) != 0) {
            str5 = addressErrors.selectState;
        }
        if ((i & 32) != 0) {
            str6 = addressErrors.postalCodeInvalid;
        }
        if ((i & 64) != 0) {
            str7 = addressErrors.postcodeInvalid;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str8 = addressErrors.cityInvalid;
        }
        if ((i & 256) != 0) {
            str9 = addressErrors.townOrCityInvalid;
        }
        if ((i & 512) != 0) {
            str10 = addressErrors.zipCodeInvalid;
        }
        if ((i & 1024) != 0) {
            str11 = addressErrors.zipCodeRequired;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return addressErrors.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequiredFields() {
        return this.requiredFields;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getZipCodeInvalid() {
        return this.zipCodeInvalid;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getZipCodeRequired() {
        return this.zipCodeRequired;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressLine1Required() {
        return this.addressLine1Required;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSelectCountry() {
        return this.selectCountry;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectProvince() {
        return this.selectProvince;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectState() {
        return this.selectState;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPostalCodeInvalid() {
        return this.postalCodeInvalid;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPostcodeInvalid() {
        return this.postcodeInvalid;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCityInvalid() {
        return this.cityInvalid;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTownOrCityInvalid() {
        return this.townOrCityInvalid;
    }

    @NotNull
    public final AddressErrors copy(@Nullable String requiredFields, @Nullable String addressLine1Required, @Nullable String selectCountry, @Nullable String selectProvince, @Nullable String selectState, @Nullable String postalCodeInvalid, @Nullable String postcodeInvalid, @Nullable String cityInvalid, @Nullable String townOrCityInvalid, @Nullable String zipCodeInvalid, @Nullable String zipCodeRequired) {
        return new AddressErrors(requiredFields, addressLine1Required, selectCountry, selectProvince, selectState, postalCodeInvalid, postcodeInvalid, cityInvalid, townOrCityInvalid, zipCodeInvalid, zipCodeRequired);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressErrors)) {
            return false;
        }
        AddressErrors addressErrors = (AddressErrors) other;
        return Intrinsics.areEqual(this.requiredFields, addressErrors.requiredFields) && Intrinsics.areEqual(this.addressLine1Required, addressErrors.addressLine1Required) && Intrinsics.areEqual(this.selectCountry, addressErrors.selectCountry) && Intrinsics.areEqual(this.selectProvince, addressErrors.selectProvince) && Intrinsics.areEqual(this.selectState, addressErrors.selectState) && Intrinsics.areEqual(this.postalCodeInvalid, addressErrors.postalCodeInvalid) && Intrinsics.areEqual(this.postcodeInvalid, addressErrors.postcodeInvalid) && Intrinsics.areEqual(this.cityInvalid, addressErrors.cityInvalid) && Intrinsics.areEqual(this.townOrCityInvalid, addressErrors.townOrCityInvalid) && Intrinsics.areEqual(this.zipCodeInvalid, addressErrors.zipCodeInvalid) && Intrinsics.areEqual(this.zipCodeRequired, addressErrors.zipCodeRequired);
    }

    @Nullable
    public final String getAddressLine1Required() {
        return this.addressLine1Required;
    }

    @Nullable
    public final String getCityInvalid() {
        return this.cityInvalid;
    }

    @Nullable
    public final String getPostalCodeInvalid() {
        return this.postalCodeInvalid;
    }

    @Nullable
    public final String getPostcodeInvalid() {
        return this.postcodeInvalid;
    }

    @Nullable
    public final String getRequiredFields() {
        return this.requiredFields;
    }

    @Nullable
    public final String getSelectCountry() {
        return this.selectCountry;
    }

    @Nullable
    public final String getSelectProvince() {
        return this.selectProvince;
    }

    @Nullable
    public final String getSelectState() {
        return this.selectState;
    }

    @Nullable
    public final String getTownOrCityInvalid() {
        return this.townOrCityInvalid;
    }

    @Nullable
    public final String getZipCodeInvalid() {
        return this.zipCodeInvalid;
    }

    @Nullable
    public final String getZipCodeRequired() {
        return this.zipCodeRequired;
    }

    public int hashCode() {
        String str = this.requiredFields;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressLine1Required;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectCountry;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectProvince;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectState;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.postalCodeInvalid;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.postcodeInvalid;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cityInvalid;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.townOrCityInvalid;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.zipCodeInvalid;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.zipCodeRequired;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AddressErrors(requiredFields=" + this.requiredFields + ", addressLine1Required=" + this.addressLine1Required + ", selectCountry=" + this.selectCountry + ", selectProvince=" + this.selectProvince + ", selectState=" + this.selectState + ", postalCodeInvalid=" + this.postalCodeInvalid + ", postcodeInvalid=" + this.postcodeInvalid + ", cityInvalid=" + this.cityInvalid + ", townOrCityInvalid=" + this.townOrCityInvalid + ", zipCodeInvalid=" + this.zipCodeInvalid + ", zipCodeRequired=" + this.zipCodeRequired + ")";
    }
}
