package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import com.disney.wdpro.service.model.dining.dinnershows.DinnerShow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaDetailsModel;", "", "dinnerShow", "Lcom/disney/wdpro/service/model/dining/dinnershows/DinnerShow;", "offerName", "", "<init>", "(Lcom/disney/wdpro/service/model/dining/dinnershows/DinnerShow;Ljava/lang/String;)V", "getDinnerShow", "()Lcom/disney/wdpro/service/model/dining/dinnershows/DinnerShow;", "getOfferName", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaDetailsModel {

    @NotNull
    private final DinnerShow dinnerShow;

    @NotNull
    private final String offerName;

    public SeatingAreaDetailsModel(@NotNull DinnerShow dinnerShow, @NotNull String str) {
        Intrinsics.checkNotNullParameter(dinnerShow, "dinnerShow");
        Intrinsics.checkNotNullParameter(str, "offerName");
        this.dinnerShow = dinnerShow;
        this.offerName = str;
    }

    @NotNull
    public final DinnerShow getDinnerShow() {
        return this.dinnerShow;
    }

    @NotNull
    public final String getOfferName() {
        return this.offerName;
    }
}
