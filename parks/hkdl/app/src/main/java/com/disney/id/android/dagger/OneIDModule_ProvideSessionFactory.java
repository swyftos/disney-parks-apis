package com.disney.id.android.dagger;

import com.disney.id.android.Session;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideSessionFactory implements e<Session> {
    private final OneIDModule module;

    public OneIDModule_ProvideSessionFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideSessionFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSessionFactory(oneIDModule);
    }

    public static Session provideSession(OneIDModule oneIDModule) {
        return (Session) i.e(oneIDModule.provideSession());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Session m165get() {
        return provideSession(this.module);
    }
}
