package n6;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n0 extends f6.n {
    private int[] i;
    private int[] j;

    @Override // f6.n
    public f6.l.a e(f6.l.a aVar) throws f6.l.c {
        int[] iArr = this.i;
        if (iArr == null) {
            return f6.l.a.e;
        }
        if (!h6.q0.J0(aVar.c)) {
            throw new f6.l.c(aVar);
        }
        boolean z = aVar.b != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= aVar.b) {
                throw new f6.l.c("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new f6.l.a(aVar.a, iArr.length, aVar.c) : f6.l.a.e;
    }

    @Override // f6.n
    protected void f() {
        this.j = this.i;
    }

    @Override // f6.n
    protected void i() {
        this.j = null;
        this.i = null;
    }

    public void k(int[] iArr) {
        this.i = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    @Override // f6.l
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) com.google.common.base.s.s(this.j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferJ = j(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                int iQ = (h6.q0.Q(this.b.c) * i) + iPosition;
                int i2 = this.b.c;
                if (i2 == 2) {
                    byteBufferJ.putShort(byteBuffer.getShort(iQ));
                } else if (i2 == 3) {
                    byteBufferJ.put(byteBuffer.get(iQ));
                } else if (i2 == 4) {
                    byteBufferJ.putFloat(byteBuffer.getFloat(iQ));
                } else if (i2 == 21) {
                    h6.q0.g1(byteBufferJ, h6.q0.f0(byteBuffer, iQ));
                } else {
                    if (i2 != 22) {
                        if (i2 == 268435456) {
                            byteBufferJ.putShort(byteBuffer.getShort(iQ));
                        } else if (i2 == 1342177280) {
                            h6.q0.g1(byteBufferJ, h6.q0.f0(byteBuffer, iQ));
                        } else if (i2 != 1610612736) {
                            throw new IllegalStateException("Unexpected encoding: " + this.b.c);
                        }
                    }
                    byteBufferJ.putInt(byteBuffer.getInt(iQ));
                }
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferJ.flip();
    }
}
