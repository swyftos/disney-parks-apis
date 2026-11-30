package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.InvalidCounterException;
import com.assaabloy.seos.access.util.SeosException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e {
    private static final byte[] c = HexUtils.toBytes("81828384858687888990919293949596");
    private static final byte[] e = HexUtils.toBytes("8181818181818181");

    public static byte[] a(byte[] bArr, SymmetricKeyPair symmetricKeyPair, short s, byte[] bArr2) {
        byte[] bArrD = d(bArr, symmetricKeyPair);
        c(symmetricKeyPair, Arrays.copyOfRange(bArrD, 0, 8), s, "R.ICC");
        if (Arrays.equals(Arrays.copyOfRange(bArrD, 8, 16), bArr2)) {
            return bArrD;
        }
        throw new SeosException("Cryptogram data validation failed: ".concat("R.IFD"));
    }

    public static byte[] b(boolean z) {
        byte[] bArr = e;
        if (z) {
            return ArrayUtils.copy(bArr);
        }
        byte[] bArr2 = new byte[8];
        new SecureRandom().nextBytes(bArr2);
        return bArr2;
    }

    public static void c(SymmetricKeyPair symmetricKeyPair, byte[] bArr, short s, String str) {
        if (Arrays.equals(bArr, ArrayUtils.copy(g.a(symmetricKeyPair, s).c))) {
            return;
        }
        short s2 = ByteBuffer.wrap(bArr).getShort();
        if (!Arrays.equals(bArr, ArrayUtils.copy(g.a(symmetricKeyPair, s2).c))) {
            throw new SeosException("Cryptogram data validation failed: ".concat(String.valueOf(str)));
        }
        throw new InvalidCounterException(s2);
    }

    public static a d(SymmetricKeyPair symmetricKeyPair, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrEncrypt = symmetricKeyPair.encryptionKey().encrypt(new FluentOutputStream().write(bArr).write(bArr2).write(bArr3).toByteArray(), new byte[symmetricKeyPair.encryptionAlgorithm().blockSize()], false);
        byte[] bArrCmac = symmetricKeyPair.macKey().cmac(bArrEncrypt);
        return new a(a.b, new FluentOutputStream().write(bArrEncrypt).write(bArrCmac != null ? Arrays.copyOf(bArrCmac, 8) : null).toByteArray());
    }

    public static byte[] e(byte[] bArr, SymmetricKeyPair symmetricKeyPair, byte[] bArr2, byte[] bArr3) {
        byte[] bArrD = d(bArr, symmetricKeyPair);
        if (!Arrays.equals(Arrays.copyOfRange(bArrD, 0, 8), bArr2)) {
            throw new SeosException("Cryptogram data validation failed: ".concat("R.ICC"));
        }
        if (Arrays.equals(Arrays.copyOfRange(bArrD, 8, 16), bArr3)) {
            return bArrD;
        }
        throw new SeosException("Cryptogram data validation failed: ".concat("R.IFD"));
    }

    private static byte[] d(byte[] bArr, SymmetricKeyPair symmetricKeyPair) {
        a aVarC = a.c(bArr);
        SeosTag seosTag = a.b;
        if (aVarC.c(seosTag)) {
            byte[] bArrD = aVarC.d(seosTag);
            byte[] bArrCmac = symmetricKeyPair.macKey().cmac(Arrays.copyOf(bArrD, bArrD.length - 8));
            d.d(bArrCmac != null ? Arrays.copyOf(bArrCmac, 8) : null, Arrays.copyOfRange(bArrD, bArrD.length - 8, bArrD.length));
            return symmetricKeyPair.encryptionKey().decrypt(Arrays.copyOf(bArrD, bArrD.length - 8), new byte[symmetricKeyPair.encryptionAlgorithm().blockSize()], false);
        }
        throw new SeosException("Invalid response, expected response tag in the authentication template");
    }

    public static byte[] d(boolean z) {
        byte[] bArr = c;
        if (z) {
            return ArrayUtils.copy(bArr);
        }
        byte[] bArr2 = new byte[16];
        new SecureRandom().nextBytes(bArr2);
        return bArr2;
    }
}
