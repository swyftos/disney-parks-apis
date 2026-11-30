package com.venuenext.vncoredata.data;

import android.annotation.SuppressLint;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class HybiParser {
    private static final int BYTE = 255;
    private static final int FIN = 128;
    private static final int LENGTH = 127;
    private static final int MASK = 128;
    private static final int MODE_BINARY = 2;
    private static final int MODE_TEXT = 1;
    private static final int OPCODE = 15;
    private static final int OP_BINARY = 2;
    private static final int OP_CLOSE = 8;
    private static final int OP_CONTINUATION = 0;
    private static final int OP_PING = 9;
    private static final int OP_PONG = 10;
    private static final int OP_TEXT = 1;
    private static final int RSV1 = 64;
    private static final int RSV2 = 32;
    private static final int RSV3 = 16;
    private static final String TAG = "HybiParser";
    private Client mClient;
    private boolean mFinal;
    private int mLength;
    private int mLengthSize;
    private boolean mMasked;
    private int mMode;
    private int mOpcode;
    private int mStage;
    private static final List<Integer> OPCODES = Arrays.asList(0, 1, 2, 8, 9, 10);
    private static final List<Integer> FRAGMENTED_OPCODES = Arrays.asList(0, 1, 2);
    private boolean mMasking = true;
    private byte[] mMask = new byte[0];
    private byte[] mPayload = new byte[0];
    private boolean mClosed = false;
    private ByteArrayOutputStream mBuffer = new ByteArrayOutputStream();

    public interface Client {
        void onDisconnect(int i, String str);

        void onMessage(String str);

        void onMessage(byte[] bArr);

        void onPong(String str);

        void sendFrame(byte[] bArr);
    }

    public static class HappyDataInputStream extends DataInputStream {
        public HappyDataInputStream(InputStream inputStream) {
            super(inputStream);
        }

        public byte[] readBytes(int i) throws IOException {
            byte[] bArr = new byte[i];
            readFully(bArr);
            return bArr;
        }
    }

    public static class ProtocolError extends IOException {
        private static final long serialVersionUID = 1;

        public ProtocolError(String str) {
            super(str);
        }
    }

    public HybiParser(Client client) {
        this.mClient = client;
    }

    private static long byteArrayToLong(byte[] bArr, int i, int i2) {
        if (bArr.length < i2) {
            throw new IllegalArgumentException("length must be less than or equal to b.length");
        }
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += (long) ((bArr[i3 + i] & 255) << (((i2 - 1) - i3) * 8));
        }
        return j;
    }

    private byte[] decode(String str) {
        try {
            return str.getBytes(Constants.UTF_8);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private void emitFrame() throws IOException {
        int i = 0;
        byte[] bArrMask = mask(this.mPayload, this.mMask, 0);
        int i2 = this.mOpcode;
        if (i2 == 0) {
            if (this.mMode == 0) {
                throw new ProtocolError("Mode was not set.");
            }
            this.mBuffer.write(bArrMask);
            if (this.mFinal) {
                byte[] byteArray = this.mBuffer.toByteArray();
                if (this.mMode == 1) {
                    this.mClient.onMessage(encode(byteArray));
                } else {
                    this.mClient.onMessage(byteArray);
                }
                reset();
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (this.mFinal) {
                this.mClient.onMessage(encode(bArrMask));
                return;
            } else {
                this.mMode = 1;
                this.mBuffer.write(bArrMask);
                return;
            }
        }
        if (i2 == 2) {
            if (this.mFinal) {
                this.mClient.onMessage(bArrMask);
                return;
            } else {
                this.mMode = 2;
                this.mBuffer.write(bArrMask);
                return;
            }
        }
        if (i2 == 8) {
            if (bArrMask.length >= 2) {
                i = bArrMask[1] + (bArrMask[0] * UByte.MIN_VALUE);
            }
            String strEncode = bArrMask.length > 2 ? encode(slice(bArrMask, 2)) : null;
            VenueNextLog.d(this, "Got close op! " + i + Constants.SINGLE_SPACE + strEncode);
            this.mClient.onDisconnect(i, strEncode);
            return;
        }
        if (i2 == 9) {
            if (bArrMask.length > 125) {
                throw new ProtocolError("Ping payload too large");
            }
            VenueNextLog.d(this, "Sending pong!!");
            this.mClient.sendFrame(frame(bArrMask, 10, -1));
            return;
        }
        if (i2 == 10) {
            String strEncode2 = encode(bArrMask);
            VenueNextLog.d(this, "Got pong! " + strEncode2);
            this.mClient.onPong(strEncode2);
        }
    }

    private String encode(byte[] bArr) {
        try {
            return new String(bArr, Constants.UTF_8);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private int getInteger(byte[] bArr) throws ProtocolError {
        long jByteArrayToLong = byteArrayToLong(bArr, 0, bArr.length);
        if (jByteArrayToLong >= 0 && jByteArrayToLong <= 2147483647L) {
            return (int) jByteArrayToLong;
        }
        throw new ProtocolError("Bad integer: " + jByteArrayToLong);
    }

    private static byte[] mask(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length == 0) {
            return bArr;
        }
        for (int i2 = 0; i2 < bArr.length - i; i2++) {
            int i3 = i + i2;
            bArr[i3] = (byte) (bArr[i3] ^ bArr2[i2 % 4]);
        }
        return bArr;
    }

    private void parseExtendedLength(byte[] bArr) throws ProtocolError {
        this.mLength = getInteger(bArr);
        this.mStage = this.mMasked ? 3 : 4;
    }

    private void parseLength(byte b) {
        boolean z = (b & ByteCompanionObject.MIN_VALUE) == 128;
        this.mMasked = z;
        int i = b & ByteCompanionObject.MAX_VALUE;
        this.mLength = i;
        if (i >= 0 && i <= 125) {
            this.mStage = z ? 3 : 4;
        } else {
            this.mLengthSize = i == 126 ? 2 : 8;
            this.mStage = 2;
        }
    }

    private void parseOpcode(byte b) throws ProtocolError {
        boolean z = (b & 64) == 64;
        boolean z2 = (b & 32) == 32;
        boolean z3 = (b & 16) == 16;
        if (z || z2 || z3) {
            throw new ProtocolError("RSV not zero");
        }
        this.mFinal = (b & ByteCompanionObject.MIN_VALUE) == 128;
        int i = b & 15;
        this.mOpcode = i;
        this.mMask = new byte[0];
        this.mPayload = new byte[0];
        if (!OPCODES.contains(Integer.valueOf(i))) {
            throw new ProtocolError("Bad opcode");
        }
        if (!FRAGMENTED_OPCODES.contains(Integer.valueOf(this.mOpcode)) && !this.mFinal) {
            throw new ProtocolError("Expected non-final packet");
        }
        this.mStage = 1;
    }

    private void reset() {
        this.mMode = 0;
        this.mBuffer.reset();
    }

    @SuppressLint({"NewApi"})
    private byte[] slice(byte[] bArr, int i) {
        return Arrays.copyOfRange(bArr, i, bArr.length);
    }

    public void close(int i, String str) {
        if (this.mClosed) {
            return;
        }
        this.mClient.sendFrame(frame(str, 8, i));
        this.mClosed = true;
    }

    public byte[] frame(String str) {
        return frame(str, 1, -1);
    }

    public void ping(String str) {
        this.mClient.sendFrame(frame(str, 9, -1));
    }

    public void start(HappyDataInputStream happyDataInputStream) throws Exception {
        while (happyDataInputStream.available() != -1) {
            int i = this.mStage;
            if (i == 0) {
                parseOpcode(happyDataInputStream.readByte());
            } else if (i == 1) {
                parseLength(happyDataInputStream.readByte());
            } else if (i == 2) {
                parseExtendedLength(happyDataInputStream.readBytes(this.mLengthSize));
            } else if (i == 3) {
                this.mMask = happyDataInputStream.readBytes(4);
                this.mStage = 4;
            } else if (i == 4) {
                this.mPayload = happyDataInputStream.readBytes(this.mLength);
                emitFrame();
                this.mStage = 0;
            }
        }
        this.mClient.onDisconnect(0, "EOF");
    }

    public byte[] frame(byte[] bArr) {
        return frame(bArr, 2, -1);
    }

    private byte[] frame(byte[] bArr, int i, int i2) {
        return frame((Object) bArr, i, i2);
    }

    private byte[] frame(String str, int i, int i2) {
        return frame((Object) str, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x012e  */
    /* JADX WARN: Code duplicated, block: B:39:0x014c  */
    private byte[] frame(Object obj, int i, int i2) {
        int i3;
        int i4;
        char c;
        if (this.mClosed) {
            return null;
        }
        VenueNextLog.d(this, "Creating frame for: " + obj + " op: " + i + " err: " + i2);
        byte[] bArrDecode = obj instanceof String ? decode((String) obj) : (byte[]) obj;
        int i5 = i2 > 0 ? 2 : 0;
        int length = bArrDecode.length + i5;
        if (length <= 125) {
            i3 = 2;
        } else {
            i3 = length <= 65535 ? 4 : 10;
        }
        boolean z = this.mMasking;
        int i6 = (z ? 4 : 0) + i3;
        int i7 = z ? n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER : 0;
        byte[] bArr = new byte[length + i6];
        bArr[0] = (byte) (((byte) i) | ByteCompanionObject.MIN_VALUE);
        if (length <= 125) {
            bArr[1] = (byte) (length | i7);
        } else {
            if (length <= 65535) {
                bArr[1] = (byte) (i7 | n36.LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER);
                bArr[2] = (byte) Math.floor(length / n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
                bArr[3] = (byte) (length & 255);
            } else {
                bArr[1] = (byte) (i7 | 127);
                double d = length;
                i4 = 4;
                c = 2;
                bArr[2] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 56.0d))) & 255);
                bArr[3] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 48.0d))) & 255);
                bArr[4] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 40.0d))) & 255);
                bArr[5] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 32.0d))) & 255);
                bArr[6] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 24.0d))) & 255);
                bArr[7] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 16.0d))) & 255);
                bArr[8] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 8.0d))) & 255);
                bArr[9] = (byte) (length & 255);
            }
            if (i2 > 0) {
                bArr[i6] = (byte) (((int) Math.floor(i2 / n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER)) & 255);
                bArr[i6 + 1] = (byte) (i2 & 255);
            }
            System.arraycopy(bArrDecode, 0, bArr, i5 + i6, bArrDecode.length);
            if (this.mMasking) {
                SecureRandom secureRandom = new SecureRandom();
                byte bFloor = (byte) Math.floor(secureRandom.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
                byte bFloor2 = (byte) Math.floor(secureRandom.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
                byte bFloor3 = (byte) Math.floor(secureRandom.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
                byte bFloor4 = (byte) Math.floor(secureRandom.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
                int i8 = i4;
                byte[] bArr2 = new byte[i8];
                bArr2[0] = bFloor;
                bArr2[1] = bFloor2;
                bArr2[c] = bFloor3;
                bArr2[3] = bFloor4;
                System.arraycopy(bArr2, 0, bArr, i3, i8);
                mask(bArr, bArr2, i6);
            }
            return bArr;
        }
        c = 2;
        i4 = 4;
        if (i2 > 0) {
            bArr[i6] = (byte) (((int) Math.floor(i2 / n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER)) & 255);
            bArr[i6 + 1] = (byte) (i2 & 255);
        }
        System.arraycopy(bArrDecode, 0, bArr, i5 + i6, bArrDecode.length);
        if (this.mMasking) {
            SecureRandom secureRandom2 = new SecureRandom();
            byte bFloor5 = (byte) Math.floor(secureRandom2.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
            byte bFloor6 = (byte) Math.floor(secureRandom2.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
            byte bFloor7 = (byte) Math.floor(secureRandom2.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
            byte bFloor8 = (byte) Math.floor(secureRandom2.nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
            int i9 = i4;
            byte[] bArr3 = new byte[i9];
            bArr3[0] = bFloor5;
            bArr3[1] = bFloor6;
            bArr3[c] = bFloor7;
            bArr3[3] = bFloor8;
            System.arraycopy(bArr3, 0, bArr, i3, i9);
            mask(bArr, bArr3, i6);
        }
        return bArr;
    }
}
