package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class HalfStackModule_ProvideTestAdapterContentFactory implements Factory<DelegateAdapter<?, ?>> {
    public static DelegateAdapter<?, ?> provideTestAdapterContent(HalfStackModule halfStackModule) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(halfStackModule.provideTestAdapterContent());
    }
}
