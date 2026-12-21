package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaySelectorAdapter_Factory implements Factory<DaySelectorAdapter> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DaySelectorAdapter m1249get() {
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
