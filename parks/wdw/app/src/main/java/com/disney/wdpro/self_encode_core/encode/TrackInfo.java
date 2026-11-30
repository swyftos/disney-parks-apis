package com.disney.wdpro.self_encode_core.encode;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.l, reason: from toString */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/l;", "", "", "diversifiedKey", "rfidData", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TrackInfo {

    @Nullable
    private final String diversifiedKey;

    @Nullable
    private final String rfidData;

    /* JADX WARN: Illegal instructions before constructor call */
    public TrackInfo() {
        String str = null;
        this(str, str, 3, str);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDiversifiedKey() {
        return this.diversifiedKey;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRfidData() {
        return this.rfidData;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "TrackInfo(diversifiedKey=" + this.diversifiedKey + ", rfidData=" + this.rfidData + ")";
    }

    public TrackInfo(@Nullable String str, @Nullable String str2) {
        this.diversifiedKey = str;
        this.rfidData = str2;
    }

    public /* synthetic */ TrackInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
