package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;", "", "diversifiedKey", "", "rfidData", "(Ljava/lang/String;Ljava/lang/String;)V", "getDiversifiedKey", "()Ljava/lang/String;", "getRfidData", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TrackInfo {
    private final String diversifiedKey;
    private final String rfidData;

    /* JADX WARN: Illegal instructions before constructor call */
    public TrackInfo() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ TrackInfo copy$default(TrackInfo trackInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trackInfo.diversifiedKey;
        }
        if ((i & 2) != 0) {
            str2 = trackInfo.rfidData;
        }
        return trackInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDiversifiedKey() {
        return this.diversifiedKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRfidData() {
        return this.rfidData;
    }

    public final TrackInfo copy(String diversifiedKey, String rfidData) {
        return new TrackInfo(diversifiedKey, rfidData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackInfo)) {
            return false;
        }
        TrackInfo trackInfo = (TrackInfo) other;
        return Intrinsics.areEqual(this.diversifiedKey, trackInfo.diversifiedKey) && Intrinsics.areEqual(this.rfidData, trackInfo.rfidData);
    }

    public int hashCode() {
        String str = this.diversifiedKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rfidData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TrackInfo(diversifiedKey=" + this.diversifiedKey + ", rfidData=" + this.rfidData + ")";
    }

    public TrackInfo(String str, String str2) {
        this.diversifiedKey = str;
        this.rfidData = str2;
    }

    public /* synthetic */ TrackInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getDiversifiedKey() {
        return this.diversifiedKey;
    }

    public final String getRfidData() {
        return this.rfidData;
    }
}
