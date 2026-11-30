package com.disney.id.android.model;

import com.disney.id.android.Profile;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0081\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/disney/id/android/model/UpdateFieldsConfig;", "", "firstName", "Lcom/disney/id/android/model/FieldConfig;", "gender", "lastName", "middleName", "prefix", "suffix", "languagePreference", "pronunciationName", Profile.ADDRESSES, "Lcom/disney/id/android/model/AddressesFieldConfig;", Profile.PHONES, "Lcom/disney/id/android/model/PhonesFieldConfig;", "<init>", "(Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/AddressesFieldConfig;Lcom/disney/id/android/model/PhonesFieldConfig;)V", "getFirstName", "()Lcom/disney/id/android/model/FieldConfig;", "getGender", "getLastName", "getMiddleName", "getPrefix", "getSuffix", "getLanguagePreference", "getPronunciationName", "getAddresses", "()Lcom/disney/id/android/model/AddressesFieldConfig;", "getPhones", "()Lcom/disney/id/android/model/PhonesFieldConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateFieldsConfig {
    public static final int $stable = 8;

    @SerializedName(Profile.ADDRESSES)
    private final AddressesFieldConfig addresses;

    @SerializedName("firstName")
    private final FieldConfig firstName;

    @SerializedName("gender")
    private final FieldConfig gender;

    @SerializedName("languagePreference")
    private final FieldConfig languagePreference;

    @SerializedName("lastName")
    private final FieldConfig lastName;

    @SerializedName("middleName")
    private final FieldConfig middleName;

    @SerializedName(Profile.PHONES)
    private final PhonesFieldConfig phones;

    @SerializedName("prefix")
    private final FieldConfig prefix;

    @SerializedName("pronunciationName")
    private final FieldConfig pronunciationName;

    @SerializedName("suffix")
    private final FieldConfig suffix;

    public UpdateFieldsConfig(FieldConfig fieldConfig, FieldConfig fieldConfig2, FieldConfig fieldConfig3, FieldConfig fieldConfig4, FieldConfig fieldConfig5, FieldConfig fieldConfig6, FieldConfig fieldConfig7, FieldConfig fieldConfig8, AddressesFieldConfig addressesFieldConfig, PhonesFieldConfig phonesFieldConfig) {
        this.firstName = fieldConfig;
        this.gender = fieldConfig2;
        this.lastName = fieldConfig3;
        this.middleName = fieldConfig4;
        this.prefix = fieldConfig5;
        this.suffix = fieldConfig6;
        this.languagePreference = fieldConfig7;
        this.pronunciationName = fieldConfig8;
        this.addresses = addressesFieldConfig;
        this.phones = phonesFieldConfig;
    }

    public static /* synthetic */ UpdateFieldsConfig copy$default(UpdateFieldsConfig updateFieldsConfig, FieldConfig fieldConfig, FieldConfig fieldConfig2, FieldConfig fieldConfig3, FieldConfig fieldConfig4, FieldConfig fieldConfig5, FieldConfig fieldConfig6, FieldConfig fieldConfig7, FieldConfig fieldConfig8, AddressesFieldConfig addressesFieldConfig, PhonesFieldConfig phonesFieldConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            fieldConfig = updateFieldsConfig.firstName;
        }
        if ((i & 2) != 0) {
            fieldConfig2 = updateFieldsConfig.gender;
        }
        if ((i & 4) != 0) {
            fieldConfig3 = updateFieldsConfig.lastName;
        }
        if ((i & 8) != 0) {
            fieldConfig4 = updateFieldsConfig.middleName;
        }
        if ((i & 16) != 0) {
            fieldConfig5 = updateFieldsConfig.prefix;
        }
        if ((i & 32) != 0) {
            fieldConfig6 = updateFieldsConfig.suffix;
        }
        if ((i & 64) != 0) {
            fieldConfig7 = updateFieldsConfig.languagePreference;
        }
        if ((i & Barcode.ITF) != 0) {
            fieldConfig8 = updateFieldsConfig.pronunciationName;
        }
        if ((i & 256) != 0) {
            addressesFieldConfig = updateFieldsConfig.addresses;
        }
        if ((i & Barcode.UPC_A) != 0) {
            phonesFieldConfig = updateFieldsConfig.phones;
        }
        AddressesFieldConfig addressesFieldConfig2 = addressesFieldConfig;
        PhonesFieldConfig phonesFieldConfig2 = phonesFieldConfig;
        FieldConfig fieldConfig9 = fieldConfig7;
        FieldConfig fieldConfig10 = fieldConfig8;
        FieldConfig fieldConfig11 = fieldConfig5;
        FieldConfig fieldConfig12 = fieldConfig6;
        return updateFieldsConfig.copy(fieldConfig, fieldConfig2, fieldConfig3, fieldConfig4, fieldConfig11, fieldConfig12, fieldConfig9, fieldConfig10, addressesFieldConfig2, phonesFieldConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FieldConfig getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PhonesFieldConfig getPhones() {
        return this.phones;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FieldConfig getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FieldConfig getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FieldConfig getMiddleName() {
        return this.middleName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FieldConfig getPrefix() {
        return this.prefix;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FieldConfig getSuffix() {
        return this.suffix;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FieldConfig getLanguagePreference() {
        return this.languagePreference;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FieldConfig getPronunciationName() {
        return this.pronunciationName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AddressesFieldConfig getAddresses() {
        return this.addresses;
    }

    public final UpdateFieldsConfig copy(FieldConfig firstName, FieldConfig gender, FieldConfig lastName, FieldConfig middleName, FieldConfig prefix, FieldConfig suffix, FieldConfig languagePreference, FieldConfig pronunciationName, AddressesFieldConfig addresses, PhonesFieldConfig phones) {
        return new UpdateFieldsConfig(firstName, gender, lastName, middleName, prefix, suffix, languagePreference, pronunciationName, addresses, phones);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateFieldsConfig)) {
            return false;
        }
        UpdateFieldsConfig updateFieldsConfig = (UpdateFieldsConfig) other;
        return Intrinsics.areEqual(this.firstName, updateFieldsConfig.firstName) && Intrinsics.areEqual(this.gender, updateFieldsConfig.gender) && Intrinsics.areEqual(this.lastName, updateFieldsConfig.lastName) && Intrinsics.areEqual(this.middleName, updateFieldsConfig.middleName) && Intrinsics.areEqual(this.prefix, updateFieldsConfig.prefix) && Intrinsics.areEqual(this.suffix, updateFieldsConfig.suffix) && Intrinsics.areEqual(this.languagePreference, updateFieldsConfig.languagePreference) && Intrinsics.areEqual(this.pronunciationName, updateFieldsConfig.pronunciationName) && Intrinsics.areEqual(this.addresses, updateFieldsConfig.addresses) && Intrinsics.areEqual(this.phones, updateFieldsConfig.phones);
    }

    public final AddressesFieldConfig getAddresses() {
        return this.addresses;
    }

    public final FieldConfig getFirstName() {
        return this.firstName;
    }

    public final FieldConfig getGender() {
        return this.gender;
    }

    public final FieldConfig getLanguagePreference() {
        return this.languagePreference;
    }

    public final FieldConfig getLastName() {
        return this.lastName;
    }

    public final FieldConfig getMiddleName() {
        return this.middleName;
    }

    public final PhonesFieldConfig getPhones() {
        return this.phones;
    }

    public final FieldConfig getPrefix() {
        return this.prefix;
    }

    public final FieldConfig getPronunciationName() {
        return this.pronunciationName;
    }

    public final FieldConfig getSuffix() {
        return this.suffix;
    }

    public int hashCode() {
        FieldConfig fieldConfig = this.firstName;
        int iHashCode = (fieldConfig == null ? 0 : fieldConfig.hashCode()) * 31;
        FieldConfig fieldConfig2 = this.gender;
        int iHashCode2 = (iHashCode + (fieldConfig2 == null ? 0 : fieldConfig2.hashCode())) * 31;
        FieldConfig fieldConfig3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (fieldConfig3 == null ? 0 : fieldConfig3.hashCode())) * 31;
        FieldConfig fieldConfig4 = this.middleName;
        int iHashCode4 = (iHashCode3 + (fieldConfig4 == null ? 0 : fieldConfig4.hashCode())) * 31;
        FieldConfig fieldConfig5 = this.prefix;
        int iHashCode5 = (iHashCode4 + (fieldConfig5 == null ? 0 : fieldConfig5.hashCode())) * 31;
        FieldConfig fieldConfig6 = this.suffix;
        int iHashCode6 = (iHashCode5 + (fieldConfig6 == null ? 0 : fieldConfig6.hashCode())) * 31;
        FieldConfig fieldConfig7 = this.languagePreference;
        int iHashCode7 = (iHashCode6 + (fieldConfig7 == null ? 0 : fieldConfig7.hashCode())) * 31;
        FieldConfig fieldConfig8 = this.pronunciationName;
        int iHashCode8 = (iHashCode7 + (fieldConfig8 == null ? 0 : fieldConfig8.hashCode())) * 31;
        AddressesFieldConfig addressesFieldConfig = this.addresses;
        int iHashCode9 = (iHashCode8 + (addressesFieldConfig == null ? 0 : addressesFieldConfig.hashCode())) * 31;
        PhonesFieldConfig phonesFieldConfig = this.phones;
        return iHashCode9 + (phonesFieldConfig != null ? phonesFieldConfig.hashCode() : 0);
    }

    public String toString() {
        return "UpdateFieldsConfig(firstName=" + this.firstName + ", gender=" + this.gender + ", lastName=" + this.lastName + ", middleName=" + this.middleName + ", prefix=" + this.prefix + ", suffix=" + this.suffix + ", languagePreference=" + this.languagePreference + ", pronunciationName=" + this.pronunciationName + ", addresses=" + this.addresses + ", phones=" + this.phones + ")";
    }
}
