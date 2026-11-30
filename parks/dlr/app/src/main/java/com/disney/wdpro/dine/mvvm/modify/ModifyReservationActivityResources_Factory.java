package com.disney.wdpro.dine.mvvm.modify;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityResources_Factory implements e<ModifyReservationActivityResources> {
    private final j<Context> contextProvider;

    private ModifyReservationActivityResources_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ModifyReservationActivityResources_Factory create(j<Context> jVar) {
        return new ModifyReservationActivityResources_Factory(jVar);
    }

    public static ModifyReservationActivityResources newInstance(Context context) {
        return new ModifyReservationActivityResources(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyReservationActivityResources m288get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
