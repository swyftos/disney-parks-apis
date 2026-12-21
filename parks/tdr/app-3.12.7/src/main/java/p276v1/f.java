package p276v1;

import M0.v;
import java.io.IOException;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f57191a = new v(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57192b;

    private long a(InterfaceC3282q interfaceC3282q) throws IOException {
        int i10 = 0;
        interfaceC3282q.o(this.f57191a.e(), 0, 1);
        int i11 = this.f57191a.e()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        interfaceC3282q.o(this.f57191a.e(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f57191a.e()[i10] & 255) + (i14 << 8);
        }
        this.f57192b += i13 + 1;
        return i14;
    }

    public boolean b(InterfaceC3282q interfaceC3282q) throws IOException {
        long jB = interfaceC3282q.b();
        long j10 = 1024;
        if (jB != -1 && jB <= 1024) {
            j10 = jB;
        }
        int i10 = (int) j10;
        interfaceC3282q.o(this.f57191a.e(), 0, 4);
        long J10 = this.f57191a.J();
        this.f57192b = 4;
        while (J10 != 440786851) {
            int i11 = this.f57192b + 1;
            this.f57192b = i11;
            if (i11 == i10) {
                return false;
            }
            interfaceC3282q.o(this.f57191a.e(), 0, 1);
            J10 = ((J10 << 8) & (-256)) | ((long) (this.f57191a.e()[0] & 255));
        }
        long jA = a(interfaceC3282q);
        long j11 = this.f57192b;
        if (jA != Long.MIN_VALUE && (jB == -1 || j11 + jA < jB)) {
            while (true) {
                int i12 = this.f57192b;
                long j12 = j11 + jA;
                if (i12 < j12) {
                    if (a(interfaceC3282q) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jA2 = a(interfaceC3282q);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        return false;
                    }
                    if (jA2 != 0) {
                        int i13 = (int) jA2;
                        interfaceC3282q.k(i13);
                        this.f57192b += i13;
                    }
                } else if (i12 == j12) {
                    return true;
                }
            }
        }
        return false;
    }
}
