package org.jxmpp.xml.splitter;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Utf8;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Utf8ByteXmppXmlSplitter extends OutputStream {
    private byte count;
    private byte expectedLength;
    private int writeBufferPos;
    private final XmppXmlSplitter xmppXmlSplitter;
    private final byte[] buffer = new byte[6];
    private char[] writeBuffer = new char[1024];

    public Utf8ByteXmppXmlSplitter(XmppXmlSplitter xmppXmlSplitter) {
        this.xmppXmlSplitter = xmppXmlSplitter;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write((byte) (i & 255));
    }

    public void write(byte b) throws IOException {
        process(b);
        afterInputProcessed();
    }

    public void write(ByteBuffer byteBuffer) throws IOException {
        ensureWriteBufferHasCapacityFor(byteBuffer.remaining());
        writeByteBufferInternal(byteBuffer);
        afterInputProcessed();
    }

    private void writeByteBufferInternal(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        if (byteBuffer.hasArray()) {
            writeInternal(byteBuffer.array(), byteBuffer.arrayOffset(), iRemaining);
        } else {
            int iPosition = byteBuffer.position();
            for (int i = 0; i < iRemaining; i++) {
                process(byteBuffer.get(iPosition + i));
            }
        }
        byteBuffer.flip();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        ensureWriteBufferHasCapacityFor(i2);
        writeInternal(bArr, i, i2);
        afterInputProcessed();
    }

    private void writeInternal(byte[] bArr, int i, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            process(bArr[i + i3]);
        }
    }

    private void process(byte b) throws IOException {
        int i;
        byte[] bArr = this.buffer;
        byte b2 = this.count;
        bArr[b2] = b;
        int i2 = 1;
        if (b2 == 0) {
            int i3 = bArr[0] & 255;
            if (i3 < 128) {
                this.expectedLength = (byte) 1;
            } else if (i3 < 224) {
                this.expectedLength = (byte) 2;
            } else if (i3 < 240) {
                this.expectedLength = (byte) 3;
            } else if (i3 < 248) {
                this.expectedLength = (byte) 4;
            } else {
                throw new IOException("Invalid first UTF-8 byte: " + i3);
            }
        }
        byte b3 = (byte) (b2 + 1);
        this.count = b3;
        byte b4 = this.expectedLength;
        if (b3 == b4) {
            if (b4 != 1) {
                if (b4 == 2) {
                    i = (bArr[0] & 31) << 6;
                } else if (b4 == 3) {
                    i = (bArr[0] & 15) << 12;
                } else if (b4 == 4) {
                    i = (bArr[0] & 6) << 18;
                } else {
                    throw new IllegalStateException();
                }
                while (true) {
                    byte b5 = this.expectedLength;
                    if (i2 >= b5) {
                        break;
                    }
                    i |= (this.buffer[i2] & Utf8.REPLACEMENT_BYTE) << (((b5 - 1) - i2) * 6);
                    i2++;
                }
            } else {
                i = bArr[0] & AbstractJsonLexerKt.TC_INVALID;
            }
            ensureWriteBufferHasCapacityFor(2);
            if (i < 65536) {
                appendToWriteBuffer((char) i);
            } else {
                appendToWriteBuffer((char) (((-6291456) & i) + 55296));
                appendToWriteBuffer((char) ((i & 1023) + Utf8.LOG_SURROGATE_HEADER));
            }
            this.count = (byte) 0;
        }
    }

    private void afterInputProcessed() throws IOException {
        this.xmppXmlSplitter.write(this.writeBuffer, 0, this.writeBufferPos);
        this.writeBufferPos = 0;
    }

    private void appendToWriteBuffer(char c) {
        char[] cArr = this.writeBuffer;
        int i = this.writeBufferPos;
        this.writeBufferPos = i + 1;
        cArr[i] = c;
    }

    private void ensureWriteBufferHasCapacityFor(int i) {
        int i2 = this.writeBufferPos;
        int i3 = i + i2;
        char[] cArr = this.writeBuffer;
        if (i3 <= cArr.length) {
            return;
        }
        char[] cArr2 = new char[i3];
        System.arraycopy(cArr, 0, cArr2, 0, i2);
        this.writeBuffer = cArr2;
    }
}
