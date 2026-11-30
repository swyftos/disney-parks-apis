package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory implements jm0.e<c0> {
    private final j<Context> contextProvider;
    private final VQDeepLinkNavigationModule module;

    private VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, j<Context> jVar) {
        this.module = vQDeepLinkNavigationModule;
        this.contextProvider = jVar;
    }

    public static VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory create(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, j<Context> jVar) {
        return new VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory(vQDeepLinkNavigationModule, jVar);
    }

    public static c0 provideDeepLinkNavigationProvider$virtual_queue_lib_release(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, Context context) {
        return (c0) i.e(vQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$virtual_queue_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m15get() {
        return provideDeepLinkNavigationProvider$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
