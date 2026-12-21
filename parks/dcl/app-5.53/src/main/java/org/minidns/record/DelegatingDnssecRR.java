package org.minidns.record;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import org.minidns.constants.DnssecConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class DelegatingDnssecRR extends Data {
    public final DnssecConstants.SignatureAlgorithm algorithm;
    public final byte algorithmByte;
    protected final byte[] digest;
    public final DnssecConstants.DigestAlgorithm digestType;
    public final byte digestTypeByte;
    public final int keyTag;

    protected static SharedData parseSharedData(DataInputStream dataInputStream, int i) throws IOException {
        int unsignedShort = dataInputStream.readUnsignedShort();
        byte b = dataInputStream.readByte();
        byte b2 = dataInputStream.readByte();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        if (dataInputStream.read(bArr) != i2) {
            throw new IOException();
        }
        return new SharedData(unsignedShort, b, b2, bArr);
    }

    protected static final class SharedData {
        protected final byte algorithm;
        protected final byte[] digest;
        protected final byte digestType;
        protected final int keyTag;

        private SharedData(int i, byte b, byte b2, byte[] bArr) {
            this.keyTag = i;
            this.algorithm = b;
            this.digestType = b2;
            this.digest = bArr;
        }
    }

    protected DelegatingDnssecRR(int i, DnssecConstants.SignatureAlgorithm signatureAlgorithm, byte b, DnssecConstants.DigestAlgorithm digestAlgorithm, byte b2, byte[] bArr) {
        this.keyTag = i;
        this.algorithmByte = b;
        this.algorithm = signatureAlgorithm == null ? DnssecConstants.SignatureAlgorithm.forByte(b) : signatureAlgorithm;
        this.digestTypeByte = b2;
        this.digestType = digestAlgorithm == null ? DnssecConstants.DigestAlgorithm.forByte(b2) : digestAlgorithm;
        this.digest = bArr;
    }

    protected DelegatingDnssecRR(int i, byte b, byte b2, byte[] bArr) {
        this(i, null, b, null, b2, bArr);
    }

    @Override // org.minidns.record.Data
    public void serialize(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.keyTag);
        dataOutputStream.writeByte(this.algorithmByte);
        dataOutputStream.writeByte(this.digestTypeByte);
        dataOutputStream.write(this.digest);
    }

    public String toString() {
        return this.keyTag + ' ' + this.algorithm + ' ' + this.digestType + ' ' + new BigInteger(1, this.digest).toString(16).toUpperCase();
    }

    public boolean digestEquals(byte[] bArr) {
        return Arrays.equals(this.digest, bArr);
    }
}
