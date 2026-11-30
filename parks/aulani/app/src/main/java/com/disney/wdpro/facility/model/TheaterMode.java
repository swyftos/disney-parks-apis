package com.disney.wdpro.facility.model;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TheaterMode.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facility/model/TheaterMode;", "Ljava/io/Serializable;", "activationTimeInMs", "", "(I)V", "getActivationTimeInMs", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TheaterMode implements Serializable {
    private final int activationTimeInMs;

    public TheaterMode() {
        this(0, 1, null);
    }

    public static /* synthetic */ TheaterMode copy$default(TheaterMode theaterMode, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = theaterMode.activationTimeInMs;
        }
        return theaterMode.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getActivationTimeInMs() {
        return this.activationTimeInMs;
    }

    public final TheaterMode copy(@JsonProperty("activationTimeInMs") int activationTimeInMs) {
        return new TheaterMode(activationTimeInMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TheaterMode) && this.activationTimeInMs == ((TheaterMode) other).activationTimeInMs;
    }

    public int hashCode() {
        return Integer.hashCode(this.activationTimeInMs);
    }

    public String toString() {
        return "TheaterMode(activationTimeInMs=" + this.activationTimeInMs + ')';
    }

    public TheaterMode(@JsonProperty("activationTimeInMs") int i) {
        this.activationTimeInMs = i;
    }

    public /* synthetic */ TheaterMode(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public final int getActivationTimeInMs() {
        return this.activationTimeInMs;
    }
}
