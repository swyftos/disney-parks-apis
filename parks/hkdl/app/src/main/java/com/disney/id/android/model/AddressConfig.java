package com.disney.id.android.model;

import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006,"}, d2 = {"Lcom/disney/id/android/model/AddressConfig;", "", "required", "", "line1", "Lcom/disney/id/android/model/FieldConfig;", "line2", "line3", "city", "stateProvince", "postalCode", "country", "preferred", "<init>", "(Ljava/lang/Boolean;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;)V", "getRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLine1", "()Lcom/disney/id/android/model/FieldConfig;", "getLine2", "getLine3", "getCity", "getStateProvince", "getPostalCode", "getCountry", "getPreferred", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;Lcom/disney/id/android/model/FieldConfig;)Lcom/disney/id/android/model/AddressConfig;", "equals", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AddressConfig {
    public static final int $stable = 0;

    @SerializedName("city")
    private final FieldConfig city;

    @SerializedName("country")
    private final FieldConfig country;

    @SerializedName("line1")
    private final FieldConfig line1;

    @SerializedName("line2")
    private final FieldConfig line2;

    @SerializedName("line3")
    private final FieldConfig line3;

    @SerializedName("postalCode")
    private final FieldConfig postalCode;

    @SerializedName("preferred")
    private final FieldConfig preferred;

    @SerializedName("required")
    private final Boolean required;

    @SerializedName("stateProvince")
    private final FieldConfig stateProvince;

    public AddressConfig(Boolean bool, FieldConfig fieldConfig, FieldConfig fieldConfig2, FieldConfig fieldConfig3, FieldConfig fieldConfig4, FieldConfig fieldConfig5, FieldConfig fieldConfig6, FieldConfig fieldConfig7, FieldConfig fieldConfig8) {
        this.required = bool;
        this.line1 = fieldConfig;
        this.line2 = fieldConfig2;
        this.line3 = fieldConfig3;
        this.city = fieldConfig4;
        this.stateProvince = fieldConfig5;
        this.postalCode = fieldConfig6;
        this.country = fieldConfig7;
        this.preferred = fieldConfig8;
    }

    public static /* synthetic */ AddressConfig copy$default(AddressConfig addressConfig, Boolean bool, FieldConfig fieldConfig, FieldConfig fieldConfig2, FieldConfig fieldConfig3, FieldConfig fieldConfig4, FieldConfig fieldConfig5, FieldConfig fieldConfig6, FieldConfig fieldConfig7, FieldConfig fieldConfig8, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = addressConfig.required;
        }
        if ((i & 2) != 0) {
            fieldConfig = addressConfig.line1;
        }
        if ((i & 4) != 0) {
            fieldConfig2 = addressConfig.line2;
        }
        if ((i & 8) != 0) {
            fieldConfig3 = addressConfig.line3;
        }
        if ((i & 16) != 0) {
            fieldConfig4 = addressConfig.city;
        }
        if ((i & 32) != 0) {
            fieldConfig5 = addressConfig.stateProvince;
        }
        if ((i & 64) != 0) {
            fieldConfig6 = addressConfig.postalCode;
        }
        if ((i & Barcode.ITF) != 0) {
            fieldConfig7 = addressConfig.country;
        }
        if ((i & 256) != 0) {
            fieldConfig8 = addressConfig.preferred;
        }
        FieldConfig fieldConfig9 = fieldConfig7;
        FieldConfig fieldConfig10 = fieldConfig8;
        FieldConfig fieldConfig11 = fieldConfig5;
        FieldConfig fieldConfig12 = fieldConfig6;
        FieldConfig fieldConfig13 = fieldConfig4;
        FieldConfig fieldConfig14 = fieldConfig2;
        return addressConfig.copy(bool, fieldConfig, fieldConfig14, fieldConfig3, fieldConfig13, fieldConfig11, fieldConfig12, fieldConfig9, fieldConfig10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FieldConfig getLine1() {
        return this.line1;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FieldConfig getLine2() {
        return this.line2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FieldConfig getLine3() {
        return this.line3;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FieldConfig getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FieldConfig getStateProvince() {
        return this.stateProvince;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FieldConfig getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FieldConfig getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final FieldConfig getPreferred() {
        return this.preferred;
    }

    public final AddressConfig copy(Boolean required, FieldConfig line1, FieldConfig line2, FieldConfig line3, FieldConfig city, FieldConfig stateProvince, FieldConfig postalCode, FieldConfig country, FieldConfig preferred) {
        return new AddressConfig(required, line1, line2, line3, city, stateProvince, postalCode, country, preferred);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressConfig)) {
            return false;
        }
        AddressConfig addressConfig = (AddressConfig) other;
        return Intrinsics.areEqual(this.required, addressConfig.required) && Intrinsics.areEqual(this.line1, addressConfig.line1) && Intrinsics.areEqual(this.line2, addressConfig.line2) && Intrinsics.areEqual(this.line3, addressConfig.line3) && Intrinsics.areEqual(this.city, addressConfig.city) && Intrinsics.areEqual(this.stateProvince, addressConfig.stateProvince) && Intrinsics.areEqual(this.postalCode, addressConfig.postalCode) && Intrinsics.areEqual(this.country, addressConfig.country) && Intrinsics.areEqual(this.preferred, addressConfig.preferred);
    }

    public final FieldConfig getCity() {
        return this.city;
    }

    public final FieldConfig getCountry() {
        return this.country;
    }

    public final FieldConfig getLine1() {
        return this.line1;
    }

    public final FieldConfig getLine2() {
        return this.line2;
    }

    public final FieldConfig getLine3() {
        return this.line3;
    }

    public final FieldConfig getPostalCode() {
        return this.postalCode;
    }

    public final FieldConfig getPreferred() {
        return this.preferred;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public final FieldConfig getStateProvince() {
        return this.stateProvince;
    }

    public int hashCode() {
        Boolean bool = this.required;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        FieldConfig fieldConfig = this.line1;
        int iHashCode2 = (iHashCode + (fieldConfig == null ? 0 : fieldConfig.hashCode())) * 31;
        FieldConfig fieldConfig2 = this.line2;
        int iHashCode3 = (iHashCode2 + (fieldConfig2 == null ? 0 : fieldConfig2.hashCode())) * 31;
        FieldConfig fieldConfig3 = this.line3;
        int iHashCode4 = (iHashCode3 + (fieldConfig3 == null ? 0 : fieldConfig3.hashCode())) * 31;
        FieldConfig fieldConfig4 = this.city;
        int iHashCode5 = (iHashCode4 + (fieldConfig4 == null ? 0 : fieldConfig4.hashCode())) * 31;
        FieldConfig fieldConfig5 = this.stateProvince;
        int iHashCode6 = (iHashCode5 + (fieldConfig5 == null ? 0 : fieldConfig5.hashCode())) * 31;
        FieldConfig fieldConfig6 = this.postalCode;
        int iHashCode7 = (iHashCode6 + (fieldConfig6 == null ? 0 : fieldConfig6.hashCode())) * 31;
        FieldConfig fieldConfig7 = this.country;
        int iHashCode8 = (iHashCode7 + (fieldConfig7 == null ? 0 : fieldConfig7.hashCode())) * 31;
        FieldConfig fieldConfig8 = this.preferred;
        return iHashCode8 + (fieldConfig8 != null ? fieldConfig8.hashCode() : 0);
    }

    public String toString() {
        return "AddressConfig(required=" + this.required + ", line1=" + this.line1 + ", line2=" + this.line2 + ", line3=" + this.line3 + ", city=" + this.city + ", stateProvince=" + this.stateProvince + ", postalCode=" + this.postalCode + ", country=" + this.country + ", preferred=" + this.preferred + ")";
    }
}
