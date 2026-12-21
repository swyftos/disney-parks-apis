package T3;

import android.os.Build;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesCbcWithIntegrity.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AtomicBoolean f11288a = new AtomicBoolean(false);

    /* JADX INFO: compiled from: AesCbcWithIntegrity.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SecretKey f11293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretKey f11294b;

        public c(SecretKey secretKey, SecretKey secretKey2) {
            c(secretKey);
            d(secretKey2);
        }

        public SecretKey a() {
            return this.f11293a;
        }

        public SecretKey b() {
            return this.f11294b;
        }

        public void c(SecretKey secretKey) {
            this.f11293a = secretKey;
        }

        public void d(SecretKey secretKey) {
            this.f11294b = secretKey;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f11294b.equals(cVar.f11294b)) {
                return this.f11293a.equals(cVar.f11293a);
            }
            return false;
        }

        public int hashCode() {
            return ((this.f11293a.hashCode() + 31) * 31) + this.f11294b.hashCode();
        }

        public String toString() {
            return Base64.encodeToString(a().getEncoded(), 2) + ":" + Base64.encodeToString(b().getEncoded(), 2);
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i10 |= bArr[i11] ^ bArr2[i11];
        }
        return i10 == 0;
    }

    public static byte[] b(C0125a c0125a, c cVar) throws GeneralSecurityException {
        if (!a(g(C0125a.d(c0125a.b(), c0125a.a()), cVar.b()), c0125a.c())) {
            throw new GeneralSecurityException("MAC stored in civ does not match computed MAC.");
        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, cVar.a(), new IvParameterSpec(c0125a.b()));
        return cipher.doFinal(c0125a.a());
    }

    public static C0125a c(byte[] bArr, c cVar) throws GeneralSecurityException {
        byte[] bArrE = e();
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, cVar.a(), new IvParameterSpec(bArrE));
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        return new C0125a(bArrDoFinal, iv, g(C0125a.d(iv, bArrDoFinal), cVar.b()));
    }

    private static void d() {
        AtomicBoolean atomicBoolean = f11288a;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (b.class) {
            try {
                if (!atomicBoolean.get()) {
                    b.a();
                    atomicBoolean.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static byte[] e() throws GeneralSecurityException {
        return j(16);
    }

    public static c f() throws GeneralSecurityException {
        d();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        return new c(keyGenerator.generateKey(), new SecretKeySpec(j(32), "HmacSHA256"));
    }

    public static byte[] g(byte[] bArr, SecretKey secretKey) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(secretKey);
        return mac.doFinal(bArr);
    }

    public static String h(c cVar) {
        return cVar.toString();
    }

    public static c i(String str) throws InvalidKeyException {
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Cannot parse aesKey:hmacKey");
        }
        byte[] bArrDecode = Base64.decode(strArrSplit[0], 2);
        if (bArrDecode.length != 16) {
            throw new InvalidKeyException("Base64 decoded key is not 128 bytes");
        }
        byte[] bArrDecode2 = Base64.decode(strArrSplit[1], 2);
        if (bArrDecode2.length == 32) {
            return new c(new SecretKeySpec(bArrDecode, 0, bArrDecode.length, "AES"), new SecretKeySpec(bArrDecode2, "HmacSHA256"));
        }
        throw new InvalidKeyException("Base64 decoded key is not 256 bytes");
    }

    private static byte[] j(int i10) throws GeneralSecurityException {
        d();
        byte[] bArr = new byte[i10];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: T3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesCbcWithIntegrity.java */
    public static class C0125a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f11289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f11290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f11291c;

        public C0125a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            byte[] bArr4 = new byte[bArr.length];
            this.f11289a = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
            byte[] bArr5 = new byte[bArr2.length];
            this.f11290b = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
            byte[] bArr6 = new byte[bArr3.length];
            this.f11291c = bArr6;
            System.arraycopy(bArr3, 0, bArr6, 0, bArr3.length);
        }

        public static byte[] d(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = new byte[bArr.length + bArr2.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
            return bArr3;
        }

        public byte[] a() {
            return this.f11289a;
        }

        public byte[] b() {
            return this.f11290b;
        }

        public byte[] c() {
            return this.f11291c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0125a c0125a = (C0125a) obj;
            if (Arrays.equals(this.f11289a, c0125a.f11289a) && Arrays.equals(this.f11290b, c0125a.f11290b)) {
                return Arrays.equals(this.f11291c, c0125a.f11291c);
            }
            return false;
        }

        public int hashCode() {
            return ((((Arrays.hashCode(this.f11289a) + 31) * 31) + Arrays.hashCode(this.f11290b)) * 31) + Arrays.hashCode(this.f11291c);
        }

        public String toString() {
            String strEncodeToString = Base64.encodeToString(this.f11290b, 2);
            String strEncodeToString2 = Base64.encodeToString(this.f11289a, 2);
            return String.format(strEncodeToString + ":" + Base64.encodeToString(this.f11291c, 2) + ":" + strEncodeToString2, new Object[0]);
        }

        public C0125a(String str) {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 3) {
                this.f11290b = Base64.decode(strArrSplit[0], 2);
                this.f11291c = Base64.decode(strArrSplit[1], 2);
                this.f11289a = Base64.decode(strArrSplit[2], 2);
                return;
            }
            throw new IllegalArgumentException("Cannot parse iv:mac:ciphertext");
        }
    }

    /* JADX INFO: compiled from: AesCbcWithIntegrity.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f11292a = c();

        private b() {
        }

        public static void a() {
            b();
            e();
        }

        private static byte[] c() {
            StringBuilder sb2 = new StringBuilder();
            String str = Build.FINGERPRINT;
            if (str != null) {
                sb2.append(str);
            }
            String strD = d();
            if (strD != null) {
                sb2.append(strD);
            }
            return sb2.toString().getBytes(StandardCharsets.UTF_8);
        }

        private static String d() {
            try {
                return (String) Build.class.getField("SERIAL").get(null);
            } catch (Exception unused) {
                return null;
            }
        }

        private static void b() throws SecurityException {
        }

        private static void e() throws SecurityException {
        }
    }
}
