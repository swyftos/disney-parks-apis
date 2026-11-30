package com.disney.id.android;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.JSONExtensionsKt;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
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
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import s.e;
import t4.f;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 ^2\u00020\u0001:\u0001^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010\u0003J)\u0010+\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020-2\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u0006J!\u00104\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b4\u00105J)\u00106\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b6\u00107J#\u00109\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/disney/id/android/OneIDBiometricSupport;", "Lcom/disney/id/android/BiometricSupport;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "isSupported", "()Z", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Ljavax/crypto/Cipher;", "getCipher", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Ljavax/crypto/Cipher;", "Lorg/json/JSONObject;", "response", C4Constants.LogDomain.DEFAULT, "stateKeyToUse", "state", "errorCategory", UXProxyConstants.Telemetry.ERROR_CODE_KEY, OneIDTrackerEvent.EVENT_PARAM_PROBLEM, C4Constants.LogDomain.DEFAULT, "updateBridgeResponseAndCompleteTrackingWithError", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/id/android/lightbox/LightboxActivity;", "lightboxActivity", "credentialsJson", "authenticateAndDecryptPassword", "(Lcom/disney/id/android/lightbox/LightboxActivity;Lcom/disney/id/android/tracker/TrackerEventKey;Lorg/json/JSONObject;)Z", "emailAddress", "maskEmailAddress", "(Ljava/lang/String;)Ljava/lang/String;", "passedInCipher", "loginId", "authenticateAndEnableCipher", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljavax/crypto/Cipher;Ljava/lang/String;Lcom/disney/id/android/tracker/TrackerEventKey;)Ljavax/crypto/Cipher;", "createIfMissing", "Ljavax/crypto/SecretKey;", "retrieveKey", "(Z)Ljavax/crypto/SecretKey;", "deleteKey", "Lcom/disney/id/android/OneIDAuthenticationFuture;", "authFuture", "Ls/f;", "createBiometricPrompt", "(Lcom/disney/id/android/lightbox/LightboxActivity;Lcom/disney/id/android/OneIDAuthenticationFuture;Lcom/disney/id/android/tracker/TrackerEventKey;)Ls/f;", "Ls/f$d;", "createPromptInfo", "(Ljava/lang/String;)Ls/f$d;", "isOptedOut", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "conversationID", "isBiometricEnabled", "(Landroid/content/Context;Ljava/lang/String;)Z", "getBridgeBiometricResponse", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "plainText", "encryptAfterAuthenticate", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/id/android/localdata/LocalStorage;", "storage", "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/SCALPController;", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nOneIDBiometricSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDBiometricSupport.kt\ncom/disney/id/android/OneIDBiometricSupport\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,840:1\n37#2,2:841\n37#2,2:843\n*S KotlinDebug\n*F\n+ 1 OneIDBiometricSupport.kt\ncom/disney/id/android/OneIDBiometricSupport\n*L\n244#1:841,2\n588#1:843,2\n*E\n"})
public final class OneIDBiometricSupport implements BiometricSupport {

    @NotNull
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";

    @NotNull
    private static final String ONEID_SECURE_KEY = "OneIDSecure";

    @NotNull
    private static final String OPT_OUT_KEY = "biometricsOptOut";

    @NotNull
    private static final String OPT_OUT_KEY_V2 = "touchOptOut";

    @NotNull
    private static final String PASSWORD_KEY = "password";

    @NotNull
    private static final String STATE_CANCELLED_BY_USER = "cancelled_by_user";

    @NotNull
    private static final String STATE_NOT_INITIALIZED = "not_initialized";

    @NotNull
    private static final String STATE_OPTED_OUT = "opted_out";

    @NotNull
    private static final String STATE_SUCCESS = "success";

    @NotNull
    private static final String USERNAME_KEY = "username";

    @Inject
    public Logger logger;

    @Inject
    public SCALPController scalpController;

    @Inject
    public LocalStorage storage;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;
    private static final String TAG = OneIDBiometricSupport.class.getSimpleName();

