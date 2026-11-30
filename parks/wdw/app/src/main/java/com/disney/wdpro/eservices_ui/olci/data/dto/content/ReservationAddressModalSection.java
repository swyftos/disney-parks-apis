package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bI\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003Jï\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003HÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020PHÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0014\u0010\u000f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0014\u0010\u0010\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0014\u0010\u0011\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0014\u0010\u0012\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0014\u0010\u0013\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0014\u0010\u0014\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0014\u0010\u0016\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0014\u0010\u0017\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0014\u0010\u0018\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0014\u0010\u0019\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001d¨\u0006R"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "", "title", "", "titleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "requiredField", "countryLabel", "addressLineOneLabel", "addressLineTwoLabel", "cityLabel", "stateLabel", "provinceLabel", "countyLabel", "territoryLabel", "zipCodeLabel", "postalCodeLabel", "saveAddressToProfile", "enterAddress", "enterCity", "enterState", "enterPostalCode", "enterZipCode", "addressError", "cityError", "zipCodeError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getRequiredField", "getCountryLabel", "getAddressLineOneLabel", "getAddressLineTwoLabel", "getCityLabel", "getStateLabel", "getProvinceLabel", "getCountyLabel", "getTerritoryLabel", "getZipCodeLabel", "getPostalCodeLabel", "getSaveAddressToProfile", "getEnterAddress", "getEnterCity", "getEnterState", "getEnterPostalCode", "getEnterZipCode", "getAddressError", "getCityError", "getZipCodeError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ReservationAddressModalSection {
    public static final int $stable = 0;

    @NotNull
    private final String addressError;

    @NotNull
    private final String addressLineOneLabel;

    @NotNull
    private final String addressLineTwoLabel;

    @NotNull
    private final String cityError;

    @NotNull
    private final String cityLabel;

    @NotNull
    private final String countryLabel;

    @NotNull
    private final String countyLabel;

    @NotNull
    private final String description;

    @NotNull
    private final String enterAddress;

    @NotNull
    private final String enterCity;

    @NotNull
    private final String enterPostalCode;

    @NotNull
    private final String enterState;

    @NotNull
    private final String enterZipCode;

    @NotNull
    private final String postalCodeLabel;

    @NotNull
    private final String provinceLabel;

    @NotNull
    private final String requiredField;

    @NotNull
    private final String saveAddressToProfile;

    @NotNull
    private final String stateLabel;

    @NotNull
    private final String territoryLabel;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    @NotNull
    private final String zipCodeError;

    @NotNull
    private final String zipCodeLabel;

    public ReservationAddressModalSection() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
    }

    public static /* synthetic */ ReservationAddressModalSection copy$default(ReservationAddressModalSection reservationAddressModalSection, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, int i, Object obj) {
        if (obj == null) {
            return reservationAddressModalSection.copy((i & 1) != 0 ? reservationAddressModalSection.getTitle() : str, (i & 2) != 0 ? reservationAddressModalSection.getTitleAccessibility() : str2, (i & 4) != 0 ? reservationAddressModalSection.getDescription() : str3, (i & 8) != 0 ? reservationAddressModalSection.getRequiredField() : str4, (i & 16) != 0 ? reservationAddressModalSection.getCountryLabel() : str5, (i & 32) != 0 ? reservationAddressModalSection.getAddressLineOneLabel() : str6, (i & 64) != 0 ? reservationAddressModalSection.getAddressLineTwoLabel() : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? reservationAddressModalSection.getCityLabel() : str8, (i & 256) != 0 ? reservationAddressModalSection.getStateLabel() : str9, (i & 512) != 0 ? reservationAddressModalSection.getProvinceLabel() : str10, (i & 1024) != 0 ? reservationAddressModalSection.getCountyLabel() : str11, (i & 2048) != 0 ? reservationAddressModalSection.getTerritoryLabel() : str12, (i & 4096) != 0 ? reservationAddressModalSection.getZipCodeLabel() : str13, (i & 8192) != 0 ? reservationAddressModalSection.getPostalCodeLabel() : str14, (i & 16384) != 0 ? reservationAddressModalSection.getSaveAddressToProfile() : str15, (i & 32768) != 0 ? reservationAddressModalSection.getEnterAddress() : str16, (i & 65536) != 0 ? reservationAddressModalSection.getEnterCity() : str17, (i & 131072) != 0 ? reservationAddressModalSection.getEnterState() : str18, (i & 262144) != 0 ? reservationAddressModalSection.getEnterPostalCode() : str19, (i & 524288) != 0 ? reservationAddressModalSection.getEnterZipCode() : str20, (i & 1048576) != 0 ? reservationAddressModalSection.getAddressError() : str21, (i & 2097152) != 0 ? reservationAddressModalSection.getCityError() : str22, (i & 4194304) != 0 ? reservationAddressModalSection.getZipCodeError() : str23);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component10() {
        return getProvinceLabel();
    }

    @NotNull
    public final String component11() {
        return getCountyLabel();
    }

    @NotNull
    public final String component12() {
        return getTerritoryLabel();
    }

    @NotNull
    public final String component13() {
        return getZipCodeLabel();
    }

    @NotNull
    public final String component14() {
        return getPostalCodeLabel();
    }

    @NotNull
    public final String component15() {
        return getSaveAddressToProfile();
    }

    @NotNull
    public final String component16() {
        return getEnterAddress();
    }

    @NotNull
    public final String component17() {
        return getEnterCity();
    }

    @NotNull
    public final String component18() {
        return getEnterState();
    }

    @NotNull
    public final String component19() {
        return getEnterPostalCode();
    }

    @NotNull
    public final String component2() {
        return getTitleAccessibility();
    }

    @NotNull
    public final String component20() {
        return getEnterZipCode();
    }

    @NotNull
    public final String component21() {
        return getAddressError();
    }

    @NotNull
    public final String component22() {
        return getCityError();
    }

    @NotNull
    public final String component23() {
        return getZipCodeError();
    }

    @NotNull
    public final String component3() {
        return getDescription();
    }

    @NotNull
    public final String component4() {
        return getRequiredField();
    }

    @NotNull
    public final String component5() {
        return getCountryLabel();
    }

    @NotNull
    public final String component6() {
        return getAddressLineOneLabel();
    }

    @NotNull
    public final String component7() {
        return getAddressLineTwoLabel();
    }

    @NotNull
    public final String component8() {
        return getCityLabel();
    }

    @NotNull
    public final String component9() {
        return getStateLabel();
    }

    @NotNull
    public final ReservationAddressModalSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String description, @NotNull String requiredField, @NotNull String countryLabel, @NotNull String addressLineOneLabel, @NotNull String addressLineTwoLabel, @NotNull String cityLabel, @NotNull String stateLabel, @NotNull String provinceLabel, @NotNull String countyLabel, @NotNull String territoryLabel, @NotNull String zipCodeLabel, @NotNull String postalCodeLabel, @NotNull String saveAddressToProfile, @NotNull String enterAddress, @NotNull String enterCity, @NotNull String enterState, @NotNull String enterPostalCode, @NotNull String enterZipCode, @NotNull String addressError, @NotNull String cityError, @NotNull String zipCodeError) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(requiredField, "requiredField");
        Intrinsics.checkNotNullParameter(countryLabel, "countryLabel");
        Intrinsics.checkNotNullParameter(addressLineOneLabel, "addressLineOneLabel");
        Intrinsics.checkNotNullParameter(addressLineTwoLabel, "addressLineTwoLabel");
        Intrinsics.checkNotNullParameter(cityLabel, "cityLabel");
        Intrinsics.checkNotNullParameter(stateLabel, "stateLabel");
        Intrinsics.checkNotNullParameter(provinceLabel, "provinceLabel");
        Intrinsics.checkNotNullParameter(countyLabel, "countyLabel");
        Intrinsics.checkNotNullParameter(territoryLabel, "territoryLabel");
        Intrinsics.checkNotNullParameter(zipCodeLabel, "zipCodeLabel");
        Intrinsics.checkNotNullParameter(postalCodeLabel, "postalCodeLabel");
        Intrinsics.checkNotNullParameter(saveAddressToProfile, "saveAddressToProfile");
        Intrinsics.checkNotNullParameter(enterAddress, "enterAddress");
        Intrinsics.checkNotNullParameter(enterCity, "enterCity");
        Intrinsics.checkNotNullParameter(enterState, "enterState");
        Intrinsics.checkNotNullParameter(enterPostalCode, "enterPostalCode");
        Intrinsics.checkNotNullParameter(enterZipCode, "enterZipCode");
        Intrinsics.checkNotNullParameter(addressError, "addressError");
        Intrinsics.checkNotNullParameter(cityError, "cityError");
        Intrinsics.checkNotNullParameter(zipCodeError, "zipCodeError");
        return new ReservationAddressModalSection(title, titleAccessibility, description, requiredField, countryLabel, addressLineOneLabel, addressLineTwoLabel, cityLabel, stateLabel, provinceLabel, countyLabel, territoryLabel, zipCodeLabel, postalCodeLabel, saveAddressToProfile, enterAddress, enterCity, enterState, enterPostalCode, enterZipCode, addressError, cityError, zipCodeError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationAddressModalSection)) {
            return false;
        }
        ReservationAddressModalSection reservationAddressModalSection = (ReservationAddressModalSection) other;
        return Intrinsics.areEqual(getTitle(), reservationAddressModalSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), reservationAddressModalSection.getTitleAccessibility()) && Intrinsics.areEqual(getDescription(), reservationAddressModalSection.getDescription()) && Intrinsics.areEqual(getRequiredField(), reservationAddressModalSection.getRequiredField()) && Intrinsics.areEqual(getCountryLabel(), reservationAddressModalSection.getCountryLabel()) && Intrinsics.areEqual(getAddressLineOneLabel(), reservationAddressModalSection.getAddressLineOneLabel()) && Intrinsics.areEqual(getAddressLineTwoLabel(), reservationAddressModalSection.getAddressLineTwoLabel()) && Intrinsics.areEqual(getCityLabel(), reservationAddressModalSection.getCityLabel()) && Intrinsics.areEqual(getStateLabel(), reservationAddressModalSection.getStateLabel()) && Intrinsics.areEqual(getProvinceLabel(), reservationAddressModalSection.getProvinceLabel()) && Intrinsics.areEqual(getCountyLabel(), reservationAddressModalSection.getCountyLabel()) && Intrinsics.areEqual(getTerritoryLabel(), reservationAddressModalSection.getTerritoryLabel()) && Intrinsics.areEqual(getZipCodeLabel(), reservationAddressModalSection.getZipCodeLabel()) && Intrinsics.areEqual(getPostalCodeLabel(), reservationAddressModalSection.getPostalCodeLabel()) && Intrinsics.areEqual(getSaveAddressToProfile(), reservationAddressModalSection.getSaveAddressToProfile()) && Intrinsics.areEqual(getEnterAddress(), reservationAddressModalSection.getEnterAddress()) && Intrinsics.areEqual(getEnterCity(), reservationAddressModalSection.getEnterCity()) && Intrinsics.areEqual(getEnterState(), reservationAddressModalSection.getEnterState()) && Intrinsics.areEqual(getEnterPostalCode(), reservationAddressModalSection.getEnterPostalCode()) && Intrinsics.areEqual(getEnterZipCode(), reservationAddressModalSection.getEnterZipCode()) && Intrinsics.areEqual(getAddressError(), reservationAddressModalSection.getAddressError()) && Intrinsics.areEqual(getCityError(), reservationAddressModalSection.getCityError()) && Intrinsics.areEqual(getZipCodeError(), reservationAddressModalSection.getZipCodeError());
    }

    @NotNull
    public String getAddressError() {
        return this.addressError;
    }

    @NotNull
    public String getAddressLineOneLabel() {
        return this.addressLineOneLabel;
    }

    @NotNull
    public String getAddressLineTwoLabel() {
        return this.addressLineTwoLabel;
    }

    @NotNull
    public String getCityError() {
        return this.cityError;
    }

    @NotNull
    public String getCityLabel() {
        return this.cityLabel;
    }

    @NotNull
    public String getCountryLabel() {
        return this.countryLabel;
    }

    @NotNull
    public String getCountyLabel() {
        return this.countyLabel;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getEnterAddress() {
        return this.enterAddress;
    }

    @NotNull
    public String getEnterCity() {
        return this.enterCity;
    }

    @NotNull
    public String getEnterPostalCode() {
        return this.enterPostalCode;
    }

    @NotNull
    public String getEnterState() {
        return this.enterState;
    }

    @NotNull
    public String getEnterZipCode() {
        return this.enterZipCode;
    }

    @NotNull
    public String getPostalCodeLabel() {
        return this.postalCodeLabel;
    }

    @NotNull
    public String getProvinceLabel() {
        return this.provinceLabel;
    }

    @NotNull
    public String getRequiredField() {
        return this.requiredField;
    }

    @NotNull
    public String getSaveAddressToProfile() {
        return this.saveAddressToProfile;
    }

    @NotNull
    public String getStateLabel() {
        return this.stateLabel;
    }

    @NotNull
    public String getTerritoryLabel() {
        return this.territoryLabel;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public String getZipCodeError() {
        return this.zipCodeError;
    }

    @NotNull
    public String getZipCodeLabel() {
        return this.zipCodeLabel;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDescription().hashCode()) * 31) + getRequiredField().hashCode()) * 31) + getCountryLabel().hashCode()) * 31) + getAddressLineOneLabel().hashCode()) * 31) + getAddressLineTwoLabel().hashCode()) * 31) + getCityLabel().hashCode()) * 31) + getStateLabel().hashCode()) * 31) + getProvinceLabel().hashCode()) * 31) + getCountyLabel().hashCode()) * 31) + getTerritoryLabel().hashCode()) * 31) + getZipCodeLabel().hashCode()) * 31) + getPostalCodeLabel().hashCode()) * 31) + getSaveAddressToProfile().hashCode()) * 31) + getEnterAddress().hashCode()) * 31) + getEnterCity().hashCode()) * 31) + getEnterState().hashCode()) * 31) + getEnterPostalCode().hashCode()) * 31) + getEnterZipCode().hashCode()) * 31) + getAddressError().hashCode()) * 31) + getCityError().hashCode()) * 31) + getZipCodeError().hashCode();
    }

    @NotNull
    public String toString() {
        return "ReservationAddressModalSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", description=" + getDescription() + ", requiredField=" + getRequiredField() + ", countryLabel=" + getCountryLabel() + ", addressLineOneLabel=" + getAddressLineOneLabel() + ", addressLineTwoLabel=" + getAddressLineTwoLabel() + ", cityLabel=" + getCityLabel() + ", stateLabel=" + getStateLabel() + ", provinceLabel=" + getProvinceLabel() + ", countyLabel=" + getCountyLabel() + ", territoryLabel=" + getTerritoryLabel() + ", zipCodeLabel=" + getZipCodeLabel() + ", postalCodeLabel=" + getPostalCodeLabel() + ", saveAddressToProfile=" + getSaveAddressToProfile() + ", enterAddress=" + getEnterAddress() + ", enterCity=" + getEnterCity() + ", enterState=" + getEnterState() + ", enterPostalCode=" + getEnterPostalCode() + ", enterZipCode=" + getEnterZipCode() + ", addressError=" + getAddressError() + ", cityError=" + getCityError() + ", zipCodeError=" + getZipCodeError() + ")";
    }

    public ReservationAddressModalSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str4, "requiredField");
        Intrinsics.checkNotNullParameter(str5, "countryLabel");
        Intrinsics.checkNotNullParameter(str6, "addressLineOneLabel");
        Intrinsics.checkNotNullParameter(str7, "addressLineTwoLabel");
        Intrinsics.checkNotNullParameter(str8, "cityLabel");
        Intrinsics.checkNotNullParameter(str9, "stateLabel");
        Intrinsics.checkNotNullParameter(str10, "provinceLabel");
        Intrinsics.checkNotNullParameter(str11, "countyLabel");
        Intrinsics.checkNotNullParameter(str12, "territoryLabel");
        Intrinsics.checkNotNullParameter(str13, "zipCodeLabel");
        Intrinsics.checkNotNullParameter(str14, "postalCodeLabel");
        Intrinsics.checkNotNullParameter(str15, "saveAddressToProfile");
        Intrinsics.checkNotNullParameter(str16, "enterAddress");
        Intrinsics.checkNotNullParameter(str17, "enterCity");
        Intrinsics.checkNotNullParameter(str18, "enterState");
        Intrinsics.checkNotNullParameter(str19, "enterPostalCode");
        Intrinsics.checkNotNullParameter(str20, "enterZipCode");
        Intrinsics.checkNotNullParameter(str21, "addressError");
        Intrinsics.checkNotNullParameter(str22, "cityError");
        Intrinsics.checkNotNullParameter(str23, "zipCodeError");
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.requiredField = str4;
        this.countryLabel = str5;
        this.addressLineOneLabel = str6;
        this.addressLineTwoLabel = str7;
        this.cityLabel = str8;
        this.stateLabel = str9;
        this.provinceLabel = str10;
        this.countyLabel = str11;
        this.territoryLabel = str12;
        this.zipCodeLabel = str13;
        this.postalCodeLabel = str14;
        this.saveAddressToProfile = str15;
        this.enterAddress = str16;
        this.enterCity = str17;
        this.enterState = str18;
        this.enterPostalCode = str19;
        this.enterZipCode = str20;
        this.addressError = str21;
        this.cityError = str22;
        this.zipCodeError = str23;
    }

    public /* synthetic */ ReservationAddressModalSection(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) != 0 ? "" : str14, (i & 16384) != 0 ? "" : str15, (i & 32768) != 0 ? "" : str16, (i & 65536) != 0 ? "" : str17, (i & 131072) != 0 ? "" : str18, (i & 262144) != 0 ? "" : str19, (i & 524288) != 0 ? "" : str20, (i & 1048576) != 0 ? "" : str21, (i & 2097152) != 0 ? "" : str22, (i & 4194304) != 0 ? "" : str23);
    }
}
