package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.service.business.APIConstants;
import com.google.common.collect.u0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestList;", "Ljava/io/Serializable;", APIConstants.JsonKeys.GUESTS, "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "<init>", "(Ljava/util/List;)V", "getGuests", "()Ljava/util/List;", "setGuests", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkedGuestList implements Serializable {
    public static final int $stable = 8;
    private List<LinkedGuest> guests;

    public LinkedGuestList(List<LinkedGuest> list) {
        Intrinsics.checkNotNullParameter(list, APIConstants.JsonKeys.GUESTS);
        this.guests = list;
    }

    public final List<LinkedGuest> getGuests() {
        List<LinkedGuest> list = this.guests;
        if (list != null) {
            return list;
        }
        ArrayList arrayListH = u0.h();
        Intrinsics.checkNotNullExpressionValue(arrayListH, "newArrayList(...)");
        return arrayListH;
    }

    public final void setGuests(List<LinkedGuest> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guests = list;
    }
}
