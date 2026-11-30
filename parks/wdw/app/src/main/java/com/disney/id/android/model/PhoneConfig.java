package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006)"}, d2 = {"Lcom/disney/id/android/model/PhoneConfig;", C4Constants.LogDomain.DEFAULT, "required", C4Constants.LogDomain.DEFAULT, "number", "Lcom/disney/id/android/model/FieldConfig;", "extension", "internationalPrefix", "countryCode", "preferred", "verification", "type", "<init>", "(Ljava/lang/Boolean;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;)V", "getRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNumber", "()Lcom/disney/id/android/model/FieldConfig;", "getExtension", "getInternationalPrefix", "getCountryCode", "getPreferred", "getVerification", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Boolean;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;)Lcom/disney/id/android/model/PhoneConfig;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PhoneConfig {
    public static final int $stable = 0;

    @SerializedName("countryCode")
    @Nullable
    private final FieldConfig countryCode;

    @SerializedName("extension")
    @Nullable
    private final FieldConfig extension;

    @SerializedName("internationalPrefix")
    @Nullable
    private final FieldConfig internationalPrefix;

    @SerializedName("number")
    @Nullable
    private final FieldConfig number;

    @SerializedName("preferred")
    @Nullable
    private final FieldConfig preferred;

    @SerializedName("required")
    @Nullable
    private final Boolean required;

    @SerializedName("type")
    @Nullable
    private final FieldConfig type;

    @SerializedName("verification")
    @Nullable
    private final FieldConfig verification;

    public PhoneConfig(@Nullable Boolean bool, @Nullable FieldConfig fieldConfig, @Nullable FieldConfig fieldConfig2, @Nullable FieldConfig fieldConfig3, @Nullable FieldConfig fieldConfig4, @Nullable FieldConfig fieldConfig5, @Nullable FieldConfig fieldConfig6, @Nullable FieldConfig fieldConfig7) {
        this.required = bool;
        this.number = fieldConfig;
        this.extension = fieldConfig2;
        this.internationalPrefix = fieldConfig3;
        this.countryCode = fieldConfig4;
        this.preferred = fieldConfig5;
        this.verification = fieldConfig6;
        this.type = fieldConfig7;
    }

    public static /* synthetic */ PhoneConfig copy$default(PhoneConfig phoneConfig, Boolean bool, FieldConfig fieldConfig, FieldConfig fieldConfig2, FieldConfig fieldConfig3, FieldConfig fieldConfig4, FieldConfig fieldConfig5, FieldConfig fieldConfig6, FieldConfig fieldConfig7, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = phoneConfig.required;
        }
        if ((i & 2) != 0) {
            fieldConfig = phoneConfig.number;
        }
        if ((i & 4) != 0) {
            fieldConfig2 = phoneConfig.extension;
        }
        if ((i & 8) != 0) {
            fieldConfig3 = phoneConfig.internationalPrefix;
        }
        if ((i & 16) != 0) {
            fieldConfig4 = phoneConfig.countryCode;
        }
        if ((i & 32) != 0) {
            fieldConfig5 = phoneConfig.preferred;
        }
        if ((i & 64) != 0) {
            fieldConfig6 = phoneConfig.verification;
        }
        if ((i & 128) != 0) {
            fieldConfig7 = phoneConfig.type;
        }
        FieldConfig fieldConfig8 = fieldConfig6;
        FieldConfig fieldConfig9 = fieldConfig7;
        FieldConfig fieldConfig10 = fieldConfig4;
        FieldConfig fieldConfig11 = fieldConfig5;
        return phoneConfig.copy(bool, fieldConfig, fieldConfig2, fieldConfig3, fieldConfig10, fieldConfig11, fieldConfig8, fieldConfig9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FieldConfig getNumber() {
        return this.number;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FieldConfig getExtension() {
        return this.extension;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FieldConfig getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FieldConfig getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FieldConfig getPreferred() {
        return this.preferred;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FieldConfig getVerification() {
        return this.verification;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FieldConfig getType() {
        return this.type;
    }

    @NotNull
    public final PhoneConfig copy(@Nullable Boolean required, @Nullable FieldConfig number, @Nullable FieldConfig extension, @Nullable FieldConfig internationalPrefix, @Nullable FieldConfig countryCode, @Nullable FieldConfig preferred, @Nullable FieldConfig verification, @Nullable FieldConfig type) {
        return new PhoneConfig(required, number, extension, internationalPrefix, countryCode, preferred, verification, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneConfig)) {
            return false;
        }
        PhoneConfig phoneConfig = (PhoneConfig) other;
        return Intrinsics.areEqual(this.required, phoneConfig.required) && Intrinsics.areEqual(this.number, phoneConfig.number) && Intrinsics.areEqual(this.extension, phoneConfig.extension) && Intrinsics.areEqual(this.internationalPrefix, phoneConfig.internationalPrefix) && Intrinsics.areEqual(this.countryCode, phoneConfig.countryCode) && Intrinsics.areEqual(this.preferred, phoneConfig.preferred) && Intrinsics.areEqual(this.verification, phoneConfig.verification) && Intrinsics.areEqual(this.type, phoneConfig.type);
    }

    @Nullable
    public final FieldConfig getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final FieldConfig getExtension() {
        return this.extension;
    }

    @Nullable
    public final FieldConfig getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @Nullable
    public final FieldConfig getNumber() {
        return this.number;
    }

    @Nullable
    public final FieldConfig getPreferred() {
        return this.preferred;
    }

    @Nullable
    public final Boolean getRequired() {
        return this.required;
    }

    @Nullable
    public final FieldConfig getType() {
        return this.type;
    }

    @Nullable
    public final FieldConfig getVerification() {
        return this.verification;
    }

    public int hashCode() {
        Boolean bool = this.required;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        FieldConfig fieldConfig = this.number;
        int iHashCode2 = (iHashCode + (fieldConfig == null ? 0 : fieldConfig.hashCode())) * 31;
        FieldConfig fieldConfig2 = this.extension;
        int iHashCode3 = (iHashCode2 + (fieldConfig2 == null ? 0 : fieldConfig2.hashCode())) * 31;
        FieldConfig fieldConfig3 = this.internationalPrefix;
        int iHashCode4 = (iHashCode3 + (fieldConfig3 == null ? 0 : fieldConfig3.hashCode())) * 31;
        FieldConfig fieldConfig4 = this.countryCode;
        int iHashCode5 = (iHashCode4 + (fieldConfig4 == null ? 0 : fieldConfig4.hashCode())) * 31;
        FieldConfig fieldConfig5 = this.preferred;
        int iHashCode6 = (iHashCode5 + (fieldConfig5 == null ? 0 : fieldConfig5.hashCode())) * 31;
        FieldConfig fieldConfig6 = this.verification;
        int iHashCode7 = (iHashCode6 + (fieldConfig6 == null ? 0 : fieldConfig6.hashCode())) * 31;
        FieldConfig fieldConfig7 = this.type;
        return iHashCode7 + (fieldConfig7 != null ? fieldConfig7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhoneConfig(required=" + this.required + ", number=" + this.number + ", extension=" + this.extension + ", internationalPrefix=" + this.internationalPrefix + ", countryCode=" + this.countryCode + ", preferred=" + this.preferred + ", verification=" + this.verification + ", type=" + this.type + ")";
    }
}
