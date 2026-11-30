package h6;

import com.baidu.mapapi.UIMsg;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v0 {
    private static final byte[] d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    private static final byte[] e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    private ByteBuffer a = androidx.media3.common.audio.l.a;
    private int c = 0;
    private int b = 2;

    private ByteBuffer b(ByteBuffer byteBuffer, byte[] bArr) {
        int i;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = (i2 + 255) / 255;
        int length = i3 + 27 + i2;
        if (this.b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : d.length;
            length += e.length + length2;
            i = length2;
        } else {
            i = 0;
        }
        ByteBuffer byteBufferC = c(length);
        if (this.b == 2) {
            if (bArr != null) {
                e(byteBufferC, bArr);
            } else {
                byteBufferC.put(d);
            }
            byteBufferC.put(e);
        }
        int iJ = this.c + e7.l0.j(byteBuffer);
        this.c = iJ;
        f(byteBufferC, iJ, this.b, i3, false);
        for (int i4 = 0; i4 < i3; i4++) {
            if (i2 >= 255) {
                byteBufferC.put((byte) -1);
                i2 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
            } else {
                byteBufferC.put((byte) i2);
                i2 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferC.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferC.flip();
        if (this.b == 2) {
            byte[] bArrArray = byteBufferC.array();
            int iArrayOffset = byteBufferC.arrayOffset() + i;
            byte[] bArr2 = e;
            byteBufferC.putInt(i + bArr2.length + 22, z5.t0.w(bArrArray, iArrayOffset + bArr2.length, byteBufferC.limit() - byteBufferC.position(), 0));
        } else {
            byteBufferC.putInt(22, z5.t0.w(byteBufferC.array(), byteBufferC.arrayOffset(), byteBufferC.limit() - byteBufferC.position(), 0));
        }
        this.b++;
        return byteBufferC;
    }

    private ByteBuffer c(int i) {
        if (this.a.capacity() < i) {
            this.a = ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.a.clear();
        }
        return this.a;
    }

    private void e(ByteBuffer byteBuffer, byte[] bArr) {
        f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(com.google.common.primitives.k.a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, z5.t0.w(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void f(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(com.google.common.primitives.k.a(i2));
    }

    public void a(e6.f fVar, List<byte[]> list) {
        com.google.common.base.p.s(fVar.d);
        if (fVar.d.limit() - fVar.d.position() == 0) {
            return;
        }
        this.a = b(fVar.d, (this.b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        fVar.g();
        fVar.s(this.a.remaining());
        fVar.d.put(this.a);
        fVar.t();
    }

    public void d() {
        this.a = androidx.media3.common.audio.l.a;
        this.c = 0;
        this.b = 2;
    }
}
