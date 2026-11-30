package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualQueueJobServiceHelper_Factory implements Factory<VirtualQueueJobServiceHelper> {
    private final Provider<Application> applicationProvider;

    private VirtualQueueJobServiceHelper_Factory(Provider<Application> applicationProvider) {
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public VirtualQueueJobServiceHelper get() {
        return newInstance(this.applicationProvider.get());
    }

    public static VirtualQueueJobServiceHelper_Factory create(Provider<Application> applicationProvider) {
        return new VirtualQueueJobServiceHelper_Factory(applicationProvider);
    }

    public static VirtualQueueJobServiceHelper newInstance(Application application) {
        return new VirtualQueueJobServiceHelper(application);
    }
}
