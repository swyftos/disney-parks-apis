package com.disney.id.android.dependencyinjection;

import com.disney.id.android.session.Session;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSessionFactory implements Factory<Session> {
    private final DIModule module;

    private DIModule_ProvideSessionFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Session m369get() {
        return provideSession(this.module);
    }

    public static DIModule_ProvideSessionFactory create(DIModule module) {
        return new DIModule_ProvideSessionFactory(module);
    }

    public static Session provideSession(DIModule instance) {
        return (Session) Preconditions.checkNotNullFromProvides(instance.provideSession());
    }
}
