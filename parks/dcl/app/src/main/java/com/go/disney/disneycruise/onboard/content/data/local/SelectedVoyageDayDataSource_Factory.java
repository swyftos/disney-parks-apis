package com.go.disney.disneycruise.onboard.content.data.local;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class SelectedVoyageDayDataSource_Factory implements Factory<SelectedVoyageDayDataSource> {
    @Override // javax.inject.Provider
    public SelectedVoyageDayDataSource get() {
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
