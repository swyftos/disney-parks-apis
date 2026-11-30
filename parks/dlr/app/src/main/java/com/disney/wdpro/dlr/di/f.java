package com.disney.wdpro.dlr.di;

import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractorImpl;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f implements tk0.e<PersistenceInteractor> {
    private final a module;
    private final tk0.j<PersistenceInteractorImpl> persistenceInteractorProvider;

    private f(a aVar, tk0.j<PersistenceInteractorImpl> jVar) {
        this.module = aVar;
        this.persistenceInteractorProvider = jVar;
    }

    public static f a(a aVar, tk0.j<PersistenceInteractorImpl> jVar) {
        return new f(aVar, jVar);
    }

    public static PersistenceInteractor c(a aVar, PersistenceInteractorImpl persistenceInteractorImpl) {
        return (PersistenceInteractor) tk0.i.e(aVar.e(persistenceInteractorImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersistenceInteractor get() {
        return c(this.module, (PersistenceInteractorImpl) this.persistenceInteractorProvider.get());
    }
}
