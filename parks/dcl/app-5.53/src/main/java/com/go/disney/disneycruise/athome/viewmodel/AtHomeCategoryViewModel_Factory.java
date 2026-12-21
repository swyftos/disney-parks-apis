package com.go.disney.disneycruise.athome.viewmodel;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeCategoryViewModel_Factory implements Factory<AtHomeCategoryViewModel> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeCategoryViewModel m509get() {
        return newInstance();
    }

    public static AtHomeCategoryViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AtHomeCategoryViewModel newInstance() {
        return new AtHomeCategoryViewModel();
    }

    private static final class InstanceHolder {
        static final AtHomeCategoryViewModel_Factory INSTANCE = new AtHomeCategoryViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
