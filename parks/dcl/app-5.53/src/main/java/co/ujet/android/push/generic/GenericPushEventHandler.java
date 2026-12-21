package co.ujet.android.push.generic;

import android.content.Context;
import co.ujet.android.app.common.UjetNotificationManager;
import co.ujet.android.commons.util.MainLooper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/push/generic/GenericPushEventHandler;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class GenericPushEventHandler {
    public static void a(final Context context) {
        MainLooper.post(new Runnable() { // from class: co.ujet.android.push.generic.GenericPushEventHandler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GenericPushEventHandler.b(context);
            }
        });
    }

    public static final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        new UjetNotificationManager(context).a(100000, "Push notification successfully configured!");
    }
}
