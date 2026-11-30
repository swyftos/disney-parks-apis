package b8;

import h6.c0;
import j7.r;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
final class f {
    private final c0 a = new c0(8);
    private int b;

    private long a(r rVar) throws IOException {
        int i = 0;
        rVar.peekFully(this.a.f(), 0, 1);
        int i2 = this.a.f()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        rVar.peekFully(this.a.f(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.f()[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public boolean b(r rVar) throws IOException {
        long length = rVar.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i = (int) j;
        rVar.peekFully(this.a.f(), 0, 4);
        long jS = this.a.S();
        this.b = 4;
        while (jS != 440786851) {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == i) {
                return false;
            }
            rVar.peekFully(this.a.f(), 0, 1);
            jS = ((jS << 8) & (-256)) | ((long) (this.a.f()[0] & 255));
        }
        long jA = a(rVar);
        long j2 = this.b;
        if (jA != Long.MIN_VALUE && (length == -1 || j2 + jA < length)) {
            while (true) {
                int i3 = this.b;
                long j3 = j2 + jA;
                if (i3 < j3) {
                    if (a(rVar) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jA2 = a(rVar);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        return false;
                    }
                    if (jA2 != 0) {
                        int i4 = (int) jA2;
                        rVar.advancePeekPosition(i4);
                        this.b += i4;
                    }
                } else if (i3 == j3) {
                    return true;
                }
            }
        }
        return false;
    }
}
