package com.disney.id.android.core.biometrics;

import android.content.Context;
import android.os.CancellationSignal;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Base64;
import androidx.fragment.app.r;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.ContextExtensionsKt;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s.f;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 T2\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$R(\u0010&\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010-\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b-\u0010'\u0012\u0004\b0\u0010\u0003\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\"\u00102\u001a\u0002018\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/disney/id/android/core/biometrics/LegacyBiometricSupport;", "Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "<init>", "()V", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "Ljavax/crypto/Cipher;", "getCipher", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljavax/crypto/Cipher;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "passedInCipher", C4Constants.LogDomain.DEFAULT, "loginId", "authenticateAndEnableCipher", "(Landroid/content/Context;Ljavax/crypto/Cipher;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljavax/crypto/Cipher;", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/id/android/core/biometrics/OneIDAuthenticationFuture;", "authFuture", "Ls/f;", "createBiometricPrompt", "(Landroidx/fragment/app/r;Lcom/disney/id/android/core/biometrics/OneIDAuthenticationFuture;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ls/f;", "emailAddress", "maskEmailAddress", "(Ljava/lang/String;)Ljava/lang/String;", "Ljavax/crypto/SecretKey;", "retrieveKey", "()Ljavax/crypto/SecretKey;", "Ls/f$d;", "createPromptInfo", "(Landroid/content/Context;Ljava/lang/String;)Ls/f$d;", "Lcom/google/gson/JsonObject;", "credentialsJson", C4Constants.LogDomain.DEFAULT, "authenticateAndDecryptPassword", "(Landroid/content/Context;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/google/gson/JsonObject;)Z", "Lcom/disney/id/android/storage/LocalStorage;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getSecureStorage$IdentitySDK_release$annotations", "unsecureStorage", "getUnsecureStorage$IdentitySDK_release", "setUnsecureStorage$IdentitySDK_release", "getUnsecureStorage$IdentitySDK_release$annotations", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "scalpController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "getScalpController$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigController;", "setScalpController$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigController;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "Lcom/disney/id/android/core/swid/SWID;", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLegacyBiometricSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyBiometricSupport.kt\ncom/disney/id/android/core/biometrics/LegacyBiometricSupport\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,498:1\n37#2:499\n36#2,3:500\n37#2:503\n36#2,3:504\n*S KotlinDebug\n*F\n+ 1 LegacyBiometricSupport.kt\ncom/disney/id/android/core/biometrics/LegacyBiometricSupport\n*L\n173#1:499\n173#1:500,3\n403#1:503\n403#1:504,3\n*E\n"})
public final class LegacyBiometricSupport implements V4BiometricSupport {

    @NotNull
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";

    @NotNull
    private static final String ONEID_SECURE_KEY = "OneIDSecure";

    @NotNull
    private static final String TAG = "LegacyBiometricSupport";

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public SiteConfigController scalpController;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public Stumper stumper;

    @Inject
    public SWID swid;

    @Inject
    public Telemetry telemetry;

    @Inject
    public LocalStorage unsecureStorage;
    public static final int $stable = 8;

    public LegacyBiometricSupport() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    private final Cipher authenticateAndEnableCipher(Context context, final Cipher passedInCipher, String loginId, TelemetryEventKey telemetryEventKey) {
        OneIDAuthenticationFuture oneIDAuthenticationFuture = new OneIDAuthenticationFuture(new CancellationSignal());
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        r rVar = (r) context;
        final f fVarCreateBiometricPrompt = createBiometricPrompt(rVar, oneIDAuthenticationFuture, telemetryEventKey);
        final f.d dVarCreatePromptInfo = createPromptInfo(rVar, loginId);
        rVar.runOnUiThread(new Runnable() { // from class: com.disney.id.android.core.biometrics.a
            @Override // java.lang.Runnable
            public final void run() {
                LegacyBiometricSupport.authenticateAndEnableCipher$lambda$0(fVarCreateBiometricPrompt, dVarCreatePromptInfo, passedInCipher);
            }
        });
        try {
            return oneIDAuthenticationFuture.get();
        } catch (InterruptedException e) {
            getStumper$IdentitySDK_release().e(TAG, "Authentication future failed.", LogCategory.DEFAULT, e);
            if (telemetryEventKey == null) {
                return null;
            }
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_BIOMETRICS_ERROR, "exception(" + e.getMessage() + ")", null, null, 48, null);
            return null;
        } catch (ExecutionException e2) {
            getStumper$IdentitySDK_release().e(TAG, "Authentication future failed.", LogCategory.DEFAULT, e2);
            if (telemetryEventKey == null) {
                return null;
            }
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_BIOMETRICS_ERROR, "exception(" + e2.getMessage() + ")", null, null, 48, null);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void authenticateAndEnableCipher$lambda$0(f fVar, f.d dVar, Cipher cipher) {
        fVar.b(dVar, new f.c(cipher));
    }

    private final f createBiometricPrompt(r activity, final OneIDAuthenticationFuture authFuture, final TelemetryEventKey telemetryEventKey) {
        Executor mainExecutor = androidx.core.content.a.getMainExecutor(activity);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
        return new f(activity, mainExecutor, new f.a() { // from class: com.disney.id.android.core.biometrics.LegacyBiometricSupport$createBiometricPrompt$callback$1
            public void onAuthenticationError(int errorCode, CharSequence errString) {
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(errorCode, errString);
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), "LegacyBiometricSupport", errorCode + " :: " + ((Object) errString), null, null, 12, null);
                if (errorCode == 13) {
                    Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), "LegacyBiometricSupport", "User cancelled biometric authentication prompt", null, null, 12, null);
                    if (telemetryEventKey != null) {
                        Telemetry.appendCodes$default(this.this$0.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, null, null, null, 56, null);
                    }
                } else {
                    Stumper stumper$IdentitySDK_release = this.this$0.getStumper$IdentitySDK_release();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(Locale.US, "Unrecoverable authentication error: %d\n%s", Arrays.copyOf(new Object[]{Integer.valueOf(errorCode), errString}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    Stumper.e$default(stumper$IdentitySDK_release, "LegacyBiometricSupport", str, null, null, 12, null);
                    if (telemetryEventKey != null) {
                        Telemetry.appendCodes$default(this.this$0.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_BIOMETRICS_ERROR, "errorcode(" + errorCode + "),errorstring(" + ((Object) errString) + ")", null, null, 48, null);
                    }
                }
                authFuture.complete(null);
            }

            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), "LegacyBiometricSupport", "Biometric read failed.", null, null, 12, null);
            }

            public void onAuthenticationSucceeded(f.b result) {
                Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
                super.onAuthenticationSucceeded(result);
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), "LegacyBiometricSupport", "Authentication was successful", null, null, 12, null);
                OneIDAuthenticationFuture oneIDAuthenticationFuture = authFuture;
                f.c cVarB = result.b();
                oneIDAuthenticationFuture.complete(cVarB != null ? cVarB.a() : null);
            }
        });
    }

    private final f.d createPromptInfo(Context context, String loginId) {
        f.d dVarA = new f.d.a().e(ContextExtensionsKt.fromResource(context, uk.a.identity_fingerprint_dialog_sign_in, getIdentityConfig$IdentitySDK_release().getLanguage())).c(loginId).b(false).d(ContextExtensionsKt.fromResource(context, uk.a.identity_fingerprint_dialog_cancel, getIdentityConfig$IdentitySDK_release().getLanguage())).a();
        Intrinsics.checkNotNullExpressionValue(dVarA, "build(...)");
        return dVarA;
    }

    private final Cipher getCipher(TelemetryEventKey telemetryEventKey) {
        try {
            return Cipher.getInstance("AES/CBC/PKCS7Padding");
        } catch (NoSuchAlgorithmException e) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to retrieve instance of cipher", LogCategory.DEFAULT, e);
            if (telemetryEventKey == null) {
                return null;
            }
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR, "exception(" + e.getMessage() + ")", null, null, 48, null);
            return null;
        } catch (NoSuchPaddingException e2) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to retrieve instance of cipher", LogCategory.DEFAULT, e2);
            if (telemetryEventKey == null) {
                return null;
            }
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR, "exception(" + e2.getMessage() + ")", null, null, 48, null);
            return null;
        }
    }

    static /* synthetic */ Cipher getCipher$default(LegacyBiometricSupport legacyBiometricSupport, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return legacyBiometricSupport.getCipher(telemetryEventKey);
    }

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    private final String maskEmailAddress(String emailAddress) {
        String str;
        if (emailAddress == null || !StringsKt.contains$default(emailAddress, "@", false, 2, (Object) null)) {
            return null;
        }
        String[] strArr = (String[]) StringsKt.split$default(emailAddress, new String[]{"@"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length != 2 || strArr[0].length() <= 0) {
            return null;
        }
        String str2 = strArr[0];
        int length = str2.length();
        if (length == 1) {
            str = "*";
        } else {
            String strSubstring = str2.substring(0, length > 4 ? 3 : 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            str = strSubstring + "****";
        }
        return str + "@" + strArr[1];
    }

    private final SecretKey retrieveKey() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(ONEID_SECURE_KEY, null);
            if (key instanceof SecretKey) {
                return (SecretKey) key;
            }
            return null;
        } catch (IOException e) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to load keystore", LogCategory.DEFAULT, e);
            return null;
        } catch (InvalidAlgorithmParameterException e2) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to generate key", LogCategory.DEFAULT, e2);
            return null;
        } catch (KeyStoreException e3) {
            getStumper$IdentitySDK_release().e(TAG, "Error accessing keystore", LogCategory.DEFAULT, e3);
            return null;
        } catch (NoSuchAlgorithmException e4) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to load keystore", LogCategory.DEFAULT, e4);
            return null;
        } catch (NoSuchProviderException e5) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to generate key", LogCategory.DEFAULT, e5);
            return null;
        } catch (UnrecoverableKeyException e6) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to retrieve key", LogCategory.DEFAULT, e6);
            return null;
        } catch (CertificateException e7) {
            getStumper$IdentitySDK_release().e(TAG, "Unable to load keystore", LogCategory.DEFAULT, e7);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:15:0x00d0 A[Catch: InvalidAlgorithmParameterException -> 0x00d8, InvalidKeyException -> 0x00da, KeyPermanentlyInvalidatedException -> 0x00e0, TRY_ENTER, TryCatch #3 {KeyPermanentlyInvalidatedException -> 0x00e0, InvalidAlgorithmParameterException -> 0x00d8, InvalidKeyException -> 0x00da, blocks: (B:15:0x00d0, B:22:0x00ef, B:21:0x00e9), top: B:49:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00e9 A[Catch: InvalidAlgorithmParameterException -> 0x00d8, InvalidKeyException -> 0x00da, KeyPermanentlyInvalidatedException -> 0x00e0, TryCatch #3 {KeyPermanentlyInvalidatedException -> 0x00e0, InvalidAlgorithmParameterException -> 0x00d8, InvalidKeyException -> 0x00da, blocks: (B:15:0x00d0, B:22:0x00ef, B:21:0x00e9), top: B:49:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:30:0x019b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0243  */
    /* JADX WARN: Code duplicated, block: B:43:0x0245  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.id.android.core.biometrics.V4BiometricSupport
    public boolean authenticateAndDecryptPassword(@NotNull Context context, @NotNull TelemetryEventKey telemetryEventKey, @NotNull JsonObject credentialsJson) {
        int i;
        String str;
        String str2;
        int i2;
        String str3;
        String str4;
        TelemetryEventKey telemetryEventKey2;
        String str5;
        String str6;
        Cipher cipherAuthenticateAndEnableCipher;
        byte[] bArrDecode;
        String str7 = ")";
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        Intrinsics.checkNotNullParameter(credentialsJson, "credentialsJson");
        SecretKey secretKeyRetrieveKey = retrieveKey();
        if (secretKeyRetrieveKey != null) {
            Cipher cipher = getCipher(telemetryEventKey);
            String strOptString = LegacyBiometricSupportKt.optString(credentialsJson, "password");
            boolean z = true;
            if (strOptString.length() > 0) {
                String[] strArr = (String[]) StringsKt.split$default(strOptString, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr.length == 2) {
                    str4 = strArr[0];
                    str3 = strArr[1];
                    str = IdentityBiometricSupport.LOGIN_VALUE;
                    str2 = "password";
                    z = true;
                    str7 = ")";
                    i2 = 0;
                } else {
                    Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str8 = String.format("Encrypted password is invalid.  Aborting. [%s]", Arrays.copyOf(new Object[]{strOptString}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    Stumper.e$default(stumper$IdentitySDK_release, TAG, str8, null, null, 12, null);
                    Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
                    TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR;
                    str = IdentityBiometricSupport.LOGIN_VALUE;
                    str2 = "password";
                    i2 = 0;
                    Telemetry.appendCodes$default(telemetry$IdentitySDK_release, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "invalid(cipherPieces)", null, null, 48, null);
                    cipher = null;
                    str3 = null;
                }
                if (cipher != null) {
                    try {
                        if (str4 != null) {
                            bArrDecode = Base64.decode(str4, i2);
                            Intrinsics.checkNotNull(bArrDecode);
                        } else {
                            bArrDecode = new byte[cipher.getBlockSize()];
                        }
                        cipher.init(2, secretKeyRetrieveKey, new IvParameterSpec(bArrDecode));
                        telemetryEventKey2 = telemetryEventKey;
                        str5 = TAG;
                        str3 = str3;
                    } catch (KeyPermanentlyInvalidatedException unused) {
                        str5 = TAG;
                        str6 = str;
                        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Key permanently invalidated.  Decryption is not possible.", null, null, 12, null);
                        credentialsJson.remove(str6);
                        telemetryEventKey2 = telemetryEventKey;
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR, "invalid(keyPermanently)", null, null, 48, null);
                        cipher = null;
                        if (cipher == null) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        return i;
                    } catch (InvalidAlgorithmParameterException e) {
                        getStumper$IdentitySDK_release().e(TAG, "Unable to initialize cipher.  Decryption is not possible", LogCategory.DEFAULT, e);
                        str3 = str3;
                        telemetryEventKey2 = telemetryEventKey;
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR, "invalid(algorithmParameter)", null, null, 48, null);
                        str5 = TAG;
                        cipher = null;
                    } catch (InvalidKeyException e2) {
                        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Invalid key exception: " + e2.getMessage(), null, null, 12, null);
                        credentialsJson.remove(str);
                        Telemetry telemetry$IdentitySDK_release2 = getTelemetry$IdentitySDK_release();
                        TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR;
                        telemetryEventKey2 = telemetryEventKey;
                        str5 = TAG;
                        str6 = str;
                        Telemetry.appendCodes$default(telemetry$IdentitySDK_release2, telemetryEventKey2, telemetryErrorCategory2, telemetryErrorCode2, "invalid(key)", null, null, 48, null);
                        cipher = null;
                        if (cipher == null) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        return i;
                    }
                    str6 = str;
                    if (cipher == null && (cipherAuthenticateAndEnableCipher = authenticateAndEnableCipher(context, cipher, maskEmailAddress(LegacyBiometricSupportKt.getStringSafely(credentialsJson, str6)), telemetryEventKey2)) != null) {
                        if (str3 != null) {
                            i = 0;
                            try {
                                byte[] bArrDoFinal = cipherAuthenticateAndEnableCipher.doFinal(Base64.decode(str3, 0));
                                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                                credentialsJson.addProperty(str2, new String(bArrDoFinal, Charsets.UTF_8));
                            } catch (BadPaddingException e3) {
                                getStumper$IdentitySDK_release().e(str5, "Decryption failed.", LogCategory.DEFAULT, e3);
                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR, "exception(" + e3.getMessage() + str7, null, null, 48, null);
                            } catch (IllegalBlockSizeException e4) {
                                String str9 = str7;
                                getStumper$IdentitySDK_release().e(str5, "Decryption failed.", LogCategory.DEFAULT, e4);
                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CRYPTOGRAPHY_ERROR, "exception(" + e4.getMessage() + str9, null, null, 48, null);
                            }
                        }
                        return z;
                    }
                    i = 0;
                } else {
                    i = i2;
                }
            } else {
                str = IdentityBiometricSupport.LOGIN_VALUE;
                str2 = "password";
                i2 = 0;
                str3 = null;
            }
            str4 = str3;
            if (cipher != null) {
                if (str4 != null) {
                    bArrDecode = Base64.decode(str4, i2);
                    Intrinsics.checkNotNull(bArrDecode);
                } else {
                    bArrDecode = new byte[cipher.getBlockSize()];
                }
                cipher.init(2, secretKeyRetrieveKey, new IvParameterSpec(bArrDecode));
                telemetryEventKey2 = telemetryEventKey;
                str5 = TAG;
                str3 = str3;
                str6 = str;
                if (cipher == null) {
                    i = 0;
                } else {
                    i = 0;
                }
            } else {
                i = i2;
            }
        } else {
            i = 0;
            credentialsJson.remove(IdentityBiometricSupport.LOGIN_VALUE);
        }
        return i;
    }

    @NotNull
    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    @NotNull
    public final SiteConfigController getScalpController$IdentitySDK_release() {
        SiteConfigController siteConfigController = this.scalpController;
        if (siteConfigController != null) {
            return siteConfigController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
        return null;
    }

    @NotNull
    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @NotNull
    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    @NotNull
    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final void setIdentityConfig$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setScalpController$IdentitySDK_release(@NotNull SiteConfigController siteConfigController) {
        Intrinsics.checkNotNullParameter(siteConfigController, "<set-?>");
        this.scalpController = siteConfigController;
    }

    public final void setSecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(@NotNull SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(@NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setUnsecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }
}
