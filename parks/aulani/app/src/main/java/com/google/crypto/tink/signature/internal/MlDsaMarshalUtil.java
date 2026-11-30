package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
final class MlDsaMarshalUtil {
    static void simpleBitPack10(MlDsaArithmeticUtil.PolyRq w, byte[] z, int offset) throws GeneralSecurityException {
        if (offset + 320 > z.length) {
            throw new GeneralSecurityException("Provided buffer too short");
        }
        for (int i = 0; i < 64; i++) {
            int i2 = i * 4;
            int i3 = w.polynomial[i2].r;
            int i4 = w.polynomial[i2 + 1].r;
            int i5 = w.polynomial[i2 + 2].r;
            int i6 = w.polynomial[i2 + 3].r;
            if (i3 >= 1024 || i4 >= 1024 || i5 >= 1024 || i6 >= 1024) {
                throw new GeneralSecurityException("Polynomial coefficient too large");
            }
            int i7 = (i * 5) + offset;
            z[i7] = (byte) i3;
            z[i7 + 1] = (byte) ((i3 >> 8) | (i4 << 2));
            z[i7 + 2] = (byte) ((i4 >> 6) | (i5 << 4));
            z[i7 + 3] = (byte) ((i5 >> 4) | (i6 << 6));
            z[i7 + 4] = (byte) (i6 >> 2);
        }
    }

    static void bitPack3(MlDsaArithmeticUtil.PolyRq w, byte[] z, int offset) throws GeneralSecurityException {
        if (offset + 96 > z.length) {
            throw new GeneralSecurityException("Provided buffer too short");
        }
        MlDsaArithmeticUtil.RingZq ringZq = new MlDsaArithmeticUtil.RingZq(2);
        for (int i = 0; i < 32; i++) {
            int i2 = i * 8;
            int i3 = ringZq.minus(w.polynomial[i2]).r;
            int i4 = ringZq.minus(w.polynomial[i2 + 1]).r;
            int i5 = ringZq.minus(w.polynomial[i2 + 2]).r;
            int i6 = ringZq.minus(w.polynomial[i2 + 3]).r;
            int i7 = ringZq.minus(w.polynomial[i2 + 4]).r;
            int i8 = ringZq.minus(w.polynomial[i2 + 5]).r;
            int i9 = ringZq.minus(w.polynomial[i2 + 6]).r;
            int i10 = ringZq.minus(w.polynomial[i2 + 7]).r;
            if (i3 > 4 || i4 > 4 || i5 > 4 || i6 > 4 || i7 > 4 || i8 > 4 || i9 > 4 || i10 > 4) {
                throw new GeneralSecurityException("Polynomial coefficients out of bounds");
            }
            int i11 = (i * 3) + offset;
            z[i11] = (byte) (i3 | (i4 << 3) | (i5 << 6));
            z[i11 + 1] = (byte) ((i5 >> 2) | (i6 << 1) | (i7 << 4) | (i8 << 7));
            z[i11 + 2] = (byte) ((i8 >> 1) | (i9 << 2) | (i10 << 5));
        }
    }

    static void bitPack4(MlDsaArithmeticUtil.PolyRq w, byte[] z, int offset) throws GeneralSecurityException {
        if (offset + 128 > z.length) {
            throw new GeneralSecurityException("Provided buffer too short");
        }
        MlDsaArithmeticUtil.RingZq ringZq = new MlDsaArithmeticUtil.RingZq(4);
        for (int i = 0; i < 128; i++) {
            int i2 = i * 2;
            int i3 = ringZq.minus(w.polynomial[i2]).r;
            int i4 = ringZq.minus(w.polynomial[i2 + 1]).r;
            if (i3 > 8 || i4 > 8) {
                throw new GeneralSecurityException("Polynomial coefficients out of bounds");
            }
            z[offset + i] = (byte) (i3 | (i4 << 4));
        }
    }

