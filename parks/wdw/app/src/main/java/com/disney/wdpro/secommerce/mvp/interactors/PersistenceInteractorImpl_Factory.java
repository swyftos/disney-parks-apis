package com.disney.wdpro.secommerce.mvp.interactors;

import android.content.Context;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class PersistenceInteractorImpl_Factory implements jm0.e<PersistenceInteractorImpl> {
    private final j<Context> contextProvider;

    private PersistenceInteractorImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static PersistenceInteractorImpl_Factory create(j<Context> jVar) {
        return new PersistenceInteractorImpl_Factory(jVar);
    }

    public static PersistenceInteractorImpl newInstance(Context context) {
        return new PersistenceInteractorImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersistenceInteractorImpl m252get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
