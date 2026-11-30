package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaCategoryAccessibilityDA_Factory implements e<SeatingAreaCategoryAccessibilityDA> {
    private final j<SeatingAreaWrapper> seatingAreaWrapperProvider;

    private SeatingAreaCategoryAccessibilityDA_Factory(j<SeatingAreaWrapper> jVar) {
        this.seatingAreaWrapperProvider = jVar;
    }

    public static SeatingAreaCategoryAccessibilityDA_Factory create(j<SeatingAreaWrapper> jVar) {
        return new SeatingAreaCategoryAccessibilityDA_Factory(jVar);
    }

    public static SeatingAreaCategoryAccessibilityDA newInstance(SeatingAreaWrapper seatingAreaWrapper) {
        return new SeatingAreaCategoryAccessibilityDA(seatingAreaWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaCategoryAccessibilityDA m179get() {
        return newInstance((SeatingAreaWrapper) this.seatingAreaWrapperProvider.get());
    }
}
