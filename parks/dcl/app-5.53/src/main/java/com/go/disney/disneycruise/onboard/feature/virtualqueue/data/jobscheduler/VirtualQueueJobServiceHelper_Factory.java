package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualQueueJobServiceHelper_Factory implements Factory<VirtualQueueJobServiceHelper> {
    private final Provider<Application> applicationProvider;

    private VirtualQueueJobServiceHelper_Factory(Provider<Application> applicationProvider) {
        this.applicationProvider = applicationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueJobServiceHelper m1474get() {
        return newInstance((Application) this.applicationProvider.get());
    }

    public static VirtualQueueJobServiceHelper_Factory create(Provider<Application> applicationProvider) {
        return new VirtualQueueJobServiceHelper_Factory(applicationProvider);
    }

    public static VirtualQueueJobServiceHelper newInstance(Application application) {
        return new VirtualQueueJobServiceHelper(application);
    }
}
