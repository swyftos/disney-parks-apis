package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class HalfStackModule_ProvideHalfStackContentAdapterFactory implements Factory<DclBaseAdapter> {
    public static DclBaseAdapter provideHalfStackContentAdapter(HalfStackModule halfStackModule, Map<Integer, DelegateAdapter<?, ?>> map, Context context) {
        return (DclBaseAdapter) Preconditions.checkNotNullFromProvides(halfStackModule.provideHalfStackContentAdapter(map, context));
    }
}
