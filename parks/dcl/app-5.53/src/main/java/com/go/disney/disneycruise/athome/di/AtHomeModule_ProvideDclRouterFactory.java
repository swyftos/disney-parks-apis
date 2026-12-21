package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.navigation.DclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclRouter m278get() {
        return provideDclRouter(this.module, (Context) this.contextProvider.get(), (ReservationsRepository) this.reservationRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }

    public static AtHomeModule_ProvideDclRouterFactory create(AtHomeModule module, Provider<Context> contextProvider, Provider<ReservationsRepository> reservationRepositoryProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeModule_ProvideDclRouterFactory(module, contextProvider, reservationRepositoryProvider, authenticationManagerProvider);
    }

    public static DclRouter provideDclRouter(AtHomeModule instance, Context context, ReservationsRepository reservationRepository, AuthenticationManager authenticationManager) {
        return (DclRouter) Preconditions.checkNotNullFromProvides(instance.provideDclRouter(context, reservationRepository, authenticationManager));
    }
}
