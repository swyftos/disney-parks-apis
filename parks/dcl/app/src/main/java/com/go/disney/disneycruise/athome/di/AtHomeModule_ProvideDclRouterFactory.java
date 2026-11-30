package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.navigation.DclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeModule_ProvideDclRouterFactory implements Factory<DclRouter> {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final AtHomeModule module;
    private final Provider<ReservationsRepository> reservationRepositoryProvider;

    private AtHomeModule_ProvideDclRouterFactory(AtHomeModule module, Provider<Context> contextProvider, Provider<ReservationsRepository> reservationRepositoryProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.reservationRepositoryProvider = reservationRepositoryProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    @Override // javax.inject.Provider
    public DclRouter get() {
        return provideDclRouter(this.module, this.contextProvider.get(), this.reservationRepositoryProvider.get(), this.authenticationManagerProvider.get());
    }

    public static AtHomeModule_ProvideDclRouterFactory create(AtHomeModule module, Provider<Context> contextProvider, Provider<ReservationsRepository> reservationRepositoryProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeModule_ProvideDclRouterFactory(module, contextProvider, reservationRepositoryProvider, authenticationManagerProvider);
    }

    public static DclRouter provideDclRouter(AtHomeModule instance, Context context, ReservationsRepository reservationRepository, AuthenticationManager authenticationManager) {
        return (DclRouter) Preconditions.checkNotNullFromProvides(instance.provideDclRouter(context, reservationRepository, authenticationManager));
    }
}
