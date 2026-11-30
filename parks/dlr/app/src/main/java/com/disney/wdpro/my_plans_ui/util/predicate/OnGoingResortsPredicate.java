package com.disney.wdpro.my_plans_ui.util.predicate;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/predicate/OnGoingResortsPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "input", "", "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class OnGoingResortsPredicate implements t<ItineraryItem> {

    @NotNull
    private final x time;

    public OnGoingResortsPredicate(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    public boolean apply(@Nullable ItineraryItem input) {
        ItineraryType itineraryType = ItineraryType.RESORT_ITINERARY_TYPE;
        Intrinsics.checkNotNull(input);
        if (itineraryType == ItineraryType.findType(input.getType())) {
            return !this.time.R(input.getStartDateTime()).before(this.time.x().getTime());
        }
        return true;
    }
}
