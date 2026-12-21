package com.go.disney.disneycruise.onboard.content.data.local;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class SelectedVoyageDayDataSource_Factory implements Factory<SelectedVoyageDayDataSource> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectedVoyageDayDataSource m1205get() {
        return newInstance();
    }

    public static SelectedVoyageDayDataSource_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SelectedVoyageDayDataSource newInstance() {
        return new SelectedVoyageDayDataSource();
    }

    private static final class InstanceHolder {
        static final SelectedVoyageDayDataSource_Factory INSTANCE = new SelectedVoyageDayDataSource_Factory();

        private InstanceHolder() {
        }
    }
}
