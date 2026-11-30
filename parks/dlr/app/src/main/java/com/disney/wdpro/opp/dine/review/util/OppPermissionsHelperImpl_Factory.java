package com.disney.wdpro.opp.dine.review.util;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OppPermissionsHelperImpl_Factory implements e<OppPermissionsHelperImpl> {
    private final j<Context> contextProvider;

    private OppPermissionsHelperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OppPermissionsHelperImpl_Factory create(j<Context> jVar) {
        return new OppPermissionsHelperImpl_Factory(jVar);
    }

    public static OppPermissionsHelperImpl newInstance(Context context) {
        return new OppPermissionsHelperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppPermissionsHelperImpl m419get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
