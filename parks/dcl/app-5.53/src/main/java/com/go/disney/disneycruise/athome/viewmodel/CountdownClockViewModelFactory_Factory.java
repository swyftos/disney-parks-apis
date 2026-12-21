package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.CountdownClockData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class CountdownClockViewModelFactory_Factory implements Factory<CountdownClockViewModelFactory> {
    private final Provider<CountdownClockData> countdownClockDataProvider;

    private CountdownClockViewModelFactory_Factory(Provider<CountdownClockData> countdownClockDataProvider) {
        this.countdownClockDataProvider = countdownClockDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CountdownClockViewModelFactory m525get() {
        return newInstance((CountdownClockData) this.countdownClockDataProvider.get());
    }

    public static CountdownClockViewModelFactory_Factory create(Provider<CountdownClockData> countdownClockDataProvider) {
        return new CountdownClockViewModelFactory_Factory(countdownClockDataProvider);
    }

    public static CountdownClockViewModelFactory newInstance(CountdownClockData countdownClockData) {
        return new CountdownClockViewModelFactory(countdownClockData);
    }
}
