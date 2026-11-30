package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.athome.manager.ReservationInterface;
import com.go.disney.disneycruise.athome.presenter.ReservationPresenter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideReservationManagerFactory implements Factory<ReservationInterface> {
    private final DCLProfileModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;
    private final Provider<ReservationPresenter> reservationPresenterProvider;

    private DCLProfileModule_ProvideReservationManagerFactory(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<ReservationPresenter> reservationPresenterProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.reservationPresenterProvider = reservationPresenterProvider;
    }

    @Override // javax.inject.Provider
    public ReservationInterface get() {
        return provideReservationManager(this.module, this.proxyFactoryProvider.get(), this.reservationPresenterProvider.get());
    }

    public static DCLProfileModule_ProvideReservationManagerFactory create(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<ReservationPresenter> reservationPresenterProvider) {
        return new DCLProfileModule_ProvideReservationManagerFactory(module, proxyFactoryProvider, reservationPresenterProvider);
    }

    public static ReservationInterface provideReservationManager(DCLProfileModule instance, ProxyFactory proxyFactory, ReservationPresenter reservationPresenter) {
        return (ReservationInterface) Preconditions.checkNotNullFromProvides(instance.provideReservationManager(proxyFactory, reservationPresenter));
    }
}
