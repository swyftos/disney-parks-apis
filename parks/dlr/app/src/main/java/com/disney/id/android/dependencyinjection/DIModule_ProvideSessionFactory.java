package com.disney.id.android.dependencyinjection;

import com.disney.id.android.session.Session;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideSessionFactory implements e<Session> {
    private final DIModule module;

    private DIModule_ProvideSessionFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideSessionFactory create(DIModule dIModule) {
        return new DIModule_ProvideSessionFactory(dIModule);
    }

    public static Session provideSession(DIModule dIModule) {
        return (Session) i.e(dIModule.provideSession());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Session m94get() {
        return provideSession(this.module);
    }
}
