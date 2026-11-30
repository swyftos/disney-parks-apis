package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.io.CipherInputStream;
import org.bouncycastle.crypto.io.CipherOutputStream;
import org.bouncycastle.crypto.modes.EAXBlockCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕϕόϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0544 {

    /* JADX INFO: renamed from: Ї040704070407Ї0407Ї, reason: contains not printable characters */
    public static int f25500407040704070407 = 0;

    /* JADX INFO: renamed from: Ї0407ЇЇ04070407Ї, reason: contains not printable characters */
    public static int f2551040704070407 = 2;

    /* JADX INFO: renamed from: ЇЇ04070407Ї0407Ї, reason: contains not printable characters */
    public static int f2552040704070407 = 19;

    /* JADX INFO: renamed from: ЇЇЇЇ04070407Ї, reason: contains not printable characters */
    public static int f255304070407 = 1;

    private C0544() {
    }

    /* JADX INFO: renamed from: Ї04070407Ї04070407Ї, reason: contains not printable characters */
    public static int m21170407040704070407() {
        return 2;
    }

    /* JADX INFO: renamed from: ЇЇ0407Ї04070407Ї, reason: contains not printable characters */
    public static int m2118040704070407() {
        return 12;
    }

    /* JADX INFO: renamed from: ЇЇЇ040704070407Ї, reason: contains not printable characters */
    public static int m2119040704070407() {
        return 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: Ѩ04680468ѨѨ0468Ѩ, reason: contains not printable characters */
    public static byte[] m2120046804680468(byte[] bArr, byte[] bArr2, byte[] bArr3) throws ApiException {
        EAXBlockCipher eAXBlockCipher = new EAXBlockCipher(new AESEngine());
        eAXBlockCipher.init(true, new AEADParameters(new KeyParameter(bArr2), 128, bArr3));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = f2552040704070407;
        if (((f255304070407 + i) * i) % f2551040704070407 != f25500407040704070407) {
            f2552040704070407 = 40;
            f25500407040704070407 = m2118040704070407();
        }
        CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, eAXBlockCipher);
        try {
            cipherOutputStream.write(bArr);
            cipherOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED);
        }
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨѨ0468Ѩ, reason: contains not printable characters */
    public static byte[] m212104680468(int i) {
        byte[] bArr = new byte[i];
        SecureRandom secureRandom = new SecureRandom();
        if (((f2552040704070407 + m2119040704070407()) * f2552040704070407) % f2551040704070407 != f25500407040704070407) {
            f2552040704070407 = m2118040704070407();
            f25500407040704070407 = 80;
        }
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ѨѨ0468ѨѨ0468Ѩ, reason: contains not printable characters */
    public static byte[] m212204680468(byte[] bArr, byte[] bArr2, byte[] bArr3) throws ApiException {
        EAXBlockCipher eAXBlockCipher = new EAXBlockCipher(new AESEngine());
        AEADParameters aEADParameters = new AEADParameters(new KeyParameter(bArr2), 128, bArr3);
        int i = f2552040704070407;
        if (((f255304070407 + i) * i) % f2551040704070407 != f25500407040704070407) {
            f2552040704070407 = 20;
            f25500407040704070407 = 64;
        }
        eAXBlockCipher.init(false, aEADParameters);
        try {
            return m212304680468(new CipherInputStream(new ByteArrayInputStream(bArr), eAXBlockCipher));
        } catch (IOException e) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e);
        }
    }

    /* JADX INFO: renamed from: ѨѨѨ0468Ѩ0468Ѩ, reason: contains not printable characters */
    private static byte[] m212304680468(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = f2552040704070407;
        if (((f255304070407 + i) * i) % m21170407040704070407() != f25500407040704070407) {
            f2552040704070407 = m2118040704070407();
            f25500407040704070407 = m2118040704070407();
        }
        byte[] bArr = new byte[16];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (-1 == i2) {
                inputStream.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }
}
