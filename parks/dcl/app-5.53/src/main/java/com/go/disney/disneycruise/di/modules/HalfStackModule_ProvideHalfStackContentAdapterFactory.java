package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HalfStackModule_ProvideHalfStackContentAdapterFactory implements Factory<DclBaseAdapter> {
    public static DclBaseAdapter provideHalfStackContentAdapter(HalfStackModule halfStackModule, Map<Integer, DelegateAdapter<?, ?>> map, Context context) {
        return (DclBaseAdapter) Preconditions.checkNotNullFromProvides(halfStackModule.provideHalfStackContentAdapter(map, context));
    }
}
