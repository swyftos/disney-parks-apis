package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/SubmitParticipantsModel;", "", "diningOrder", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "guest", "Lcom/disney/wdpro/service/model/itinerary/Guest;", DineConstants.PARTICIPANTS, "", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningOrder;Lcom/disney/wdpro/service/model/itinerary/Guest;Ljava/util/List;)V", "getDiningOrder", "()Lcom/disney/wdpro/service/model/dining/DiningOrder;", "getGuest", "()Lcom/disney/wdpro/service/model/itinerary/Guest;", "getParticipants", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SubmitParticipantsModel {

    @NotNull
    private final DiningOrder diningOrder;

    @NotNull
    private final Guest guest;

    @NotNull
    private final List<Guest> participants;

    public SubmitParticipantsModel(@NotNull DiningOrder diningOrder, @NotNull Guest guest, @NotNull List<? extends Guest> list) {
        Intrinsics.checkNotNullParameter(diningOrder, "diningOrder");
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(list, DineConstants.PARTICIPANTS);
        this.diningOrder = diningOrder;
        this.guest = guest;
        this.participants = list;
    }

    @NotNull
    public final DiningOrder getDiningOrder() {
        return this.diningOrder;
    }

    @NotNull
    public final Guest getGuest() {
        return this.guest;
    }

    @NotNull
    public final List<Guest> getParticipants() {
        return this.participants;
    }
}
