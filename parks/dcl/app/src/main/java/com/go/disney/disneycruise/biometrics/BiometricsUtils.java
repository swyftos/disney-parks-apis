package com.go.disney.disneycruise.biometrics;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceUiTestTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricsUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0014J6\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/biometrics/BiometricsUtils;", "", "<init>", "()V", "deviceHasPasswordPinLock", "", "context", "Landroid/content/Context;", "canAuthenticate", "Lcom/go/disney/disneycruise/biometrics/BiometricsStatus;", "authenticators", "", "createBiometricPrompt", "Landroidx/biometric/BiometricPrompt;", "fragment", "Landroidx/fragment/app/Fragment;", "callback", "Lcom/go/disney/disneycruise/biometrics/AuthenticationCallback;", "createAuthenticationCallback", "com/go/disney/disneycruise/biometrics/BiometricsUtils$createAuthenticationCallback$1", "(Lcom/go/disney/disneycruise/biometrics/AuthenticationCallback;)Lcom/go/disney/disneycruise/biometrics/BiometricsUtils$createAuthenticationCallback$1;", "createPromptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "title", "", "subtitle", "description", AssuranceUiTestTags.QuickConnectScreen.CANCEL_BUTTON, "useBiometrics", "useDeviceCredential", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BiometricsUtils {
    public static final BiometricsUtils INSTANCE = new BiometricsUtils();

    private BiometricsUtils() {
    }

    public final boolean deviceHasPasswordPinLock(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        return ((KeyguardManager) systemService).isKeyguardSecure();
    }

    public final BiometricsStatus canAuthenticate(Context context, int authenticators) {
        Intrinsics.checkNotNullParameter(context, "context");
        BiometricManager biometricManagerFrom = BiometricManager.from(context);
        Intrinsics.checkNotNullExpressionValue(biometricManagerFrom, "from(...)");
        int iCanAuthenticate = biometricManagerFrom.canAuthenticate(authenticators);
        if (iCanAuthenticate == -2) {
            return BiometricsStatus.ERROR_UNSUPPORTED;
        }
        if (iCanAuthenticate == 15) {
            return BiometricsStatus.ERROR_SECURITY_UPDATE_REQUIRED;
        }
        if (iCanAuthenticate == 0) {
            return BiometricsStatus.CAN_AUTHENTICATE;
        }
        if (iCanAuthenticate == 1) {
            return BiometricsStatus.ERROR_HW_UNAVAILABLE;
        }
        if (iCanAuthenticate == 11) {
            return BiometricsStatus.ERROR_NONE_ENROLLED;
        }
        if (iCanAuthenticate == 12) {
            return BiometricsStatus.ERROR_NO_HARDWARE;
        }
        return BiometricsStatus.STATUS_UNKNOWN;
    }

    public final BiometricPrompt createBiometricPrompt(Fragment fragment, AuthenticationCallback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new BiometricPrompt(fragment, createAuthenticationCallback(callback));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.go.disney.disneycruise.biometrics.BiometricsUtils$createAuthenticationCallback$1] */
    private final AnonymousClass1 createAuthenticationCallback(final AuthenticationCallback callback) {
        return new BiometricPrompt.AuthenticationCallback() { // from class: com.go.disney.disneycruise.biometrics.BiometricsUtils.createAuthenticationCallback.1
            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int errorCode, CharSequence errString) {
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(errorCode, errString);
                callback.onAuthenticationError(errorCode, errString);
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onAuthenticationSucceeded(result);
                callback.onAuthenticationSucceed(result);
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                callback.onAuthenticationFailed();
            }
        };
    }

    public final BiometricPrompt.PromptInfo createPromptInfo(String title, String subtitle, String description, String cancelButton, boolean useBiometrics, boolean useDeviceCredential) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        BiometricPrompt.PromptInfo.Builder description2 = new BiometricPrompt.PromptInfo.Builder().setTitle(title).setSubtitle(subtitle).setDescription(description);
        Intrinsics.checkNotNullExpressionValue(description2, "setDescription(...)");
        if (useDeviceCredential) {
            description2.setAllowedAuthenticators(useBiometrics ? 32783 : 32768);
        } else if (useBiometrics) {
            description2.setNegativeButtonText(cancelButton);
        }
        BiometricPrompt.PromptInfo promptInfoBuild = description2.build();
        Intrinsics.checkNotNullExpressionValue(promptInfoBuild, "build(...)");
        return promptInfoBuild;
    }
}
