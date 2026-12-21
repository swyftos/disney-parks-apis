package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.athome.manager.ReservationInterface;
import com.go.disney.disneycruise.athome.presenter.ReservationPresenter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideReservationManagerFactory implements Factory<ReservationInterface> {
    private final DCLProfileModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;
    private final Provider<ReservationPresenter> reservationPresenterProvider;

    private DCLProfileModule_ProvideReservationManagerFactory(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<ReservationPresenter> reservationPresenterProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.reservationPresenterProvider = reservationPresenterProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationInterface m438get() {
        return provideReservationManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ReservationPresenter) this.reservationPresenterProvider.get());
    }

    public static DCLProfileModule_ProvideReservationManagerFactory create(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<ReservationPresenter> reservationPresenterProvider) {
        return new DCLProfileModule_ProvideReservationManagerFactory(module, proxyFactoryProvider, reservationPresenterProvider);
    }

    public static ReservationInterface provideReservationManager(DCLProfileModule instance, ProxyFactory proxyFactory, ReservationPresenter reservationPresenter) {
        return (ReservationInterface) Preconditions.checkNotNullFromProvides(instance.provideReservationManager(proxyFactory, reservationPresenter));
    }
}
