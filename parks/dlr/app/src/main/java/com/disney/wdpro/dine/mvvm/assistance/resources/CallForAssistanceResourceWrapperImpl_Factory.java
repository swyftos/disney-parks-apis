package com.disney.wdpro.dine.mvvm.assistance.resources;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CallForAssistanceResourceWrapperImpl_Factory implements e<CallForAssistanceResourceWrapperImpl> {
    private final j<Context> contextProvider;
    private final j<DineConfiguration> dineConfigurationProvider;

    private CallForAssistanceResourceWrapperImpl_Factory(j<Context> jVar, j<DineConfiguration> jVar2) {
        this.contextProvider = jVar;
        this.dineConfigurationProvider = jVar2;
    }

    public static CallForAssistanceResourceWrapperImpl_Factory create(j<Context> jVar, j<DineConfiguration> jVar2) {
        return new CallForAssistanceResourceWrapperImpl_Factory(jVar, jVar2);
    }

    public static CallForAssistanceResourceWrapperImpl newInstance(Context context, DineConfiguration dineConfiguration) {
        return new CallForAssistanceResourceWrapperImpl(context, dineConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CallForAssistanceResourceWrapperImpl m92get() {
        return newInstance((Context) this.contextProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get());
    }
}
