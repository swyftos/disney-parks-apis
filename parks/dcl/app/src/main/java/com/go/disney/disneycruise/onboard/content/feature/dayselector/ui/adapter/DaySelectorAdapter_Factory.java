package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class DaySelectorAdapter_Factory implements Factory<DaySelectorAdapter> {
    @Override // javax.inject.Provider
    public DaySelectorAdapter get() {
        return newInstance();
    }

    public static DaySelectorAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DaySelectorAdapter newInstance() {
        return new DaySelectorAdapter();
    }

    private static final class InstanceHolder {
        static final DaySelectorAdapter_Factory INSTANCE = new DaySelectorAdapter_Factory();

        private InstanceHolder() {
        }
    }
}
