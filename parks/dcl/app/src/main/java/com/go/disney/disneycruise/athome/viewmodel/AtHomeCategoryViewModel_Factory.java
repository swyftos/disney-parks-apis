package com.go.disney.disneycruise.athome.viewmodel;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeCategoryViewModel_Factory implements Factory<AtHomeCategoryViewModel> {
    @Override // javax.inject.Provider
    public AtHomeCategoryViewModel get() {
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
