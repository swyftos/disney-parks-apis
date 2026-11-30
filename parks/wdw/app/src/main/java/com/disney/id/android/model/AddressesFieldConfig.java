package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/model/AddressesFieldConfig;", C4Constants.LogDomain.DEFAULT, "editable", C4Constants.LogDomain.DEFAULT, "required", C4Constants.LogDomain.DEFAULT, "type", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/AddressConfig;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "getEditable", "()Ljava/lang/String;", "getRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)Lcom/disney/id/android/model/AddressesFieldConfig;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AddressesFieldConfig {
    public static final int $stable = 8;

    @SerializedName("editable")
    @Nullable
    private final String editable;

    @SerializedName("required")
    @Nullable
    private final Boolean required;

    @SerializedName("type")
    @Nullable
    private final Map<String, AddressConfig> type;

    public AddressesFieldConfig(@Nullable String str, @Nullable Boolean bool, @Nullable Map<String, AddressConfig> map) {
        this.editable = str;
        this.required = bool;
        this.type = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressesFieldConfig copy$default(AddressesFieldConfig addressesFieldConfig, String str, Boolean bool, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addressesFieldConfig.editable;
        }
        if ((i & 2) != 0) {
            bool = addressesFieldConfig.required;
        }
        if ((i & 4) != 0) {
            map = addressesFieldConfig.type;
        }
        return addressesFieldConfig.copy(str, bool, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEditable() {
        return this.editable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    @Nullable
    public final Map<String, AddressConfig> component3() {
        return this.type;
    }

    @NotNull
    public final AddressesFieldConfig copy(@Nullable String editable, @Nullable Boolean required, @Nullable Map<String, AddressConfig> type) {
        return new AddressesFieldConfig(editable, required, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressesFieldConfig)) {
            return false;
        }
        AddressesFieldConfig addressesFieldConfig = (AddressesFieldConfig) other;
        return Intrinsics.areEqual(this.editable, addressesFieldConfig.editable) && Intrinsics.areEqual(this.required, addressesFieldConfig.required) && Intrinsics.areEqual(this.type, addressesFieldConfig.type);
    }

    @Nullable
    public final String getEditable() {
        return this.editable;
    }

    @Nullable
    public final Boolean getRequired() {
        return this.required;
    }

    @Nullable
    public final Map<String, AddressConfig> getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.editable;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.required;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, AddressConfig> map = this.type;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AddressesFieldConfig(editable=" + this.editable + ", required=" + this.required + ", type=" + this.type + ")";
    }
}
