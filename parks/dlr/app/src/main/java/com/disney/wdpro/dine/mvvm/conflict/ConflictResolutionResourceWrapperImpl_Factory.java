package com.disney.wdpro.dine.mvvm.conflict;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionResourceWrapperImpl_Factory implements e<ConflictResolutionResourceWrapperImpl> {
    private final j<Context> contextProvider;
    private final j<DineConfiguration> dineConfigurationProvider;

    private ConflictResolutionResourceWrapperImpl_Factory(j<Context> jVar, j<DineConfiguration> jVar2) {
        this.contextProvider = jVar;
        this.dineConfigurationProvider = jVar2;
    }

    public static ConflictResolutionResourceWrapperImpl_Factory create(j<Context> jVar, j<DineConfiguration> jVar2) {
        return new ConflictResolutionResourceWrapperImpl_Factory(jVar, jVar2);
    }

    public static ConflictResolutionResourceWrapperImpl newInstance(Context context, DineConfiguration dineConfiguration) {
        return new ConflictResolutionResourceWrapperImpl(context, dineConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictResolutionResourceWrapperImpl m268get() {
        return newInstance((Context) this.contextProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get());
    }
}
