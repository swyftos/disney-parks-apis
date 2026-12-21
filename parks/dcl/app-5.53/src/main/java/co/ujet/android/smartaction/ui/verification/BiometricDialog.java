package co.ujet.android.smartaction.ui.verification;

import android.content.Context;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import co.ujet.android.R;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/verification/BiometricDialog;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class BiometricDialog {
    public final BiometricPrompt a;
    public final BiometricPrompt.PromptInfo b;

    public BiometricDialog(Context context, Fragment fragment, BiometricsVerification.BiometricCallback biometricCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(biometricCallback, "callback");
        Executor mainExecutor = ContextCompat.getMainExecutor(context);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(context)");
        this.a = new BiometricPrompt(fragment, mainExecutor, biometricCallback);
        BiometricPrompt.PromptInfo.Builder builder = new BiometricPrompt.PromptInfo.Builder();
        Lazy lazy = SmartActionManager.a;
        SmartActionType smartActionType = SmartActionType.VERIFY;
        String strB = SmartActionManager.b(smartActionType);
        if (strB == null) {
            strB = context.getString(R.string.ujet_verification_title);
            Intrinsics.checkNotNullExpressionValue(strB, "context.getString(R.stri….ujet_verification_title)");
        }
        BiometricPrompt.PromptInfo.Builder title = builder.setTitle(strB);
        String strA = SmartActionManager.a(smartActionType);
        if (strA == null) {
            strA = context.getString(R.string.ujet_verification_description);
            Intrinsics.checkNotNullExpressionValue(strA, "context.getString(R.stri…verification_description)");
        }
        BiometricPrompt.PromptInfo promptInfoBuild = title.setDescription(strA).setNegativeButtonText(context.getString(R.string.ujet_common_cancel)).setConfirmationRequired(true).build();
        Intrinsics.checkNotNullExpressionValue(promptInfoBuild, "Builder()\n        .setTi…ed(true)\n        .build()");
        this.b = promptInfoBuild;
    }
}
