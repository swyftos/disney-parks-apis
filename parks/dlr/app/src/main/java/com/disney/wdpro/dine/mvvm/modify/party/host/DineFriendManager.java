package com.disney.wdpro.dine.mvvm.modify.party.host;

import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\"\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/host/DineFriendManager;", "", "getFamilyAndFriendsAsGuests", "Ljava/util/concurrent/Future;", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "transformGuestsIntoUIPerson", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "guests", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineFriendManager {
    @Async
    @NotNull
    Future<List<Guest>> getFamilyAndFriendsAsGuests();

    @Nullable
    List<UIPerson> transformGuestsIntoUIPerson(@NotNull List<? extends Guest> guests);
}
