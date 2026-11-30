package com.disney.wdpro.mmdp.data.task.di;

import androidx.lifecycle.m0;
import com.disney.wdpro.ma.support.authentication.AuthenticationEvent;
import com.disney.wdpro.ma.support.authentication.AuthenticationLiveData;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmpdPreCachingModule_ProvideAuthenticationLiveData$mmdp_data_releaseFactory implements e<m0<AuthenticationEvent>> {
    private final j<AuthenticationLiveData> authenticationLiveDataProvider;
    private final MmpdPreCachingModule module;

    private MmpdPreCachingModule_ProvideAuthenticationLiveData$mmdp_data_releaseFactory(MmpdPreCachingModule mmpdPreCachingModule, j<AuthenticationLiveData> jVar) {
        this.module = mmpdPreCachingModule;
        this.authenticationLiveDataProvider = jVar;
    }

    public static MmpdPreCachingModule_ProvideAuthenticationLiveData$mmdp_data_releaseFactory create(MmpdPreCachingModule mmpdPreCachingModule, j<AuthenticationLiveData> jVar) {
        return new MmpdPreCachingModule_ProvideAuthenticationLiveData$mmdp_data_releaseFactory(mmpdPreCachingModule, jVar);
    }

    public static m0<AuthenticationEvent> provideAuthenticationLiveData$mmdp_data_release(MmpdPreCachingModule mmpdPreCachingModule, AuthenticationLiveData authenticationLiveData) {
        return (m0) i.e(mmpdPreCachingModule.provideAuthenticationLiveData$mmdp_data_release(authenticationLiveData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public m0<AuthenticationEvent> m117get() {
        return provideAuthenticationLiveData$mmdp_data_release(this.module, (AuthenticationLiveData) this.authenticationLiveDataProvider.get());
    }
}
