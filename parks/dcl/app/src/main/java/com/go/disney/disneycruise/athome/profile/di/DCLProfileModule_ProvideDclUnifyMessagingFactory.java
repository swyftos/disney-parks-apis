package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessagingImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideDclUnifyMessagingFactory implements Factory<DclUnifyMessaging> {
    private final Provider<DclUnifyMessagingImpl> dclUnifyMessagingProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideDclUnifyMessagingFactory(DCLProfileModule module, Provider<DclUnifyMessagingImpl> dclUnifyMessagingProvider) {
        this.module = module;
        this.dclUnifyMessagingProvider = dclUnifyMessagingProvider;
    }

    @Override // javax.inject.Provider
    public DclUnifyMessaging get() {
        return provideDclUnifyMessaging(this.module, this.dclUnifyMessagingProvider.get());
    }

    public static DCLProfileModule_ProvideDclUnifyMessagingFactory create(DCLProfileModule module, Provider<DclUnifyMessagingImpl> dclUnifyMessagingProvider) {
        return new DCLProfileModule_ProvideDclUnifyMessagingFactory(module, dclUnifyMessagingProvider);
    }

    public static DclUnifyMessaging provideDclUnifyMessaging(DCLProfileModule instance, DclUnifyMessagingImpl dclUnifyMessaging) {
        return (DclUnifyMessaging) Preconditions.checkNotNullFromProvides(instance.provideDclUnifyMessaging(dclUnifyMessaging));
    }
}
