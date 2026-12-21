package p315y1;

import M0.C1466a;
import M0.v;
import java.io.IOException;
import java.util.Arrays;
import p042d1.C3283s;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: OggPacket.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f60838a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f60839b = new v(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60840c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f60841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f60842e;

    e() {
    }

    private int a(int i10) {
        int i11;
        int i12 = 0;
        this.f60841d = 0;
        do {
            int i13 = this.f60841d;
            int i14 = i10 + i13;
            f fVar = this.f60838a;
            if (i14 >= fVar.f60849g) {
                break;
            }
            int[] iArr = fVar.f60852j;
            this.f60841d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public f b() {
        return this.f60838a;
    }

    public v c() {
        return this.f60839b;
    }

    public boolean d(InterfaceC3282q interfaceC3282q) throws IOException {
        int i10;
        C1466a.g(interfaceC3282q != null);
        if (this.f60842e) {
            this.f60842e = false;
            this.f60839b.Q(0);
        }
        while (!this.f60842e) {
            if (this.f60840c < 0) {
                if (!this.f60838a.c(interfaceC3282q) || !this.f60838a.a(interfaceC3282q, true)) {
                    return false;
                }
                f fVar = this.f60838a;
                int iA = fVar.f60850h;
                if ((fVar.f60844b & 1) == 1 && this.f60839b.g() == 0) {
                    iA += a(0);
                    i10 = this.f60841d;
                } else {
                    i10 = 0;
                }
                if (!C3283s.e(interfaceC3282q, iA)) {
                    return false;
                }
                this.f60840c = i10;
            }
            int iA2 = a(this.f60840c);
            int i11 = this.f60840c + this.f60841d;
            if (iA2 > 0) {
                v vVar = this.f60839b;
                vVar.c(vVar.g() + iA2);
                if (!C3283s.d(interfaceC3282q, this.f60839b.e(), this.f60839b.g(), iA2)) {
                    return false;
                }
                v vVar2 = this.f60839b;
                vVar2.T(vVar2.g() + iA2);
                this.f60842e = this.f60838a.f60852j[i11 + (-1)] != 255;
            }
            if (i11 == this.f60838a.f60849g) {
                i11 = -1;
            }
            this.f60840c = i11;
        }
        return true;
    }

    public void e() {
        this.f60838a.b();
        this.f60839b.Q(0);
        this.f60840c = -1;
        this.f60842e = false;
    }

    public void f() {
        if (this.f60839b.e().length == 65025) {
            return;
        }
        v vVar = this.f60839b;
        vVar.S(Arrays.copyOf(vVar.e(), Math.max(65025, this.f60839b.g())), this.f60839b.g());
    }
}
