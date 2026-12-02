package com.disney.id.android;

import V3.C0717d;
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
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.disney.id.android.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDBiometricSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 _2\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010\u0003J)\u0010+\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020-2\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u0006J\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J)\u00106\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b6\u00107J#\u00109\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b9\u0010:R\"\u0010A\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010H\u001a\u00020B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b3\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010O\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b6\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010V\u001a\u00020P8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/disney/id/android/s;", "Lcom/disney/id/android/b;", "<init>", "()V", "", "t", "()Z", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Ljavax/crypto/Cipher;", "m", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Ljavax/crypto/Cipher;", "Lorg/json/JSONObject;", "response", "", "stateKeyToUse", "state", "errorCategory", "errorCode", "problem", "Lza/G;", "w", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/id/android/lightbox/LightboxActivity;", "lightboxActivity", "credentialsJson", "g", "(Lcom/disney/id/android/lightbox/LightboxActivity;Lcom/disney/id/android/tracker/TrackerEventKey;Lorg/json/JSONObject;)Z", "emailAddress", "u", "(Ljava/lang/String;)Ljava/lang/String;", "passedInCipher", "loginId", "h", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljavax/crypto/Cipher;Ljava/lang/String;Lcom/disney/id/android/tracker/TrackerEventKey;)Ljavax/crypto/Cipher;", "createIfMissing", "Ljavax/crypto/SecretKey;", "v", "(Z)Ljavax/crypto/SecretKey;", "l", "Lcom/disney/id/android/q;", "authFuture", "Landroidx/biometric/BiometricPrompt;", "j", "(Lcom/disney/id/android/lightbox/LightboxActivity;Lcom/disney/id/android/q;Lcom/disney/id/android/tracker/TrackerEventKey;)Landroidx/biometric/BiometricPrompt;", "Landroidx/biometric/BiometricPrompt$d;", "k", "(Ljava/lang/String;)Landroidx/biometric/BiometricPrompt$d;", "d", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Z", "conversationID", "c", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "plainText", "a", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;)Ljava/lang/String;", "LX3/d;", "LX3/d;", "q", "()LX3/d;", "setStorage$OneID_release", "(LX3/d;)V", "storage", "LY3/a;", "LY3/a;", "o", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lcom/disney/id/android/Y;", "Lcom/disney/id/android/Y;", "p", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "Lb4/n;", "Lb4/n;", "s", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "e", "Lcom/disney/id/android/Z;", "r", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "f", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C1138s implements InterfaceC1117b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f16583g = C1138s.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.d storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y scalpController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: com.disney.id.android.s$b */
    /* JADX INFO: compiled from: OneIDBiometricSupport.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/id/android/s$b", "Landroidx/biometric/BiometricPrompt$a;", "", "errorCode", "", "errString", "Lza/G;", "a", "(ILjava/lang/CharSequence;)V", "b", "()V", "Landroidx/biometric/BiometricPrompt$b;", "result", "c", "(Landroidx/biometric/BiometricPrompt$b;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class b extends BiometricPrompt.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FutureC1137q f16591c;

        b(TrackerEventKey trackerEventKey, FutureC1137q futureC1137q) {
            this.f16590b = trackerEventKey;
            this.f16591c = futureC1137q;
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void a(int errorCode, CharSequence errString) {
            b4.k kVarH;
            b4.k kVarH2;
            kotlin.jvm.internal.t.f(errString, "errString");
            super.a(errorCode, errString);
            Y3.a aVarO = C1138s.this.o();
            String str = C1138s.f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarO, str, errorCode + " :: " + ((Object) errString), null, 4, null);
            if (errorCode == 13) {
                Y3.a aVarO2 = C1138s.this.o();
                String str2 = C1138s.f16583g;
                kotlin.jvm.internal.t.e(str2, "TAG");
                Y3.a.C0062a.a(aVarO2, str2, "User cancelled biometric authentication prompt", null, 4, null);
                if (this.f16590b != null && (kVarH2 = C1138s.this.s().h(this.f16590b)) != null) {
                    b4.k.b(kVarH2, OneIDError.USER_CANCELLED, "FAILURE_BY_DESIGN", null, 4, null);
                }
            } else {
                Y3.a aVarO3 = C1138s.this.o();
                String str3 = C1138s.f16583g;
                kotlin.jvm.internal.t.e(str3, "TAG");
                kotlin.jvm.internal.U u4 = kotlin.jvm.internal.U.a;
                String str4 = String.format(Locale.US, "Unrecoverable authentication error: %d\n%s", Arrays.copyOf(new Object[]{Integer.valueOf(errorCode), errString}, 2));
                kotlin.jvm.internal.t.e(str4, "format(locale, format, *args)");
                Y3.a.C0062a.b(aVarO3, str3, str4, null, 4, null);
                if (this.f16590b != null && (kVarH = C1138s.this.s().h(this.f16590b)) != null) {
                    kVarH.a("BIOMETRICS_ERROR", "CLIENT_FAILURE", "errorcode(" + errorCode + "),errorstring(" + ((Object) errString) + ")");
                }
            }
            this.f16591c.a(null);
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void b() {
            super.b();
            Y3.a aVarO = C1138s.this.o();
            String str = C1138s.f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarO, str, "Biometric read failed.", null, 4, null);
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void c(BiometricPrompt.b result) {
            kotlin.jvm.internal.t.f(result, "result");
            super.c(result);
            Y3.a aVarO = C1138s.this.o();
            String str = C1138s.f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarO, str, "Authentication was successful", null, 4, null);
            FutureC1137q futureC1137q = this.f16591c;
            BiometricPrompt.c cVarB = result.b();
            futureC1137q.a(cVarB != null ? cVarB.a() : null);
        }
    }

    public C1138s() {
        C0717d.a().q(this);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00dc A[Catch: InvalidKeyException -> 0x00d8, InvalidAlgorithmParameterException -> 0x00da, KeyPermanentlyInvalidatedException -> 0x0128, TryCatch #4 {KeyPermanentlyInvalidatedException -> 0x0128, InvalidAlgorithmParameterException -> 0x00da, InvalidKeyException -> 0x00d8, blocks: (B:20:0x00ce, B:26:0x00e4, B:25:0x00dc), top: B:69:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x020f  */
    private final boolean g(LightboxActivity lightboxActivity, TrackerEventKey trackerEventKey, JSONObject credentialsJson) {
        boolean z4;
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
            String strOptString = credentialsJson.optString("password");
            kotlin.jvm.internal.t.e(strOptString, "passwordAndIvCipherText");
            if (strOptString.length() > 0) {
                str5 = "CRYPTOGRAPHY_ERROR";
                Object[] array = Ua.s.I0(strOptString, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                kotlin.jvm.internal.t.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                String[] strArr = (String[]) array;
                if (strArr.length == 2) {
                    str3 = strArr[0];
                    str = str5;
                    str2 = "CLIENT_FAILURE";
                    str4 = strArr[1];
                } else {
                    Y3.a aVarO = o();
                    String str6 = f16583g;
                    kotlin.jvm.internal.t.e(str6, "TAG");
                    kotlin.jvm.internal.U u4 = kotlin.jvm.internal.U.a;
                    String str7 = String.format("Encrypted password is invalid.  Aborting. [%s]", Arrays.copyOf(new Object[]{strOptString}, 1));
                    kotlin.jvm.internal.t.e(str7, "format(format, *args)");
                    Y3.a.C0062a.e(aVarO, str6, str7, null, 4, null);
                    b4.k kVarH = s().h(trackerEventKey);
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
                            kotlin.jvm.internal.t.e(bArrDecode, "{\n\n                     …                        }");
                        } else {
                            bArrDecode = new byte[cipher.getBlockSize()];
                        }
                        cipher.init(2, secretKeyV, new IvParameterSpec(bArrDecode));
                    } catch (KeyPermanentlyInvalidatedException unused) {
                        Y3.a aVarO2 = o();
                        String str8 = f16583g;
                        kotlin.jvm.internal.t.e(str8, "TAG");
                        Y3.a.C0062a.b(aVarO2, str8, "Key permanently invalidated.  Decryption is not possible.", null, 4, null);
                        credentialsJson.remove("username");
                        b4.k kVarH2 = s().h(trackerEventKey);
                        if (kVarH2 != null) {
                            kVarH2.a(str, str2, "invalid(keyPermanently)");
                        }
                        cipher = null;
                    } catch (InvalidAlgorithmParameterException e5) {
                        Y3.a aVarO3 = o();
                        String str9 = f16583g;
                        kotlin.jvm.internal.t.e(str9, "TAG");
                        aVarO3.c(str9, "Unable to initialize cipher.  Decryption is not possible", e5);
                        b4.k kVarH3 = s().h(trackerEventKey);
                        if (kVarH3 != null) {
                            kVarH3.a(str, str2, "invalid(algorithmParameter)");
                        }
                        cipher = null;
                    } catch (InvalidKeyException e6) {
                        Y3.a aVarO4 = o();
                        String str10 = f16583g;
                        kotlin.jvm.internal.t.e(str10, "TAG");
                        aVarO4.c(str10, "Unable to initialize cipher.  Decryption is not possible", e6);
                        b4.k kVarH4 = s().h(trackerEventKey);
                        if (kVarH4 != null) {
                            kVarH4.a(str, str2, "invalid(key)");
                        }
                        cipher = null;
                    }
                    if (cipher == null && (cipherH = h(lightboxActivity, cipher, u(com.disney.id.android.extensions.a.c(credentialsJson, "username")), trackerEventKey)) != null) {
                        if (str4 != null) {
                            z4 = false;
                            try {
                                byte[] bArrDoFinal = cipherH.doFinal(Base64.decode(str4, 0));
                                kotlin.jvm.internal.t.e(bArrDoFinal, "cipher.doFinal(cipherBytes)");
                                try {
                                    credentialsJson.put("password", new String(bArrDoFinal, Ua.d.b));
                                } catch (JSONException e7) {
                                    b4.k kVarH5 = s().h(trackerEventKey);
                                    if (kVarH5 != null) {
                                        kVarH5.a(OneIDError.INVALID_JSON, str2, "exception(" + e7.getMessage() + ")");
                                    }
                                    return z4;
                                }
                            } catch (BadPaddingException e8) {
                                Y3.a aVarO5 = o();
                                String str11 = f16583g;
                                kotlin.jvm.internal.t.e(str11, "TAG");
                                aVarO5.c(str11, str5, e8);
                                b4.k kVarH6 = s().h(trackerEventKey);
                                if (kVarH6 != null) {
                                    kVarH6.a(str, str2, "exception(" + e8.getMessage() + ")");
                                }
                            } catch (IllegalBlockSizeException e9) {
                                String str12 = str5;
                                Y3.a aVarO6 = o();
                                String str13 = f16583g;
                                kotlin.jvm.internal.t.e(str13, "TAG");
                                aVarO6.c(str13, str12, e9);
                                b4.k kVarH7 = s().h(trackerEventKey);
                                if (kVarH7 != null) {
                                    kVarH7.a(str, str2, "exception(" + e9.getMessage() + ")");
                                }
                            }
                        }
                        return true;
                    }
                    z4 = false;
                } else {
                    z4 = false;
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
                    kotlin.jvm.internal.t.e(bArrDecode, "{\n\n                     …                        }");
                } else {
                    bArrDecode = new byte[cipher.getBlockSize()];
                }
                cipher.init(2, secretKeyV, new IvParameterSpec(bArrDecode));
                if (cipher == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
            credentialsJson.remove("username");
        }
        return z4;
    }

    private final Cipher h(LightboxActivity lightboxActivity, final Cipher passedInCipher, String loginId, TrackerEventKey trackerEventKey) {
        b4.k kVarH;
        b4.k kVarH2;
        FutureC1137q futureC1137q = new FutureC1137q(new p047j0.e());
        final BiometricPrompt biometricPromptJ = j(lightboxActivity, futureC1137q, trackerEventKey);
        final BiometricPrompt.d dVarK = k(loginId);
        lightboxActivity.runOnUiThread(new Runnable() { // from class: com.disney.id.android.r
            @Override // java.lang.Runnable
            public final void run() {
                C1138s.i(biometricPromptJ, dVarK, passedInCipher);
            }
        });
        try {
            return futureC1137q.get();
        } catch (InterruptedException e5) {
            Y3.a aVarO = o();
            String str = f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            aVarO.e(str, "Authentication future failed.", e5);
            if (trackerEventKey == null || (kVarH2 = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH2.a("BIOMETRICS_ERROR", "CLIENT_FAILURE", "exception(" + e5.getMessage() + ")");
            return null;
        } catch (ExecutionException e6) {
            Y3.a aVarO2 = o();
            String str2 = f16583g;
            kotlin.jvm.internal.t.e(str2, "TAG");
            aVarO2.e(str2, "Authentication future failed.", e6);
            if (trackerEventKey == null || (kVarH = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH.a("BIOMETRICS_ERROR", "CLIENT_FAILURE", "exception(" + e6.getMessage() + ")");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(BiometricPrompt biometricPrompt, BiometricPrompt.d dVar, Cipher cipher) {
        kotlin.jvm.internal.t.f(biometricPrompt, "$biometricPrompt");
        kotlin.jvm.internal.t.f(dVar, "$promptInfo");
        kotlin.jvm.internal.t.f(cipher, "$passedInCipher");
        biometricPrompt.a(dVar, new BiometricPrompt.c(cipher));
    }

    private final BiometricPrompt j(LightboxActivity lightboxActivity, FutureC1137q authFuture, TrackerEventKey trackerEventKey) {
        Executor executorF = androidx.core.content.a.f(lightboxActivity);
        kotlin.jvm.internal.t.e(executorF, "getMainExecutor(lightboxActivity)");
        return new BiometricPrompt(lightboxActivity, executorF, new b(trackerEventKey, authFuture));
    }

    private final BiometricPrompt.d k(String loginId) {
        BiometricPrompt.d dVarA = new BiometricPrompt.d.a().e(p().f("FINGERPRINT_DIALOG_SIGN_IN")).c(loginId).b(false).d(p().f("FINGERPRINT_DIALOG_CANCEL")).a();
        kotlin.jvm.internal.t.e(dVarA, "Builder()\n            .s…L\"))\n            .build()");
        return dVarA;
    }

    private final void l() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            kotlin.jvm.internal.t.e(keyStore, "getInstance(ANDROID_KEY_STORE)");
            keyStore.load(null);
            keyStore.deleteEntry("OneIDSecure");
        } catch (IOException e5) {
            Y3.a aVarO = o();
            String str = f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            aVarO.c(str, "Unable to load keystore.  Key not deleted.", e5);
        } catch (KeyStoreException e6) {
            Y3.a aVarO2 = o();
            String str2 = f16583g;
            kotlin.jvm.internal.t.e(str2, "TAG");
            aVarO2.c(str2, "Error accessing keystore.  Key not deleted.", e6);
        } catch (NoSuchAlgorithmException e7) {
            Y3.a aVarO3 = o();
            String str3 = f16583g;
            kotlin.jvm.internal.t.e(str3, "TAG");
            aVarO3.c(str3, "Unable to load keystore.  Key not deleted.", e7);
        } catch (CertificateException e8) {
            Y3.a aVarO4 = o();
            String str4 = f16583g;
            kotlin.jvm.internal.t.e(str4, "TAG");
            aVarO4.c(str4, "Unable to load keystore.  Key not deleted.", e8);
        }
    }

    private final Cipher m(TrackerEventKey trackerEventKey) {
        b4.k kVarH;
        b4.k kVarH2;
        try {
            return Cipher.getInstance("AES/CBC/PKCS7Padding");
        } catch (NoSuchAlgorithmException e5) {
            Y3.a aVarO = o();
            String str = f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            aVarO.c(str, "Unable to retrieve instance of cipher", e5);
            if (trackerEventKey == null || (kVarH2 = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH2.a("CRYPTOGRAPHY_ERROR", "CLIENT_FAILURE", "exception(" + e5.getMessage() + ")");
            return null;
        } catch (NoSuchPaddingException e6) {
            Y3.a aVarO2 = o();
            String str2 = f16583g;
            kotlin.jvm.internal.t.e(str2, "TAG");
            aVarO2.c(str2, "Unable to retrieve instance of cipher", e6);
            if (trackerEventKey == null || (kVarH = s().h(trackerEventKey)) == null) {
                return null;
            }
            kVarH.a("CRYPTOGRAPHY_ERROR", "CLIENT_FAILURE", "exception(" + e6.getMessage() + ")");
            return null;
        }
    }

    static /* synthetic */ Cipher n(C1138s c1138s, TrackerEventKey trackerEventKey, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            trackerEventKey = null;
        }
        return c1138s.m(trackerEventKey);
    }

    private final boolean t() {
        return true;
    }

    private final String u(String emailAddress) {
        String str;
        if (emailAddress == null || !Ua.s.T(emailAddress, "@", false, 2, (Object) null)) {
            return null;
        }
        Object[] array = Ua.s.I0(emailAddress, new String[]{"@"}, false, 0, 6, (Object) null).toArray(new String[0]);
        kotlin.jvm.internal.t.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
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
            kotlin.jvm.internal.t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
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
                kotlin.jvm.internal.t.e(userAuthenticationRequired, "Builder(\n               …henticationRequired(true)");
                keyGenerator.init(userAuthenticationRequired.build());
                keyGenerator.generateKey();
                Key key2 = keyStore.getKey("OneIDSecure", null);
                kotlin.jvm.internal.t.d(key2, "null cannot be cast to non-null type javax.crypto.SecretKey");
                return (SecretKey) key2;
            } catch (IOException e5) {
                e = e5;
                secretKey = secretKey2;
                Y3.a aVarO = o();
                String str = f16583g;
                kotlin.jvm.internal.t.e(str, "TAG");
                aVarO.c(str, "Unable to load keystore", e);
                return secretKey;
            } catch (InvalidAlgorithmParameterException e6) {
                e = e6;
                secretKey = secretKey2;
                Y3.a aVarO2 = o();
                String str2 = f16583g;
                kotlin.jvm.internal.t.e(str2, "TAG");
                aVarO2.c(str2, "Unable to generate key", e);
                return secretKey;
            } catch (KeyStoreException e7) {
                e = e7;
                secretKey = secretKey2;
                Y3.a aVarO3 = o();
                String str3 = f16583g;
                kotlin.jvm.internal.t.e(str3, "TAG");
                aVarO3.c(str3, "Error accessing keystore", e);
                return secretKey;
            } catch (NoSuchAlgorithmException e8) {
                e = e8;
                secretKey = secretKey2;
                Y3.a aVarO4 = o();
                String str4 = f16583g;
                kotlin.jvm.internal.t.e(str4, "TAG");
                aVarO4.c(str4, "Unable to load keystore", e);
                return secretKey;
            } catch (NoSuchProviderException e9) {
                e = e9;
                secretKey = secretKey2;
                Y3.a aVarO5 = o();
                String str5 = f16583g;
                kotlin.jvm.internal.t.e(str5, "TAG");
                aVarO5.c(str5, "Unable to generate key", e);
                return secretKey;
            } catch (UnrecoverableKeyException e10) {
                e = e10;
                secretKey = secretKey2;
                Y3.a aVarO6 = o();
                String str6 = f16583g;
                kotlin.jvm.internal.t.e(str6, "TAG");
                aVarO6.c(str6, "Unable to retrieve key", e);
                return secretKey;
            } catch (CertificateException e11) {
                e = e11;
                secretKey = secretKey2;
                Y3.a aVarO7 = o();
                String str7 = f16583g;
                kotlin.jvm.internal.t.e(str7, "TAG");
                aVarO7.c(str7, "Unable to load keystore", e);
                return secretKey;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (InvalidAlgorithmParameterException e13) {
            e = e13;
        } catch (KeyStoreException e14) {
            e = e14;
        } catch (NoSuchAlgorithmException e15) {
            e = e15;
        } catch (NoSuchProviderException e16) {
            e = e16;
        } catch (UnrecoverableKeyException e17) {
            e = e17;
        } catch (CertificateException e18) {
            e = e18;
        }
    }

    private final void w(JSONObject response, String stateKeyToUse, String state, TrackerEventKey trackerEventKey, String errorCategory, String errorCode, boolean problem) {
        try {
            response.put(stateKeyToUse, state);
        } catch (JSONException e5) {
            Y3.a aVarO = o();
            String str = f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            aVarO.c(str, "Invalid json", e5);
            b4.k kVarH = s().h(trackerEventKey);
            if (kVarH != null) {
                kVarH.a(OneIDError.INVALID_JSON, "CLIENT_FAILURE", "exception(" + e5.getMessage() + ")");
            }
        }
        b4.n nVarS = s();
        kotlin.jvm.internal.U u4 = kotlin.jvm.internal.U.a;
        String str2 = String.format(Locale.US, "state(%s)", Arrays.copyOf(new Object[]{state}, 1));
        kotlin.jvm.internal.t.e(str2, "format(locale, format, *args)");
        b4.n.a.a(nVarS, trackerEventKey, problem, errorCode, errorCategory, str2, false, 32, null);
    }

    @Override // com.disney.id.android.InterfaceC1117b
    public String a(LightboxActivity lightboxActivity, String plainText) {
        Cipher cipherN;
        Cipher cipherH;
        kotlin.jvm.internal.t.f(lightboxActivity, "lightboxActivity");
        if (plainText == null) {
            Y3.a aVarO = o();
            String str = f16583g;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.d(aVarO, str, "Fingerprint authentication not available.  No encryption possible.", null, 4, null);
            return null;
        }
        SecretKey secretKeyV = v(true);
        if (secretKeyV == null || (cipherN = n(this, null, 1, null)) == null) {
            return null;
        }
        Cipher cipher = cipherN;
        boolean z4 = false;
        SecretKey secretKeyV2 = secretKeyV;
        do {
            if (cipher != null) {
                try {
                    cipher.init(1, secretKeyV2);
                } catch (KeyPermanentlyInvalidatedException e5) {
                    Y3.a aVarO2 = o();
                    String str2 = f16583g;
                    kotlin.jvm.internal.t.e(str2, "TAG");
                    Y3.a.C0062a.c(aVarO2, str2, "Key permanently invalidated.  Resetting key.", null, 4, null);
                    if (z4) {
                        Y3.a aVarO3 = o();
                        kotlin.jvm.internal.t.e(str2, "TAG");
                        aVarO3.d(str2, "Failed to reset key.  Disabling encryption.", e5);
                        l();
                        secretKeyV2 = null;
                        cipher = null;
                    } else {
                        l();
                        secretKeyV2 = v(true);
                        z4 = true;
                    }
                } catch (InvalidKeyException e6) {
                    Y3.a aVarO4 = o();
                    String str3 = f16583g;
                    kotlin.jvm.internal.t.e(str3, "TAG");
                    aVarO4.c(str3, "Unable to initialize cipher", e6);
                    cipher = null;
                }
            }
            z4 = false;
        } while (z4);
        if (cipher == null || (cipherH = h(lightboxActivity, cipher, null, null)) == null) {
            return null;
        }
        try {
            String strEncodeToString = Base64.encodeToString(cipherH.getIV(), 2);
            byte[] bytes = plainText.getBytes(Ua.d.b);
            kotlin.jvm.internal.t.e(bytes, "this as java.lang.String).getBytes(charset)");
            return strEncodeToString + ":" + Base64.encodeToString(cipherH.doFinal(bytes), 2);
        } catch (BadPaddingException e7) {
            Y3.a aVarO5 = o();
            String str4 = f16583g;
            kotlin.jvm.internal.t.e(str4, "TAG");
            aVarO5.c(str4, "Encryption failed.", e7);
            return null;
        } catch (IllegalBlockSizeException e8) {
            Y3.a aVarO6 = o();
            String str5 = f16583g;
            kotlin.jvm.internal.t.e(str5, "TAG");
            aVarO6.c(str5, "Encryption failed.", e8);
            return null;
        }
    }

    @Override // com.disney.id.android.InterfaceC1117b
    public boolean b(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        return t() && (androidx.biometric.e.c(context).a() == 0) && p().c();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0086  */
    @Override // com.disney.id.android.InterfaceC1117b
    public String c(LightboxActivity lightboxActivity, String stateKeyToUse, String conversationID) throws JSONException {
        String str;
        kotlin.jvm.internal.t.f(lightboxActivity, "lightboxActivity");
        kotlin.jvm.internal.t.f(stateKeyToUse, "stateKeyToUse");
        if (!b(lightboxActivity)) {
            return "";
        }
        TrackerEventKey trackerEventKeyB = b4.n.a.b(s(), conversationID, b4.c.f13439k0, r().get(), null, null, 24, null);
        JSONObject jSONObject = new JSONObject();
        if (d()) {
            w(jSONObject, stateKeyToUse, "opted_out", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
        } else {
            JSONObject jSONObjectPut = new JSONObject().put("username", q().get("username")).put("password", q().get("password"));
            kotlin.jvm.internal.t.e(jSONObjectPut, "JSONObject().put(USERNAM…torage.get(PASSWORD_KEY))");
            String strOptString = jSONObjectPut.optString("username");
            String strOptString2 = jSONObjectPut.optString("password");
            kotlin.jvm.internal.t.e(strOptString, "username");
            if (strOptString.length() == 0) {
                w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
            } else {
                kotlin.jvm.internal.t.e(strOptString2, "password");
                if (strOptString2.length() == 0) {
                    w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, "FAILURE_BY_DESIGN", null, false);
                } else {
                    try {
                        jSONObject.put("username", strOptString);
                        str = stateKeyToUse;
                    } catch (JSONException unused) {
                        w(jSONObject, stateKeyToUse, "not_initialized", trackerEventKeyB, "CLIENT_FAILURE", OneIDError.INVALID_JSON, true);
                        jSONObject = jSONObject;
                        str = stateKeyToUse;
                        trackerEventKeyB = trackerEventKeyB;
                    }
                    if (g(lightboxActivity, trackerEventKeyB, jSONObjectPut)) {
                        String strOptString3 = jSONObjectPut.optString("password");
                        kotlin.jvm.internal.t.e(strOptString3, "password");
                        if (strOptString3.length() > 0) {
                            try {
                                jSONObject.put("password", strOptString3);
                                jSONObject.put(str, "success");
                            } catch (JSONException unused2) {
                                w(jSONObject, str, "not_initialized", trackerEventKeyB, "CLIENT_FAILURE", OneIDError.INVALID_JSON, true);
                            }
                            b4.n.a.a(s(), trackerEventKeyB, false, null, null, null, false, 62, null);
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
        kotlin.jvm.internal.t.e(string, "jsonResponse.toString()");
        return string;
    }

    @Override // com.disney.id.android.InterfaceC1117b
    public boolean d() {
        if (kotlin.jvm.internal.t.a(p().a(), "v2")) {
            return t() && kotlin.jvm.internal.t.a(q().get("touchOptOut"), "true");
        }
        return t() && kotlin.jvm.internal.t.a(q().get("biometricsOptOut"), "true");
    }

    public final Y3.a o() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final Y p() {
        Y y4 = this.scalpController;
        if (y4 != null) {
            return y4;
        }
        kotlin.jvm.internal.t.w("scalpController");
        return null;
    }

    public final X3.d q() {
        X3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.t.w("storage");
        return null;
    }

    public final Z r() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }

    public final b4.n s() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }
}
