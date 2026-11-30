package com.disney.wdpro.photopasslib.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class CBExpirationExtensionDAO_Factory implements e<CBExpirationExtensionDAO> {
    private final j<w> databaseProvider;
    private final j<i> photoPassChannelProvider;

    private CBExpirationExtensionDAO_Factory(j<w> jVar, j<i> jVar2) {
        this.databaseProvider = jVar;
        this.photoPassChannelProvider = jVar2;
    }

    public static CBExpirationExtensionDAO_Factory create(j<w> jVar, j<i> jVar2) {
        return new CBExpirationExtensionDAO_Factory(jVar, jVar2);
    }

    public static CBExpirationExtensionDAO newInstance(w wVar, i iVar) {
        return new CBExpirationExtensionDAO(wVar, iVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBExpirationExtensionDAO m33get() {
        return newInstance((w) this.databaseProvider.get(), (i) this.photoPassChannelProvider.get());
    }
}
