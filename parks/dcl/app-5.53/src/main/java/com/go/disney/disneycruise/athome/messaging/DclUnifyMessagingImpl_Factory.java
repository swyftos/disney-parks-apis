package com.go.disney.disneycruise.athome.messaging;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclUnifyMessagingImpl_Factory implements Factory<DclUnifyMessagingImpl> {
    private final Provider<ConfigurationManager> configurationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DclGuestManager> guestManagerProvider;

    private DclUnifyMessagingImpl_Factory(Provider<ConfigurationManager> configurationManagerProvider, Provider<DclGuestManager> guestManagerProvider, Provider<Context> contextProvider) {
        this.configurationManagerProvider = configurationManagerProvider;
        this.guestManagerProvider = guestManagerProvider;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclUnifyMessagingImpl m387get() {
        return newInstance((ConfigurationManager) this.configurationManagerProvider.get(), (DclGuestManager) this.guestManagerProvider.get(), (Context) this.contextProvider.get());
    }

    public static DclUnifyMessagingImpl_Factory create(Provider<ConfigurationManager> configurationManagerProvider, Provider<DclGuestManager> guestManagerProvider, Provider<Context> contextProvider) {
        return new DclUnifyMessagingImpl_Factory(configurationManagerProvider, guestManagerProvider, contextProvider);
    }

    public static DclUnifyMessagingImpl newInstance(ConfigurationManager configurationManager, DclGuestManager guestManager, Context context) {
        return new DclUnifyMessagingImpl(configurationManager, guestManager, context);
    }
}
