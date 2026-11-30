package com.disney.wdpro.myplanrevamp.viewmodels;

import android.app.Application;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanSharedViewModel_Factory implements Factory {
    private final Provider<Application> applicationProvider;

    public MyPlanSharedViewModel_Factory(Provider<Application> provider) {
        this.applicationProvider = provider;
    }

    public static MyPlanSharedViewModel_Factory create(Provider<Application> provider) {
        return new MyPlanSharedViewModel_Factory(provider);
    }

    public static MyPlanSharedViewModel newMyPlanSharedViewModel(Application application) {
        return new MyPlanSharedViewModel(application);
    }

    public static MyPlanSharedViewModel provideInstance(Provider<Application> provider) {
        return new MyPlanSharedViewModel(provider.get());
    }

    @Override // javax.inject.Provider
    public MyPlanSharedViewModel get() {
        return provideInstance(this.applicationProvider);
    }
}