    static void bitPack13(MlDsaArithmeticUtil.PolyRq w, byte[] z, int offset) throws GeneralSecurityException {
        if (offset + 416 > z.length) {
            throw new GeneralSecurityException("Provided buffer too short");
        }
        MlDsaArithmeticUtil.RingZq ringZq = new MlDsaArithmeticUtil.RingZq(4096);
        for (int i = 0; i < 32; i++) {
            int i2 = i * 8;
            int i3 = ringZq.minus(w.polynomial[i2]).r;
            int i4 = ringZq.minus(w.polynomial[i2 + 1]).r;
            int i5 = ringZq.minus(w.polynomial[i2 + 2]).r;
            int i6 = ringZq.minus(w.polynomial[i2 + 3]).r;
            int i7 = ringZq.minus(w.polynomial[i2 + 4]).r;
            int i8 = ringZq.minus(w.polynomial[i2 + 5]).r;
            int i9 = ringZq.minus(w.polynomial[i2 + 6]).r;
            int i10 = ringZq.minus(w.polynomial[i2 + 7]).r;
            if (i3 >= 8192 || i4 >= 8192 || i5 >= 8192 || i6 >= 8192 || i7 >= 8192 || i8 >= 8192 || i9 >= 8192 || i10 >= 8192) {
                throw new GeneralSecurityException("Polynomial coefficient too large");
            }
            int i11 = (i * 13) + offset;
            z[i11] = (byte) i3;
            z[i11 + 1] = (byte) ((i3 >> 8) | (i4 << 5));
            z[i11 + 2] = (byte) (i4 >> 3);
            z[i11 + 3] = (byte) ((i4 >> 11) | (i5 << 2));
            z[i11 + 4] = (byte) ((i5 >> 6) | (i6 << 7));
            z[i11 + 5] = (byte) (i6 >> 1);
            z[i11 + 6] = (byte) ((i6 >> 9) | (i7 << 4));
            z[i11 + 7] = (byte) (i7 >> 4);
            z[i11 + 8] = (byte) ((i7 >> 12) | (i8 << 1));
            z[i11 + 9] = (byte) ((i8 >> 7) | (i9 << 6));
            z[i11 + 10] = (byte) (i9 >> 2);
            z[i11 + 11] = (byte) ((i9 >> 10) | (i10 << 3));
            z[i11 + 12] = (byte) (i10 >> 5);
        }
    }

    static byte[] pkEncode(byte[] rho, MlDsaArithmeticUtil.VectorRq t1Bold, MlDsaConstants.Params params) throws GeneralSecurityException {
        if (rho.length != 32 || t1Bold.vector.length != params.k) {
            throw new GeneralSecurityException("Invalid parameters length for pkEncode");
        }
        byte[] bArr = new byte[params.pkLength];
        System.arraycopy(rho, 0, bArr, 0, 32);
        for (int i = 0; i < params.k; i++) {
            simpleBitPack10(t1Bold.vector[i], bArr, (i * 320) + 32);
        }
        return bArr;
    }

    static SecretBytes skEncode(byte[] rho, byte[] capK, byte[] tr, MlDsaArithmeticUtil.VectorRq s1Bold, MlDsaArithmeticUtil.VectorRq s2Bold, MlDsaArithmeticUtil.VectorRq t0Bold, MlDsaConstants.Params params) throws GeneralSecurityException {
        if (rho.length != 32 || capK.length != 32 || tr.length != 64 || s1Bold.vector.length != params.l || s2Bold.vector.length != params.k || t0Bold.vector.length != params.k) {
            throw new GeneralSecurityException("Invalid parameters length");
        }
        byte[] bArr = new byte[params.skLength];
        System.arraycopy(rho, 0, bArr, 0, 32);
        System.arraycopy(capK, 0, bArr, 32, 32);
        System.arraycopy(tr, 0, bArr, 64, 64);
        int i = 128;
        if (params.eta == 2) {
            for (int i2 = 0; i2 < params.l; i2++) {
                bitPack3(s1Bold.vector[i2], bArr, (i2 * 32 * params.bitlen2Eta) + 128);
            }
            i = 128 + (params.l * 32 * params.bitlen2Eta);
            for (int i3 = 0; i3 < params.k; i3++) {
                bitPack3(s2Bold.vector[i3], bArr, (i3 * 32 * params.bitlen2Eta) + i);
            }
        } else if (params.eta == 4) {
            for (int i4 = 0; i4 < params.l; i4++) {
                bitPack4(s1Bold.vector[i4], bArr, (i4 * 32 * params.bitlen2Eta) + 128);
            }
            i = 128 + (params.l * 32 * params.bitlen2Eta);
            for (int i5 = 0; i5 < params.k; i5++) {
                bitPack4(s2Bold.vector[i5], bArr, (i5 * 32 * params.bitlen2Eta) + i);
            }
        }
        int i6 = i + (params.k * 32 * params.bitlen2Eta);
        for (int i7 = 0; i7 < params.k; i7++) {
            bitPack13(t0Bold.vector[i7], bArr, (i7 * 416) + i6);
        }
        return SecretBytes.copyFrom(bArr, InsecureSecretKeyAccess.get());
    }

    private MlDsaMarshalUtil() {
    }
}
