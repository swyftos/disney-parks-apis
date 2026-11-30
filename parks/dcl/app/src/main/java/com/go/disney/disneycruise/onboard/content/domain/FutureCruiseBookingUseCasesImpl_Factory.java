package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseBookingRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseBookingUseCasesImpl_Factory implements Factory<FutureCruiseBookingUseCasesImpl> {
    private final Provider<FutureCruiseBookingRepository> bookingRepositoryProvider;
    private final Provider<FutureCruiseBookingMapper> futureCruiseBookingMapperProvider;

    private FutureCruiseBookingUseCasesImpl_Factory(Provider<FutureCruiseBookingRepository> bookingRepositoryProvider, Provider<FutureCruiseBookingMapper> futureCruiseBookingMapperProvider) {
        this.bookingRepositoryProvider = bookingRepositoryProvider;
        this.futureCruiseBookingMapperProvider = futureCruiseBookingMapperProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseBookingUseCasesImpl get() {
        return newInstance(this.bookingRepositoryProvider.get(), this.futureCruiseBookingMapperProvider.get());
    }

    public static FutureCruiseBookingUseCasesImpl_Factory create(Provider<FutureCruiseBookingRepository> bookingRepositoryProvider, Provider<FutureCruiseBookingMapper> futureCruiseBookingMapperProvider) {
        return new FutureCruiseBookingUseCasesImpl_Factory(bookingRepositoryProvider, futureCruiseBookingMapperProvider);
    }

    public static FutureCruiseBookingUseCasesImpl newInstance(FutureCruiseBookingRepository bookingRepository, FutureCruiseBookingMapper futureCruiseBookingMapper) {
        return new FutureCruiseBookingUseCasesImpl(bookingRepository, futureCruiseBookingMapper);
    }
}
