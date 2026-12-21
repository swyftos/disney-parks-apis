package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessagingImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideDclUnifyMessagingFactory implements Factory<DclUnifyMessaging> {
    private final Provider<DclUnifyMessagingImpl> dclUnifyMessagingProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideDclUnifyMessagingFactory(DCLProfileModule module, Provider<DclUnifyMessagingImpl> dclUnifyMessagingProvider) {
        this.module = module;
        this.dclUnifyMessagingProvider = dclUnifyMessagingProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclUnifyMessaging m429get() {
        return provideDclUnifyMessaging(this.module, (DclUnifyMessagingImpl) this.dclUnifyMessagingProvider.get());
    }

    public static DCLProfileModule_ProvideDclUnifyMessagingFactory create(DCLProfileModule module, Provider<DclUnifyMessagingImpl> dclUnifyMessagingProvider) {
        return new DCLProfileModule_ProvideDclUnifyMessagingFactory(module, dclUnifyMessagingProvider);
    }

    public static DclUnifyMessaging provideDclUnifyMessaging(DCLProfileModule instance, DclUnifyMessagingImpl dclUnifyMessaging) {
        return (DclUnifyMessaging) Preconditions.checkNotNullFromProvides(instance.provideDclUnifyMessaging(dclUnifyMessaging));
    }
}
