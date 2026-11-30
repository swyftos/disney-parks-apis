package com.disney.wdpro.my_plans_ui.di;

import androidx.lifecycle.r1;
import javax.inject.Provider;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class GenericViewModelFactory_Factory<T1 extends r1> implements tk0.e<GenericViewModelFactory<T1>> {
    private final j<T1> providerProvider;

    private GenericViewModelFactory_Factory(j<T1> jVar) {
        this.providerProvider = jVar;
    }

    public static <T1 extends r1> GenericViewModelFactory_Factory<T1> create(j<T1> jVar) {
        return new GenericViewModelFactory_Factory<>(jVar);
    }

    public static <T1 extends r1> GenericViewModelFactory<T1> newInstance(Provider<T1> provider) {
        return new GenericViewModelFactory<>(provider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenericViewModelFactory<T1> m250get() {
        return newInstance(this.providerProvider);
    }
}
