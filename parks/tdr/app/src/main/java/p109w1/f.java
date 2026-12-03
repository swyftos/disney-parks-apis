package p109w1;

import N0.v;
import java.io.IOException;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f20961a = new v(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20962b;

    private long a(InterfaceC1162q interfaceC1162q) throws IOException {
        int i5 = 0;
        interfaceC1162q.o(this.f20961a.e(), 0, 1);
        int i6 = this.f20961a.e()[0] & 255;
        if (i6 == 0) {
            return Long.MIN_VALUE;
        }
        int i7 = 128;
        int i8 = 0;
        while ((i6 & i7) == 0) {
            i7 >>= 1;
            i8++;
        }
        int i9 = i6 & (~i7);
        interfaceC1162q.o(this.f20961a.e(), 1, i8);
        while (i5 < i8) {
            i5++;
            i9 = (this.f20961a.e()[i5] & 255) + (i9 << 8);
        }
        this.f20962b += i8 + 1;
        return i9;
    }

    public boolean b(InterfaceC1162q interfaceC1162q) throws IOException {
        long jB = interfaceC1162q.b();
        long j5 = 1024;
        if (jB != -1 && jB <= 1024) {
            j5 = jB;
        }
        int i5 = (int) j5;
        interfaceC1162q.o(this.f20961a.e(), 0, 4);
        long J4 = this.f20961a.J();
        this.f20962b = 4;
        while (J4 != 440786851) {
            int i6 = this.f20962b + 1;
            this.f20962b = i6;
            if (i6 == i5) {
                return false;
            }
            interfaceC1162q.o(this.f20961a.e(), 0, 1);
            J4 = ((J4 << 8) & (-256)) | ((long) (this.f20961a.e()[0] & 255));
        }
        long jA = a(interfaceC1162q);
        long j6 = this.f20962b;
        if (jA != Long.MIN_VALUE && (jB == -1 || j6 + jA < jB)) {
            while (true) {
                int i7 = this.f20962b;
                long j7 = j6 + jA;
                if (i7 < j7) {
                    if (a(interfaceC1162q) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jA2 = a(interfaceC1162q);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        return false;
                    }
                    if (jA2 != 0) {
                        int i8 = (int) jA2;
                        interfaceC1162q.k(i8);
                        this.f20962b += i8;
                    }
                } else if (i7 == j7) {
                    return true;
                }
            }
        }
        return false;
    }
}
