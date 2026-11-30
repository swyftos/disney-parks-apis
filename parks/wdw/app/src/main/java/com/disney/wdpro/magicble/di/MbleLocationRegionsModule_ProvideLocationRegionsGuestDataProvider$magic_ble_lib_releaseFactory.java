package com.disney.wdpro.magicble.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory implements e<DisneyMagicAccessAuthProvider> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final MbleLocationRegionsModule module;

    private MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory(MbleLocationRegionsModule mbleLocationRegionsModule, j<AuthenticationManager> jVar) {
        this.module = mbleLocationRegionsModule;
        this.authenticationManagerProvider = jVar;
    }

    public static MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory create(MbleLocationRegionsModule mbleLocationRegionsModule, j<AuthenticationManager> jVar) {
        return new MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory(mbleLocationRegionsModule, jVar);
    }

    public static DisneyMagicAccessAuthProvider provideLocationRegionsGuestDataProvider$magic_ble_lib_release(MbleLocationRegionsModule mbleLocationRegionsModule, AuthenticationManager authenticationManager) {
        return (DisneyMagicAccessAuthProvider) i.e(mbleLocationRegionsModule.provideLocationRegionsGuestDataProvider$magic_ble_lib_release(authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyMagicAccessAuthProvider m20get() {
        return provideLocationRegionsGuestDataProvider$magic_ble_lib_release(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
