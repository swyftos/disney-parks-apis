package com.disney.wdpro.dine.mvvm.reservation.detail.resources;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailResourceWrapperImpl_Factory implements e<ReservationDetailResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private ReservationDetailResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ReservationDetailResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new ReservationDetailResourceWrapperImpl_Factory(jVar);
    }

    public static ReservationDetailResourceWrapperImpl newInstance(Context context) {
        return new ReservationDetailResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailResourceWrapperImpl m429get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
