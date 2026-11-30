package com.disney.wdpro.photopass_plus.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class CBPhotopassCommerceDAO_Factory implements e<CBPhotopassCommerceDAO> {
    private final j<w> databaseProvider;
    private final j<i> photoPassChannelProvider;

    private CBPhotopassCommerceDAO_Factory(j<w> jVar, j<i> jVar2) {
        this.databaseProvider = jVar;
        this.photoPassChannelProvider = jVar2;
    }

    public static CBPhotopassCommerceDAO_Factory create(j<w> jVar, j<i> jVar2) {
        return new CBPhotopassCommerceDAO_Factory(jVar, jVar2);
    }

    public static CBPhotopassCommerceDAO newInstance(w wVar, i iVar) {
        return new CBPhotopassCommerceDAO(wVar, iVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotopassCommerceDAO m30get() {
        return newInstance((w) this.databaseProvider.get(), (i) this.photoPassChannelProvider.get());
    }
}
