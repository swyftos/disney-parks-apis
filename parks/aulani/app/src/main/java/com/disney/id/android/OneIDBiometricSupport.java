package com.disney.id.android;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Base64;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.core.os.CancellationSignal;
import androidx.fragment.app.FragmentActivity;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.JSONExtensionsKt;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.self_encode_core.utils.AESEncryptionAndDecryption;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneIDBiometricSupport.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 L2\u00020\u0001:\u0001LB\u0005¢\u0006\u0002\u0010\u0002J \u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J.\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020$2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\"\u0010.\u001a\u00020/2\u0006\u0010#\u001a\u00020$2\u0006\u00100\u001a\u0002012\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0012\u00102\u001a\u0002032\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\b\u00104\u001a\u000205H\u0002J\u001c\u00106\u001a\u0004\u0018\u00010-2\u0006\u0010#\u001a\u00020$2\b\u00107\u001a\u0004\u0018\u00010-H\u0016J\"\u00108\u001a\u00020-2\u0006\u0010#\u001a\u00020$2\u0006\u00109\u001a\u00020-2\b\u0010:\u001a\u0004\u0018\u00010-H\u0016J\u0016\u0010;\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u001a\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020>2\b\u0010:\u001a\u0004\u0018\u00010-H\u0016J\b\u0010?\u001a\u00020\"H\u0016J\b\u0010@\u001a\u00020\"H\u0003J\u0014\u0010A\u001a\u0004\u0018\u00010-2\b\u0010B\u001a\u0004\u0018\u00010-H\u0002J\u0012\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020\"H\u0002JD\u0010F\u001a\u0002052\u0006\u0010G\u001a\u00020(2\u0006\u00109\u001a\u00020-2\u0006\u0010H\u001a\u00020-2\u0006\u0010%\u001a\u00020&2\b\u0010I\u001a\u0004\u0018\u00010-2\b\u0010J\u001a\u0004\u0018\u00010-2\u0006\u0010K\u001a\u00020\"H\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006M"}, d2 = {"Lcom/disney/id/android/OneIDBiometricSupport;", "Lcom/disney/id/android/BiometricSupport;", "()V", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "storage", "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "authenticateAndDecryptPassword", "", "lightboxActivity", "Lcom/disney/id/android/lightbox/LightboxActivity;", "trackerEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "credentialsJson", "Lorg/json/JSONObject;", "authenticateAndEnableCipher", "Ljavax/crypto/Cipher;", "passedInCipher", "loginId", "", "createBiometricPrompt", "Landroidx/biometric/BiometricPrompt;", "authFuture", "Lcom/disney/id/android/OneIDAuthenticationFuture;", "createPromptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "deleteKey", "", "encryptAfterAuthenticate", "plainText", "getBridgeBiometricResponse", "stateKeyToUse", "conversationID", "getCipher", "isBiometricEnabled", "context", "Landroid/content/Context;", "isOptedOut", "isSupported", "maskEmailAddress", "emailAddress", "retrieveKey", "Ljavax/crypto/SecretKey;", "createIfMissing", "updateBridgeResponseAndCompleteTrackingWithError", "response", "state", GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, NewRelicUtils.CODE_KEY, OneIDTrackerEvent.EVENT_PARAM_PROBLEM, "Companion", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneIDBiometricSupport implements BiometricSupport {
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";
    private static final String ONEID_SECURE_KEY = "OneIDSecure";
    private static final String OPT_OUT_KEY = "biometricsOptOut";
    private static final String OPT_OUT_KEY_V2 = "touchOptOut";
    private static final String PASSWORD_KEY = "password";
    private static final String STATE_CANCELLED_BY_USER = "cancelled_by_user";
    private static final String STATE_NOT_INITIALIZED = "not_initialized";
    private static final String STATE_OPTED_OUT = "opted_out";
    private static final String STATE_SUCCESS = "success";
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
    private static final String TAG = "OneIDBiometricSupport";

    private final boolean isSupported() {
        return true;
    }

    public OneIDBiometricSupport() {
        OneIDDagger.getComponent().inject(this);
    }

    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storage");
        return null;
    }

    public final void setStorage$OneID_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.storage = localStorage;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final void setLogger$OneID_release(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final SCALPController getScalpController$OneID_release() {
        SCALPController sCALPController = this.scalpController;
        if (sCALPController != null) {
            return sCALPController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
        return null;
    }

    public final void setScalpController$OneID_release(SCALPController sCALPController) {
        Intrinsics.checkNotNullParameter(sCALPController, "<set-?>");
        this.scalpController = sCALPController;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final void setTracker$OneID_release(Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$OneID_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    @Override // com.disney.id.android.BiometricSupport
    public boolean isOptedOut() {
        if (Intrinsics.areEqual(getScalpController$OneID_release().getBundleVersion(), OneIDSCALPController.USE_VERSION_2)) {
            return isSupported() && Intrinsics.areEqual(getStorage$OneID_release().get(OPT_OUT_KEY_V2), "true");
        }
        return isSupported() && Intrinsics.areEqual(getStorage$OneID_release().get(OPT_OUT_KEY), "true");
    }

    @Override // com.disney.id.android.BiometricSupport
    public boolean isBiometricEnabled(Context context, String conversationID) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = BiometricManager.from(context).canAuthenticate(15) == 0;
        if (!z && BiometricManager.from(context).canAuthenticate(ApduCommand.APDU_DATA_MAX_LENGTH) == 0) {
            Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), conversationID, false, EventAction.LOG_BIOMETRIC_WEAK, getSwid$OneID_release().get(), null, null, null, null, false, 498, null);
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release, str, "The device has Biometric Class 2 (Weak) but not Strong, meaning it does not support biometrics for OneID purposes.", null, 4, null);
        }
        return isSupported() && z && getScalpController$OneID_release().isBiometricEnabled();
    }

    static /* synthetic */ Cipher getCipher$default(OneIDBiometricSupport oneIDBiometricSupport, TrackerEventKey trackerEventKey, int i, Object obj) {
        if ((i & 1) != 0) {
            trackerEventKey = null;
        }
        return oneIDBiometricSupport.getCipher(trackerEventKey);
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

    /* JADX WARN: Code duplicated, block: B:56:0x0218  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.disney.id.android.logging.Logger] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.disney.id.android.logging.Logger] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.String] */
    private final boolean authenticateAndDecryptPassword(LightboxActivity lightboxActivity, TrackerEventKey trackerEventKey, JSONObject credentialsJson) {
        boolean z;
        SecretKey secretKey;
        String str;
        String str2;
        String str3;
        String str4;
        Cipher cipher;
        ?? r16;
        ?? r17;
        ?? r18;
        ?? r19;
        Cipher cipherAuthenticateAndEnableCipher;
        byte[] bArrDecode;
        String str5 = "Decryption failed.";
        SecretKey secretKeyRetrieveKey = retrieveKey(false);
        if (secretKeyRetrieveKey != null) {
            Cipher cipher2 = getCipher(trackerEventKey);
            String strOptString = credentialsJson.optString("password");
            Intrinsics.checkNotNull(strOptString);
            String str6 = strOptString;
            if (str6.length() > 0) {
                str5 = 6;
                r16 = 6;
                r17 = 6;
                secretKey = secretKeyRetrieveKey;
                str2 = "TAG";
                str = OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE;
                String[] strArr = (String[]) StringsKt.split$default(str6, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr.length == 2) {
                    String str7 = strArr[0];
                    str3 = strArr[1];
                    str4 = str7;
                    cipher = cipher2;
                } else {
                    Logger logger$OneID_release = getLogger$OneID_release();
                    String str8 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str8, str2);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str9 = String.format("Encrypted password is invalid.  Aborting. [%s]", Arrays.copyOf(new Object[]{strOptString}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    Logger.DefaultImpls.wtf$default(logger$OneID_release, str8, str9, null, 4, null);
                    OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
                    if (event != null) {
                        event.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, str, "invalid(cipherPieces)");
                    }
                    cipher = null;
                    str3 = null;
                    str4 = null;
                }
            } else {
                secretKey = secretKeyRetrieveKey;
                str = OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE;
                str2 = "TAG";
                str3 = null;
                str4 = null;
                cipher = cipher2;
            }
            if (cipher != null) {
                try {
                    if (str4 != null) {
                        bArrDecode = Base64.decode(str4, 0);
                        Intrinsics.checkNotNull(bArrDecode);
                    } else {
                        bArrDecode = new byte[cipher.getBlockSize()];
                    }
                    cipher.init(2, secretKey, new IvParameterSpec(bArrDecode));
                    r19 = str5;
                } catch (KeyPermanentlyInvalidatedException unused) {
                    Logger logger$OneID_release2 = getLogger$OneID_release();
                    String str10 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str10, str2);
                    Logger.DefaultImpls.e$default(logger$OneID_release2, str10, "Key permanently invalidated.  Decryption is not possible.", null, 4, null);
                    credentialsJson.remove("username");
                    OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKey);
                    r18 = str5;
                    if (event2 != null) {
                        event2.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, str, "invalid(keyPermanently)");
                        r18 = str5;
                    }
                    cipher = null;
                    r19 = r18;
                } catch (InvalidAlgorithmParameterException e) {
                    Logger logger$OneID_release3 = getLogger$OneID_release();
                    String str11 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str11, str2);
                    logger$OneID_release3.e(str11, "Unable to initialize cipher.  Decryption is not possible", e);
                    OneIDTrackerEvent event3 = getTracker$OneID_release().getEvent(trackerEventKey);
                    r18 = r17;
                    if (event3 != null) {
                        event3.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, str, "invalid(algorithmParameter)");
                        r18 = r17;
                    }
                    cipher = null;
                    r19 = r18;
                } catch (InvalidKeyException e2) {
                    Logger logger$OneID_release4 = getLogger$OneID_release();
                    String str12 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str12, str2);
                    logger$OneID_release4.e(str12, "Unable to initialize cipher.  Decryption is not possible", e2);
                    OneIDTrackerEvent event4 = getTracker$OneID_release().getEvent(trackerEventKey);
                    r18 = r16;
                    if (event4 != null) {
                        event4.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, str, "invalid(key)");
                        r18 = r16;
                    }
                    cipher = null;
                    r19 = r18;
                }
                if (cipher != null && (cipherAuthenticateAndEnableCipher = authenticateAndEnableCipher(lightboxActivity, cipher, maskEmailAddress(JSONExtensionsKt.getStringSafely(credentialsJson, "username")), trackerEventKey)) != null) {
                    if (str3 != null) {
                        z = false;
                        try {
                            byte[] bArrDoFinal = cipherAuthenticateAndEnableCipher.doFinal(Base64.decode(str3, 0));
                            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                            try {
                                credentialsJson.put("password", new String(bArrDoFinal, Charsets.UTF_8));
                            } catch (JSONException e3) {
                                OneIDTrackerEvent event5 = getTracker$OneID_release().getEvent(trackerEventKey);
                                if (event5 != null) {
                                    event5.appendCodes$OneID_release("INVALID_JSON", str, "exception(" + e3.getMessage() + ")");
                                }
                            }
                        } catch (BadPaddingException e4) {
                            ?? logger$OneID_release5 = getLogger$OneID_release();
                            String str13 = TAG;
                            Intrinsics.checkNotNullExpressionValue(str13, str2);
                            logger$OneID_release5.e(str13, r19, e4);
                            OneIDTrackerEvent event6 = getTracker$OneID_release().getEvent(trackerEventKey);
                            if (event6 != null) {
                                event6.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, str, "exception(" + e4.getMessage() + ")");
                            }
                        } catch (IllegalBlockSizeException e5) {
                            ?? logger$OneID_release6 = getLogger$OneID_release();
                            String str14 = TAG;
                            Intrinsics.checkNotNullExpressionValue(str14, str2);
                            logger$OneID_release6.e(str14, r19, e5);
                            OneIDTrackerEvent event7 = getTracker$OneID_release().getEvent(trackerEventKey);
                            if (event7 != null) {
                                event7.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR, str, "exception(" + e5.getMessage() + ")");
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
            z = false;
            credentialsJson.remove("username");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.id.android.BiometricSupport
    public String getBridgeBiometricResponse(LightboxActivity lightboxActivity, String stateKeyToUse, String conversationID) throws JSONException {
        OneIDBiometricSupport oneIDBiometricSupport;
        String str;
        Intrinsics.checkNotNullParameter(lightboxActivity, "lightboxActivity");
        Intrinsics.checkNotNullParameter(stateKeyToUse, "stateKeyToUse");
        if (isBiometricEnabled((Context) lightboxActivity, conversationID)) {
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
                        } else if (!jSONObjectPut.has("username")) {
                            jSONObject.remove("username");
                            updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_NOT_INITIALIZED, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, false);
                        } else {
                            updateBridgeResponseAndCompleteTrackingWithError(jSONObject, stateKeyToUse, STATE_CANCELLED_BY_USER, trackerEventKeyStartConversationEvent$default, OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, false);
                        }
                    }
                }
            }
            String string = !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    @Override // com.disney.id.android.BiometricSupport
    public String encryptAfterAuthenticate(LightboxActivity lightboxActivity, String plainText) {
        Cipher cipher$default;
        Cipher cipherAuthenticateAndEnableCipher;
        Intrinsics.checkNotNullParameter(lightboxActivity, "lightboxActivity");
        if (plainText != null) {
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
                        Logger logger$OneID_release = getLogger$OneID_release();
                        String str = TAG;
                        Intrinsics.checkNotNullExpressionValue(str, "TAG");
                        Logger.DefaultImpls.i$default(logger$OneID_release, str, "Key permanently invalidated.  Resetting key.", null, 4, null);
                        if (!z) {
                            deleteKey();
                            secretKeyRetrieveKey2 = retrieveKey(true);
                            z = true;
                        } else {
                            Logger logger$OneID_release2 = getLogger$OneID_release();
                            Intrinsics.checkNotNullExpressionValue(str, "TAG");
                            logger$OneID_release2.i(str, "Failed to reset key.  Disabling encryption.", e);
                            deleteKey();
                            secretKeyRetrieveKey2 = null;
                            cipher = null;
                        }
                    } catch (InvalidKeyException e2) {
                        Logger logger$OneID_release3 = getLogger$OneID_release();
                        String str2 = TAG;
                        Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                        logger$OneID_release3.e(str2, "Unable to initialize cipher", e2);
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
                Logger logger$OneID_release4 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                logger$OneID_release4.e(str3, "Encryption failed.", e3);
                return null;
            } catch (IllegalBlockSizeException e4) {
                Logger logger$OneID_release5 = getLogger$OneID_release();
                String str4 = TAG;
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                logger$OneID_release5.e(str4, "Encryption failed.", e4);
                return null;
            }
        }
        Logger logger$OneID_release6 = getLogger$OneID_release();
        String str5 = TAG;
        Intrinsics.checkNotNullExpressionValue(str5, "TAG");
        Logger.DefaultImpls.w$default(logger$OneID_release6, str5, "Fingerprint authentication not available.  No encryption possible.", null, 4, null);
        return null;
    }

    private final String maskEmailAddress(String emailAddress) {
        String str;
        if (emailAddress == null) {
            return null;
        }
        String str2 = emailAddress;
        if (!StringsKt.contains$default(str2, "@", false, 2, (Object) null)) {
            return null;
        }
        String[] strArr = (String[]) StringsKt.split$default(str2, new String[]{"@"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length != 2 || strArr[0].length() <= 0) {
            return null;
        }
        String str3 = strArr[0];
        int length = str3.length();
        if (length == 1) {
            str = "*";
        } else {
            String strSubstring = str3.substring(0, length > 4 ? 3 : 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            str = strSubstring + "****";
        }
        return str + "@" + strArr[1];
    }

    private final Cipher authenticateAndEnableCipher(LightboxActivity lightboxActivity, final Cipher passedInCipher, String loginId, TrackerEventKey trackerEventKey) {
        OneIDTrackerEvent event;
        OneIDTrackerEvent event2;
        OneIDAuthenticationFuture oneIDAuthenticationFuture = new OneIDAuthenticationFuture(new CancellationSignal());
        final BiometricPrompt biometricPromptCreateBiometricPrompt = createBiometricPrompt(lightboxActivity, oneIDAuthenticationFuture, trackerEventKey);
        final BiometricPrompt.PromptInfo promptInfoCreatePromptInfo = createPromptInfo(loginId);
        lightboxActivity.runOnUiThread(new Runnable() { // from class: com.disney.id.android.OneIDBiometricSupport$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OneIDBiometricSupport.authenticateAndEnableCipher$lambda$0(biometricPromptCreateBiometricPrompt, promptInfoCreatePromptInfo, passedInCipher);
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
    public static final void authenticateAndEnableCipher$lambda$0(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo, Cipher cipher) {
        Intrinsics.checkNotNullParameter(biometricPrompt, "$biometricPrompt");
        Intrinsics.checkNotNullParameter(promptInfo, "$promptInfo");
        Intrinsics.checkNotNullParameter(cipher, "$passedInCipher");
        biometricPrompt.authenticate(promptInfo, new BiometricPrompt.CryptoObject(cipher));
    }

    private final SecretKey retrieveKey(boolean createIfMissing) {
        SecretKey secretKey = null;
        try {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
            keyStore.load(null);
            Key key = keyStore.getKey(ONEID_SECURE_KEY, null);
            SecretKey secretKey2 = key instanceof SecretKey ? (SecretKey) key : null;
            if (secretKey2 != null || !createIfMissing) {
                return secretKey2;
            }
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance(AESEncryptionAndDecryption.AES, ANDROID_KEY_STORE);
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

    private final void deleteKey() {
        try {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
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

    /* JADX WARN: Multi-variable type inference failed */
    private final BiometricPrompt createBiometricPrompt(LightboxActivity lightboxActivity, final OneIDAuthenticationFuture authFuture, final TrackerEventKey trackerEventKey) {
        Executor mainExecutor = ContextCompat.getMainExecutor((Context) lightboxActivity);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
        return new BiometricPrompt((FragmentActivity) lightboxActivity, mainExecutor, new BiometricPrompt.AuthenticationCallback() { // from class: com.disney.id.android.OneIDBiometricSupport$createBiometricPrompt$callback$1
            public void onAuthenticationError(int errorCode, CharSequence errString) {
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

            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onAuthenticationSucceeded(result);
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDBiometricSupport.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Authentication was successful", null, 4, null);
                OneIDAuthenticationFuture oneIDAuthenticationFuture = authFuture;
                BiometricPrompt.CryptoObject cryptoObject = result.getCryptoObject();
                oneIDAuthenticationFuture.complete(cryptoObject != null ? cryptoObject.getCipher() : null);
            }
        });
    }

    private final BiometricPrompt.PromptInfo createPromptInfo(String loginId) {
        BiometricPrompt.PromptInfo promptInfoBuild = new BiometricPrompt.PromptInfo.Builder().setTitle(getScalpController$OneID_release().getMessage("FINGERPRINT_DIALOG_SIGN_IN")).setDescription(loginId).setConfirmationRequired(false).setNegativeButtonText(getScalpController$OneID_release().getMessage("FINGERPRINT_DIALOG_CANCEL")).build();
        Intrinsics.checkNotNullExpressionValue(promptInfoBuild, "build(...)");
        return promptInfoBuild;
    }
}
