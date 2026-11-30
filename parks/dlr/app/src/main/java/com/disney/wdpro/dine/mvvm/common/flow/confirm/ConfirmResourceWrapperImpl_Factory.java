package com.disney.wdpro.dine.mvvm.common.flow.confirm;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConfirmResourceWrapperImpl_Factory implements e<ConfirmResourceWrapperImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private ConfirmResourceWrapperImpl_Factory(j<Context> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3) {
        this.contextProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static ConfirmResourceWrapperImpl_Factory create(j<Context> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3) {
        return new ConfirmResourceWrapperImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ConfirmResourceWrapperImpl newInstance(Context context, RemoteConfiguration remoteConfiguration, a aVar) {
        return new ConfirmResourceWrapperImpl(context, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfirmResourceWrapperImpl m265get() {
        return newInstance((Context) this.contextProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
