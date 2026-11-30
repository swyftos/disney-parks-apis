package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaCategoryDA_Factory implements e<SeatingAreaCategoryDA> {
    private final j<SeatingAreaCategoryDA.ActionListener> seatingAreaCategoryListenerProvider;
    private final j<SeatingAreaWrapper> seatingAreaWrapperProvider;

    private SeatingAreaCategoryDA_Factory(j<SeatingAreaWrapper> jVar, j<SeatingAreaCategoryDA.ActionListener> jVar2) {
        this.seatingAreaWrapperProvider = jVar;
        this.seatingAreaCategoryListenerProvider = jVar2;
    }

    public static SeatingAreaCategoryDA_Factory create(j<SeatingAreaWrapper> jVar, j<SeatingAreaCategoryDA.ActionListener> jVar2) {
        return new SeatingAreaCategoryDA_Factory(jVar, jVar2);
    }

    public static SeatingAreaCategoryDA newInstance(SeatingAreaWrapper seatingAreaWrapper, SeatingAreaCategoryDA.ActionListener actionListener) {
        return new SeatingAreaCategoryDA(seatingAreaWrapper, actionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaCategoryDA m180get() {
        return newInstance((SeatingAreaWrapper) this.seatingAreaWrapperProvider.get(), (SeatingAreaCategoryDA.ActionListener) this.seatingAreaCategoryListenerProvider.get());
    }
}
