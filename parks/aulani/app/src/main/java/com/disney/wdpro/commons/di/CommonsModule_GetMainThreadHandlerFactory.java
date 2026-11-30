package com.disney.wdpro.commons.di;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_GetMainThreadHandlerFactory implements Factory<Handler> {
    private static final CommonsModule_GetMainThreadHandlerFactory INSTANCE = new CommonsModule_GetMainThreadHandlerFactory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Handler m431get() {
        return provideInstance();
    }

    public static Handler provideInstance() {
        return proxyGetMainThreadHandler();
    }

    public static CommonsModule_GetMainThreadHandlerFactory create() {
        return INSTANCE;
    }

    public static Handler proxyGetMainThreadHandler() {
        return (Handler) Preconditions.checkNotNull(CommonsModule.getMainThreadHandler(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
