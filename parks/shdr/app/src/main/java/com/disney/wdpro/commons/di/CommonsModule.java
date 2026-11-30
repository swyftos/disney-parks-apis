package com.disney.wdpro.commons.di;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClientImpl;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.viewmodels.ViewModelFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class CommonsModule {
    public static final String VIEW_MODELS = "view_models";

    @Singleton
    static Bus provideBus() {
        return new StickyEventBus();
    }

    @Singleton
    static IncognitoModeApiClient provideIncognitoModeApiClient(ProxyFactory proxyFactory, IncognitoModeApiClientImpl incognitoModeApiClientImpl) {
        return (IncognitoModeApiClient) proxyFactory.createProxy(incognitoModeApiClientImpl);
    }

    @Singleton
    static ReachabilityMonitor provideReachabilityMonitor(Context context, Bus bus, CommonsEnvironment commonsEnvironment) {
        return new ReachabilityMonitor(context, bus, commonsEnvironment);
    }

    @Singleton
    static StickyEventBus provideStickyBus(Bus bus) {
        return (StickyEventBus) bus;
    }

    @Singleton
    static ViewModelProvider.Factory provideViewModelFactory(@Named(VIEW_MODELS) Map<Class<? extends ViewModel>, Provider<ViewModel>> map) {
        return new ViewModelFactory(map);
    }

    @Named(VIEW_MODELS)
    abstract Map<Class<? extends ViewModel>, ViewModel> provideViewModelMap();
}
