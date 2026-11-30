package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.x;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory implements dl0.e<x> {
    private final j<Context> contextProvider;
    private final VQDeepLinkNavigationModule module;

    private VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, j<Context> jVar) {
        this.module = vQDeepLinkNavigationModule;
        this.contextProvider = jVar;
    }

    public static VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory create(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, j<Context> jVar) {
        return new VQDeepLinkNavigationModule_ProvideDeepLinkNavigationProvider$virtual_queue_lib_releaseFactory(vQDeepLinkNavigationModule, jVar);
    }

    public static x provideDeepLinkNavigationProvider$virtual_queue_lib_release(VQDeepLinkNavigationModule vQDeepLinkNavigationModule, Context context) {
        return (x) i.e(vQDeepLinkNavigationModule.provideDeepLinkNavigationProvider$virtual_queue_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public x m129get() {
        return provideDeepLinkNavigationProvider$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
