package co.ujet.android.smartaction.manager;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.helper.BiometricHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/manager/VerificationManager;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VerificationManager {
    public final Context a;

    public VerificationManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    public final boolean a() {
        Logger.b("Available biometric type is: " + BiometricHelper.a(this.a) + ".name", new Object[0]);
        return BiometricHelper.b(this.a);
    }

    public final Intent b() {
        Object systemService = this.a.getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        return ((KeyguardManager) systemService).createConfirmDeviceCredentialIntent(null, null);
    }
}
