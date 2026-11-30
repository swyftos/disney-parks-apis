package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.service.model.resort.Room;
import com.disney.wdpro.service.model.resort_dlr.DlrRoom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"toDisneyRoom", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyRoom;", "Lcom/disney/wdpro/service/model/resort/Room;", "Lcom/disney/wdpro/service/model/resort_dlr/DlrRoom;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DisneyRoomKt {
    @NotNull
    public static final DisneyRoom toDisneyRoom(@NotNull Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        return new DisneyRoom(room.getRoomNumber(), room.getRoomTitle(), room.getRoomTypeCode(), room.getRoomDescription());
    }

    @NotNull
    public static final DisneyRoom toDisneyRoom(@NotNull DlrRoom dlrRoom) {
        Intrinsics.checkNotNullParameter(dlrRoom, "<this>");
        return new DisneyRoom(dlrRoom.getNumber(), dlrRoom.getTitle(), dlrRoom.getTypeCode(), null, 8, null);
    }
}
