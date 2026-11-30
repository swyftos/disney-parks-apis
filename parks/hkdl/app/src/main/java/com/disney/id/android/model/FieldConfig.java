package com.disney.id.android.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/model/FieldConfig;", "", "editable", "", "required", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getEditable", "()Ljava/lang/String;", "getRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/id/android/model/FieldConfig;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FieldConfig {
    public static final int $stable = 0;

    @SerializedName("editable")
    private final String editable;

    @SerializedName("required")
    private final Boolean required;

    public FieldConfig(String str, Boolean bool) {
        this.editable = str;
        this.required = bool;
    }

    public static /* synthetic */ FieldConfig copy$default(FieldConfig fieldConfig, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fieldConfig.editable;
        }
        if ((i & 2) != 0) {
            bool = fieldConfig.required;
        }
        return fieldConfig.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEditable() {
        return this.editable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    public final FieldConfig copy(String editable, Boolean required) {
        return new FieldConfig(editable, required);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FieldConfig)) {
            return false;
        }
        FieldConfig fieldConfig = (FieldConfig) other;
        return Intrinsics.areEqual(this.editable, fieldConfig.editable) && Intrinsics.areEqual(this.required, fieldConfig.required);
    }

    public final String getEditable() {
        return this.editable;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public int hashCode() {
        String str = this.editable;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.required;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "FieldConfig(editable=" + this.editable + ", required=" + this.required + ")";
    }
}
