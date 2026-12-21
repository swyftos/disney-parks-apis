package com.disney.id.android;

import U3.C1869d;
import Ua.C1878d;
import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Base64;
import androidx.biometric.BiometricPrompt;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.TrackerEventKey;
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
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: com.disney.id.android.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDBiometricSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 _2\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010\u0003J)\u0010+\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020-2\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u0006J\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J)\u00106\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b6\u00107J#\u00109\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b9\u0010:R\"\u0010A\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010H\u001a\u00020B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b3\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010O\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b6\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010V\u001a\u00020P8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/disney/id/android/s;", "Lcom/disney/id/android/b;", "<init>", "()V", "", "t", "()Z", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Ljavax/crypto/Cipher;", "m", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Ljavax/crypto/Cipher;", "Lorg/json/JSONObject;", "response", "", "stateKeyToUse", "state", "errorCategory", "errorCode", "problem", "Lza/G;", "w", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/id/android/lightbox/LightboxActivity;", "lightboxActivity", "credentialsJson", "g", "(Lcom/disney/id/android/lightbox/LightboxActivity;Lcom/disney/id/android/tracker/TrackerEventKey;Lorg/json/JSONObject;)Z", "emailAddress", "u", "(Ljava/lang/String;)Ljava/lang/String;", "passedInCipher", "loginId", "h", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljavax/crypto/Cipher;Ljava/lang/String;Lcom/disney/id/android/tracker/TrackerEventKey;)Ljavax/crypto/Cipher;", "createIfMissing", "Ljavax/crypto/SecretKey;", "v", "(Z)Ljavax/crypto/SecretKey;", "l", "Lcom/disney/id/android/q;", "authFuture", "Landroidx/biometric/BiometricPrompt;", "j", "(Lcom/disney/id/android/lightbox/LightboxActivity;Lcom/disney/id/android/q;Lcom/disney/id/android/tracker/TrackerEventKey;)Landroidx/biometric/BiometricPrompt;", "Landroidx/biometric/BiometricPrompt$d;", "k", "(Ljava/lang/String;)Landroidx/biometric/BiometricPrompt$d;", "d", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Z", "conversationID", "c", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "plainText", "a", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;)Ljava/lang/String;", "LW3/d;", "LW3/d;", "q", "()LW3/d;", "setStorage$OneID_release", "(LW3/d;)V", "storage", "LX3/a;", "LX3/a;", "o", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/Y;", "Lcom/disney/id/android/Y;", "p", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "La4/n;", "La4/n;", "s", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "e", "Lcom/disney/id/android/Z;", "r", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "f", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C2554s implements InterfaceC2533b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f26061g = C2554s.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W3.d storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Y scalpController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: com.disney.id.android.s$b */
    /* JADX INFO: compiled from: OneIDBiometricSupport.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/id/android/s$b", "Landroidx/biometric/BiometricPrompt$a;", "", "errorCode", "", "errString", "Lza/G;", "a", "(ILjava/lang/CharSequence;)V", "b", "()V", "Landroidx/biometric/BiometricPrompt$b;", "result", "c", "(Landroidx/biometric/BiometricPrompt$b;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class b extends BiometricPrompt.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f26068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FutureC2553q f26069c;

        b(TrackerEventKey trackerEventKey, FutureC2553q futureC2553q) {
            this.f26068b = trackerEventKey;
            this.f26069c = futureC2553q;
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void a(int errorCode, CharSequence errString) {
            p005a4.k kVarH;
            p005a4.k kVarH2;
            C4448t.f(errString, "errString");
            super.a(errorCode, errString);
            X3.a aVarO = C2554s.this.o();
            String TAG = C2554s.f26061g;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarO, TAG, errorCode + " :: " + ((Object) errString), null, 4, null);
            if (errorCode == 13) {
                X3.a aVarO2 = C2554s.this.o();
                String TAG2 = C2554s.f26061g;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.a(aVarO2, TAG2, "User cancelled biometric authentication prompt", null, 4, null);
                if (this.f26068b != null && (kVarH2 = C2554s.this.s().h(this.f26068b)) != null) {
                    p005a4.k.b(kVarH2, OneIDError.USER_CANCELLED, "FAILURE_BY_DESIGN", null, 4, null);
                }
            } else {
                X3.a aVarO3 = C2554s.this.o();
                String TAG3 = C2554s.f26061g;
                C4448t.e(TAG3, "TAG");
                p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
                String str = String.format(Locale.US, "Unrecoverable authentication error: %d\n%s", Arrays.copyOf(new Object[]{Integer.valueOf(errorCode), errString}, 2));
                C4448t.e(str, "format(locale, format, *args)");
                X3.a.C0149a.b(aVarO3, TAG3, str, null, 4, null);
                if (this.f26068b != null && (kVarH = C2554s.this.s().h(this.f26068b)) != null) {
                    kVarH.a("BIOMETRICS_ERROR", "CLIENT_FAILURE", "errorcode(" + errorCode + "),errorstring(" + ((Object) errString) + ")");
                }
            }
            this.f26069c.a(null);
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void b() {
            super.b();
            X3.a aVarO = C2554s.this.o();
            String TAG = C2554s.f26061g;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarO, TAG, "Biometric read failed.", null, 4, null);
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void c(BiometricPrompt.b result) {
            C4448t.f(result, "result");
            super.c(result);
            X3.a aVarO = C2554s.this.o();
            String TAG = C2554s.f26061g;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarO, TAG, "Authentication was successful", null, 4, null);
            FutureC2553q futureC2553q = this.f26069c;
            BiometricPrompt.c cVarB = result.b();
            futureC2553q.a(cVarB != null ? cVarB.a() : null);
        }
    }

    public C2554s() {
        C1869d.a().o(this);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00dc A[Catch: InvalidKeyException -> 0x00d8, InvalidAlgorithmParameterException -> 0x00da, KeyPermanentlyInvalidatedException -> 0x0128, TryCatch #4 {KeyPermanentlyInvalidatedException -> 0x0128, InvalidAlgorithmParameterException -> 0x00da, InvalidKeyException -> 0x00d8, blocks: (B:20:0x00ce, B:26:0x00e4, B:25:0x00dc), top: B:69:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x020f  */
    private final boolean g(LightboxActivity lightboxActivity, TrackerEventKey trackerEventKey, JSONObject credentialsJson) {
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        Cipher cipher;
        Cipher cipherH;
        byte[] bArrDecode;
        String str5 = "Decryption failed.";
        SecretKey secretKeyV = v(false);
        if (secretKeyV != null) {
            Cipher cipherM = m(trackerEventKey);
            String passwordAndIvCipherText = credentialsJson.optString("password");
            C4448t.e(passwordAndIvCipherText, "passwordAndIvCipherText");
            if (passwordAndIvCipherText.length() > 0) {
                str5 = "CRYPTOGRAPHY_ERROR";
                Object[] array = Ua.s.I0(passwordAndIvCipherText, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
                C4448t.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                String[] strArr = (String[]) array;
                if (strArr.length == 2) {
                    str3 = strArr[0];
                    str = str5;
                    str2 = "CLIENT_FAILURE";
                    str4 = strArr[1];
                } else {
                    X3.a aVarO = o();
                    String TAG = f26061g;
                    C4448t.e(TAG, "TAG");
                    p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
                    String str6 = String.format("Encrypted password is invalid.  Aborting. [%s]", Arrays.copyOf(new Object[]{passwordAndIvCipherText}, 1));
                    C4448t.e(str6, "format(format, *args)");
                    X3.a.C0149a.e(aVarO, TAG, str6, null, 4, null);
                    p005a4.k kVarH = s().h(trackerEventKey);
                    if (kVarH != null) {
                        str = str5;
                        str2 = "CLIENT_FAILURE";
                        kVarH.a(str, str2, "invalid(cipherPieces)");
                    } else {
                        str = str5;
                        str2 = "CLIENT_FAILURE";
                    }
                    str3 = null;
                    cipher = null;
                    str4 = null;
                }
                if (cipher != null) {
                    try {
                        if (str3 != null) {
                            bArrDecode = Base64.decode(str3, 0);
                            C4448t.e(bArrDecode, "{\n\n                     …                        }");
                        } else {
                            bArrDecode = new byte[cipher.getBlockSize()];
                        }
                        cipher.init(2, secretKeyV, new IvParameterSpec(bArrDecode));
                    } catch (KeyPermanentlyInvalidatedException unused) {
                        X3.a aVarO2 = o();
                        String TAG2 = f26061g;
                        C4448t.e(TAG2, "TAG");
                        X3.a.C0149a.b(aVarO2, TAG2, "Key permanently invalidated.  Decryption is not possible.", null, 4, null);
                        credentialsJson.remove("username");
                        p005a4.k kVarH2 = s().h(trackerEventKey);
                        if (kVarH2 != null) {
                            kVarH2.a(str, str2, "invalid(keyPermanently)");
                        }
                        cipher = null;
                    } catch (InvalidAlgorithmParameterException e10) {
                        X3.a aVarO3 = o();
                        String TAG3 = f26061g;
                        C4448t.e(TAG3, "TAG");
                        aVarO3.c(TAG3, "Unable to initialize cipher.  Decryption is not possible", e10);
                        p005a4.k kVarH3 = s().h(trackerEventKey);
                        if (kVarH3 != null) {
                            kVarH3.a(str, str2, "invalid(algorithmParameter)");
                        }
                        cipher = null;
                    } catch (InvalidKeyException e11) {
                        X3.a aVarO4 = o();
                        String TAG4 = f26061g;
                        C4448t.e(TAG4, "TAG");
                        aVarO4.c(TAG4, "Unable to initialize cipher.  Decryption is not possible", e11);
                        p005a4.k kVarH4 = s().h(trackerEventKey);
                        if (kVarH4 != null) {
                            kVarH4.a(str, str2, "invalid(key)");
                        }
                        cipher = null;
                    }
                    if (cipher == null && (cipherH = h(lightboxActivity, cipher, u(com.disney.id.android.extensions.a.c(credentialsJson, "username")), trackerEventKey)) != null) {
                        if (str4 != null) {
                            z10 = false;
                            try {
                                byte[] bArrDoFinal = cipherH.doFinal(Base64.decode(str4, 0));
                                C4448t.e(bArrDoFinal, "cipher.doFinal(cipherBytes)");
                                try {
                                    credentialsJson.put("password", new String(bArrDoFinal, C1878d.UTF_8));
                                } catch (JSONException e12) {
                                    p005a4.k kVarH5 = s().h(trackerEventKey);
                                    if (kVarH5 != null) {
                                        kVarH5.a(OneIDError.INVALID_JSON, str2, "exception(" + e12.getMessage() + ")");
                                    }
                                    return z10;
                                }
                            } catch (BadPaddingException e13) {
                                X3.a aVarO5 = o();
                                String TAG5 = f26061g;
                                C4448t.e(TAG5, "TAG");
                                aVarO5.c(TAG5, str5, e13);
                                p005a4.k kVarH6 = s().h(trackerEventKey);
                                if (kVarH6 != null) {
                                    kVarH6.a(str, str2, "exception(" + e13.getMessage() + ")");
                                }
                            } catch (IllegalBlockSizeException e14) {
                                String str7 = str5;
                                X3.a aVarO6 = o();
                                String TAG6 = f26061g;
                                C4448t.e(TAG6, "TAG");
                                aVarO6.c(TAG6, str7, e14);
                                p005a4.k kVarH7 = s().h(trackerEventKey);
                                if (kVarH7 != null) {
                                    kVarH7.a(str, str2, "exception(" + e14.getMessage() + ")");
                                }
                            }
                        }
                        return true;
                    }
                    z10 = false;
                } else {
                    z10 = false;
                }
            } else {
                str = "CRYPTOGRAPHY_ERROR";
                str2 = "CLIENT_FAILURE";
                str3 = null;
                str4 = null;
            }
            cipher = cipherM;
            if (cipher != null) {
                if (str3 != null) {
                    bArrDecode = Base64.decode(str3, 0);
                    C4448t.e(bArrDecode, "{\n\n                     …                        }");
                } else {
                    bArrDecode = new byte[cipher.getBlockSize()];
                }
                cipher.init(2, secretKeyV, new IvParameterSpec(bArrDecode));
                if (cipher == null) {
                    z10 = false;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
            credentialsJson.remove("username");
        }
        return z10;
    }

    private final Cipher h(LightboxActivity lightboxActivity, final Cipher passedInCipher, String loginId, TrackerEventKey trackerEventKey) {
        p005a4.k kVarH;
        p005a4.k kVarH2;
        FutureC2553q futureC2553q = new FutureC2553q(new p106i0.e());
        final BiometricPrompt biometricPromptJ = j(lightboxActivity, futureC2553q, trackerEventKey);
        final BiometricPrompt.d dVarK = k(loginId);
        lightboxActivity.runOnUiThread(new Runnable() { // from class: com.disney.id.android.r
            @Override // java.lang.Runnable
            public final void run() {
                C2554s.i(biometricPromptJ, dVarK, passedInCipher);
            }
        });
        try {
            return futureC2553q.get();
        } catch (InterruptedException e10) {
            X3.a aVarO = o();
            String TAG = f26061g;
            C4448t.e(TAG, "TAG");
            aVarO.e(TAG, "Authentication future failed.", e10);
            if (trackerEventKey == null || (kVarH2 = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH2.a("BIOMETRICS_ERROR", "CLIENT_FAILURE", "exception(" + e10.getMessage() + ")");
            return null;
        } catch (ExecutionException e11) {
            X3.a aVarO2 = o();
            String TAG2 = f26061g;
            C4448t.e(TAG2, "TAG");
            aVarO2.e(TAG2, "Authentication future failed.", e11);
            if (trackerEventKey == null || (kVarH = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH.a("BIOMETRICS_ERROR", "CLIENT_FAILURE", "exception(" + e11.getMessage() + ")");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(BiometricPrompt biometricPrompt, BiometricPrompt.d promptInfo, Cipher passedInCipher) {
        C4448t.f(biometricPrompt, "$biometricPrompt");
        C4448t.f(promptInfo, "$promptInfo");
        C4448t.f(passedInCipher, "$passedInCipher");
        biometricPrompt.a(promptInfo, new BiometricPrompt.c(passedInCipher));
    }

    private final BiometricPrompt j(LightboxActivity lightboxActivity, FutureC2553q authFuture, TrackerEventKey trackerEventKey) {
        Executor executorF = androidx.core.content.a.f(lightboxActivity);
        C4448t.e(executorF, "getMainExecutor(lightboxActivity)");
        return new BiometricPrompt(lightboxActivity, executorF, new b(trackerEventKey, authFuture));
    }

    private final BiometricPrompt.d k(String loginId) {
        BiometricPrompt.d dVarA = new BiometricPrompt.d.a().e(p().f("FINGERPRINT_DIALOG_SIGN_IN")).c(loginId).b(false).d(p().f("FINGERPRINT_DIALOG_CANCEL")).a();
        C4448t.e(dVarA, "Builder()\n            .s…L\"))\n            .build()");
        return dVarA;
    }

    private final void l() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            C4448t.e(keyStore, "getInstance(ANDROID_KEY_STORE)");
            keyStore.load(null);
            keyStore.deleteEntry("OneIDSecure");
        } catch (IOException e10) {
            X3.a aVarO = o();
            String TAG = f26061g;
            C4448t.e(TAG, "TAG");
            aVarO.c(TAG, "Unable to load keystore.  Key not deleted.", e10);
        } catch (KeyStoreException e11) {
            X3.a aVarO2 = o();
            String TAG2 = f26061g;
            C4448t.e(TAG2, "TAG");
            aVarO2.c(TAG2, "Error accessing keystore.  Key not deleted.", e11);
        } catch (NoSuchAlgorithmException e12) {
            X3.a aVarO3 = o();
            String TAG3 = f26061g;
            C4448t.e(TAG3, "TAG");
            aVarO3.c(TAG3, "Unable to load keystore.  Key not deleted.", e12);
        } catch (CertificateException e13) {
            X3.a aVarO4 = o();
            String TAG4 = f26061g;
            C4448t.e(TAG4, "TAG");
            aVarO4.c(TAG4, "Unable to load keystore.  Key not deleted.", e13);
        }
    }

    private final Cipher m(TrackerEventKey trackerEventKey) {
        p005a4.k kVarH;
        p005a4.k kVarH2;
        try {
            return Cipher.getInstance("AES/CBC/PKCS7Padding");
        } catch (NoSuchAlgorithmException e10) {
            X3.a aVarO = o();
            String TAG = f26061g;
            C4448t.e(TAG, "TAG");
            aVarO.c(TAG, "Unable to retrieve instance of cipher", e10);
            if (trackerEventKey == null || (kVarH2 = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH2.a("CRYPTOGRAPHY_ERROR", "CLIENT_FAILURE", "exception(" + e10.getMessage() + ")");
            return null;
        } catch (NoSuchPaddingException e11) {
            X3.a aVarO2 = o();
            String TAG2 = f26061g;
            C4448t.e(TAG2, "TAG");
            aVarO2.c(TAG2, "Unable to retrieve instance of cipher", e11);
            if (trackerEventKey == null || (kVarH = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH.a("CRYPTOGRAPHY_ERROR", "CLIENT_FAILURE", "exception(" + e11.getMessage() + ")");
            return null;
        }
    }

    static /* synthetic */ Cipher n(C2554s c2554s, TrackerEventKey trackerEventKey, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            trackerEventKey = null;
        }
        return c2554s.m(trackerEventKey);
    }

    private final boolean t() {
        return true;
    }

    private final String u(String emailAddress) {
        String str;
        if (emailAddress == null || !Ua.s.T(emailAddress, "@", false, 2, null)) {
            return null;
        }
        Object[] array = Ua.s.I0(emailAddress, new String[]{"@"}, false, 0, 6, null).toArray(new String[0]);
        C4448t.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length != 2 || strArr[0].length() <= 0) {
            return null;
        }
        String str2 = strArr[0];
        int length = str2.length();
        if (length == 1) {
            str = "*";
        } else {
            String strSubstring = str2.substring(0, length > 4 ? 3 : 1);
            C4448t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            str = strSubstring + "****";
        }
        return str + "@" + strArr[1];
    }

    private final SecretKey v(boolean createIfMissing) {
        SecretKey secretKey = null;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey("OneIDSecure", null);
            SecretKey secretKey2 = key instanceof SecretKey ? (SecretKey) key : null;
            if (secretKey2 != null || !createIfMissing) {
                return secretKey2;
            }
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                KeyGenParameterSpec.Builder userAuthenticationRequired = new KeyGenParameterSpec.Builder("OneIDSecure", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setUserAuthenticationRequired(true);
                C4448t.e(userAuthenticationRequired, "Builder(\n               …henticationRequired(true)");
                keyGenerator.init(userAuthenticationRequired.build());
                keyGenerator.generateKey();
                Key key2 = keyStore.getKey("OneIDSecure", null);
                C4448t.d(key2, "null cannot be cast to non-null type javax.crypto.SecretKey");
                return (SecretKey) key2;
            } catch (IOException e10) {
                e = e10;
                secretKey = secretKey2;
                X3.a aVarO = o();
                String TAG = f26061g;
                C4448t.e(TAG, "TAG");
                aVarO.c(TAG, "Unable to load keystore", e);
                return secretKey;
            } catch (InvalidAlgorithmParameterException e11) {
                e = e11;
                secretKey = secretKey2;
                X3.a aVarO2 = o();
                String TAG2 = f26061g;
                C4448t.e(TAG2, "TAG");
                aVarO2.c(TAG2, "Unable to generate key", e);
                return secretKey;
            } catch (KeyStoreException e12) {
                e = e12;
                secretKey = secretKey2;
                X3.a aVarO3 = o();
                String TAG3 = f26061g;
                C4448t.e(TAG3, "TAG");
                aVarO3.c(TAG3, "Error accessing keystore", e);
                return secretKey;
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                secretKey = secretKey2;
                X3.a aVarO4 = o();
                String TAG4 = f26061g;
                C4448t.e(TAG4, "TAG");
                aVarO4.c(TAG4, "Unable to load keystore", e);
                return secretKey;
            } catch (NoSuchProviderException e14) {
                e = e14;
                secretKey = secretKey2;
                X3.a aVarO5 = o();
                String TAG5 = f26061g;
                C4448t.e(TAG5, "TAG");
                aVarO5.c(TAG5, "Unable to generate key", e);
                return secretKey;
            } catch (UnrecoverableKeyException e15) {
                e = e15;
                secretKey = secretKey2;
                X3.a aVarO6 = o();
                String TAG6 = f26061g;
                C4448t.e(TAG6, "TAG");
                aVarO6.c(TAG6, "Unable to retrieve key", e);
                return secretKey;
            } catch (CertificateException e16) {
                e = e16;
                secretKey = secretKey2;
                X3.a aVarO7 = o();
                String TAG7 = f26061g;
                C4448t.e(TAG7, "TAG");
                aVarO7.c(TAG7, "Unable to load keystore", e);
                return secretKey;
            }
        } catch (IOException e17) {
            e = e17;
        } catch (InvalidAlgorithmParameterException e18) {
            e = e18;
        } catch (KeyStoreException e19) {
            e = e19;
        } catch (NoSuchAlgorithmException e20) {
            e = e20;
        } catch (NoSuchProviderException e21) {
            e = e21;
        } catch (UnrecoverableKeyException e22) {
            e = e22;
        } catch (CertificateException e23) {
            e = e23;
        }
    }

    private final void w(JSONObject response, String stateKeyToUse, String state, TrackerEventKey trackerEventKey, String errorCategory, String errorCode, boolean problem) {
        try {
            response.put(stateKeyToUse, state);
        } catch (JSONException e10) {
            X3.a aVarO = o();
            String TAG = f26061g;
            C4448t.e(TAG, "TAG");
            aVarO.c(TAG, "Invalid json", e10);
            p005a4.k kVarH = s().h(trackerEventKey);
            if (kVarH != null) {
                kVarH.a(OneIDError.INVALID_JSON, "CLIENT_FAILURE", "exception(" + e10.getMessage() + ")");
            }
        }
        p005a4.n nVarS = s();
        p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
        String str = String.format(Locale.US, "state(%s)", Arrays.copyOf(new Object[]{state}, 1));
        C4448t.e(str, "format(locale, format, *args)");
        a4.n.a.a(nVarS, trackerEventKey, problem, errorCode, errorCategory, str, false, 32, null);
    }

    @Override // com.disney.id.android.InterfaceC2533b
    public String a(LightboxActivity lightboxActivity, String plainText) {
        Cipher cipherN;
        Cipher cipherH;
        C4448t.f(lightboxActivity, "lightboxActivity");
        if (plainText == null) {
            X3.a aVarO = o();
            String TAG = f26061g;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.d(aVarO, TAG, "Fingerprint authentication not available.  No encryption possible.", null, 4, null);
            return null;
        }
        SecretKey secretKeyV = v(true);
        if (secretKeyV == null || (cipherN = n(this, null, 1, null)) == null) {
            return null;
        }
        Cipher cipher = cipherN;
        boolean z10 = false;
        SecretKey secretKeyV2 = secretKeyV;
        do {
            if (cipher != null) {
                try {
                    cipher.init(1, secretKeyV2);
                } catch (KeyPermanentlyInvalidatedException e10) {
                    X3.a aVarO2 = o();
                    String TAG2 = f26061g;
                    C4448t.e(TAG2, "TAG");
                    X3.a.C0149a.c(aVarO2, TAG2, "Key permanently invalidated.  Resetting key.", null, 4, null);
                    if (z10) {
                        X3.a aVarO3 = o();
                        C4448t.e(TAG2, "TAG");
                        aVarO3.d(TAG2, "Failed to reset key.  Disabling encryption.", e10);
                        l();
                        secretKeyV2 = null;
                        cipher = null;
                    } else {
                        l();
                        secretKeyV2 = v(true);
                        z10 = true;
                    }
                } catch (InvalidKeyException e11) {
                    X3.a aVarO4 = o();
                    String TAG3 = f26061g;
                    C4448t.e(TAG3, "TAG");
                    aVarO4.c(TAG3, "Unable to initialize cipher", e11);
                    cipher = null;
                }
            }
            z10 = false;
        } while (z10);
        if (cipher == null || (cipherH = h(lightboxActivity, cipher, null, null)) == null) {
            return null;
        }
        try {
            String strEncodeToString = Base64.encodeToString(cipherH.getIV(), 2);
            byte[] bytes = plainText.getBytes(C1878d.UTF_8);
            C4448t.e(bytes, "this as java.lang.String).getBytes(charset)");
            return strEncodeToString + ":" + Base64.encodeToString(cipherH.doFinal(bytes), 2);
        } catch (BadPaddingException e12) {
            X3.a aVarO5 = o();
            String TAG4 = f26061g;
            C4448t.e(TAG4, "TAG");
            aVarO5.c(TAG4, "Encryption failed.", e12);
            return null;
        } catch (IllegalBlockSizeException e13) {
            X3.a aVarO6 = o();
            String TAG5 = f26061g;
            C4448t.e(TAG5, "TAG");
            aVarO6.c(TAG5, "Encryption failed.", e13);
            return null;
        }
    }

    @Override // com.disney.id.android.InterfaceC2533b
    public boolean b(Context context) {
        C4448t.f(context, "context");
        return t() && (androidx.biometric.e.c(context).a() == 0) && p().c();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0086  */
    @Override // com.disney.id.android.InterfaceC2533b
    public String c(LightboxActivity lightboxActivity, String stateKeyToUse, String conversationID) throws JSONException {
        String str;
        C4448t.f(lightboxActivity, "lightboxActivity");
        C4448t.f(stateKeyToUse, "stateKeyToUse");
        if (!b(lightboxActivity)) {
            return "";
        }
        TrackerEventKey trackerEventKeyB = a4.n.a.b(s(), conversationID, p005a4.c.f14660k0, r().get(), null, null, 24, null);
        JSONObject jSONObject = new JSONObject();
        if (d()) {
            w(jSONObject, stateKeyToUse, "opted_out", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
        } else {
            JSONObject jSONObjectPut = new JSONObject().put("username", q().get("username")).put("password", q().get("password"));
            C4448t.e(jSONObjectPut, "JSONObject().put(USERNAM…torage.get(PASSWORD_KEY))");
            String username = jSONObjectPut.optString("username");
            String password = jSONObjectPut.optString("password");
            C4448t.e(username, "username");
            if (username.length() == 0) {
                w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
            } else {
                C4448t.e(password, "password");
                if (password.length() == 0) {
                    w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
                } else {
                    try {
                        jSONObject.put("username", username);
                        str = stateKeyToUse;
                    } catch (JSONException unused) {
                        w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, "CLIENT_FAILURE", OneIDError.INVALID_JSON, true);
                        jSONObject = jSONObject;
                        str = stateKeyToUse;
                        trackerEventKeyB = trackerEventKeyB;
                    }
                    if (g(lightboxActivity, trackerEventKeyB, jSONObjectPut)) {
                        String password2 = jSONObjectPut.optString("password");
                        C4448t.e(password2, "password");
                        if (password2.length() > 0) {
                            try {
                                jSONObject.put("password", password2);
                                jSONObject.put(str, "success");
                            } catch (JSONException unused2) {
                                w(jSONObject, str, "not_initialized", trackerEventKeyB, "CLIENT_FAILURE", OneIDError.INVALID_JSON, true);
                            }
                            a4.n.a.a(s(), trackerEventKeyB, false, null, null, null, false, 62, null);
                        } else {
                            w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, OneIDError.UNKNOWN, OneIDError.INVALID_JSON, true);
                        }
                    } else if (jSONObjectPut.has("username")) {
                        w(jSONObject, stateKeyToUse, "cancelled_by_user", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
                    } else {
                        jSONObject.remove("username");
                        w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
                    }
                }
            }
        }
        String string = jSONObject.toString();
        C4448t.e(string, "jsonResponse.toString()");
        return string;
    }

    @Override // com.disney.id.android.InterfaceC2533b
    public boolean d() {
        if (C4448t.a(p().a(), "v2")) {
            return t() && C4448t.a(q().get("touchOptOut"), "true");
        }
        return t() && C4448t.a(q().get("biometricsOptOut"), "true");
    }

    public final X3.a o() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final Y p() {
        Y y10 = this.scalpController;
        if (y10 != null) {
            return y10;
        }
        C4448t.w("scalpController");
        return null;
    }

    public final W3.d q() {
        W3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("storage");
        return null;
    }

    public final Z r() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final p005a4.n s() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }
}
