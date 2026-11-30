package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.media.mbp.usecase.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/c;", StringUtils.EMPTY, StringUtils.EMPTY, "externalNumber", "guestId", StringUtils.EMPTY, "bandPaired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "c", "Z", "a", "()Z", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeGetMagicBandPlusDetailsRequest {
    private final boolean bandPaired;

    @NotNull
    private final String externalNumber;

    @NotNull
    private final String guestId;

    public HawkeyeGetMagicBandPlusDetailsRequest(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "externalNumber");
        Intrinsics.checkNotNullParameter(str2, "guestId");
        this.externalNumber = str;
        this.guestId = str2;
        this.bandPaired = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getBandPaired() {
        return this.bandPaired;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExternalNumber() {
        return this.externalNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeGetMagicBandPlusDetailsRequest)) {
            return false;
        }
        HawkeyeGetMagicBandPlusDetailsRequest hawkeyeGetMagicBandPlusDetailsRequest = (HawkeyeGetMagicBandPlusDetailsRequest) other;
        return Intrinsics.areEqual(this.externalNumber, hawkeyeGetMagicBandPlusDetailsRequest.externalNumber) && Intrinsics.areEqual(this.guestId, hawkeyeGetMagicBandPlusDetailsRequest.guestId) && this.bandPaired == hawkeyeGetMagicBandPlusDetailsRequest.bandPaired;
    }

    public int hashCode() {
        return (((this.externalNumber.hashCode() * 31) + this.guestId.hashCode()) * 31) + Boolean.hashCode(this.bandPaired);
    }

    @NotNull
    public String toString() {
        return "HawkeyeGetMagicBandPlusDetailsRequest(externalNumber=" + this.externalNumber + ", guestId=" + this.guestId + ", bandPaired=" + this.bandPaired + ")";
    }
}
