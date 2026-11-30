package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class HalfStackModule_ProvidePartySelectDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    public static DelegateAdapter<?, ?> providePartySelectDelegateAdapter(HalfStackModule halfStackModule) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(halfStackModule.providePartySelectDelegateAdapter());
    }
}
