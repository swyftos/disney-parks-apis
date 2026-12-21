package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.network.interceptors.AddStateroomHeaderInterceptor;
import com.go.disney.disneycruise.network.interceptors.RequestIdentifiersInterceptor;
import com.go.disney.disneycruise.network.interceptors.UnauthorizedInterceptor;
import com.go.disney.disneycruise.network.interceptors.VoyageNumberHeaderInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.List;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideRequestInterceptorsFactory implements Factory<List<Interceptor>> {
    private final Provider<AddStateroomHeaderInterceptor> addStateroomHeaderInterceptorProvider;
    private final DclCommonsModule module;
    private final Provider<RequestIdentifiersInterceptor> requestIdentifiersInterceptorProvider;
    private final Provider<UnauthorizedInterceptor> unauthorizedInterceptorProvider;
    private final Provider<VoyageNumberHeaderInterceptor> voyageNumberHeaderInterceptorProvider;

    private DclCommonsModule_ProvideRequestInterceptorsFactory(DclCommonsModule dclCommonsModule, Provider<RequestIdentifiersInterceptor> provider, Provider<AddStateroomHeaderInterceptor> provider2, Provider<VoyageNumberHeaderInterceptor> provider3, Provider<UnauthorizedInterceptor> provider4) {
        this.module = dclCommonsModule;
        this.requestIdentifiersInterceptorProvider = provider;
        this.addStateroomHeaderInterceptorProvider = provider2;
        this.voyageNumberHeaderInterceptorProvider = provider3;
        this.unauthorizedInterceptorProvider = provider4;
    }

    public List<Interceptor> get() {
        return provideRequestInterceptors(this.module, (RequestIdentifiersInterceptor) this.requestIdentifiersInterceptorProvider.get(), (AddStateroomHeaderInterceptor) this.addStateroomHeaderInterceptorProvider.get(), (VoyageNumberHeaderInterceptor) this.voyageNumberHeaderInterceptorProvider.get(), (UnauthorizedInterceptor) this.unauthorizedInterceptorProvider.get());
    }

    public static DclCommonsModule_ProvideRequestInterceptorsFactory create(DclCommonsModule dclCommonsModule, Provider<RequestIdentifiersInterceptor> provider, Provider<AddStateroomHeaderInterceptor> provider2, Provider<VoyageNumberHeaderInterceptor> provider3, Provider<UnauthorizedInterceptor> provider4) {
        return new DclCommonsModule_ProvideRequestInterceptorsFactory(dclCommonsModule, provider, provider2, provider3, provider4);
    }

    public static List<Interceptor> provideRequestInterceptors(DclCommonsModule dclCommonsModule, RequestIdentifiersInterceptor requestIdentifiersInterceptor, AddStateroomHeaderInterceptor addStateroomHeaderInterceptor, VoyageNumberHeaderInterceptor voyageNumberHeaderInterceptor, UnauthorizedInterceptor unauthorizedInterceptor) {
        return (List) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideRequestInterceptors(requestIdentifiersInterceptor, addStateroomHeaderInterceptor, voyageNumberHeaderInterceptor, unauthorizedInterceptor));
    }
}
