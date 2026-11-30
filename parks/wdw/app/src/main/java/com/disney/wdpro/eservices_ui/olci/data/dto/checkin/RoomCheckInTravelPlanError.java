package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.httpclient.h0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInTravelPlanError;", "Lcom/disney/wdpro/httpclient/h0;", "", SelfEncodeViewModel.ERROR_CODE_KEY, "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInError;", "roomCheckInError", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;", "systemError", "<init>", "(Ljava/lang/Integer;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInError;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;)V", "Ljava/lang/Integer;", "getErrorCode", "()Ljava/lang/Integer;", "setErrorCode", "(Ljava/lang/Integer;)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInError;", "getRoomCheckInError", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInError;", "setRoomCheckInError", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInError;)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;", "getSystemError", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;", "setSystemError", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RoomCheckInTravelPlanError extends h0 {
    public static final int $stable = 8;

    @SerializedName(SelfEncodeViewModel.ERROR_CODE_KEY)
    @Nullable
    private Integer errorCode;

    @SerializedName("travelPlanSegmentDetails")
    @Nullable
    private RoomCheckInError roomCheckInError;

    @Nullable
    private SystemError systemError;

    public RoomCheckInTravelPlanError() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public RoomCheckInError getRoomCheckInError() {
        return this.roomCheckInError;
    }

    @Nullable
    public SystemError getSystemError() {
        return this.systemError;
    }

    public void setErrorCode(@Nullable Integer num) {
        this.errorCode = num;
    }

    public void setRoomCheckInError(@Nullable RoomCheckInError roomCheckInError) {
        this.roomCheckInError = roomCheckInError;
    }

    public void setSystemError(@Nullable SystemError systemError) {
        this.systemError = systemError;
    }

    public RoomCheckInTravelPlanError(@Nullable Integer num, @Nullable RoomCheckInError roomCheckInError, @Nullable SystemError systemError) {
        this.errorCode = num;
        this.roomCheckInError = roomCheckInError;
        this.systemError = systemError;
    }

    public /* synthetic */ RoomCheckInTravelPlanError(Integer num, RoomCheckInError roomCheckInError, SystemError systemError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : roomCheckInError, (i & 4) != 0 ? null : systemError);
    }
}
