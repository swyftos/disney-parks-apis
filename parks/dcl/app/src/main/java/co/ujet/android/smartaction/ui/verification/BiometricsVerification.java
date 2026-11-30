package co.ujet.android.smartaction.ui.verification;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p001activity.result.ActivityResult;
import androidx.p001activity.result.ActivityResultCallback;
import androidx.p001activity.result.ActivityResultLauncher;
import androidx.p001activity.result.contract.ActivityResultContracts$StartActivityForResult;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.VerifyRequest;
import co.ujet.android.api.response.VerificationResponse;
import co.ujet.android.clean.presentation.psa.PsaPresenter;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.data.VerificationType;
import co.ujet.android.smartaction.helper.SmartActionResultCallback;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.manager.VerificationManager;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification.BiometricCallback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.sm.packet.StreamManagement;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/smartaction/ui/verification/BiometricsVerification;", "", "BiometricCallback", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class BiometricsVerification {
    public final Context a;
    public final Fragment b;
    public final SharedPreferences c;
    public final Lazy d;
    public final VerificationManager e;
    public final VerificationType f;
    public boolean g;
    public boolean h;
    public final ActivityResultLauncher i;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/verification/BiometricsVerification$BiometricCallback;", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @TargetApi(23)
    public final class BiometricCallback extends BiometricPrompt.AuthenticationCallback {
        public BiometricCallback() {
        }

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void onAuthenticationError(int i, CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            if (i != 7) {
                if (i == 10 || i == 13) {
                    Logger.f("Biometrics canceled", new Object[0]);
                    SmartActionManager.b("verification");
                    BiometricsVerification.this.a();
                    return;
                }
                return;
            }
            Logger.f(errString.toString(), new Object[0]);
            if (BiometricsVerification.this.e.b() == null) {
                Toast.makeText(BiometricsVerification.this.a, errString.toString(), 1).show();
            } else {
                BiometricsVerification biometricsVerification = BiometricsVerification.this;
                biometricsVerification.i.launch(biometricsVerification.e.b());
            }
        }

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            BiometricsVerification.a(BiometricsVerification.this);
            if (BiometricsVerification.this.c.getInt("failed_count", 0) > 1) {
                if (BiometricsVerification.this.e.b() == null) {
                    Logger.f("Failed biometric verification", new Object[0]);
                } else {
                    BiometricsVerification biometricsVerification = BiometricsVerification.this;
                    biometricsVerification.i.launch(biometricsVerification.e.b());
                }
            }
        }

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            BiometricsVerification.this.g = true;
            Logger.d("Biometric verification successful", new Object[0]);
            BiometricsVerification.this.b();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lco/ujet/android/smartaction/ui/verification/BiometricsVerification$Companion;", "", "", "FAILED_COUNT_KEY", "Ljava/lang/String;", "", "MAX_FAIL_COUNT", "I", "VERIFICATION_PREF_KEY", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public BiometricsVerification(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = context;
        this.b = fragment;
        this.c = context.getSharedPreferences("co.ujet.android.verification", 0);
        this.d = LazyKt.lazy(new Function0<BiometricDialog>() { // from class: co.ujet.android.smartaction.ui.verification.BiometricsVerification$biometricDialog$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final BiometricDialog invoke() {
                BiometricsVerification biometricsVerification = this.a;
                return new BiometricDialog(biometricsVerification.a, biometricsVerification.b, biometricsVerification.new BiometricCallback());
            }
        });
        VerificationManager verificationManager = new VerificationManager(context);
        this.e = verificationManager;
        this.f = verificationManager.a() ? VerificationType.BIOMETRICS : verificationManager.b() != null ? VerificationType.KEYGUARD : VerificationType.NONE;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = fragment.registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: co.ujet.android.smartaction.ui.verification.BiometricsVerification$$ExternalSyntheticLambda0
            @Override // androidx.p001activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BiometricsVerification.a(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "fragment.registerForActi…)\n            }\n        }");
        this.i = activityResultLauncherRegisterForActivityResult;
    }

    public static final void a(BiometricsVerification biometricsVerification) {
        biometricsVerification.c.edit().putInt("failed_count", biometricsVerification.c.getInt("failed_count", 0) + 1).apply();
    }

    public final void b() {
        Integer numValueOf;
        Logger.b("Sending biometrics verification", new Object[0]);
        SmartActionResultCallback smartActionResultCallback = SmartActionManager.f;
        LocalRepository localRepository = SmartActionResultsDelegate.a;
        ApiManager apiManager = null;
        if (localRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository = null;
        }
        Communication ongoingCommunication = localRepository.getOngoingCommunication();
        if (ongoingCommunication == null) {
            SmartActionResultsDelegate.a();
            SmartActionResultsDelegate.a(SmartActionType.VERIFY, (String) null, (PsaPresenter) smartActionResultCallback);
        } else {
            LocalRepository localRepository2 = SmartActionResultsDelegate.a;
            if (localRepository2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository2 = null;
            }
            if (localRepository2.getOngoingSmartActionId() > 0) {
                LocalRepository localRepository3 = SmartActionResultsDelegate.a;
                if (localRepository3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                    localRepository3 = null;
                }
                numValueOf = Integer.valueOf(localRepository3.getOngoingSmartActionId());
            } else {
                numValueOf = null;
            }
            ApiManager apiManager2 = SmartActionResultsDelegate.b;
            if (apiManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            } else {
                apiManager = apiManager2;
            }
            apiManager.a(ongoingCommunication.l(), ongoingCommunication.getId(), new VerifyRequest(numValueOf), new ApiCallback<VerificationResponse>() { // from class: co.ujet.android.smartaction.helper.SmartActionResultsDelegate$sendVerificationResults$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Logger.b(throwable, "Verify failed", new Object[0]);
                    SmartActionResultsDelegate.b("verification", StreamManagement.Failed.ELEMENT);
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse response) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(response, "response");
                    int i = response.a;
                    if (i == 200) {
                        Logger.d("Verified", new Object[0]);
                    } else {
                        Logger.f("Verify failed with code : %d", Integer.valueOf(i));
                        SmartActionResultsDelegate.b("verification", StreamManagement.Failed.ELEMENT);
                    }
                }
            });
        }
        a();
    }

    public final void c() {
        if (this.g) {
            a();
            return;
        }
        Logger.b("Start biometrics", new Object[0]);
        this.h = true;
        this.c.edit().clear().apply();
        if (this.f == VerificationType.BIOMETRICS && this.c.getInt("failed_count", 0) < 1) {
            BiometricDialog biometricDialog = (BiometricDialog) this.d.getValue();
            biometricDialog.a.authenticate(biometricDialog.b);
        } else if (this.e.b() != null) {
            this.i.launch(this.e.b());
        } else {
            Toast.makeText(this.a, R.string.ujet_verification_no_verification_method_android, 1).show();
            Logger.f("No identification method available", new Object[0]);
        }
    }

    public final void a() {
        this.c.edit().clear().apply();
        this.h = false;
        FragmentActivity activity = this.b.getActivity();
        if (activity == null) {
            return;
        }
        SmartActionRouter.a(activity);
    }

    public static final void a(BiometricsVerification this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (activityResult.getResultCode() == -1) {
            Logger.b("onKeyguardResult", new Object[0]);
            this$0.g = true;
            this$0.b();
        } else {
            Logger.f("Failed keyguard identification", new Object[0]);
            SmartActionManager.b("verification");
            this$0.a();
        }
    }
}
