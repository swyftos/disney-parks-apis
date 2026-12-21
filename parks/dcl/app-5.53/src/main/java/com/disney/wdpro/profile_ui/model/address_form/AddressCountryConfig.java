package com.disney.wdpro.profile_ui.model.address_form;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AddressCountryConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 '2\u00020\u0001:\u0003()'B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u001a\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u001c\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u001e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b%\u0010#R\u0017\u0010&\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010#¨\u0006*"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;)V", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "countryCode", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "getCountryCode", "()Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "", "addressLineOneLimit", "I", "getAddressLineOneLimit", "()I", "addressLineTwoLimit", "getAddressLineTwoLimit", "addressLineThreeLimit", "getAddressLineThreeLimit", "cityLimit", "getCityLimit", "stateProvidenceCountyLimit", "getStateProvidenceCountyLimit", "zipCodeLength", "getZipCodeLength", "phoneLimit", "getPhoneLimit", "phoneMinCharacters", "getPhoneMinCharacters", "phoneMaxCharacters", "getPhoneMaxCharacters", "", "isStateOrTerritoryFieldVisible", "Z", "()Z", "isCountyFieldVisible", "isProvincePickerFieldVisible", "isStateFieldVisible", "Companion", "AddressCountry", "Builder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public /* synthetic */ AddressCountryConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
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

    public final AddressCountry getCountryCode() {
        return this.countryCode;
    }

    public final int getAddressLineOneLimit() {
        return this.addressLineOneLimit;
    }

    public final int getAddressLineTwoLimit() {
        return this.addressLineTwoLimit;
    }

    public final int getAddressLineThreeLimit() {
        return this.addressLineThreeLimit;
    }

    public final int getCityLimit() {
        return this.cityLimit;
    }

    public final int getStateProvidenceCountyLimit() {
        return this.stateProvidenceCountyLimit;
    }

    public final int getZipCodeLength() {
        return this.zipCodeLength;
    }

    public final int getPhoneLimit() {
        return this.phoneLimit;
    }

    /* JADX INFO: renamed from: isStateOrTerritoryFieldVisible, reason: from getter */
    public final boolean getIsStateOrTerritoryFieldVisible() {
        return this.isStateOrTerritoryFieldVisible;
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

    /* JADX INFO: compiled from: AddressCountryConfig.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u000bJ\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u0006\u0010!R\"\u0010\"\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010+\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\"\u0010.\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R\"\u00101\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010#\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b4\u0010%\"\u0004\b\n\u0010'R\"\u00105\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\"\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010#\u001a\u0004\b8\u0010%\"\u0004\b\u0017\u0010'R\"\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010#\u001a\u0004\b9\u0010%\"\u0004\b\u0019\u0010'R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010<\"\u0004\b\u000e\u0010=R\"\u0010\u0010\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\b>\u0010<\"\u0004\b\u0011\u0010=R\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010:\u001a\u0004\b?\u0010<\"\u0004\b\u0013\u0010=R\"\u0010\u0014\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010:\u001a\u0004\b@\u0010<\"\u0004\b\u0015\u0010=¨\u0006A"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "addressCountry", "setCountryCode", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;)Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "", "zipCodeLength", "setZipCodeLength", "(I)Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "", "stateOrTerritoryFieldVisible", "setStateOrTerritoryFieldVisible", "(Z)Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "countyFieldVisible", "setCountyFieldVisible", "provincePickerFieldVisible", "setProvincePickerFieldVisible", "stateFieldVisible", "setStateFieldVisible", "phoneMinCharacters", "setPhoneMinCharacters", "phoneMaxCharacters", "setPhoneMaxCharacters", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "build", "()Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "countryCode", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "getCountryCode", "()Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;)V", "addressLineOneLimit", "I", "getAddressLineOneLimit", "()I", "setAddressLineOneLimit", "(I)V", "addressLineTwoLimit", "getAddressLineTwoLimit", "setAddressLineTwoLimit", "addressLineThreeLimit", "getAddressLineThreeLimit", "setAddressLineThreeLimit", "cityLimit", "getCityLimit", "setCityLimit", "stateProvidenceCountyLimit", "getStateProvidenceCountyLimit", "setStateProvidenceCountyLimit", "getZipCodeLength", "phoneLimit", "getPhoneLimit", "setPhoneLimit", "getPhoneMinCharacters", "getPhoneMaxCharacters", "Z", "getStateOrTerritoryFieldVisible", "()Z", "(Z)V", "getCountyFieldVisible", "getProvincePickerFieldVisible", "getStateFieldVisible", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

        public final AddressCountry getCountryCode() {
            return this.countryCode;
        }

        public final int getAddressLineOneLimit() {
            return this.addressLineOneLimit;
        }

        public final int getAddressLineTwoLimit() {
            return this.addressLineTwoLimit;
        }

        public final int getAddressLineThreeLimit() {
            return this.addressLineThreeLimit;
        }

        public final int getCityLimit() {
            return this.cityLimit;
        }

        public final int getStateProvidenceCountyLimit() {
            return this.stateProvidenceCountyLimit;
        }

        public final int getZipCodeLength() {
            return this.zipCodeLength;
        }

        public final int getPhoneLimit() {
            return this.phoneLimit;
        }

        public final int getPhoneMinCharacters() {
            return this.phoneMinCharacters;
        }

        public final int getPhoneMaxCharacters() {
            return this.phoneMaxCharacters;
        }

        public final boolean getStateOrTerritoryFieldVisible() {
            return this.stateOrTerritoryFieldVisible;
        }

        public final boolean getCountyFieldVisible() {
            return this.countyFieldVisible;
        }

        public final boolean getProvincePickerFieldVisible() {
            return this.provincePickerFieldVisible;
        }

        public final boolean getStateFieldVisible() {
            return this.stateFieldVisible;
        }

        public final Builder setCountryCode(AddressCountry addressCountry) {
            Intrinsics.checkNotNullParameter(addressCountry, "addressCountry");
            this.countryCode = addressCountry;
            return this;
        }

        public final Builder setZipCodeLength(int zipCodeLength) {
            this.zipCodeLength = zipCodeLength;
            return this;
        }

        public final Builder setStateOrTerritoryFieldVisible(boolean stateOrTerritoryFieldVisible) {
            this.stateOrTerritoryFieldVisible = stateOrTerritoryFieldVisible;
            return this;
        }

        public final Builder setCountyFieldVisible(boolean countyFieldVisible) {
            this.countyFieldVisible = countyFieldVisible;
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

        public final Builder setPhoneMinCharacters(int phoneMinCharacters) {
            this.phoneMinCharacters = phoneMinCharacters;
            return this;
        }

        public final Builder setPhoneMaxCharacters(int phoneMaxCharacters) {
            this.phoneMaxCharacters = phoneMaxCharacters;
            return this;
        }

        public final AddressCountryConfig build() {
            return new AddressCountryConfig(this, null);
        }
    }

    /* JADX INFO: compiled from: AddressCountryConfig.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$AddressCountry;", "", "countryCode", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "US", "CA", "GB", "UK", "REST_OF_WORLD", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum AddressCountry {
        US("US"),
        CA("CA"),
        GB("GB"),
        UK("UK"),
        REST_OF_WORLD("");

        private final String countryCode;

        AddressCountry(String str) {
            this.countryCode = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.countryCode;
        }
    }

    /* JADX INFO: compiled from: AddressCountryConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "getUSConfigBuilder", "()Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig$Builder;", "getUSConfigBuilder$annotations", "USConfigBuilder", "getCAConfigBuilder", "getCAConfigBuilder$annotations", "CAConfigBuilder", "getUKConfigBuilder", "getUKConfigBuilder$annotations", "UKConfigBuilder", "getRestOfTheWorldConfigBuilder", "getRestOfTheWorldConfigBuilder$annotations", "RestOfTheWorldConfigBuilder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Builder getUSConfigBuilder() {
            return new Builder().setStateFieldVisible(true);
        }

        public final Builder getCAConfigBuilder() {
            return new Builder().setCountryCode(AddressCountry.CA).setPhoneMinCharacters(10).setPhoneMaxCharacters(10).setZipCodeLength(8).setProvincePickerFieldVisible(true);
        }

        public final Builder getUKConfigBuilder() {
            return new Builder().setCountryCode(AddressCountry.GB).setPhoneMinCharacters(5).setPhoneMaxCharacters(15).setZipCodeLength(10).setCountyFieldVisible(true);
        }

        public final Builder getRestOfTheWorldConfigBuilder() {
            return new Builder().setCountryCode(AddressCountry.REST_OF_WORLD).setPhoneMinCharacters(5).setPhoneMaxCharacters(15).setZipCodeLength(10).setStateOrTerritoryFieldVisible(true);
        }
    }
}
