package com.disney.wdpro.profile_ui.lightbox;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class LightBoxNavigator_Factory implements e<LightBoxNavigator> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<l0> defaultDispatcherProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<l0> mainDispatcherProvider;

    private LightBoxNavigator_Factory(j<IdentityManager> jVar, j<AuthenticationManager> jVar2, j<l0> jVar3, j<l0> jVar4) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.defaultDispatcherProvider = jVar3;
        this.mainDispatcherProvider = jVar4;
    }

    public static LightBoxNavigator_Factory create(j<IdentityManager> jVar, j<AuthenticationManager> jVar2, j<l0> jVar3, j<l0> jVar4) {
        return new LightBoxNavigator_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LightBoxNavigator newInstance(IdentityManager identityManager, AuthenticationManager authenticationManager, l0 l0Var, l0 l0Var2) {
        return new LightBoxNavigator(identityManager, authenticationManager, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LightBoxNavigator m43get() {
        return newInstance((IdentityManager) this.identityManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (l0) this.defaultDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
