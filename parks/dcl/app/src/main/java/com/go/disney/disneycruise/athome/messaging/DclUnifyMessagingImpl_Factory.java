package com.go.disney.disneycruise.athome.messaging;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclUnifyMessagingImpl_Factory implements Factory<DclUnifyMessagingImpl> {
    private final Provider<ConfigurationManager> configurationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DclGuestManager> guestManagerProvider;

    private DclUnifyMessagingImpl_Factory(Provider<ConfigurationManager> configurationManagerProvider, Provider<DclGuestManager> guestManagerProvider, Provider<Context> contextProvider) {
        this.configurationManagerProvider = configurationManagerProvider;
        this.guestManagerProvider = guestManagerProvider;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public DclUnifyMessagingImpl get() {
        return newInstance(this.configurationManagerProvider.get(), this.guestManagerProvider.get(), this.contextProvider.get());
    }

    public static DclUnifyMessagingImpl_Factory create(Provider<ConfigurationManager> configurationManagerProvider, Provider<DclGuestManager> guestManagerProvider, Provider<Context> contextProvider) {
        return new DclUnifyMessagingImpl_Factory(configurationManagerProvider, guestManagerProvider, contextProvider);
    }

    public static DclUnifyMessagingImpl newInstance(ConfigurationManager configurationManager, DclGuestManager guestManager, Context context) {
        return new DclUnifyMessagingImpl(configurationManager, guestManager, context);
    }
}
