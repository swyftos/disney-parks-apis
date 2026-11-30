package com.disney.wdpro.facility.flex;

import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facility/flex/WaitTimeDTO;", "", "backgroundColor", "", "minWait", "Lcom/disney/wdpro/facility/flex/TextDTO;", "waitNumber", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getBackgroundColor", "()Ljava/lang/String;", "getMinWait", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getWaitNumber", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WaitTimeDTO {

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final TextDTO minWait;

    @Nullable
    private final TextDTO waitNumber;

    public WaitTimeDTO(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String str, @JsonProperty("minWait") @Nullable TextDTO textDTO, @JsonProperty("waitNumber") @Nullable TextDTO textDTO2) {
        this.backgroundColor = str;
        this.minWait = textDTO;
        this.waitNumber = textDTO2;
    }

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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextDTO getMinWait() {
        return this.minWait;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextDTO getWaitNumber() {
        return this.waitNumber;
    }

    @NotNull
    public final WaitTimeDTO copy(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String backgroundColor, @JsonProperty("minWait") @Nullable TextDTO minWait, @JsonProperty("waitNumber") @Nullable TextDTO waitNumber) {
        return new WaitTimeDTO(backgroundColor, minWait, waitNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitTimeDTO)) {
            return false;
        }
        WaitTimeDTO waitTimeDTO = (WaitTimeDTO) other;
        return Intrinsics.areEqual(this.backgroundColor, waitTimeDTO.backgroundColor) && Intrinsics.areEqual(this.minWait, waitTimeDTO.minWait) && Intrinsics.areEqual(this.waitNumber, waitTimeDTO.waitNumber);
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final TextDTO getMinWait() {
        return this.minWait;
    }

    @Nullable
    public final TextDTO getWaitNumber() {
        return this.waitNumber;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextDTO textDTO = this.minWait;
        int iHashCode2 = (iHashCode + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        TextDTO textDTO2 = this.waitNumber;
        return iHashCode2 + (textDTO2 != null ? textDTO2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WaitTimeDTO(backgroundColor=" + this.backgroundColor + ", minWait=" + this.minWait + ", waitNumber=" + this.waitNumber + ")";
    }
}
