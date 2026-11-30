package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class MALoginNavigatorImpl_Factory implements e<MALoginNavigatorImpl> {
    private final j<IdentityManager> identityManagerProvider;

    private MALoginNavigatorImpl_Factory(j<IdentityManager> jVar) {
        this.identityManagerProvider = jVar;
    }

    public static MALoginNavigatorImpl_Factory create(j<IdentityManager> jVar) {
        return new MALoginNavigatorImpl_Factory(jVar);
    }

    public static MALoginNavigatorImpl newInstance(IdentityManager identityManager) {
        return new MALoginNavigatorImpl(identityManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALoginNavigatorImpl m1get() {
        return newInstance((IdentityManager) this.identityManagerProvider.get());
    }
}
