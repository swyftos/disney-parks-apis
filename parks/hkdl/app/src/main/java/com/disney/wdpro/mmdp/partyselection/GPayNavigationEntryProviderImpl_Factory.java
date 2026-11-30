package com.disney.wdpro.mmdp.partyselection;

import android.content.Context;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class GPayNavigationEntryProviderImpl_Factory implements dl0.e<GPayNavigationEntryProviderImpl> {
    private final j<Context> contextProvider;

    private GPayNavigationEntryProviderImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static GPayNavigationEntryProviderImpl_Factory create(j<Context> jVar) {
        return new GPayNavigationEntryProviderImpl_Factory(jVar);
    }

    public static GPayNavigationEntryProviderImpl newInstance(Context context) {
        return new GPayNavigationEntryProviderImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPayNavigationEntryProviderImpl m252get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
