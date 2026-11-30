package com.disney.wdpro.eservices_ui.commons.address.config;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \"2\u00020\u0001:\u0003 !\"B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001c¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig;", "", "builder", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Builder;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Builder;)V", "countryCode", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$AddressCountry;", "getCountryCode", "()Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$AddressCountry;", "addressLineOneLimit", "", "getAddressLineOneLimit", "()I", "addressLineTwoLimit", "getAddressLineTwoLimit", "addressLineThreeLimit", "getAddressLineThreeLimit", "cityLimit", "getCityLimit", "stateProvidenceCountyLimit", "getStateProvidenceCountyLimit", "zipCodeLength", "getZipCodeLength", "phoneLimit", "getPhoneLimit", "isStateOrTerritoryFieldVisible", "", "()Z", "isCountyFieldVisible", "isProvincePickerFieldVisible", "isStateFieldVisible", "Builder", "AddressCountry", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddressCountryConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int addressLineOneLimit;
    private final int addressLineThreeLimit;
    private final int addressLineTwoLimit;
    private final int cityLimit;

    @NotNull
    private final AddressCountry countryCode;
    private final boolean isCountyFieldVisible;
    private final boolean isProvincePickerFieldVisible;
    private final boolean isStateFieldVisible;
    private final boolean isStateOrTerritoryFieldVisible;
    private final int phoneLimit;
    private final int stateProvidenceCountyLimit;
    private final int zipCodeLength;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$AddressCountry;", "", "countryCode", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", Constants.ISO_CODE_US, Constants.ISO_CODE_CA, Constants.ISO_CODE_GB, Constants.ISO_CODE_UK, "REST_OF_WORLD", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AddressCountry {
        US(Constants.ISO_CODE_US),
        CA(Constants.ISO_CODE_CA),
        GB(Constants.ISO_CODE_GB),
        UK(Constants.ISO_CODE_UK),
        REST_OF_WORLD("");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String countryCode;

        AddressCountry(String str) {
            this.countryCode = str;
        }

        @NotNull
        public static EnumEntries<AddressCountry> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.countryCode;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0003J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u00102\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u00104\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u00106\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010*\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u0006\u00108\u001a\u000209J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u000fHÆ\u0003J\t\u0010E\u001a\u00020\u000fHÆ\u0003J\t\u0010F\u001a\u00020\u000fHÆ\u0003J\t\u0010G\u001a\u00020\u000fHÆ\u0003J\u0095\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fHÆ\u0001J\u0013\u0010I\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u0005HÖ\u0001J\t\u0010L\u001a\u00020MHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\u0011\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u001a\u0010\u0012\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010.\"\u0004\b6\u00100¨\u0006N"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Builder;", "", "countryCode", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$AddressCountry;", "addressLineOneLimit", "", "addressLineTwoLimit", "addressLineThreeLimit", "cityLimit", "stateProvidenceCountyLimit", "zipCodeLength", "phoneLimit", "phoneMinCharacters", "phoneMaxCharacters", "stateOrTerritoryFieldVisible", "", "countyFieldVisible", "provincePickerFieldVisible", "stateFieldVisible", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$AddressCountry;IIIIIIIIIZZZZ)V", "getCountryCode", "()Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$AddressCountry;", "setCountryCode", "(Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$AddressCountry;)V", "getAddressLineOneLimit", "()I", "setAddressLineOneLimit", "(I)V", "getAddressLineTwoLimit", "setAddressLineTwoLimit", "getAddressLineThreeLimit", "setAddressLineThreeLimit", "getCityLimit", "setCityLimit", "getStateProvidenceCountyLimit", "setStateProvidenceCountyLimit", "getZipCodeLength", "setZipCodeLength", "getPhoneLimit", "setPhoneLimit", "getPhoneMinCharacters", "setPhoneMinCharacters", "getPhoneMaxCharacters", "setPhoneMaxCharacters", "getStateOrTerritoryFieldVisible", "()Z", "setStateOrTerritoryFieldVisible", "(Z)V", "getCountyFieldVisible", "setCountyFieldVisible", "getProvincePickerFieldVisible", "setProvincePickerFieldVisible", "getStateFieldVisible", "setStateFieldVisible", "addressCountry", "build", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddressCountryConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressCountryConfig.kt\ncom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
    public static final /* data */ class Builder {
        private int addressLineOneLimit;
        private int addressLineThreeLimit;
        private int addressLineTwoLimit;
        private int cityLimit;

        @NotNull
        private AddressCountry countryCode;
        private boolean countyFieldVisible;
        private int phoneLimit;
        private int phoneMaxCharacters;
        private int phoneMinCharacters;
        private boolean provincePickerFieldVisible;
        private boolean stateFieldVisible;
        private boolean stateOrTerritoryFieldVisible;
        private int stateProvidenceCountyLimit;
        private int zipCodeLength;

        public Builder() {
            this(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null);
        }

        @NotNull
        public final AddressCountryConfig build() {
            return new AddressCountryConfig(this, null);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AddressCountry getCountryCode() {
            return this.countryCode;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getPhoneMaxCharacters() {
            return this.phoneMaxCharacters;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getStateOrTerritoryFieldVisible() {
            return this.stateOrTerritoryFieldVisible;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getCountyFieldVisible() {
            return this.countyFieldVisible;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getProvincePickerFieldVisible() {
            return this.provincePickerFieldVisible;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final boolean getStateFieldVisible() {
            return this.stateFieldVisible;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAddressLineOneLimit() {
            return this.addressLineOneLimit;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAddressLineTwoLimit() {
            return this.addressLineTwoLimit;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAddressLineThreeLimit() {
            return this.addressLineThreeLimit;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getCityLimit() {
            return this.cityLimit;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getStateProvidenceCountyLimit() {
            return this.stateProvidenceCountyLimit;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getZipCodeLength() {
            return this.zipCodeLength;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getPhoneLimit() {
            return this.phoneLimit;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getPhoneMinCharacters() {
            return this.phoneMinCharacters;
        }

        @NotNull
        public final Builder copy(@NotNull AddressCountry countryCode, int addressLineOneLimit, int addressLineTwoLimit, int addressLineThreeLimit, int cityLimit, int stateProvidenceCountyLimit, int zipCodeLength, int phoneLimit, int phoneMinCharacters, int phoneMaxCharacters, boolean stateOrTerritoryFieldVisible, boolean countyFieldVisible, boolean provincePickerFieldVisible, boolean stateFieldVisible) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            return new Builder(countryCode, addressLineOneLimit, addressLineTwoLimit, addressLineThreeLimit, cityLimit, stateProvidenceCountyLimit, zipCodeLength, phoneLimit, phoneMinCharacters, phoneMaxCharacters, stateOrTerritoryFieldVisible, countyFieldVisible, provincePickerFieldVisible, stateFieldVisible);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return this.countryCode == builder.countryCode && this.addressLineOneLimit == builder.addressLineOneLimit && this.addressLineTwoLimit == builder.addressLineTwoLimit && this.addressLineThreeLimit == builder.addressLineThreeLimit && this.cityLimit == builder.cityLimit && this.stateProvidenceCountyLimit == builder.stateProvidenceCountyLimit && this.zipCodeLength == builder.zipCodeLength && this.phoneLimit == builder.phoneLimit && this.phoneMinCharacters == builder.phoneMinCharacters && this.phoneMaxCharacters == builder.phoneMaxCharacters && this.stateOrTerritoryFieldVisible == builder.stateOrTerritoryFieldVisible && this.countyFieldVisible == builder.countyFieldVisible && this.provincePickerFieldVisible == builder.provincePickerFieldVisible && this.stateFieldVisible == builder.stateFieldVisible;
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

        @NotNull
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

        public int hashCode() {
            return (((((((((((((((((((((((((this.countryCode.hashCode() * 31) + Integer.hashCode(this.addressLineOneLimit)) * 31) + Integer.hashCode(this.addressLineTwoLimit)) * 31) + Integer.hashCode(this.addressLineThreeLimit)) * 31) + Integer.hashCode(this.cityLimit)) * 31) + Integer.hashCode(this.stateProvidenceCountyLimit)) * 31) + Integer.hashCode(this.zipCodeLength)) * 31) + Integer.hashCode(this.phoneLimit)) * 31) + Integer.hashCode(this.phoneMinCharacters)) * 31) + Integer.hashCode(this.phoneMaxCharacters)) * 31) + Boolean.hashCode(this.stateOrTerritoryFieldVisible)) * 31) + Boolean.hashCode(this.countyFieldVisible)) * 31) + Boolean.hashCode(this.provincePickerFieldVisible)) * 31) + Boolean.hashCode(this.stateFieldVisible);
        }

        /* JADX INFO: renamed from: setAddressLineOneLimit, reason: collision with other method in class */
        public final void m0setAddressLineOneLimit(int i) {
            this.addressLineOneLimit = i;
        }

        /* JADX INFO: renamed from: setAddressLineThreeLimit, reason: collision with other method in class */
        public final void m1setAddressLineThreeLimit(int i) {
            this.addressLineThreeLimit = i;
        }

        /* JADX INFO: renamed from: setAddressLineTwoLimit, reason: collision with other method in class */
        public final void m2setAddressLineTwoLimit(int i) {
            this.addressLineTwoLimit = i;
        }

        /* JADX INFO: renamed from: setCityLimit, reason: collision with other method in class */
        public final void m3setCityLimit(int i) {
            this.cityLimit = i;
        }

        /* JADX INFO: renamed from: setCountryCode, reason: collision with other method in class */
        public final void m4setCountryCode(@NotNull AddressCountry addressCountry) {
            Intrinsics.checkNotNullParameter(addressCountry, "<set-?>");
            this.countryCode = addressCountry;
        }

        /* JADX INFO: renamed from: setCountyFieldVisible, reason: collision with other method in class */
        public final void m5setCountyFieldVisible(boolean z) {
            this.countyFieldVisible = z;
        }

        /* JADX INFO: renamed from: setPhoneLimit, reason: collision with other method in class */
        public final void m6setPhoneLimit(int i) {
            this.phoneLimit = i;
        }

        /* JADX INFO: renamed from: setPhoneMaxCharacters, reason: collision with other method in class */
        public final void m7setPhoneMaxCharacters(int i) {
            this.phoneMaxCharacters = i;
        }

        /* JADX INFO: renamed from: setPhoneMinCharacters, reason: collision with other method in class */
        public final void m8setPhoneMinCharacters(int i) {
            this.phoneMinCharacters = i;
        }

        /* JADX INFO: renamed from: setProvincePickerFieldVisible, reason: collision with other method in class */
        public final void m9setProvincePickerFieldVisible(boolean z) {
            this.provincePickerFieldVisible = z;
        }

        /* JADX INFO: renamed from: setStateFieldVisible, reason: collision with other method in class */
        public final void m10setStateFieldVisible(boolean z) {
            this.stateFieldVisible = z;
        }

        /* JADX INFO: renamed from: setStateOrTerritoryFieldVisible, reason: collision with other method in class */
        public final void m11setStateOrTerritoryFieldVisible(boolean z) {
            this.stateOrTerritoryFieldVisible = z;
        }

        /* JADX INFO: renamed from: setStateProvidenceCountyLimit, reason: collision with other method in class */
        public final void m12setStateProvidenceCountyLimit(int i) {
            this.stateProvidenceCountyLimit = i;
        }

        /* JADX INFO: renamed from: setZipCodeLength, reason: collision with other method in class */
        public final void m13setZipCodeLength(int i) {
            this.zipCodeLength = i;
        }

        @NotNull
        public String toString() {
            return "Builder(countryCode=" + this.countryCode + ", addressLineOneLimit=" + this.addressLineOneLimit + ", addressLineTwoLimit=" + this.addressLineTwoLimit + ", addressLineThreeLimit=" + this.addressLineThreeLimit + ", cityLimit=" + this.cityLimit + ", stateProvidenceCountyLimit=" + this.stateProvidenceCountyLimit + ", zipCodeLength=" + this.zipCodeLength + ", phoneLimit=" + this.phoneLimit + ", phoneMinCharacters=" + this.phoneMinCharacters + ", phoneMaxCharacters=" + this.phoneMaxCharacters + ", stateOrTerritoryFieldVisible=" + this.stateOrTerritoryFieldVisible + ", countyFieldVisible=" + this.countyFieldVisible + ", provincePickerFieldVisible=" + this.provincePickerFieldVisible + ", stateFieldVisible=" + this.stateFieldVisible + ")";
        }

        public Builder(@NotNull AddressCountry addressCountry, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, boolean z3, boolean z4) {
            Intrinsics.checkNotNullParameter(addressCountry, "countryCode");
            this.countryCode = addressCountry;
            this.addressLineOneLimit = i;
            this.addressLineTwoLimit = i2;
            this.addressLineThreeLimit = i3;
            this.cityLimit = i4;
            this.stateProvidenceCountyLimit = i5;
            this.zipCodeLength = i6;
            this.phoneLimit = i7;
            this.phoneMinCharacters = i8;
            this.phoneMaxCharacters = i9;
            this.stateOrTerritoryFieldVisible = z;
            this.countyFieldVisible = z2;
            this.provincePickerFieldVisible = z3;
            this.stateFieldVisible = z4;
        }

        @NotNull
        public final Builder setAddressLineOneLimit(int addressLineOneLimit) {
            this.addressLineOneLimit = addressLineOneLimit;
            return this;
        }

        @NotNull
        public final Builder setAddressLineThreeLimit(int addressLineThreeLimit) {
            this.addressLineThreeLimit = addressLineThreeLimit;
            return this;
        }

        @NotNull
        public final Builder setAddressLineTwoLimit(int addressLineTwoLimit) {
            this.addressLineTwoLimit = addressLineTwoLimit;
            return this;
        }

        @NotNull
        public final Builder setCityLimit(int cityLimit) {
            this.cityLimit = cityLimit;
            return this;
        }

        @NotNull
        public final Builder setCountryCode(@NotNull AddressCountry addressCountry) {
            Intrinsics.checkNotNullParameter(addressCountry, "addressCountry");
            this.countryCode = addressCountry;
            return this;
        }

        @NotNull
        public final Builder setCountyFieldVisible(boolean countyFieldVisible) {
            this.countyFieldVisible = countyFieldVisible;
            return this;
        }

        @NotNull
        public final Builder setPhoneLimit(int phoneLimit) {
            this.phoneLimit = phoneLimit;
            return this;
        }

        @NotNull
        public final Builder setPhoneMaxCharacters(int phoneMaxCharacters) {
            this.phoneMaxCharacters = phoneMaxCharacters;
            return this;
        }

        @NotNull
        public final Builder setPhoneMinCharacters(int phoneMinCharacters) {
            this.phoneMinCharacters = phoneMinCharacters;
            return this;
        }

        @NotNull
        public final Builder setProvincePickerFieldVisible(boolean provincePickerFieldVisible) {
            this.provincePickerFieldVisible = provincePickerFieldVisible;
            return this;
        }

        @NotNull
        public final Builder setStateFieldVisible(boolean stateFieldVisible) {
            this.stateFieldVisible = stateFieldVisible;
            return this;
        }

        @NotNull
        public final Builder setStateOrTerritoryFieldVisible(boolean stateOrTerritoryFieldVisible) {
            this.stateOrTerritoryFieldVisible = stateOrTerritoryFieldVisible;
            return this;
        }

        @NotNull
        public final Builder setStateProvidenceCountyLimit(int stateProvidenceCountyLimit) {
            this.stateProvidenceCountyLimit = stateProvidenceCountyLimit;
            return this;
        }

        @NotNull
        public final Builder setZipCodeLength(int zipCodeLength) {
            this.zipCodeLength = zipCodeLength;
            return this;
        }

        public /* synthetic */ Builder(AddressCountry addressCountry, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, boolean z3, boolean z4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? AddressCountry.US : addressCountry, (i10 & 2) != 0 ? 30 : i, (i10 & 4) != 0 ? 30 : i2, (i10 & 8) == 0 ? i3 : 30, (i10 & 16) != 0 ? 28 : i4, (i10 & 32) == 0 ? i5 : 28, (i10 & 64) != 0 ? 5 : i6, (i10 & 128) != 0 ? 25 : i7, (i10 & 256) != 0 ? 10 : i8, (i10 & 512) == 0 ? i9 : 10, (i10 & 1024) != 0 ? false : z, (i10 & 2048) != 0 ? false : z2, (i10 & 4096) != 0 ? false : z3, (i10 & 8192) != 0 ? false : z4);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Companion;", "", "<init>", "()V", "USConfigBuilder", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Builder;", "getUSConfigBuilder$annotations", "getUSConfigBuilder", "()Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig$Builder;", "CAConfigBuilder", "getCAConfigBuilder$annotations", "getCAConfigBuilder", "UKConfigBuilder", "getUKConfigBuilder$annotations", "getUKConfigBuilder", "RestOfTheWorldConfigBuilder", "getRestOfTheWorldConfigBuilder$annotations", "getRestOfTheWorldConfigBuilder", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @NotNull
        public final Builder getCAConfigBuilder() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).setCountryCode(AddressCountry.CA).setPhoneMinCharacters(10).setPhoneMaxCharacters(10).setZipCodeLength(8).setProvincePickerFieldVisible(true);
        }

        @NotNull
        public final Builder getRestOfTheWorldConfigBuilder() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).setCountryCode(AddressCountry.REST_OF_WORLD).setPhoneMinCharacters(5).setPhoneMaxCharacters(15).setZipCodeLength(10).setStateOrTerritoryFieldVisible(true);
        }

        @NotNull
        public final Builder getUKConfigBuilder() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).setCountryCode(AddressCountry.GB).setPhoneMinCharacters(5).setPhoneMaxCharacters(15).setZipCodeLength(10).setCountyFieldVisible(true);
        }

        @NotNull
        public final Builder getUSConfigBuilder() {
            return new Builder(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 16383, null).setStateFieldVisible(true);
        }

        private Companion() {
        }
    }

    public /* synthetic */ AddressCountryConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public static final Builder getCAConfigBuilder() {
        return INSTANCE.getCAConfigBuilder();
    }

    @NotNull
    public static final Builder getRestOfTheWorldConfigBuilder() {
        return INSTANCE.getRestOfTheWorldConfigBuilder();
    }

    @NotNull
    public static final Builder getUKConfigBuilder() {
        return INSTANCE.getUKConfigBuilder();
    }

    @NotNull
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

    @NotNull
    public final AddressCountry getCountryCode() {
        return this.countryCode;
    }

    public final int getPhoneLimit() {
        return this.phoneLimit;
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
        this.isStateOrTerritoryFieldVisible = builder.getStateOrTerritoryFieldVisible();
        this.isCountyFieldVisible = builder.getCountyFieldVisible();
        this.isProvincePickerFieldVisible = builder.getProvincePickerFieldVisible();
        this.isStateFieldVisible = builder.getStateFieldVisible();
    }
}
