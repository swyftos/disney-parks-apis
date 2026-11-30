package com.disney.wdpro.magicble.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory implements e<DisneyMagicAccessAuthProvider> {
    private final j<f> authenticationManagerProvider;
    private final MbleLocationRegionsModule module;

    private MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory(MbleLocationRegionsModule mbleLocationRegionsModule, j<f> jVar) {
        this.module = mbleLocationRegionsModule;
        this.authenticationManagerProvider = jVar;
    }

    public static MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory create(MbleLocationRegionsModule mbleLocationRegionsModule, j<f> jVar) {
        return new MbleLocationRegionsModule_ProvideLocationRegionsGuestDataProvider$magic_ble_lib_releaseFactory(mbleLocationRegionsModule, jVar);
    }

    public static DisneyMagicAccessAuthProvider provideLocationRegionsGuestDataProvider$magic_ble_lib_release(MbleLocationRegionsModule mbleLocationRegionsModule, f fVar) {
        return (DisneyMagicAccessAuthProvider) i.e(mbleLocationRegionsModule.provideLocationRegionsGuestDataProvider$magic_ble_lib_release(fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyMagicAccessAuthProvider m20get() {
        return provideLocationRegionsGuestDataProvider$magic_ble_lib_release(this.module, (f) this.authenticationManagerProvider.get());
    }
}
