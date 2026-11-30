package com.disney.hkdlprofile.profile.apimodels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlprofile/profile/apimodels/GetCollectablesResponse;", "", "collectableId", "", "createdDatetime", "updatedDatetime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCollectableId", "()Ljava/lang/String;", "getCreatedDatetime", "getUpdatedDatetime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetCollectablesResponse {
    private final String collectableId;
    private final String createdDatetime;
    private final String updatedDatetime;

    public GetCollectablesResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "collectableId");
        Intrinsics.checkNotNullParameter(str2, "createdDatetime");
        Intrinsics.checkNotNullParameter(str3, "updatedDatetime");
        this.collectableId = str;
        this.createdDatetime = str2;
        this.updatedDatetime = str3;
    }

    public static /* synthetic */ GetCollectablesResponse copy$default(GetCollectablesResponse getCollectablesResponse, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getCollectablesResponse.collectableId;
        }
        if ((i & 2) != 0) {
            str2 = getCollectablesResponse.createdDatetime;
        }
        if ((i & 4) != 0) {
            str3 = getCollectablesResponse.updatedDatetime;
        }
        return getCollectablesResponse.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCollectableId() {
        return this.collectableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreatedDatetime() {
        return this.createdDatetime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUpdatedDatetime() {
        return this.updatedDatetime;
    }

    public final GetCollectablesResponse copy(String collectableId, String createdDatetime, String updatedDatetime) {
        Intrinsics.checkNotNullParameter(collectableId, "collectableId");
        Intrinsics.checkNotNullParameter(createdDatetime, "createdDatetime");
        Intrinsics.checkNotNullParameter(updatedDatetime, "updatedDatetime");
        return new GetCollectablesResponse(collectableId, createdDatetime, updatedDatetime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetCollectablesResponse)) {
            return false;
        }
        GetCollectablesResponse getCollectablesResponse = (GetCollectablesResponse) other;
        return Intrinsics.areEqual(this.collectableId, getCollectablesResponse.collectableId) && Intrinsics.areEqual(this.createdDatetime, getCollectablesResponse.createdDatetime) && Intrinsics.areEqual(this.updatedDatetime, getCollectablesResponse.updatedDatetime);
    }

    public final String getCollectableId() {
        return this.collectableId;
    }

    public final String getCreatedDatetime() {
        return this.createdDatetime;
    }

    public final String getUpdatedDatetime() {
        return this.updatedDatetime;
    }

    public int hashCode() {
        return (((this.collectableId.hashCode() * 31) + this.createdDatetime.hashCode()) * 31) + this.updatedDatetime.hashCode();
    }

    public String toString() {
        return "GetCollectablesResponse(collectableId=" + this.collectableId + ", createdDatetime=" + this.createdDatetime + ", updatedDatetime=" + this.updatedDatetime + ")";
    }
}
