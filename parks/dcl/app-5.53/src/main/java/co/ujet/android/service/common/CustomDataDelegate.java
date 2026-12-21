package co.ujet.android.service.common;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/service/common/CustomDataDelegate;", "", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CustomDataDelegate {
    public final Handler a = new Handler(Looper.getMainLooper());
    public boolean b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/service/common/CustomDataDelegate$Companion;", "", "", "RESPONSE_TIME_TIMER", "J", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public final void a(final CustomDataCallback customDataCallback) {
        this.a.postDelayed(new Runnable() { // from class: co.ujet.android.service.common.CustomDataDelegate$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CustomDataDelegate.a(this.f$0, customDataCallback);
            }
        }, 30000L);
    }

    public static final void a(CustomDataDelegate customDataDelegate, CustomDataCallback customDataCallback) {
        Intrinsics.checkNotNullParameter(customDataDelegate, "this$0");
        if (!customDataDelegate.b && customDataCallback != null) {
            customDataCallback.a(null);
        }
        customDataDelegate.a.removeCallbacksAndMessages(null);
    }
}
