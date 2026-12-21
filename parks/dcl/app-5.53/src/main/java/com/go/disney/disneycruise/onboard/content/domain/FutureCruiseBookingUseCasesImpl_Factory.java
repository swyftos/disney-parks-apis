package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseBookingRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FutureCruiseBookingUseCasesImpl_Factory implements Factory<FutureCruiseBookingUseCasesImpl> {
    private final Provider<FutureCruiseBookingRepository> bookingRepositoryProvider;
    private final Provider<FutureCruiseBookingMapper> futureCruiseBookingMapperProvider;

    private FutureCruiseBookingUseCasesImpl_Factory(Provider<FutureCruiseBookingRepository> bookingRepositoryProvider, Provider<FutureCruiseBookingMapper> futureCruiseBookingMapperProvider) {
        this.bookingRepositoryProvider = bookingRepositoryProvider;
        this.futureCruiseBookingMapperProvider = futureCruiseBookingMapperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FutureCruiseBookingUseCasesImpl m1236get() {
        return newInstance((FutureCruiseBookingRepository) this.bookingRepositoryProvider.get(), (FutureCruiseBookingMapper) this.futureCruiseBookingMapperProvider.get());
    }

    public static FutureCruiseBookingUseCasesImpl_Factory create(Provider<FutureCruiseBookingRepository> bookingRepositoryProvider, Provider<FutureCruiseBookingMapper> futureCruiseBookingMapperProvider) {
        return new FutureCruiseBookingUseCasesImpl_Factory(bookingRepositoryProvider, futureCruiseBookingMapperProvider);
    }

    public static FutureCruiseBookingUseCasesImpl newInstance(FutureCruiseBookingRepository bookingRepository, FutureCruiseBookingMapper futureCruiseBookingMapper) {
        return new FutureCruiseBookingUseCasesImpl(bookingRepository, futureCruiseBookingMapper);
    }
}
