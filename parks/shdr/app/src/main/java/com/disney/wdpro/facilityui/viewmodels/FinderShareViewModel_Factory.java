package com.disney.wdpro.facilityui.viewmodels;

import android.app.Application;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderShareViewModel_Factory implements Factory {
    private final Provider<Application> applicationProvider;

    public FinderShareViewModel_Factory(Provider<Application> provider) {
        this.applicationProvider = provider;
    }

    public static FinderShareViewModel_Factory create(Provider<Application> provider) {
        return new FinderShareViewModel_Factory(provider);
    }

    public static FinderShareViewModel newFinderShareViewModel(Application application) {
        return new FinderShareViewModel(application);
    }

    public static FinderShareViewModel provideInstance(Provider<Application> provider) {
        return new FinderShareViewModel(provider.get());
    }

    @Override // javax.inject.Provider
    public FinderShareViewModel get() {
        return provideInstance(this.applicationProvider);
    }
}
