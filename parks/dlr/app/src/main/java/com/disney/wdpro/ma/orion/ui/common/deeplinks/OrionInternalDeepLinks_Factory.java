package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionInternalDeepLinks_Factory implements e<OrionInternalDeepLinks> {
    private final j<Context> contextProvider;

    private OrionInternalDeepLinks_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OrionInternalDeepLinks_Factory create(j<Context> jVar) {
        return new OrionInternalDeepLinks_Factory(jVar);
    }

    public static OrionInternalDeepLinks newInstance(Context context) {
        return new OrionInternalDeepLinks(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionInternalDeepLinks m50get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
