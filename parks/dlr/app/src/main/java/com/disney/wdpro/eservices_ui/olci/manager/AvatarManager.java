package com.disney.wdpro.eservices_ui.olci.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager;", "", "getGuestsAvatars", "Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager$AvatarEvent;", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "AvatarEvent", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AvatarManager {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager$AvatarEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/util/HashMap;", "", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class AvatarEvent extends t<HashMap<String, String>> {
        public static final int $stable = 8;
    }

    @UIEvent
    @NotNull
    AvatarEvent getGuestsAvatars(@Nullable RoomCheckInDetails roomCheckInDetails);
}
