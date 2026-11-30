package com.disney.wdpro.profile_ui.model.address_form;

import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0003$%&B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0011\u0010\u001c\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010 R\u0011\u0010!\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\"\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010#\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 ¨\u0006'"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "", "builder", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "<init>", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;)V", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "getCountryCode", "()Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "addressLineOneLimit", "", "getAddressLineOneLimit", "()I", "addressLineTwoLimit", "getAddressLineTwoLimit", "addressLineThreeLimit", "getAddressLineThreeLimit", "cityLimit", "getCityLimit", "stateProvidenceCountyLimit", "getStateProvidenceCountyLimit", "zipCodeLength", "getZipCodeLength", "phoneLimit", "getPhoneLimit", "phoneMinCharacters", "getPhoneMinCharacters", "phoneMaxCharacters", "getPhoneMaxCharacters", "isStateOrTerritoryFieldVisible", "", "()Z", "isCountyFieldVisible", "isProvincePickerFieldVisible", "isStateFieldVisible", "Builder", "AddressCountry", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddressCountryConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int addressLineOneLimit;
    private final int addressLineThreeLimit;
    private final int addressLineTwoLimit;
    private final int cityLimit;
    private final AddressCountry countryCode;
    private final boolean isCountyFieldVisible;
    private final boolean isProvincePickerFieldVisible;
    private final boolean isStateFieldVisible;
    private final boolean isStateOrTerritoryFieldVisible;
    private final int phoneLimit;
    private final int phoneMaxCharacters;
    private final int phoneMinCharacters;
    private final int stateProvidenceCountyLimit;
    private final int zipCodeLength;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "US", Constants.ISO_CODE_CA, "GB", "UK", "REST_OF_WORLD", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AddressCountry {
        US("US"),
        CA(Constants.ISO_CODE_CA),
        GB("GB"),
        UK("UK"),
        REST_OF_WORLD("");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String countryCode;

        AddressCountry(String str) {
            this.countryCode = str;
        }

        public static EnumEntries<AddressCountry> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.countryCode;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\b\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000bJ\u000e\u0010,\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)J\u000e\u00100\u001a\u00020\u00002\u0006\u0010.\u001a\u00020)J\u000e\u00103\u001a\u00020\u00002\u0006\u00101\u001a\u00020)J\u000e\u00106\u001a\u00020\u00002\u0006\u00104\u001a\u00020)J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u000bJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u000bJ\u0006\u00108\u001a\u000209R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001a\u00101\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u001a\u00104\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-¨\u0006:"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "", "<init>", "()V", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "getCountryCode", "()Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "setCountryCode", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;)V", "addressLineOneLimit", "", "getAddressLineOneLimit", "()I", "setAddressLineOneLimit", "(I)V", "addressLineTwoLimit", "getAddressLineTwoLimit", "setAddressLineTwoLimit", "addressLineThreeLimit", "getAddressLineThreeLimit", "setAddressLineThreeLimit", "cityLimit", "getCityLimit", "setCityLimit", "stateProvidenceCountyLimit", "getStateProvidenceCountyLimit", "setStateProvidenceCountyLimit", "zipCodeLength", "getZipCodeLength", "setZipCodeLength", "phoneLimit", "getPhoneLimit", "setPhoneLimit", "phoneMinCharacters", "getPhoneMinCharacters", "setPhoneMinCharacters", "phoneMaxCharacters", "getPhoneMaxCharacters", "setPhoneMaxCharacters", "stateOrTerritoryFieldVisible", "", "getStateOrTerritoryFieldVisible", "()Z", "setStateOrTerritoryFieldVisible", "(Z)V", "countyFieldVisible", "getCountyFieldVisible", "setCountyFieldVisible", "provincePickerFieldVisible", "getProvincePickerFieldVisible", "setProvincePickerFieldVisible", "stateFieldVisible", "getStateFieldVisible", "setStateFieldVisible", "addressCountry", "build", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddressCountryConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressCountryConfig.kt\ncom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
    public static final class Builder {
        private boolean countyFieldVisible;
        private boolean provincePickerFieldVisible;
        private boolean stateFieldVisible;
        private boolean stateOrTerritoryFieldVisible;
        private AddressCountry countryCode = AddressCountry.US;
        private int addressLineOneLimit = 30;
        private int addressLineTwoLimit = 30;
        private int addressLineThreeLimit = 30;
        private int cityLimit = 28;
        private int stateProvidenceCountyLimit = 28;
        private int zipCodeLength = 5;
        private int phoneLimit = 25;
        private int phoneMinCharacters = 10;
        private int phoneMaxCharacters = 10;

        public final AddressCountryConfig build() {
            return new AddressCountryConfig(this, null);
        }

        public final int getAddressLineOneLimit() {
            return this.addressLineOneLimit;
        }

        public final int getAddressLineThreeLimit() {
            return this.addressLineThreeLimit;
        }

        public final int getAddressLineTwoLimit() {
            return this.addressLineTwoLimit;
        }

        public final int getCityLimit() {
            return this.cityLimit;
        }

        public final AddressCountry getCountryCode() {
            return this.countryCode;
        }

        public final boolean getCountyFieldVisible() {
            return this.countyFieldVisible;
        }

        public final int getPhoneLimit() {
            return this.phoneLimit;
        }

        public final int getPhoneMaxCharacters() {
            return this.phoneMaxCharacters;
        }

        public final int getPhoneMinCharacters() {
            return this.phoneMinCharacters;
        }

        public final boolean getProvincePickerFieldVisible() {
            return this.provincePickerFieldVisible;
        }

        public final boolean getStateFieldVisible() {
            return this.stateFieldVisible;
        }

        public final boolean getStateOrTerritoryFieldVisible() {
            return this.stateOrTerritoryFieldVisible;
        }

        public final int getStateProvidenceCountyLimit() {
            return this.stateProvidenceCountyLimit;
        }

        public final int getZipCodeLength() {
            return this.zipCodeLength;
        }

        /* JADX INFO: renamed from: setAddressLineOneLimit, reason: collision with other method in class */
        public final void m58setAddressLineOneLimit(int i) {
            this.addressLineOneLimit = i;
        }

        /* JADX INFO: renamed from: setAddressLineThreeLimit, reason: collision with other method in class */
        public final void m59setAddressLineThreeLimit(int i) {
            this.addressLineThreeLimit = i;
        }

        /* JADX INFO: renamed from: setAddressLineTwoLimit, reason: collision with other method in class */
        public final void m60setAddressLineTwoLimit(int i) {
            this.addressLineTwoLimit = i;
        }

        /* JADX INFO: renamed from: setCityLimit, reason: collision with other method in class */
        public final void m61setCityLimit(int i) {
            this.cityLimit = i;
        }

        /* JADX INFO: renamed from: setCountryCode, reason: collision with other method in class */
        public final void m62setCountryCode(AddressCountry addressCountry) {
            Intrinsics.checkNotNullParameter(addressCountry, "<set-?>");
            this.countryCode = addressCountry;
        }

        /* JADX INFO: renamed from: setCountyFieldVisible, reason: collision with other method in class */
        public final void m63setCountyFieldVisible(boolean z) {
            this.countyFieldVisible = z;
        }

        /* JADX INFO: renamed from: setPhoneLimit, reason: collision with other method in class */
        public final void m64setPhoneLimit(int i) {
            this.phoneLimit = i;
        }

        /* JADX INFO: renamed from: setPhoneMaxCharacters, reason: collision with other method in class */
        public final void m65setPhoneMaxCharacters(int i) {
            this.phoneMaxCharacters = i;
        }

        /* JADX INFO: renamed from: setPhoneMinCharacters, reason: collision with other method in class */
        public final void m66setPhoneMinCharacters(int i) {
            this.phoneMinCharacters = i;
        }

        /* JADX INFO: renamed from: setProvincePickerFieldVisible, reason: collision with other method in class */
        public final void m67setProvincePickerFieldVisible(boolean z) {
            this.provincePickerFieldVisible = z;
        }

        /* JADX INFO: renamed from: setStateFieldVisible, reason: collision with other method in class */
        public final void m68setStateFieldVisible(boolean z) {
            this.stateFieldVisible = z;
        }

        /* JADX INFO: renamed from: setStateOrTerritoryFieldVisible, reason: collision with other method in class */
        public final void m69setStateOrTerritoryFieldVisible(boolean z) {
            this.stateOrTerritoryFieldVisible = z;
        }

        /* JADX INFO: renamed from: setStateProvidenceCountyLimit, reason: collision with other method in class */
        public final void m70setStateProvidenceCountyLimit(int i) {
            this.stateProvidenceCountyLimit = i;
        }

        /* JADX INFO: renamed from: setZipCodeLength, reason: collision with other method in class */
        public final void m71setZipCodeLength(int i) {
            this.zipCodeLength = i;
        }

        public final Builder setAddressLineOneLimit(int addressLineOneLimit) {
            this.addressLineOneLimit = addressLineOneLimit;
            return this;
        }

        public final Builder setAddressLineThreeLimit(int addressLineThreeLimit) {
            this.addressLineThreeLimit = addressLineThreeLimit;
            return this;
        }

        public final Builder setAddressLineTwoLimit(int addressLineTwoLimit) {
            this.addressLineTwoLimit = addressLineTwoLimit;
            return this;
        }

        public final Builder setCityLimit(int cityLimit) {
            this.cityLimit = cityLimit;
            return this;
        }

        public final Builder setCountryCode(AddressCountry addressCountry) {
            Intrinsics.checkNotNullParameter(addressCountry, "addressCountry");
            this.countryCode = addressCountry;
            return this;
        }

        public final Builder setCountyFieldVisible(boolean countyFieldVisible) {
            this.countyFieldVisible = countyFieldVisible;
            return this;
        }

        public final Builder setPhoneLimit(int phoneLimit) {
            this.phoneLimit = phoneLimit;
            return this;
        }

        public final Builder setPhoneMaxCharacters(int phoneMaxCharacters) {
            this.phoneMaxCharacters = phoneMaxCharacters;
            return this;
        }

        public final Builder setPhoneMinCharacters(int phoneMinCharacters) {
            this.phoneMinCharacters = phoneMinCharacters;
            return this;
        }

        public final Builder setProvincePickerFieldVisible(boolean provincePickerFieldVisible) {
            this.provincePickerFieldVisible = provincePickerFieldVisible;
            return this;
        }

        public final Builder setStateFieldVisible(boolean stateFieldVisible) {
            this.stateFieldVisible = stateFieldVisible;
            return this;
        }

        public final Builder setStateOrTerritoryFieldVisible(boolean stateOrTerritoryFieldVisible) {
            this.stateOrTerritoryFieldVisible = stateOrTerritoryFieldVisible;
            return this;
        }

        public final Builder setStateProvidenceCountyLimit(int stateProvidenceCountyLimit) {
            this.stateProvidenceCountyLimit = stateProvidenceCountyLimit;
            return this;
        }

        public final Builder setZipCodeLength(int zipCodeLength) {
            this.zipCodeLength = zipCodeLength;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Companion;", "", "<init>", "()V", "USConfigBuilder", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "getUSConfigBuilder$annotations", "getUSConfigBuilder", "()Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "CAConfigBuilder", "getCAConfigBuilder$annotations", "getCAConfigBuilder", "UKConfigBuilder", "getUKConfigBuilder$annotations", "getUKConfigBuilder", "RestOfTheWorldConfigBuilder", "getRestOfTheWorldConfigBuilder$annotations", "getRestOfTheWorldConfigBuilder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getCAConfigBuilder$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getRestOfTheWorldConfigBuilder$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getUKConfigBuilder$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getUSConfigBuilder$annotations() {
        }

        public final Builder getCAConfigBuilder() {
            return new Builder().setCountryCode(AddressCountry.CA).setPhoneMinCharacters(10).setPhoneMaxCharacters(10).setZipCodeLength(8).setProvincePickerFieldVisible(true);
        }

        public final Builder getRestOfTheWorldConfigBuilder() {
            return new Builder().setCountryCode(AddressCountry.REST_OF_WORLD).setPhoneMinCharacters(5).setPhoneMaxCharacters(15).setZipCodeLength(10).setStateOrTerritoryFieldVisible(true);
        }

        public final Builder getUKConfigBuilder() {
            return new Builder().setCountryCode(AddressCountry.GB).setPhoneMinCharacters(5).setPhoneMaxCharacters(15).setZipCodeLength(10).setCountyFieldVisible(true);
        }

        public final Builder getUSConfigBuilder() {
            return new Builder().setStateFieldVisible(true);
        }

        private Companion() {
        }
    }

    public /* synthetic */ AddressCountryConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static final Builder getCAConfigBuilder() {
        return INSTANCE.getCAConfigBuilder();
    }

    public static final Builder getRestOfTheWorldConfigBuilder() {
        return INSTANCE.getRestOfTheWorldConfigBuilder();
    }

    public static final Builder getUKConfigBuilder() {
        return INSTANCE.getUKConfigBuilder();
    }

    public static final Builder getUSConfigBuilder() {
        return INSTANCE.getUSConfigBuilder();
    }

    public final int getAddressLineOneLimit() {
        return this.addressLineOneLimit;
    }

    public final int getAddressLineThreeLimit() {
        return this.addressLineThreeLimit;
    }

    public final int getAddressLineTwoLimit() {
        return this.addressLineTwoLimit;
    }

    public final int getCityLimit() {
        return this.cityLimit;
    }

    public final AddressCountry getCountryCode() {
        return this.countryCode;
    }

    public final int getPhoneLimit() {
        return this.phoneLimit;
    }

    public final int getPhoneMaxCharacters() {
        return this.phoneMaxCharacters;
    }

    public final int getPhoneMinCharacters() {
        return this.phoneMinCharacters;
    }

    public final int getStateProvidenceCountyLimit() {
        return this.stateProvidenceCountyLimit;
    }

    public final int getZipCodeLength() {
        return this.zipCodeLength;
    }

    /* JADX INFO: renamed from: isCountyFieldVisible, reason: from getter */
    public final boolean getIsCountyFieldVisible() {
        return this.isCountyFieldVisible;
    }

    /* JADX INFO: renamed from: isProvincePickerFieldVisible, reason: from getter */
    public final boolean getIsProvincePickerFieldVisible() {
        return this.isProvincePickerFieldVisible;
    }

    /* JADX INFO: renamed from: isStateFieldVisible, reason: from getter */
    public final boolean getIsStateFieldVisible() {
        return this.isStateFieldVisible;
    }

    /* JADX INFO: renamed from: isStateOrTerritoryFieldVisible, reason: from getter */
    public final boolean getIsStateOrTerritoryFieldVisible() {
        return this.isStateOrTerritoryFieldVisible;
    }

    private AddressCountryConfig(Builder builder) {
        this.countryCode = builder.getCountryCode();
        this.addressLineOneLimit = builder.getAddressLineOneLimit();
        this.addressLineTwoLimit = builder.getAddressLineTwoLimit();
        this.addressLineThreeLimit = builder.getAddressLineThreeLimit();
        this.cityLimit = builder.getCityLimit();
        this.stateProvidenceCountyLimit = builder.getStateProvidenceCountyLimit();
        this.zipCodeLength = builder.getZipCodeLength();
        this.phoneLimit = builder.getPhoneLimit();
        this.phoneMinCharacters = builder.getPhoneMinCharacters();
        this.phoneMaxCharacters = builder.getPhoneMaxCharacters();
        this.isStateOrTerritoryFieldVisible = builder.getStateOrTerritoryFieldVisible();
        this.isCountyFieldVisible = builder.getCountyFieldVisible();
        this.isProvincePickerFieldVisible = builder.getProvincePickerFieldVisible();
        this.isStateFieldVisible = builder.getStateFieldVisible();
    }
}
