package com.disney.wdpro.photopasslib.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class CBPhotopassDAO_Factory implements e<CBPhotopassDAO> {
    private final j<w> databaseProvider;
    private final j<i> photoPassChannelProvider;

    private CBPhotopassDAO_Factory(j<w> jVar, j<i> jVar2) {
        this.databaseProvider = jVar;
        this.photoPassChannelProvider = jVar2;
    }

    public static CBPhotopassDAO_Factory create(j<w> jVar, j<i> jVar2) {
        return new CBPhotopassDAO_Factory(jVar, jVar2);
    }

    public static CBPhotopassDAO newInstance(w wVar, i iVar) {
        return new CBPhotopassDAO(wVar, iVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotopassDAO m46get() {
        return newInstance((w) this.databaseProvider.get(), (i) this.photoPassChannelProvider.get());
    }
}
