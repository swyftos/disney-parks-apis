package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.CountdownClockData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class CountdownClockViewModelFactory_Factory implements Factory<CountdownClockViewModelFactory> {
    private final Provider<CountdownClockData> countdownClockDataProvider;

    private CountdownClockViewModelFactory_Factory(Provider<CountdownClockData> countdownClockDataProvider) {
        this.countdownClockDataProvider = countdownClockDataProvider;
    }

    @Override // javax.inject.Provider
    public CountdownClockViewModelFactory get() {
        return newInstance(this.countdownClockDataProvider.get());
    }

    public static CountdownClockViewModelFactory_Factory create(Provider<CountdownClockData> countdownClockDataProvider) {
        return new CountdownClockViewModelFactory_Factory(countdownClockDataProvider);
    }

    public static CountdownClockViewModelFactory newInstance(CountdownClockData countdownClockData) {
        return new CountdownClockViewModelFactory(countdownClockData);
    }
}
