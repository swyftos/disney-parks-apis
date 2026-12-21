package com.go.disney.disneycruise.athome.messaging;

import android.app.Application;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.messaging.mobile.android.lib.hook.UMHostAppProvider;
import com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigurationManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/athome/messaging/ConfigurationManager;", "", "application", "Landroid/app/Application;", "umConfiguration", "Lcom/disney/messaging/mobile/android/lib/config/UmConfiguration;", "<init>", "(Landroid/app/Application;Lcom/disney/messaging/mobile/android/lib/config/UmConfiguration;)V", "initUMSDK", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ConfigurationManager {
    public static final int $stable = 0;

    @Inject
    public ConfigurationManager(Application application, UmConfiguration umConfiguration) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(umConfiguration, "umConfiguration");
        initUMSDK(application, umConfiguration);
    }

    private final void initUMSDK(Application application, UmConfiguration umConfiguration) {
        UMSDKCoreKit.sharedInstance().engage(new UMHostAppProvider.Builder(application, umConfiguration).build());
    }
}
