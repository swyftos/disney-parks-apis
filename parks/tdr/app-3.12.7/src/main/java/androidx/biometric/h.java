package androidx.biometric;

import android.security.identity.IdentityCredential;
import android.util.Log;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: CryptoObjectUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class h {

    /* JADX INFO: compiled from: CryptoObjectUtils.java */
    private static class a {
        static android.hardware.biometrics.BiometricPrompt.CryptoObject a(Signature signature) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(signature);
        }

        static android.hardware.biometrics.BiometricPrompt.CryptoObject b(Cipher cipher) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(cipher);
        }

        static android.hardware.biometrics.BiometricPrompt.CryptoObject c(Mac mac) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(mac);
        }

        static Cipher d(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getCipher();
        }

        static Mac e(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getMac();
        }

        static Signature f(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getSignature();
        }
    }

    /* JADX INFO: compiled from: CryptoObjectUtils.java */
    private static class b {
        static android.hardware.biometrics.BiometricPrompt.CryptoObject a(IdentityCredential identityCredential) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(identityCredential);
        }

        static IdentityCredential b(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getIdentityCredential();
        }
    }

    static BiometricPrompt.c a(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        Cipher cipherD = a.d(cryptoObject);
        if (cipherD != null) {
            return new BiometricPrompt.c(cipherD);
        }
        Signature signatureF = a.f(cryptoObject);
        if (signatureF != null) {
            return new BiometricPrompt.c(signatureF);
        }
        Mac macE = a.e(cryptoObject);
        if (macE != null) {
            return new BiometricPrompt.c(macE);
        }
        IdentityCredential identityCredentialB = b.b(cryptoObject);
        if (identityCredentialB != null) {
            return new BiometricPrompt.c(identityCredentialB);
        }
        return null;
    }

    static BiometricPrompt.c b(d0.a.e eVar) {
        if (eVar == null) {
            return null;
        }
        Cipher cipherA = eVar.a();
        if (cipherA != null) {
            return new BiometricPrompt.c(cipherA);
        }
        Signature signatureC = eVar.c();
        if (signatureC != null) {
            return new BiometricPrompt.c(signatureC);
        }
        Mac macB = eVar.b();
        if (macB != null) {
            return new BiometricPrompt.c(macB);
        }
        return null;
    }

    static android.hardware.biometrics.BiometricPrompt.CryptoObject c(BiometricPrompt.c cVar) {
        if (cVar == null) {
            return null;
        }
        Cipher cipherA = cVar.a();
        if (cipherA != null) {
            return a.b(cipherA);
        }
        Signature signatureD = cVar.d();
        if (signatureD != null) {
            return a.a(signatureD);
        }
        Mac macC = cVar.c();
        if (macC != null) {
            return a.c(macC);
        }
        IdentityCredential identityCredentialB = cVar.b();
        if (identityCredentialB != null) {
            return b.a(identityCredentialB);
        }
        return null;
    }

    static d0.a.e d(BiometricPrompt.c cVar) {
        if (cVar == null) {
            return null;
        }
        Cipher cipherA = cVar.a();
        if (cipherA != null) {
            return new d0.a.e(cipherA);
        }
        Signature signatureD = cVar.d();
        if (signatureD != null) {
            return new d0.a.e(signatureD);
        }
        Mac macC = cVar.c();
        if (macC != null) {
            return new d0.a.e(macC);
        }
        if (cVar.b() != null) {
            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
        }
        return null;
    }
}
