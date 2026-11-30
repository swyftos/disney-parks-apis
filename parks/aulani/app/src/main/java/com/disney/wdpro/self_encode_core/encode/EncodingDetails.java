package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncodingDetails.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/EncodingDetails;", "", "encodingMessage", "", "encodingStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "getEncodingMessage", "()Ljava/lang/String;", "getEncodingStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class EncodingDetails {
    private final String encodingMessage;
    private final String encodingStatus;

    public static /* synthetic */ EncodingDetails copy$default(EncodingDetails encodingDetails, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = encodingDetails.encodingMessage;
        }
        if ((i & 2) != 0) {
            str2 = encodingDetails.encodingStatus;
        }
        return encodingDetails.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncodingMessage() {
        return this.encodingMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncodingStatus() {
        return this.encodingStatus;
    }

    public final EncodingDetails copy(String encodingMessage, String encodingStatus) {
        Intrinsics.checkNotNullParameter(encodingMessage, "encodingMessage");
        Intrinsics.checkNotNullParameter(encodingStatus, "encodingStatus");
        return new EncodingDetails(encodingMessage, encodingStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncodingDetails)) {
            return false;
        }
        EncodingDetails encodingDetails = (EncodingDetails) other;
        return Intrinsics.areEqual(this.encodingMessage, encodingDetails.encodingMessage) && Intrinsics.areEqual(this.encodingStatus, encodingDetails.encodingStatus);
    }

    public int hashCode() {
        return (this.encodingMessage.hashCode() * 31) + this.encodingStatus.hashCode();
    }

    public String toString() {
        return "EncodingDetails(encodingMessage=" + this.encodingMessage + ", encodingStatus=" + this.encodingStatus + ")";
    }

    public EncodingDetails(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "encodingMessage");
        Intrinsics.checkNotNullParameter(str2, "encodingStatus");
        this.encodingMessage = str;
        this.encodingStatus = str2;
    }

    public final String getEncodingMessage() {
        return this.encodingMessage;
    }

    public final String getEncodingStatus() {
        return this.encodingStatus;
    }
}
