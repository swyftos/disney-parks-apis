package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfEncodeEvents.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/ore_self_encode_plugin/domain/EncodingStatusData;", "", "manufactureUid", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getManufactureUid", "()Ljava/lang/String;", "getStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ore_self_encode_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class EncodingStatusData {
    private final String manufactureUid;
    private final String status;

    public static /* synthetic */ EncodingStatusData copy$default(EncodingStatusData encodingStatusData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = encodingStatusData.manufactureUid;
        }
        if ((i & 2) != 0) {
            str2 = encodingStatusData.status;
        }
        return encodingStatusData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getManufactureUid() {
        return this.manufactureUid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final EncodingStatusData copy(String manufactureUid, String status) {
        Intrinsics.checkNotNullParameter(manufactureUid, "manufactureUid");
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        return new EncodingStatusData(manufactureUid, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncodingStatusData)) {
            return false;
        }
        EncodingStatusData encodingStatusData = (EncodingStatusData) other;
        return Intrinsics.areEqual(this.manufactureUid, encodingStatusData.manufactureUid) && Intrinsics.areEqual(this.status, encodingStatusData.status);
    }

    public int hashCode() {
        return (this.manufactureUid.hashCode() * 31) + this.status.hashCode();
    }

    public String toString() {
        return "EncodingStatusData(manufactureUid=" + this.manufactureUid + ", status=" + this.status + ")";
    }

    public EncodingStatusData(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "manufactureUid");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        this.manufactureUid = str;
        this.status = str2;
    }

    public final String getManufactureUid() {
        return this.manufactureUid;
    }

    public final String getStatus() {
        return this.status;
    }
}
