package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import android.content.Context;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.DeviceAuthType;
import com.disney.cruise.disneycruise.analytics.PrePopulationAnalytics;
import com.go.disney.disneycruise.biometrics.AuthenticationCallback;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import java.util.ArrayList;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadAtHomeDataViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0014J\u0018\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J3\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fJ\u0018\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModel;", "Landroidx/lifecycle/ViewModel;", "atHomeToOnboardEmbarking", "Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;", "biometricsManager", "Lcom/go/disney/disneycruise/biometrics/BiometricsManager;", "prePopulationAnalytics", "Lcom/disney/cruise/disneycruise/analytics/PrePopulationAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;Lcom/go/disney/disneycruise/biometrics/BiometricsManager;Lcom/disney/cruise/disneycruise/analytics/PrePopulationAnalytics;)V", "currentCryptoObject", "Landroidx/biometric/BiometricPrompt$CryptoObject;", "getSavedAtHomeData", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "hasBiometricToAuth", "", "context", "Landroid/content/Context;", "hasDeviceCredentialsToAuth", "initBiometricRequest", "", "fragment", "Landroidx/fragment/app/Fragment;", "authenticationCallback", "Lcom/go/disney/disneycruise/biometrics/AuthenticationCallback;", "startBiometricRequest", "validateCryptoObject", "co", "trackPrePopulationMatch", "biometricsEnabled", "deviceCredentialEnabled", "biometricsAccepted", "deviceAuthSuccess", "(ZZLjava/lang/Boolean;Ljava/lang/Boolean;)V", "trackPrePopulationMatchFailed", "getDeviceAuthType", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LoadAtHomeDataViewModel extends ViewModel {
    private final AtHomeToOnboardEmbarking atHomeToOnboardEmbarking;
    private final BiometricsManager biometricsManager;
    private BiometricPrompt.CryptoObject currentCryptoObject;
    private final PrePopulationAnalytics prePopulationAnalytics;

    public LoadAtHomeDataViewModel(AtHomeToOnboardEmbarking atHomeToOnboardEmbarking, BiometricsManager biometricsManager, PrePopulationAnalytics prePopulationAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeToOnboardEmbarking, "atHomeToOnboardEmbarking");
        Intrinsics.checkNotNullParameter(biometricsManager, "biometricsManager");
        Intrinsics.checkNotNullParameter(prePopulationAnalytics, "prePopulationAnalytics");
        this.atHomeToOnboardEmbarking = atHomeToOnboardEmbarking;
        this.biometricsManager = biometricsManager;
        this.prePopulationAnalytics = prePopulationAnalytics;
    }

    public final AtHomeToOnboardLoginData getSavedAtHomeData() {
        return this.atHomeToOnboardEmbarking.getData();
    }

    public final boolean hasBiometricToAuth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.biometricsManager.canAuthenticate(context, 255);
    }

    public final boolean hasDeviceCredentialsToAuth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.biometricsManager.canAuthenticate(context, 32768);
    }

    public final void initBiometricRequest(Fragment fragment, AuthenticationCallback authenticationCallback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(authenticationCallback, "authenticationCallback");
        this.biometricsManager.initBiometricPrompt(fragment, authenticationCallback);
        this.currentCryptoObject = this.biometricsManager.provideCryptoObject();
    }

    public final void startBiometricRequest() {
        this.biometricsManager.authenticate(this.currentCryptoObject);
    }

    public final boolean validateCryptoObject(BiometricPrompt.CryptoObject co, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (co == null) {
            return !hasBiometricToAuth(context) || this.biometricsManager.isBiometricWeak();
        }
        Cipher cipher = co.getCipher();
        BiometricPrompt.CryptoObject cryptoObject = this.currentCryptoObject;
        return Intrinsics.areEqual(cipher, cryptoObject != null ? cryptoObject.getCipher() : null);
    }

    public static /* synthetic */ void trackPrePopulationMatch$default(LoadAtHomeDataViewModel loadAtHomeDataViewModel, boolean z, boolean z2, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        loadAtHomeDataViewModel.trackPrePopulationMatch(z, z2, bool, bool2);
    }

    public final void trackPrePopulationMatch(boolean biometricsEnabled, boolean deviceCredentialEnabled, Boolean biometricsAccepted, Boolean deviceAuthSuccess) {
        this.prePopulationAnalytics.trackAuthPrePopulationEvent(true, null, biometricsEnabled, getDeviceAuthType(biometricsEnabled, deviceCredentialEnabled), biometricsAccepted, deviceAuthSuccess);
    }

    public final void trackPrePopulationMatchFailed(boolean biometricsEnabled, boolean deviceCredentialEnabled) {
        this.prePopulationAnalytics.trackAuthPrePopulationEvent(false, this.atHomeToOnboardEmbarking.getPrePopulationErrorReason(), biometricsEnabled, getDeviceAuthType(biometricsEnabled, deviceCredentialEnabled), null, null);
    }

    private final String getDeviceAuthType(boolean biometricsEnabled, boolean deviceCredentialEnabled) {
        ArrayList arrayList = new ArrayList();
        if (biometricsEnabled) {
            arrayList.add(DeviceAuthType.BIOMETRICS.getTypeName());
        }
        if (deviceCredentialEnabled) {
            arrayList.add(DeviceAuthType.DEVICE_CREDENTIALS.getTypeName());
        }
        if (arrayList.isEmpty()) {
            return DeviceAuthType.NONE.getTypeName();
        }
        return CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
