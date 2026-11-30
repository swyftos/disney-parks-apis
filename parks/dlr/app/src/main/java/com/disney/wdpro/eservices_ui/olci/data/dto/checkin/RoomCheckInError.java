package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInError;", "", "systemError", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;)V", "getSystemError", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;", "setSystemError", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class RoomCheckInError {
    public static final int $stable = 8;

    @Nullable
    private SystemError systemError;

    public RoomCheckInError(@Nullable SystemError systemError) {
        this.systemError = systemError;
    }

    public static /* synthetic */ RoomCheckInError copy$default(RoomCheckInError roomCheckInError, SystemError systemError, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            systemError = roomCheckInError.getSystemError();
        }
        return roomCheckInError.copy(systemError);
    }

    @Nullable
    public final SystemError component1() {
        return getSystemError();
    }

    @NotNull
    public final RoomCheckInError copy(@Nullable SystemError systemError) {
        return new RoomCheckInError(systemError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RoomCheckInError) && Intrinsics.areEqual(getSystemError(), ((RoomCheckInError) other).getSystemError());
    }

    @Nullable
    public SystemError getSystemError() {
        return this.systemError;
    }

    public int hashCode() {
        if (getSystemError() == null) {
            return 0;
        }
        return getSystemError().hashCode();
    }

    public void setSystemError(@Nullable SystemError systemError) {
        this.systemError = systemError;
    }

    @NotNull
    public String toString() {
        return "RoomCheckInError(systemError=" + getSystemError() + ")";
    }
}
