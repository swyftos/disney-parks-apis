package com.couchbase.lite.internal.security;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SignatureException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Signature {
    private static final byte DER_TAG_OCTET_STRING = 4;
    private static final byte DER_TAG_SEQUENCE = 48;
    private static final String SIGNING_ALGORITHM = "NONEwithRSA";

    public enum SignatureDigestAlgorithm {
        NONE(new byte[0]),
        SHA1(new byte[]{Signature.DER_TAG_SEQUENCE, 9, 6, 5, 43, 14, 3, 2, 26, 5, 0}),
        SHA224(new byte[]{Signature.DER_TAG_SEQUENCE, 13, 6, 9, 96, -122, 72, 1, 101, 3, Signature.DER_TAG_OCTET_STRING, 2, Signature.DER_TAG_OCTET_STRING, 5, 0}),
        SHA256(new byte[]{Signature.DER_TAG_SEQUENCE, 13, 6, 9, 96, -122, 72, 1, 101, 3, Signature.DER_TAG_OCTET_STRING, 2, 1, 5, 0}),
        SHA384(new byte[]{Signature.DER_TAG_SEQUENCE, 13, 6, 9, 96, -122, 72, 1, 101, 3, Signature.DER_TAG_OCTET_STRING, 2, 2, 5, 0}),
        SHA512(new byte[]{Signature.DER_TAG_SEQUENCE, 13, 6, 9, 96, -122, 72, 1, 101, 3, Signature.DER_TAG_OCTET_STRING, 2, 3, 5, 0});

        private final byte[] encodedDigestAlgorithmOid;

        SignatureDigestAlgorithm(byte[] bArr) {
            this.encodedDigestAlgorithmOid = bArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] getEncodedDigestAlgorithmOid() {
            return this.encodedDigestAlgorithmOid;
        }
    }

    private Signature() {
    }

    public static byte[] signHashData(PrivateKey privateKey, byte[] bArr, SignatureDigestAlgorithm signatureDigestAlgorithm) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException {
        byte[] bArrEncode = encode(bArr, signatureDigestAlgorithm);
        java.security.Signature signature = java.security.Signature.getInstance(SIGNING_ALGORITHM);
        signature.initSign(privateKey);
        signature.update(bArrEncode);
        return signature.sign();
    }

    private static byte[] encode(byte[] bArr, SignatureDigestAlgorithm signatureDigestAlgorithm) throws IOException {
        if (signatureDigestAlgorithm == SignatureDigestAlgorithm.NONE) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(signatureDigestAlgorithm.getEncodedDigestAlgorithmOid());
        encodeDerValue(byteArrayOutputStream, DER_TAG_OCTET_STRING, bArr);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        encodeSequence(byteArrayOutputStream2, byteArrayOutputStream.toByteArray());
        return byteArrayOutputStream2.toByteArray();
    }

    private static void encodeSequence(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr) throws IOException {
        encodeDerValue(byteArrayOutputStream, DER_TAG_SEQUENCE, bArr);
    }

    private static void encodeDerValue(ByteArrayOutputStream byteArrayOutputStream, byte b, byte[] bArr) throws IOException {
        byteArrayOutputStream.write(b);
        if (bArr == null) {
            byteArrayOutputStream.write(0);
        } else {
            encodeLength(byteArrayOutputStream, bArr.length);
            byteArrayOutputStream.write(bArr);
        }
    }

    private static void encodeLength(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (i < 128) {
            byteArrayOutputStream.write((byte) i);
            return;
        }
        int i2 = i;
        int i3 = 1;
        while (true) {
            i2 >>>= 8;
            if (i2 == 0) {
                break;
            } else {
                i3++;
            }
        }
        byteArrayOutputStream.write((byte) (i3 | 128));
        for (int i4 = (i3 - 1) * 8; i4 >= 0; i4 -= 8) {
            byteArrayOutputStream.write((byte) (i >> i4));
        }
    }
}
