package T0;

import N0.C0574a;
import N0.G;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import p023e1.H;

/* JADX INFO: compiled from: OggOpusAudioPacketizer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f4228d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f4229e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f4230a = AudioProcessor.f9845a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4232c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4231b = 2;

    private ByteBuffer b(ByteBuffer byteBuffer, byte[] bArr) {
        int i5;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i6 = iLimit - iPosition;
        int i7 = (i6 + 255) / 255;
        int length = i7 + 27 + i6;
        if (this.f4231b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f4228d.length;
            length += f4229e.length + length2;
            i5 = length2;
        } else {
            i5 = 0;
        }
        ByteBuffer byteBufferC = c(length);
        if (this.f4231b == 2) {
            if (bArr != null) {
                e(byteBufferC, bArr);
            } else {
                byteBufferC.put(f4228d);
            }
            byteBufferC.put(f4229e);
        }
        int iJ = this.f4232c + H.j(byteBuffer);
        this.f4232c = iJ;
        f(byteBufferC, iJ, this.f4231b, i7, false);
        for (int i8 = 0; i8 < i7; i8++) {
            if (i6 >= 255) {
                byteBufferC.put((byte) -1);
                i6 -= 255;
            } else {
                byteBufferC.put((byte) i6);
                i6 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferC.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferC.flip();
        if (this.f4231b == 2) {
            byte[] bArrArray = byteBufferC.array();
            int iArrayOffset = byteBufferC.arrayOffset() + i5;
            byte[] bArr2 = f4229e;
            byteBufferC.putInt(i5 + bArr2.length + 22, G.w(bArrArray, iArrayOffset + bArr2.length, byteBufferC.limit() - byteBufferC.position(), 0));
        } else {
            byteBufferC.putInt(22, G.w(byteBufferC.array(), byteBufferC.arrayOffset(), byteBufferC.limit() - byteBufferC.position(), 0));
        }
        this.f4231b++;
        return byteBufferC;
    }

    private ByteBuffer c(int i5) {
        if (this.f4230a.capacity() < i5) {
            this.f4230a = ByteBuffer.allocate(i5).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f4230a.clear();
        }
        return this.f4230a;
    }

    private void e(ByteBuffer byteBuffer, byte[] bArr) {
        f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(y5.i.a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, G.w(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void f(ByteBuffer byteBuffer, long j5, int i5, int i6, boolean z4) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z4 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j5);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i5);
        byteBuffer.putInt(0);
        byteBuffer.put(y5.i.a(i6));
    }

    public void a(DecoderInputBuffer decoderInputBuffer, List<byte[]> list) {
        C0574a.e(decoderInputBuffer.f9966d);
        if (decoderInputBuffer.f9966d.limit() - decoderInputBuffer.f9966d.position() == 0) {
            return;
        }
        this.f4230a = b(decoderInputBuffer.f9966d, (this.f4231b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        decoderInputBuffer.k();
        decoderInputBuffer.t(this.f4230a.remaining());
        decoderInputBuffer.f9966d.put(this.f4230a);
        decoderInputBuffer.u();
    }

    public void d() {
        this.f4230a = AudioProcessor.f9845a;
        this.f4232c = 0;
        this.f4231b = 2;
    }
}
