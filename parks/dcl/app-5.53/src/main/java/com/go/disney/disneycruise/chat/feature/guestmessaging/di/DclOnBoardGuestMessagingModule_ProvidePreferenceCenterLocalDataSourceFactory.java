package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import android.content.Context;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.local.PreferenceCenterLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterLocalDataSourceFactory implements Factory<PreferenceCenterLocalDataSource> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardGuestMessagingModule module;

    private DclOnBoardGuestMessagingModule_ProvidePreferenceCenterLocalDataSourceFactory(DclOnBoardGuestMessagingModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceCenterLocalDataSource m727get() {
        return providePreferenceCenterLocalDataSource(this.module, (Context) this.contextProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterLocalDataSourceFactory create(DclOnBoardGuestMessagingModule module, Provider<Context> contextProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterLocalDataSourceFactory(module, contextProvider);
    }

    public static PreferenceCenterLocalDataSource providePreferenceCenterLocalDataSource(DclOnBoardGuestMessagingModule instance, Context context) {
        return (PreferenceCenterLocalDataSource) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterLocalDataSource(context));
    }
}
