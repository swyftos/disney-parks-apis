package com.adobe.marketing.mobile;

import android.app.Activity;
import com.adobe.marketing.mobile.services.internal.context.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileCoreInitializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/LaunchInfoCollector;", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "()V", "onActivityResumed", "", "activity", "Landroid/app/Activity;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaunchInfoCollector implements App.ActivityLifecycleCallbacks {
    @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        App.ActivityLifecycleCallbacks.DefaultImpls.onActivityPaused(this, activity);
    }

    @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MobileCore.collectLaunchInfo(activity);
    }
}
