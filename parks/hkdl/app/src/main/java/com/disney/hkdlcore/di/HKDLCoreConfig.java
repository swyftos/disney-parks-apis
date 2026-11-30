package com.disney.hkdlcore.di;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JW\u0010\u001a\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLCoreConfig;", C4Constants.LogDomain.DEFAULT, "localizations", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "generalLocalizations", "storePropertyUrl", "storeLocalizations", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;)V", "getLocalizations", "()Ljava/util/Map;", "setLocalizations", "(Ljava/util/Map;)V", "getGeneralLocalizations", "setGeneralLocalizations", "getStorePropertyUrl", "()Ljava/lang/String;", "setStorePropertyUrl", "(Ljava/lang/String;)V", "getStoreLocalizations", "setStoreLocalizations", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HKDLCoreConfig {
    public static final int $stable = 8;
    private Map<String, String> generalLocalizations;
    private Map<String, String> localizations;
    private Map<String, String> storeLocalizations;
    private String storePropertyUrl;

    public HKDLCoreConfig() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HKDLCoreConfig copy$default(HKDLCoreConfig hKDLCoreConfig, Map map, Map map2, String str, Map map3, int i, Object obj) {
        if ((i & 1) != 0) {
            map = hKDLCoreConfig.localizations;
        }
        if ((i & 2) != 0) {
            map2 = hKDLCoreConfig.generalLocalizations;
        }
        if ((i & 4) != 0) {
            str = hKDLCoreConfig.storePropertyUrl;
        }
        if ((i & 8) != 0) {
            map3 = hKDLCoreConfig.storeLocalizations;
        }
        return hKDLCoreConfig.copy(map, map2, str, map3);
    }

    public final Map<String, String> component1() {
        return this.localizations;
    }

    public final Map<String, String> component2() {
        return this.generalLocalizations;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStorePropertyUrl() {
        return this.storePropertyUrl;
    }

    public final Map<String, String> component4() {
        return this.storeLocalizations;
    }

    public final HKDLCoreConfig copy(Map<String, String> localizations, Map<String, String> generalLocalizations, String storePropertyUrl, Map<String, String> storeLocalizations) {
        Intrinsics.checkNotNullParameter(localizations, "localizations");
        Intrinsics.checkNotNullParameter(generalLocalizations, "generalLocalizations");
        Intrinsics.checkNotNullParameter(storeLocalizations, "storeLocalizations");
        return new HKDLCoreConfig(localizations, generalLocalizations, storePropertyUrl, storeLocalizations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HKDLCoreConfig)) {
            return false;
        }
        HKDLCoreConfig hKDLCoreConfig = (HKDLCoreConfig) other;
        return Intrinsics.areEqual(this.localizations, hKDLCoreConfig.localizations) && Intrinsics.areEqual(this.generalLocalizations, hKDLCoreConfig.generalLocalizations) && Intrinsics.areEqual(this.storePropertyUrl, hKDLCoreConfig.storePropertyUrl) && Intrinsics.areEqual(this.storeLocalizations, hKDLCoreConfig.storeLocalizations);
    }

    public final Map<String, String> getGeneralLocalizations() {
        return this.generalLocalizations;
    }

    public final Map<String, String> getLocalizations() {
        return this.localizations;
    }

    public final Map<String, String> getStoreLocalizations() {
        return this.storeLocalizations;
    }

    public final String getStorePropertyUrl() {
        return this.storePropertyUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.localizations.hashCode() * 31) + this.generalLocalizations.hashCode()) * 31;
        String str = this.storePropertyUrl;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.storeLocalizations.hashCode();
    }

    public final void setGeneralLocalizations(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.generalLocalizations = map;
    }

    public final void setLocalizations(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.localizations = map;
    }

    public final void setStoreLocalizations(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.storeLocalizations = map;
    }

    public final void setStorePropertyUrl(String str) {
        this.storePropertyUrl = str;
    }

    public String toString() {
        return "HKDLCoreConfig(localizations=" + this.localizations + ", generalLocalizations=" + this.generalLocalizations + ", storePropertyUrl=" + this.storePropertyUrl + ", storeLocalizations=" + this.storeLocalizations + ")";
    }

    public HKDLCoreConfig(Map<String, String> map, Map<String, String> map2, String str, Map<String, String> map3) {
        Intrinsics.checkNotNullParameter(map, "localizations");
        Intrinsics.checkNotNullParameter(map2, "generalLocalizations");
        Intrinsics.checkNotNullParameter(map3, "storeLocalizations");
        this.localizations = map;
        this.generalLocalizations = map2;
        this.storePropertyUrl = str;
        this.storeLocalizations = map3;
    }

    public /* synthetic */ HKDLCoreConfig(Map map, Map map2, String str, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : map, (i & 2) != 0 ? new LinkedHashMap() : map2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? new LinkedHashMap() : map3);
    }
}
