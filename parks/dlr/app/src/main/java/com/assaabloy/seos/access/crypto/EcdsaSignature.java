package com.assaabloy.seos.access.crypto;

import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Arrays;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class EcdsaSignature {
    private static final int COORDINATE_LENGTH = 32;
    private final BigInteger r;
    private final BigInteger s;

    EcdsaSignature(BigInteger bigInteger, BigInteger bigInteger2) {
        this.r = bigInteger;
        this.s = bigInteger2;
    }

    public static EcdsaSignature decodeAsn1(byte[] bArr) throws Throwable {
        InputStream inputStream = null;
        try {
            try {
                InputStream aSN1InputStream = new ASN1InputStream(bArr);
                try {
                    ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(aSN1InputStream.readObject());
                    EcdsaSignature ecdsaSignature = new EcdsaSignature(ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0)).getValue(), ASN1Integer.getInstance(aSN1Sequence.getObjectAt(1)).getValue());
                    try {
                        aSN1InputStream.close();
                    } catch (IOException unused) {
                    }
                    return ecdsaSignature;
                } catch (IOException e) {
                    e = e;
                    inputStream = aSN1InputStream;
                    throw new SeosException("Failed to decode ECDSA ASN.1", e);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = aSN1InputStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static EcdsaSignature decodeRaw(byte[] bArr) {
        return new EcdsaSignature(new BigInteger(1, Arrays.copyOf(bArr, COORDINATE_LENGTH)), new BigInteger(1, Arrays.copyOfRange(bArr, COORDINATE_LENGTH, bArr.length)));
    }

    public byte[] encodeAsn1() {
        try {
            ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
            aSN1EncodableVector.add(new ASN1Integer(this.r));
            aSN1EncodableVector.add(new ASN1Integer(this.s));
            return new DERSequence(aSN1EncodableVector).getEncoded();
        } catch (IOException e) {
            throw new SeosException("Failed to encode ECDSA ASN.1", e);
        }
    }

    public byte[] encodeRaw() {
        return new FluentOutputStream().write(BigIntegers.asUnsignedByteArray(COORDINATE_LENGTH, this.r)).write(BigIntegers.asUnsignedByteArray(COORDINATE_LENGTH, this.s)).toByteArray();
    }

    public BigInteger getR() {
        return this.r;
    }

    public BigInteger getS() {
        return this.s;
    }
}
