package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import android.content.Context;
import com.disney.wdpro.commons.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public SeatingAreaWrapperImpl m221get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
