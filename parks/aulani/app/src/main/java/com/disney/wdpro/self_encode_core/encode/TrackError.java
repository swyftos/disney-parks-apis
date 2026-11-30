package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackError.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/TrackError;", "", "errMessage", "", NewRelicUtils.CODE_KEY, "", "(Ljava/lang/String;I)V", "getErrMessage", "()Ljava/lang/String;", "getErrorCode", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TrackError {
    private final String errMessage;
    private final int errorCode;

    public static /* synthetic */ TrackError copy$default(TrackError trackError, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = trackError.errMessage;
        }
        if ((i2 & 2) != 0) {
            i = trackError.errorCode;
        }
        return trackError.copy(str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrMessage() {
        return this.errMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    public final TrackError copy(String errMessage, int errorCode) {
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        return new TrackError(errMessage, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackError)) {
            return false;
        }
        TrackError trackError = (TrackError) other;
        return Intrinsics.areEqual(this.errMessage, trackError.errMessage) && this.errorCode == trackError.errorCode;
    }

    public int hashCode() {
        return (this.errMessage.hashCode() * 31) + Integer.hashCode(this.errorCode);
    }

    public String toString() {
        return "TrackError(errMessage=" + this.errMessage + ", errorCode=" + this.errorCode + ")";
    }

    public TrackError(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "errMessage");
        this.errMessage = str;
        this.errorCode = i;
    }

    public final String getErrMessage() {
        return this.errMessage;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}
