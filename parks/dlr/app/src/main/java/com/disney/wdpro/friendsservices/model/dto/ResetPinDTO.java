package com.disney.wdpro.friendsservices.model.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/ResetPinDTO;", "Ljava/io/Serializable;", "resetPin", StringUtils.EMPTY, "<init>", "(Z)V", "getResetPin", "()Z", "setResetPin", "component1", "copy", "equals", "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResetPinDTO implements Serializable {

    @SerializedName("resetPin")
    private boolean resetPin;

    public ResetPinDTO() {
        this(false, 1, null);
    }

    public static /* synthetic */ ResetPinDTO copy$default(ResetPinDTO resetPinDTO, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = resetPinDTO.resetPin;
        }
        return resetPinDTO.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getResetPin() {
        return this.resetPin;
    }

    @NotNull
    public final ResetPinDTO copy(boolean resetPin) {
        return new ResetPinDTO(resetPin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResetPinDTO) && this.resetPin == ((ResetPinDTO) other).resetPin;
    }

    public final boolean getResetPin() {
        return this.resetPin;
    }

    public int hashCode() {
        return Boolean.hashCode(this.resetPin);
    }

    public final void setResetPin(boolean z) {
        this.resetPin = z;
    }

    @NotNull
    public String toString() {
        return "ResetPinDTO(resetPin=" + this.resetPin + ")";
    }

    public ResetPinDTO(boolean z) {
        this.resetPin = z;
    }

    public /* synthetic */ ResetPinDTO(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
