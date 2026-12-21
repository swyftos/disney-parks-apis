package com.disney.cruise.disneycruise.feature.more.di;

import android.content.Context;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MoreScreenModule_ProvideMoreScreenDatabaseFactory implements Factory<MoreScreenDatabase> {
    private final Provider<Context> contextProvider;
    private final MoreScreenModule module;

    private MoreScreenModule_ProvideMoreScreenDatabaseFactory(MoreScreenModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public MoreScreenDatabase get() {
        return provideMoreScreenDatabase(this.module, this.contextProvider.get());
    }

    public static MoreScreenModule_ProvideMoreScreenDatabaseFactory create(MoreScreenModule module, Provider<Context> contextProvider) {
        return new MoreScreenModule_ProvideMoreScreenDatabaseFactory(module, contextProvider);
    }

    public static MoreScreenDatabase provideMoreScreenDatabase(MoreScreenModule instance, Context context) {
        return (MoreScreenDatabase) Preconditions.checkNotNullFromProvides(instance.provideMoreScreenDatabase(context));
    }
}
