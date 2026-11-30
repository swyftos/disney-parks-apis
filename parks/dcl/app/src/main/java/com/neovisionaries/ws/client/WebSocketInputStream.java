package com.neovisionaries.ws.client;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import org.bouncycastle.bcpg.sig.RevocationKeyTags;
import org.bouncycastle.bcpg.sig.RevocationReasonTags;
import org.bouncycastle.math.ec.Tnaf;

/* JADX INFO: loaded from: classes6.dex */
class WebSocketInputStream extends FilterInputStream {
    public WebSocketInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public String readLine() throws IOException {
        return Misc.readLine(this, "UTF-8");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    public WebSocketFrame readFrame() throws WebSocketException, IOException {
        int i;
        byte b;
        byte[] bArr;
        byte[] bArr2 = new byte[8];
        try {
            readBytes(bArr2, 2);
            byte b2 = bArr2[0];
            boolean z = (b2 & 128) != 0;
            boolean z2 = (b2 & RevocationKeyTags.CLASS_SENSITIVE) != 0;
            boolean z3 = (b2 & RevocationReasonTags.USER_NO_LONGER_VALID) != 0;
            boolean z4 = (b2 & Tnaf.POW_2_WIDTH) != 0;
            int i2 = b2 & 15;
            byte b3 = bArr2[1];
            boolean z5 = (b3 & 128) != 0;
            long j = b3 & 127;
            if (j != 126) {
                if (j == 127) {
                    readBytes(bArr2, 8);
                    byte b4 = bArr2[0];
                    if ((b4 & 128) != 0) {
                        throw new WebSocketException(WebSocketError.INVALID_PAYLOAD_LENGTH, "The payload length of a frame is invalid.");
                    }
                    i = ((bArr2[6] & UByte.MAX_VALUE) << 8) | ((bArr2[2] & UByte.MAX_VALUE) << 40) | ((b4 & UByte.MAX_VALUE) << 56) | ((bArr2[1] & UByte.MAX_VALUE) << 48) | ((bArr2[3] & UByte.MAX_VALUE) << 32) | ((bArr2[4] & UByte.MAX_VALUE) << 24) | ((bArr2[5] & UByte.MAX_VALUE) << 16);
                    b = bArr2[7];
                }
                if (z5) {
                    bArr = new byte[4];
                    readBytes(bArr, 4);
                } else {
                    bArr = null;
                }
                if (2147483647L >= j) {
                    skipQuietly(j);
                    throw new WebSocketException(WebSocketError.TOO_LONG_PAYLOAD, "The payload length of a frame exceeds the maximum array size in Java.");
                }
                return new WebSocketFrame().setFin(z).setRsv1(z2).setRsv2(z3).setRsv3(z4).setOpcode(i2).setMask(z5).setPayload(readPayload(j, z5, bArr));
            }
            readBytes(bArr2, 2);
            i = (bArr2[0] & UByte.MAX_VALUE) << 8;
            b = bArr2[1];
            j = i | (b & UByte.MAX_VALUE);
            if (z5) {
                bArr = new byte[4];
                readBytes(bArr, 4);
            } else {
                bArr = null;
            }
            if (2147483647L >= j) {
                skipQuietly(j);
                throw new WebSocketException(WebSocketError.TOO_LONG_PAYLOAD, "The payload length of a frame exceeds the maximum array size in Java.");
            }
            return new WebSocketFrame().setFin(z).setRsv1(z2).setRsv2(z3).setRsv3(z4).setOpcode(i2).setMask(z5).setPayload(readPayload(j, z5, bArr));
        } catch (InsufficientDataException e) {
            if (e.getReadByteCount() == 0) {
                throw new NoMoreFrameException();
            }
            throw e;
        }
    }

    void readBytes(byte[] bArr, int i) throws WebSocketException, IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 <= 0) {
                throw new InsufficientDataException(i, i2);
            }
            i2 += i3;
        }
    }

    private void skipQuietly(long j) {
        try {
            skip(j);
        } catch (IOException unused) {
        }
    }

    private byte[] readPayload(long j, boolean z, byte[] bArr) throws WebSocketException, IOException {
        if (j == 0) {
            return null;
        }
        int i = (int) j;
        try {
            byte[] bArr2 = new byte[i];
            readBytes(bArr2, i);
            if (z) {
                WebSocketFrame.mask(bArr, bArr2);
            }
            return bArr2;
        } catch (OutOfMemoryError e) {
            skipQuietly(j);
            throw new WebSocketException(WebSocketError.INSUFFICIENT_MEMORY_FOR_PAYLOAD, "OutOfMemoryError occurred during a trial to allocate a memory area for a frame's payload: " + e.getMessage(), e);
        }
    }
}
