package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/data/model/AnalyticsKeys;", C4Constants.LogDomain.DEFAULT, "storeType", C4Constants.LogDomain.DEFAULT, "storeName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStoreType", "()Ljava/lang/String;", "getStoreName", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AnalyticsKeys {
    public static final int $stable = 0;
    private final String storeName;
    private final String storeType;

    public AnalyticsKeys(String str, String str2) {
        this.storeType = str;
        this.storeName = str2;
    }

    public static /* synthetic */ AnalyticsKeys copy$default(AnalyticsKeys analyticsKeys, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = analyticsKeys.storeType;
        }
        if ((i & 2) != 0) {
            str2 = analyticsKeys.storeName;
        }
        return analyticsKeys.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStoreType() {
        return this.storeType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreName() {
        return this.storeName;
    }

    public final AnalyticsKeys copy(String storeType, String storeName) {
        return new AnalyticsKeys(storeType, storeName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsKeys)) {
            return false;
        }
        AnalyticsKeys analyticsKeys = (AnalyticsKeys) other;
        return Intrinsics.areEqual(this.storeType, analyticsKeys.storeType) && Intrinsics.areEqual(this.storeName, analyticsKeys.storeName);
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public final String getStoreType() {
        return this.storeType;
    }

    public int hashCode() {
        String str = this.storeType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.storeName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AnalyticsKeys(storeType=" + this.storeType + ", storeName=" + this.storeName + ")";
    }
}
