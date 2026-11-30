package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Profile;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0081\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/disney/id/android/model/UpdateFieldsConfig;", C4Constants.LogDomain.DEFAULT, "firstName", "Lcom/disney/id/android/model/FieldConfig;", "gender", "lastName", "middleName", "prefix", "suffix", "languagePreference", "pronunciationName", Profile.ADDRESSES, "Lcom/disney/id/android/model/AddressesFieldConfig;", Profile.PHONES, "Lcom/disney/id/android/model/PhonesFieldConfig;", "<init>", "(Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/AddressesFieldConfig;Lcom/disney/id/android/model/PhonesFieldConfig;)V", "getFirstName", "()Lcom/disney/id/android/model/FieldConfig;", "getGender", "getLastName", "getMiddleName", "getPrefix", "getSuffix", "getLanguagePreference", "getPronunciationName", "getAddresses", "()Lcom/disney/id/android/model/AddressesFieldConfig;", "getPhones", "()Lcom/disney/id/android/model/PhonesFieldConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UpdateFieldsConfig {
    public static final int $stable = 8;

    @SerializedName(Profile.ADDRESSES)
    @Nullable
    private final AddressesFieldConfig addresses;

    @SerializedName("firstName")
    @Nullable
    private final FieldConfig firstName;

    @SerializedName("gender")
    @Nullable
    private final FieldConfig gender;

    @SerializedName("languagePreference")
    @Nullable
    private final FieldConfig languagePreference;

    @SerializedName("lastName")
    @Nullable
    private final FieldConfig lastName;

    @SerializedName("middleName")
    @Nullable
    private final FieldConfig middleName;

    @SerializedName(Profile.PHONES)
    @Nullable
    private final PhonesFieldConfig phones;

    @SerializedName("prefix")
    @Nullable
    private final FieldConfig prefix;

    @SerializedName("pronunciationName")
    @Nullable
    private final FieldConfig pronunciationName;

    @SerializedName("suffix")
    @Nullable
    private final FieldConfig suffix;

    public UpdateFieldsConfig(@Nullable FieldConfig fieldConfig, @Nullable FieldConfig fieldConfig2, @Nullable FieldConfig fieldConfig3, @Nullable FieldConfig fieldConfig4, @Nullable FieldConfig fieldConfig5, @Nullable FieldConfig fieldConfig6, @Nullable FieldConfig fieldConfig7, @Nullable FieldConfig fieldConfig8, @Nullable AddressesFieldConfig addressesFieldConfig, @Nullable PhonesFieldConfig phonesFieldConfig) {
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
        if ((i & 128) != 0) {
            fieldConfig8 = updateFieldsConfig.pronunciationName;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            addressesFieldConfig = updateFieldsConfig.addresses;
        }
        if ((i & 512) != 0) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FieldConfig getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PhonesFieldConfig getPhones() {
        return this.phones;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FieldConfig getGender() {
        return this.gender;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FieldConfig getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FieldConfig getMiddleName() {
        return this.middleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FieldConfig getPrefix() {
        return this.prefix;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FieldConfig getSuffix() {
        return this.suffix;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FieldConfig getLanguagePreference() {
        return this.languagePreference;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FieldConfig getPronunciationName() {
        return this.pronunciationName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AddressesFieldConfig getAddresses() {
        return this.addresses;
    }

    @NotNull
    public final UpdateFieldsConfig copy(@Nullable FieldConfig firstName, @Nullable FieldConfig gender, @Nullable FieldConfig lastName, @Nullable FieldConfig middleName, @Nullable FieldConfig prefix, @Nullable FieldConfig suffix, @Nullable FieldConfig languagePreference, @Nullable FieldConfig pronunciationName, @Nullable AddressesFieldConfig addresses, @Nullable PhonesFieldConfig phones) {
        return new UpdateFieldsConfig(firstName, gender, lastName, middleName, prefix, suffix, languagePreference, pronunciationName, addresses, phones);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateFieldsConfig)) {
            return false;
        }
        UpdateFieldsConfig updateFieldsConfig = (UpdateFieldsConfig) other;
        return Intrinsics.areEqual(this.firstName, updateFieldsConfig.firstName) && Intrinsics.areEqual(this.gender, updateFieldsConfig.gender) && Intrinsics.areEqual(this.lastName, updateFieldsConfig.lastName) && Intrinsics.areEqual(this.middleName, updateFieldsConfig.middleName) && Intrinsics.areEqual(this.prefix, updateFieldsConfig.prefix) && Intrinsics.areEqual(this.suffix, updateFieldsConfig.suffix) && Intrinsics.areEqual(this.languagePreference, updateFieldsConfig.languagePreference) && Intrinsics.areEqual(this.pronunciationName, updateFieldsConfig.pronunciationName) && Intrinsics.areEqual(this.addresses, updateFieldsConfig.addresses) && Intrinsics.areEqual(this.phones, updateFieldsConfig.phones);
    }

    @Nullable
    public final AddressesFieldConfig getAddresses() {
        return this.addresses;
    }

    @Nullable
    public final FieldConfig getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final FieldConfig getGender() {
        return this.gender;
    }

    @Nullable
    public final FieldConfig getLanguagePreference() {
        return this.languagePreference;
    }

    @Nullable
    public final FieldConfig getLastName() {
        return this.lastName;
    }

    @Nullable
    public final FieldConfig getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final PhonesFieldConfig getPhones() {
        return this.phones;
    }

    @Nullable
    public final FieldConfig getPrefix() {
        return this.prefix;
    }

    @Nullable
    public final FieldConfig getPronunciationName() {
        return this.pronunciationName;
    }

    @Nullable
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

    @NotNull
    public String toString() {
        return "UpdateFieldsConfig(firstName=" + this.firstName + ", gender=" + this.gender + ", lastName=" + this.lastName + ", middleName=" + this.middleName + ", prefix=" + this.prefix + ", suffix=" + this.suffix + ", languagePreference=" + this.languagePreference + ", pronunciationName=" + this.pronunciationName + ", addresses=" + this.addresses + ", phones=" + this.phones + ")";
    }
}
