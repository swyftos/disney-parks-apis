package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import android.content.Context;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaWrapperImpl_Factory implements e<SeatingAreaWrapperImpl> {
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private SeatingAreaWrapperImpl_Factory(j<Context> jVar, j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static SeatingAreaWrapperImpl_Factory create(j<Context> jVar, j<x> jVar2) {
        return new SeatingAreaWrapperImpl_Factory(jVar, jVar2);
    }

    public static SeatingAreaWrapperImpl newInstance(Context context, x xVar) {
        return new SeatingAreaWrapperImpl(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaWrapperImpl m178get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
