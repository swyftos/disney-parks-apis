package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory implements tk0.e<a0> {
    private final j<Context> contextProvider;
    private final VQDeepLinkNavigationModule module;

    private VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, j<Context> jVar) {
        this.module = vQDeepLinkNavigationModule;
        this.contextProvider = jVar;
    }

    public static VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory create(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, j<Context> jVar) {
        return new VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory(vQDeepLinkNavigationModule, jVar);
    }

    public static a0 provideDeepLinkNavigationProvider$virtual_queue_lib_release(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, Context context) {
        return (a0) i.e(vQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$virtual_queue_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m112get() {
        return provideDeepLinkNavigationProvider$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
