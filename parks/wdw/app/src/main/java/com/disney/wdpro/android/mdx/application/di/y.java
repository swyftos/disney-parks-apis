package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractorImpl;

/* JADX INFO: loaded from: classes32.dex */
public final class y implements jm0.e<PersistenceInteractor> {
    private final w module;
    private final jm0.j<PersistenceInteractorImpl> persistenceInteractorProvider;

    private y(w wVar, jm0.j<PersistenceInteractorImpl> jVar) {
        this.module = wVar;
        this.persistenceInteractorProvider = jVar;
    }

    public static y a(w wVar, jm0.j<PersistenceInteractorImpl> jVar) {
        return new y(wVar, jVar);
    }

    public static PersistenceInteractor c(w wVar, PersistenceInteractorImpl persistenceInteractorImpl) {
        return (PersistenceInteractor) jm0.i.e(wVar.b(persistenceInteractorImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersistenceInteractor get() {
        return c(this.module, (PersistenceInteractorImpl) this.persistenceInteractorProvider.get());
    }
}
