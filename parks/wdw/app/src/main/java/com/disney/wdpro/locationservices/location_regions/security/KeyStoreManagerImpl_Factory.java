package com.disney.wdpro.locationservices.location_regions.security;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class KeyStoreManagerImpl_Factory implements e<KeyStoreManagerImpl> {
    private final j<Context> contextProvider;

    private KeyStoreManagerImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static KeyStoreManagerImpl_Factory create(j<Context> jVar) {
        return new KeyStoreManagerImpl_Factory(jVar);
    }

    public static KeyStoreManagerImpl newInstance(Context context) {
        return new KeyStoreManagerImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KeyStoreManagerImpl m183get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
