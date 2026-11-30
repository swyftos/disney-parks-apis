package com.disney.wdpro.facility.flex;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitTimeDTO.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facility/flex/WaitTimeDTO;", "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "minWait", "Lcom/disney/wdpro/facility/flex/TextDTO;", "waitNumber", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getBackgroundColor", "()Ljava/lang/String;", "getMinWait", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getWaitNumber", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class WaitTimeDTO {
    private final String backgroundColor;
    private final TextDTO minWait;
    private final TextDTO waitNumber;

    public static /* synthetic */ WaitTimeDTO copy$default(WaitTimeDTO waitTimeDTO, String str, TextDTO textDTO, TextDTO textDTO2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = waitTimeDTO.backgroundColor;
        }
        if ((i & 2) != 0) {
            textDTO = waitTimeDTO.minWait;
        }
        if ((i & 4) != 0) {
            textDTO2 = waitTimeDTO.waitNumber;
        }
        return waitTimeDTO.copy(str, textDTO, textDTO2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextDTO getMinWait() {
        return this.minWait;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextDTO getWaitNumber() {
        return this.waitNumber;
    }

    public final WaitTimeDTO copy(@JsonProperty(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR) @ColorDeserialize String backgroundColor, @JsonProperty("minWait") TextDTO minWait, @JsonProperty("waitNumber") TextDTO waitNumber) {
        return new WaitTimeDTO(backgroundColor, minWait, waitNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitTimeDTO)) {
            return false;
        }
        WaitTimeDTO waitTimeDTO = (WaitTimeDTO) other;
        return Intrinsics.areEqual(this.backgroundColor, waitTimeDTO.backgroundColor) && Intrinsics.areEqual(this.minWait, waitTimeDTO.minWait) && Intrinsics.areEqual(this.waitNumber, waitTimeDTO.waitNumber);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextDTO textDTO = this.minWait;
        int iHashCode2 = (iHashCode + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        TextDTO textDTO2 = this.waitNumber;
        return iHashCode2 + (textDTO2 != null ? textDTO2.hashCode() : 0);
    }

    public String toString() {
        return "WaitTimeDTO(backgroundColor=" + this.backgroundColor + ", minWait=" + this.minWait + ", waitNumber=" + this.waitNumber + ')';
    }

    public WaitTimeDTO(@JsonProperty(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR) @ColorDeserialize String str, @JsonProperty("minWait") TextDTO textDTO, @JsonProperty("waitNumber") TextDTO textDTO2) {
        this.backgroundColor = str;
        this.minWait = textDTO;
        this.waitNumber = textDTO2;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final TextDTO getMinWait() {
        return this.minWait;
    }

    public final TextDTO getWaitNumber() {
        return this.waitNumber;
    }
}