    public OneIDBiometricSupport() {
        OneIDDagger.getComponent().inject(this);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d9 A[Catch: InvalidKeyException -> 0x00d5, InvalidAlgorithmParameterException -> 0x00d7, KeyPermanentlyInvalidatedException -> 0x0125, TryCatch #4 {KeyPermanentlyInvalidatedException -> 0x0125, InvalidAlgorithmParameterException -> 0x00d7, InvalidKeyException -> 0x00d5, blocks: (B:20:0x00cd, B:26:0x00e1, B:25:0x00d9), top: B:69:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x020c  */
    private final boolean authenticateAndDecryptPassword(LightboxActivity lightboxActivity, TrackerEventKey trackerEventKey, JSONObject credentialsJson) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        Cipher cipher;
        Cipher cipherAuthenticateAndEnableCipher;
        byte[] bArrDecode;
        String str5 = "Decryption failed.";
        SecretKey secretKeyRetrieveKey = retrieveKey(false);
        if (secretKeyRetrieveKey != null) {
            Cipher cipher2 = getCipher(trackerEventKey);
            String strOptString = credentialsJson.optString("password");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                str5 = OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR;
                String[] strArr = (String[]) StringsKt.split$default(strOptString, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr.length == 2) {
                    String str6 = strArr[0];
                    str4 = strArr[1];
                    str2 = str5;
                    str = OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE;
                    str3 = str6;
                } else {
                    Logger logger$OneID_release = getLogger$OneID_release();
                    String str7 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str7, "TAG");
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str8 = String.format("Encrypted password is invalid.  Aborting. [%s]", Arrays.copyOf(new Object[]{strOptString}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    Logger.DefaultImpls.wtf$default(logger$OneID_release, str7, str8, null, 4, null);
                    OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
                    if (event != null) {
                        str2 = str5;
                        str = OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE;
                        event.appendCodes$OneID_release(str2, str, "invalid(cipherPieces)");
                    } else {
                        str2 = str5;
                        str = OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE;
                    }
                    cipher = null;
                    str3 = null;
                    str4 = null;
                }
                if (cipher != null) {
                    try {
                        if (str3 != null) {
                            bArrDecode = Base64.decode(str3, 0);
                            Intrinsics.checkNotNull(bArrDecode);
                        } else {
                            bArrDecode = new byte[cipher.getBlockSize()];
                        }
                        cipher.init(2, secretKeyRetrieveKey, new IvParameterSpec(bArrDecode));
                    } catch (KeyPermanentlyInvalidatedException unused) {
                        Logger logger$OneID_release2 = getLogger$OneID_release();
                        String str9 = TAG;
                        Intrinsics.checkNotNullExpressionValue(str9, "TAG");
                        Logger.DefaultImpls.e$default(logger$OneID_release2, str9, "Key permanently invalidated.  Decryption is not possible.", null, 4, null);
                        credentialsJson.remove("username");
                        OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKey);
                        if (event2 != null) {
                            event2.appendCodes$OneID_release(str2, str, "invalid(keyPermanently)");
                        }
                        cipher = null;
                    } catch (InvalidAlgorithmParameterException e) {
                        Logger logger$OneID_release3 = getLogger$OneID_release();
                        String str10 = TAG;
                        Intrinsics.checkNotNullExpressionValue(str10, "TAG");
                        logger$OneID_release3.e(str10, "Unable to initialize cipher.  Decryption is not possible", e);
                        OneIDTrackerEvent event3 = getTracker$OneID_release().getEvent(trackerEventKey);
                        if (event3 != null) {
                            event3.appendCodes$OneID_release(str2, str, "invalid(algorithmParameter)");
                        }
                        cipher = null;
                    } catch (InvalidKeyException e2) {
                        Logger logger$OneID_release4 = getLogger$OneID_release();
                        String str11 = TAG;
                        Intrinsics.checkNotNullExpressionValue(str11, "TAG");
                        logger$OneID_release4.e(str11, "Unable to initialize cipher.  Decryption is not possible", e2);
                        OneIDTrackerEvent event4 = getTracker$OneID_release().getEvent(trackerEventKey);
                        if (event4 != null) {
                            event4.appendCodes$OneID_release(str2, str, "invalid(key)");
                        }
                        cipher = null;
                    }
                    if (cipher == null && (cipherAuthenticateAndEnableCipher = authenticateAndEnableCipher(lightboxActivity, cipher, maskEmailAddress(JSONExtensionsKt.getStringSafely(credentialsJson, "username")), trackerEventKey)) != null) {
                        if (str4 != null) {
                            z = false;
                            try {
                                byte[] bArrDoFinal = cipherAuthenticateAndEnableCipher.doFinal(Base64.decode(str4, 0));
                                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                                try {
                                    credentialsJson.put("password", new String(bArrDoFinal, Charsets.UTF_8));
                                } catch (JSONException e3) {
                                    OneIDTrackerEvent event5 = getTracker$OneID_release().getEvent(trackerEventKey);
                                    if (event5 != null) {
                                        event5.appendCodes$OneID_release("INVALID_JSON", str, "exception(" + e3.getMessage() + ")");
                                    }
                                    return z;
                                }
                            } catch (BadPaddingException e4) {
                                Logger logger$OneID_release5 = getLogger$OneID_release();
                                String str12 = TAG;
                                Intrinsics.checkNotNullExpressionValue(str12, "TAG");
                                logger$OneID_release5.e(str12, str5, e4);
                                OneIDTrackerEvent event6 = getTracker$OneID_release().getEvent(trackerEventKey);
                                if (event6 != null) {
                                    event6.appendCodes$OneID_release(str2, str, "exception(" + e4.getMessage() + ")");
                                }
                            } catch (IllegalBlockSizeException e5) {
                                String str13 = str5;
                                Logger logger$OneID_release6 = getLogger$OneID_release();
                                String str14 = TAG;
                                Intrinsics.checkNotNullExpressionValue(str14, "TAG");
                                logger$OneID_release6.e(str14, str13, e5);
                                OneIDTrackerEvent event7 = getTracker$OneID_release().getEvent(trackerEventKey);
                                if (event7 != null) {
                                    event7.appendCodes$OneID_release(str2, str, "exception(" + e5.getMessage() + ")");
                                }
                            }
                        }
                        return true;
                    }
                    z = false;
                } else {
                    z = false;
                }
            } else {
                str = OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE;
                str2 = OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR;
                str3 = null;
                str4 = null;
            }
            cipher = cipher2;
            if (cipher != null) {
                if (str3 != null) {
                    bArrDecode = Base64.decode(str3, 0);
                    Intrinsics.checkNotNull(bArrDecode);
                } else {
                    bArrDecode = new byte[cipher.getBlockSize()];
                }
                cipher.init(2, secretKeyRetrieveKey, new IvParameterSpec(bArrDecode));
                if (cipher == null) {
                    z = false;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
            credentialsJson.remove("username");
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Cipher authenticateAndEnableCipher(LightboxActivity lightboxActivity, final Cipher passedInCipher, String loginId, TrackerEventKey trackerEventKey) {
        OneIDTrackerEvent event;
        OneIDTrackerEvent event2;
        OneIDAuthenticationFuture oneIDAuthenticationFuture = new OneIDAuthenticationFuture(new f());
        final s.f fVarCreateBiometricPrompt = createBiometricPrompt(lightboxActivity, oneIDAuthenticationFuture, trackerEventKey);
        final s.f.d dVarCreatePromptInfo = createPromptInfo(loginId);
        lightboxActivity.runOnUiThread(new Runnable() { // from class: com.disney.id.android.c
            @Override // java.lang.Runnable
            public final void run() {
                OneIDBiometricSupport.authenticateAndEnableCipher$lambda$0(fVarCreateBiometricPrompt, dVarCreatePromptInfo, passedInCipher);
            }
        });
        try {
            return oneIDAuthenticationFuture.get();
        } catch (InterruptedException e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            logger$OneID_release.wtf(str, "Authentication future failed.", e);
            if (trackerEventKey == null || (event2 = getTracker$OneID_release().getEvent(trackerEventKey)) == null) {
                return null;
            }
            event2.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_BIOMETRICS_ERROR, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "exception(" + e.getMessage() + ")");
            return null;
        } catch (ExecutionException e2) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            logger$OneID_release2.wtf(str2, "Authentication future failed.", e2);
            if (trackerEventKey == null || (event = getTracker$OneID_release().getEvent(trackerEventKey)) == null) {
                return null;
            }
            event.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_BIOMETRICS_ERROR, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "exception(" + e2.getMessage() + ")");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void authenticateAndEnableCipher$lambda$0(s.f fVar, s.f.d dVar, Cipher cipher) {
        Intrinsics.checkNotNullParameter(fVar, "$biometricPrompt");
        Intrinsics.checkNotNullParameter(dVar, "$promptInfo");
        Intrinsics.checkNotNullParameter(cipher, "$passedInCipher");
        fVar.b(dVar, new s.f.c(cipher));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final s.f createBiometricPrompt(LightboxActivity lightboxActivity, final OneIDAuthenticationFuture authFuture, final TrackerEventKey trackerEventKey) {
        Executor mainExecutor = androidx.core.content.a.getMainExecutor(lightboxActivity);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
        return new s.f(lightboxActivity, mainExecutor, new s.f.a() { // from class: com.disney.id.android.OneIDBiometricSupport$createBiometricPrompt$callback$1
            public void onAuthenticationError(int errorCode, @NotNull CharSequence errString) {
                OneIDTrackerEvent event;
                OneIDTrackerEvent event2;
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(errorCode, errString);
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDBiometricSupport.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, errorCode + " :: " + ((Object) errString), null, 4, null);
                if (errorCode == 13) {
                    Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                    String str2 = OneIDBiometricSupport.TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release2, str2, "User cancelled biometric authentication prompt", null, 4, null);
                    if (trackerEventKey != null && (event2 = this.this$0.getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                        OneIDTrackerEvent.appendCodes$OneID_release$default(event2, "USER_CANCELLED", OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, 4, null);
                    }
                } else {
                    Logger logger$OneID_release3 = this.this$0.getLogger$OneID_release();
                    String str3 = OneIDBiometricSupport.TAG;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str4 = String.format(Locale.US, "Unrecoverable authentication error: %d\n%s", Arrays.copyOf(new Object[]{Integer.valueOf(errorCode), errString}, 2));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    Logger.DefaultImpls.e$default(logger$OneID_release3, str3, str4, null, 4, null);
                    if (trackerEventKey != null && (event = this.this$0.getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                        event.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_BIOMETRICS_ERROR, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "errorcode(" + errorCode + "),errorstring(" + ((Object) errString) + ")");
                    }
                }
                authFuture.complete(null);
            }

            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDBiometricSupport.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Biometric read failed.", null, 4, null);
            }

            public void onAuthenticationSucceeded(@NotNull s.f.b result) {
                Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
                super.onAuthenticationSucceeded(result);
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDBiometricSupport.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Authentication was successful", null, 4, null);
                OneIDAuthenticationFuture oneIDAuthenticationFuture = authFuture;
                s.f.c cVarB = result.b();
                oneIDAuthenticationFuture.complete(cVarB != null ? cVarB.a() : null);
            }
        });
    }

    private final s.f.d createPromptInfo(String loginId) {
        s.f.d dVarA = new s.f.d.a().e(getScalpController$OneID_release().getMessage("FINGERPRINT_DIALOG_SIGN_IN")).c(loginId).b(false).d(getScalpController$OneID_release().getMessage("FINGERPRINT_DIALOG_CANCEL")).a();
        Intrinsics.checkNotNullExpressionValue(dVarA, "build(...)");
        return dVarA;
    }

    private final void deleteKey() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            Intrinsics.checkNotNullExpressionValue(keyStore, "getInstance(...)");
            keyStore.load(null);
            keyStore.deleteEntry(ONEID_SECURE_KEY);
        } catch (IOException e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            logger$OneID_release.e(str, "Unable to load keystore.  Key not deleted.", e);
        } catch (KeyStoreException e2) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            logger$OneID_release2.e(str2, "Error accessing keystore.  Key not deleted.", e2);
        } catch (NoSuchAlgorithmException e3) {
            Logger logger$OneID_release3 = getLogger$OneID_release();
            String str3 = TAG;
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            logger$OneID_release3.e(str3, "Unable to load keystore.  Key not deleted.", e3);
        } catch (CertificateException e4) {
            Logger logger$OneID_release4 = getLogger$OneID_release();
            String str4 = TAG;
            Intrinsics.checkNotNullExpressionValue(str4, "TAG");
            logger$OneID_release4.e(str4, "Unable to load keystore.  Key not deleted.", e4);
        }
    }

    private final Cipher getCipher(TrackerEventKey trackerEventKey) {
        OneIDTrackerEvent event;
        OneIDTrackerEvent event2;
        try {
            return Cipher.getInstance("AES/CBC/PKCS7Padding");
        } catch (NoSuchAlgorithmException e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            logger$OneID_release.e(str, "Unable to retrieve instance of cipher", e);
            if (trackerEventKey == null || (event2 = getTracker$OneID_release().getEvent(trackerEventKey)) == null) {
                return null;
            }
            event2.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "exception(" + e.getMessage() + ")");
            return null;
        } catch (NoSuchPaddingException e2) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            logger$OneID_release2.e(str2, "Unable to retrieve instance of cipher", e2);
            if (trackerEventKey == null || (event = getTracker$OneID_release().getEvent(trackerEventKey)) == null) {
                return null;
            }
            event.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "exception(" + e2.getMessage() + ")");
            return null;
        }
    }

    static /* synthetic */ Cipher getCipher$default(OneIDBiometricSupport oneIDBiometricSupport, TrackerEventKey trackerEventKey, int i, Object obj) {
        if ((i & 1) != 0) {
            trackerEventKey = null;
        }
        return oneIDBiometricSupport.getCipher(trackerEventKey);
    }

    private final boolean isSupported() {
        return true;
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

    private final SecretKey retrieveKey(boolean createIfMissing) {
        SecretKey secretKey = null;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(ONEID_SECURE_KEY, null);
            SecretKey secretKey2 = key instanceof SecretKey ? (SecretKey) key : null;
            if (secretKey2 != null || !createIfMissing) {
                return secretKey2;
            }
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                KeyGenParameterSpec.Builder userAuthenticationRequired = new KeyGenParameterSpec.Builder(ONEID_SECURE_KEY, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setUserAuthenticationRequired(true);
                Intrinsics.checkNotNullExpressionValue(userAuthenticationRequired, "setUserAuthenticationRequired(...)");
                keyGenerator.init(userAuthenticationRequired.build());
                keyGenerator.generateKey();
                Key key2 = keyStore.getKey(ONEID_SECURE_KEY, null);
                Intrinsics.checkNotNull(key2, "null cannot be cast to non-null type javax.crypto.SecretKey");
                return (SecretKey) key2;
            } catch (IOException e) {
                e = e;
                secretKey = secretKey2;
                Logger logger$OneID_release = getLogger$OneID_release();
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                logger$OneID_release.e(str, "Unable to load keystore", e);
                return secretKey;
            } catch (InvalidAlgorithmParameterException e2) {
                e = e2;
                secretKey = secretKey2;
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger$OneID_release2.e(str2, "Unable to generate key", e);
                return secretKey;
            } catch (KeyStoreException e3) {
                e = e3;
                secretKey = secretKey2;
                Logger logger$OneID_release3 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                logger$OneID_release3.e(str3, "Error accessing keystore", e);
                return secretKey;
            } catch (NoSuchAlgorithmException e4) {
                e = e4;
                secretKey = secretKey2;
                Logger logger$OneID_release4 = getLogger$OneID_release();
                String str4 = TAG;
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                logger$OneID_release4.e(str4, "Unable to load keystore", e);
                return secretKey;
            } catch (NoSuchProviderException e5) {
                e = e5;
                secretKey = secretKey2;
                Logger logger$OneID_release5 = getLogger$OneID_release();
                String str5 = TAG;
                Intrinsics.checkNotNullExpressionValue(str5, "TAG");
                logger$OneID_release5.e(str5, "Unable to generate key", e);
                return secretKey;
            } catch (UnrecoverableKeyException e6) {
                e = e6;
                secretKey = secretKey2;
                Logger logger$OneID_release6 = getLogger$OneID_release();
                String str6 = TAG;
                Intrinsics.checkNotNullExpressionValue(str6, "TAG");
                logger$OneID_release6.e(str6, "Unable to retrieve key", e);
                return secretKey;
            } catch (CertificateException e7) {
                e = e7;
                secretKey = secretKey2;
                Logger logger$OneID_release7 = getLogger$OneID_release();
                String str7 = TAG;
                Intrinsics.checkNotNullExpressionValue(str7, "TAG");
                logger$OneID_release7.e(str7, "Unable to load keystore", e);
                return secretKey;
            }
        } catch (IOException e8) {
            e = e8;
        } catch (InvalidAlgorithmParameterException e9) {
            e = e9;
        } catch (KeyStoreException e10) {
            e = e10;
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
        } catch (NoSuchProviderException e12) {
            e = e12;
        } catch (UnrecoverableKeyException e13) {
            e = e13;
        } catch (CertificateException e14) {
            e = e14;
        }
    }

    private final void updateBridgeResponseAndCompleteTrackingWithError(JSONObject response, String stateKeyToUse, String state, TrackerEventKey trackerEventKey, String errorCategory, String errorCode, boolean problem) {
        try {
            response.put(stateKeyToUse, state);
        } catch (JSONException e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            logger$OneID_release.e(str, "Invalid json", e);
            OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
            if (event != null) {
                event.appendCodes$OneID_release("INVALID_JSON", OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "exception(" + e.getMessage() + ")");
            }
        }
        Tracker tracker$OneID_release = getTracker$OneID_release();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.US, "state(%s)", Arrays.copyOf(new Object[]{state}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKey, problem, errorCode, errorCategory, str2, false, 32, null);
    }

    @Override // com.disney.id.android.BiometricSupport
    @Nullable
    public String encryptAfterAuthenticate(@NotNull LightboxActivity lightboxActivity, @Nullable String plainText) {
        Cipher cipher$default;
        Cipher cipherAuthenticateAndEnableCipher;
        Intrinsics.checkNotNullParameter(lightboxActivity, "lightboxActivity");
        if (plainText == null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, str, "Fingerprint authentication not available.  No encryption possible.", null, 4, null);
            return null;
        }
        SecretKey secretKeyRetrieveKey = retrieveKey(true);
        if (secretKeyRetrieveKey == null || (cipher$default = getCipher$default(this, null, 1, null)) == null) {
            return null;
        }
        Cipher cipher = cipher$default;
        boolean z = false;
        SecretKey secretKeyRetrieveKey2 = secretKeyRetrieveKey;
        do {
            if (cipher != null) {
                try {
                    cipher.init(1, secretKeyRetrieveKey2);
                } catch (KeyPermanentlyInvalidatedException e) {
                    Logger logger$OneID_release2 = getLogger$OneID_release();
                    String str2 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                    Logger.DefaultImpls.i$default(logger$OneID_release2, str2, "Key permanently invalidated.  Resetting key.", null, 4, null);
                    if (z) {
                        Logger logger$OneID_release3 = getLogger$OneID_release();
                        Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                        logger$OneID_release3.i(str2, "Failed to reset key.  Disabling encryption.", e);
                        deleteKey();
                        secretKeyRetrieveKey2 = null;
                        cipher = null;
                    } else {
                        deleteKey();
                        secretKeyRetrieveKey2 = retrieveKey(true);
                        z = true;
                    }
                } catch (InvalidKeyException e2) {
                    Logger logger$OneID_release4 = getLogger$OneID_release();
                    String str3 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                    logger$OneID_release4.e(str3, "Unable to initialize cipher", e2);
                    cipher = null;
                }
            }
            z = false;
        } while (z);
        if (cipher == null || (cipherAuthenticateAndEnableCipher = authenticateAndEnableCipher(lightboxActivity, cipher, null, null)) == null) {
            return null;
        }
        try {
            String strEncodeToString = Base64.encodeToString(cipherAuthenticateAndEnableCipher.getIV(), 2);
            byte[] bytes = plainText.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return strEncodeToString + ":" + Base64.encodeToString(cipherAuthenticateAndEnableCipher.doFinal(bytes), 2);
        } catch (BadPaddingException e3) {
            Logger logger$OneID_release5 = getLogger$OneID_release();
            String str4 = TAG;
            Intrinsics.checkNotNullExpressionValue(str4, "TAG");
            logger$OneID_release5.e(str4, "Encryption failed.", e3);
            return null;
        } catch (IllegalBlockSizeException e4) {
            Logger logger$OneID_release6 = getLogger$OneID_release();
            String str5 = TAG;
            Intrinsics.checkNotNullExpressionValue(str5, "TAG");
            logger$OneID_release6.e(str5, "Encryption failed.", e4);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x008b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.id.android.BiometricSupport
    @NotNull
    public String getBridgeBiometricResponse(@NotNull LightboxActivity lightboxActivity, @NotNull String stateKeyToUse, @Nullable String conversationID) throws JSONException {
        OneIDBiometricSupport oneIDBiometricSupport;
        String str;
        Intrinsics.checkNotNullParameter(lightboxActivity, "lightboxActivity");
        Intrinsics.checkNotNullParameter(stateKeyToUse, "stateKeyToUse");
        if (!isBiometricEnabled(lightboxActivity, conversationID)) {
            return C4Constants.LogDomain.DEFAULT;
        }
        TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), conversationID, EventAction.LOG_BIOMETRIC_CHECK, getSwid$OneID_release().get(), null, null, 24, null);
        JSONObject jSONObject = new JSONObject();
        if (isOptedOut()) {
            updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_OPTED_OUT, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, false);
        } else {
            JSONObject jSONObjectPut = new JSONObject().put("username", getStorage$OneID_release().get("username")).put("password", getStorage$OneID_release().get("password"));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            String strOptString = jSONObjectPut.optString("username");
            String strOptString2 = jSONObjectPut.optString("password");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() == 0) {
                updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_NOT_INITIALIZED, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, false);
            } else {
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() == 0) {
                    updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_NOT_INITIALIZED, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, false);
                } else {
                    try {
                        jSONObject.put("username", strOptString);
                        oneIDBiometricSupport = this;
                        str = stateKeyToUse;
                    } catch (JSONException unused) {
                        oneIDBiometricSupport = this;
                        str = stateKeyToUse;
                        oneIDBiometricSupport.updateBridgeResponseAndCompleteTrackingWithError(jSONObject, str, STATE_NOT_INITIALIZED, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "INVALID_JSON", true);
                    }
                    if (oneIDBiometricSupport.authenticateAndDecryptPassword(lightboxActivity, trackerEventKeyStartConversationEvent$default, jSONObjectPut)) {
                        String strOptString3 = jSONObjectPut.optString("password");
                        Intrinsics.checkNotNull(strOptString3);
                        if (strOptString3.length() > 0) {
                            try {
                                jSONObject.put("password", strOptString3);
                                jSONObject.put(str, "success");
                            } catch (JSONException unused2) {
                                oneIDBiometricSupport.updateBridgeResponseAndCompleteTrackingWithError(jSONObject, str, STATE_NOT_INITIALIZED, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "INVALID_JSON", true);
                            }
                            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, null, null, null, false, 62, null);
                            jSONObject = jSONObject;
                        } else {
                            updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_NOT_INITIALIZED, trackerEventKeyStartConversationEvent$default, "UNKNOWN_ERROR", "INVALID_JSON", true);
                        }
                    } else if (jSONObjectPut.has("username")) {
                        updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_CANCELLED_BY_USER, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, false);
                    } else {
                        jSONObject.remove("username");
                        updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_NOT_INITIALIZED, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, false);
                    }
                }
            }
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    @NotNull
    public final SCALPController getScalpController$OneID_release() {
        SCALPController sCALPController = this.scalpController;
        if (sCALPController != null) {
            return sCALPController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
        return null;
    }

    @NotNull
    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storage");
        return null;
    }

    @NotNull
    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @NotNull
    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    @Override // com.disney.id.android.BiometricSupport
    public boolean isBiometricEnabled(@NotNull Context context, @Nullable String conversationID) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        boolean z = e.h(context).b(15) == 0;
        if (!z && e.h(context).b(255) == 0) {
            Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), conversationID, false, EventAction.LOG_BIOMETRIC_WEAK, getSwid$OneID_release().get(), null, null, null, null, false, 498, null);
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release, str, "The device has Biometric Class 2 (Weak) but not Strong, meaning it does not support biometrics for OneID purposes.", null, 4, null);
        }
        return isSupported() && z && getScalpController$OneID_release().isBiometricEnabled();
    }

    @Override // com.disney.id.android.BiometricSupport
    public boolean isOptedOut() {
        if (Intrinsics.areEqual(getScalpController$OneID_release().getBundleVersion(), OneIDSCALPController.USE_VERSION_2)) {
            return isSupported() && Intrinsics.areEqual(getStorage$OneID_release().get(OPT_OUT_KEY_V2), UXProxyConstants.FlowControl.TRUE_VALUE);
        }
        return isSupported() && Intrinsics.areEqual(getStorage$OneID_release().get("biometricsOptOut"), UXProxyConstants.FlowControl.TRUE_VALUE);
    }

    public final void setLogger$OneID_release(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final void setScalpController$OneID_release(@NotNull SCALPController sCALPController) {
        Intrinsics.checkNotNullParameter(sCALPController, "<set-?>");
        this.scalpController = sCALPController;
    }

    public final void setStorage$OneID_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.storage = localStorage;
    }

    public final void setSwid$OneID_release(@NotNull SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTracker$OneID_release(@NotNull Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }
}
