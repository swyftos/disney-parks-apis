package com.go.disney.disneycruise.onboard.util;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DateChangedLiveData_Factory implements Factory<DateChangedLiveData> {
    private final Provider<Application> applicationProvider;

    private DateChangedLiveData_Factory(Provider<Application> applicationProvider) {
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public DateChangedLiveData get() {
        return newInstance(this.applicationProvider.get());
    }

    public static DateChangedLiveData_Factory create(Provider<Application> applicationProvider) {
        return new DateChangedLiveData_Factory(applicationProvider);
    }

    public static DateChangedLiveData newInstance(Application application) {
        return new DateChangedLiveData(application);
    }
}
