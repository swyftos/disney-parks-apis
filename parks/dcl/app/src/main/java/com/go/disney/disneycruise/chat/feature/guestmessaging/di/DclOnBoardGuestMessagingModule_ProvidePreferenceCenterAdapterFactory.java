package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PreferenceCenterAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAdapterFactory implements Factory<PreferenceCenterAdapter> {
    public static PreferenceCenterAdapter providePreferenceCenterAdapter(DclOnBoardGuestMessagingModule instance) {
        return (PreferenceCenterAdapter) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterAdapter());
    }
}
