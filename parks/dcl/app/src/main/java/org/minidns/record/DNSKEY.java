package org.minidns.record;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import okhttp3.internal.ws.WebSocketProtocol;
import org.minidns.constants.DnssecConstants;
import org.minidns.util.Base64;

/* JADX INFO: loaded from: classes3.dex */
public class DNSKEY extends Data {
    public final DnssecConstants.SignatureAlgorithm algorithm;
    public final byte algorithmByte;
    public final short flags;
    private final byte[] key;
    private transient Integer keyTag;
    public final byte protocol;

    public static DNSKEY parse(DataInputStream dataInputStream, int i) throws IOException {
        short s = dataInputStream.readShort();
        byte b = dataInputStream.readByte();
        byte b2 = dataInputStream.readByte();
        byte[] bArr = new byte[i - 4];
        dataInputStream.readFully(bArr);
        return new DNSKEY(s, b, b2, bArr);
    }

    private DNSKEY(short s, byte b, DnssecConstants.SignatureAlgorithm signatureAlgorithm, byte b2, byte[] bArr) {
        this.flags = s;
        this.protocol = b;
        this.algorithmByte = b2;
        this.algorithm = signatureAlgorithm == null ? DnssecConstants.SignatureAlgorithm.forByte(b2) : signatureAlgorithm;
        this.key = bArr;
    }

    public DNSKEY(short s, byte b, byte b2, byte[] bArr) {
        this(s, b, DnssecConstants.SignatureAlgorithm.forByte(b2), b2, bArr);
    }

    public int getKeyTag() {
        if (this.keyTag == null) {
            byte[] byteArray = toByteArray();
            long j = 0;
            for (int i = 0; i < byteArray.length; i++) {
                j += (i & 1) > 0 ? ((long) byteArray[i]) & 255 : (((long) byteArray[i]) & 255) << 8;
            }
            this.keyTag = Integer.valueOf((int) ((j + ((j >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX)) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        }
        return this.keyTag.intValue();
    }

    @Override // org.minidns.record.Data
    public void serialize(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.flags);
        dataOutputStream.writeByte(this.protocol);
        dataOutputStream.writeByte(this.algorithmByte);
        dataOutputStream.write(this.key);
    }

    public String toString() {
        return ((int) this.flags) + SafeJsonPrimitive.NULL_CHAR + ((int) this.protocol) + SafeJsonPrimitive.NULL_CHAR + this.algorithm + SafeJsonPrimitive.NULL_CHAR + Base64.encodeToString(this.key);
    }

    public int getKeyLength() {
        return this.key.length;
    }

    public byte[] getKey() {
        return (byte[]) this.key.clone();
    }

    public DataInputStream getKeyAsDataInputStream() {
        return new DataInputStream(new ByteArrayInputStream(this.key));
    }

    public boolean keyEquals(byte[] bArr) {
        return Arrays.equals(this.key, bArr);
    }
}
