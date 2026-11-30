package com.disney.hkdlcore.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/models/responses/AreaCode;", C4Constants.LogDomain.DEFAULT, "displayName", C4Constants.LogDomain.DEFAULT, "areaCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getAreaCode", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AreaCode {
    public static final int $stable = 0;
    private final String areaCode;
    private final String displayName;

    public AreaCode(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "displayName");
        Intrinsics.checkNotNullParameter(str2, "areaCode");
        this.displayName = str;
        this.areaCode = str2;
    }

    public static /* synthetic */ AreaCode copy$default(AreaCode areaCode, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = areaCode.displayName;
        }
        if ((i & 2) != 0) {
            str2 = areaCode.areaCode;
        }
        return areaCode.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAreaCode() {
        return this.areaCode;
    }

    public final AreaCode copy(String displayName, String areaCode) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(areaCode, "areaCode");
        return new AreaCode(displayName, areaCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AreaCode)) {
            return false;
        }
        AreaCode areaCode = (AreaCode) other;
        return Intrinsics.areEqual(this.displayName, areaCode.displayName) && Intrinsics.areEqual(this.areaCode, areaCode.areaCode);
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public int hashCode() {
        return (this.displayName.hashCode() * 31) + this.areaCode.hashCode();
    }

    public String toString() {
        return "AreaCode(displayName=" + this.displayName + ", areaCode=" + this.areaCode + ")";
    }
}
