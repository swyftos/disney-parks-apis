package com.go.disney.disneycruise.biometrics;

import android.content.Context;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricsManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010*R\"\u0010+\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/go/disney/disneycruise/biometrics/BiometricsManager;", "", "Lcom/go/disney/disneycruise/biometrics/CryptographyManager;", "cryptographyManager", "<init>", "(Lcom/go/disney/disneycruise/biometrics/CryptographyManager;)V", "", "hasBiometric", "hasDeviceCredentials", "Landroid/content/Context;", "context", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "defineAndCreatePromptInfo", "(ZZLandroid/content/Context;)Landroidx/biometric/BiometricPrompt$PromptInfo;", "", "initCryptoObject", "()V", "", "authenticators", "canAuthenticate", "(Landroid/content/Context;I)Z", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/go/disney/disneycruise/biometrics/AuthenticationCallback;", "callback", "initBiometricPrompt", "(Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/biometrics/AuthenticationCallback;)V", "Landroidx/biometric/BiometricPrompt$CryptoObject;", "cryptoObject", "authenticate", "(Landroidx/biometric/BiometricPrompt$CryptoObject;)V", "provideCryptoObject", "()Landroidx/biometric/BiometricPrompt$CryptoObject;", "Lcom/go/disney/disneycruise/biometrics/CryptographyManager;", "Landroidx/biometric/BiometricPrompt;", "biometricPrompt", "Landroidx/biometric/BiometricPrompt;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "", "secretKeyName", "Ljava/lang/String;", "Landroidx/biometric/BiometricPrompt$CryptoObject;", "isBiometricWeak", "Z", "()Z", "setBiometricWeak", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class BiometricsManager {
    private BiometricPrompt biometricPrompt;
    private BiometricPrompt.CryptoObject cryptoObject;
    private CryptographyManager cryptographyManager;
    private boolean isBiometricWeak;
    private BiometricPrompt.PromptInfo promptInfo;
    private final String secretKeyName;

    /* JADX INFO: compiled from: BiometricsManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricsStatus.values().length];
            try {
                iArr[BiometricsStatus.CAN_AUTHENTICATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public BiometricsManager(CryptographyManager cryptographyManager) {
        Intrinsics.checkNotNullParameter(cryptographyManager, "cryptographyManager");
        this.cryptographyManager = cryptographyManager;
        this.secretKeyName = "biometric_sample_encryption_key";
    }

    /* JADX INFO: renamed from: isBiometricWeak, reason: from getter */
    public final boolean getIsBiometricWeak() {
        return this.isBiometricWeak;
    }

    public final boolean canAuthenticate(Context context, int authenticators) {
        Intrinsics.checkNotNullParameter(context, "context");
        BiometricsUtils biometricsUtils = BiometricsUtils.INSTANCE;
        if (WhenMappings.$EnumSwitchMapping$0[biometricsUtils.canAuthenticate(context, authenticators).ordinal()] == 1) {
            return true;
        }
        if (authenticators == 32768 || authenticators == 33023) {
            return biometricsUtils.deviceHasPasswordPinLock(context);
        }
        return false;
    }

    public final void initBiometricPrompt(Fragment fragment, AuthenticationCallback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BiometricsUtils biometricsUtils = BiometricsUtils.INSTANCE;
        boolean zDeviceHasPasswordPinLock = biometricsUtils.deviceHasPasswordPinLock(contextRequireContext);
        boolean z = biometricsUtils.canAuthenticate(contextRequireContext, 255) == BiometricsStatus.CAN_AUTHENTICATE;
        if (z || zDeviceHasPasswordPinLock) {
            this.biometricPrompt = biometricsUtils.createBiometricPrompt(fragment, callback);
            this.promptInfo = defineAndCreatePromptInfo(z, zDeviceHasPasswordPinLock, contextRequireContext);
        } else {
            callback.onAuthenticationError(2, "No biometrics or device credential found");
        }
    }

    public final void authenticate(BiometricPrompt.CryptoObject cryptoObject) {
        Unit unit;
        BiometricPrompt.PromptInfo promptInfo = this.promptInfo;
        if (promptInfo != null) {
            if (cryptoObject != null) {
                BiometricPrompt biometricPrompt = this.biometricPrompt;
                if (biometricPrompt != null) {
                    biometricPrompt.authenticate(promptInfo, cryptoObject);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            BiometricPrompt biometricPrompt2 = this.biometricPrompt;
            if (biometricPrompt2 != null) {
                biometricPrompt2.authenticate(promptInfo);
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    private final BiometricPrompt.PromptInfo defineAndCreatePromptInfo(boolean hasBiometric, boolean hasDeviceCredentials, Context context) {
        boolean z;
        if (hasBiometric) {
            try {
                initCryptoObject();
                BiometricsUtils biometricsUtils = BiometricsUtils.INSTANCE;
                String string = context.getString(R$string.biometric_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = context.getString(R$string.empty);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = context.getString(R$string.empty);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = context.getString(R$string.cancel_button);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                try {
                    return biometricsUtils.createPromptInfo(string, string2, string3, string4, hasBiometric, hasDeviceCredentials);
                } catch (Exception unused) {
                    z = hasDeviceCredentials;
                    this.isBiometricWeak = true;
                    BiometricsUtils biometricsUtils2 = BiometricsUtils.INSTANCE;
                    String string5 = context.getString(R$string.device_credential_title);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String string6 = context.getString(R$string.device_credential_subtitle);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String string7 = context.getString(R$string.empty);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String string8 = context.getString(R$string.cancel_button);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    return biometricsUtils2.createPromptInfo(string5, string6, string7, string8, false, z);
                }
            } catch (Exception unused2) {
                z = hasDeviceCredentials;
            }
        } else {
            BiometricsUtils biometricsUtils3 = BiometricsUtils.INSTANCE;
            String string9 = context.getString(R$string.device_credential_title);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            String string10 = context.getString(R$string.device_credential_subtitle);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            String string11 = context.getString(R$string.empty);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            String string12 = context.getString(R$string.cancel_button);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            return biometricsUtils3.createPromptInfo(string9, string10, string11, string12, hasBiometric, hasDeviceCredentials);
        }
    }

    private final void initCryptoObject() throws Exception {
        this.cryptoObject = new BiometricPrompt.CryptoObject(this.cryptographyManager.getInitializedCipherForEncryption(this.secretKeyName));
    }

    /* JADX INFO: renamed from: provideCryptoObject, reason: from getter */
    public final BiometricPrompt.CryptoObject getCryptoObject() {
        return this.cryptoObject;
    }
}
