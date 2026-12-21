package p315y1;

import M0.C1466a;
import M0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import p042d1.C3283s;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: OggPageHeader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f60845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f60846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f60847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f60848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f60849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f60850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f60851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f60852j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f60853k = new v(255);

    f() {
    }

    public boolean a(InterfaceC3282q interfaceC3282q, boolean z10) throws IOException {
        b();
        this.f60853k.Q(27);
        if (!C3283s.b(interfaceC3282q, this.f60853k.e(), 0, 27, z10) || this.f60853k.J() != 1332176723) {
            return false;
        }
        int iH = this.f60853k.H();
        this.f60843a = iH;
        if (iH != 0) {
            if (z10) {
                return false;
            }
            throw ParserException.c("unsupported bit stream revision");
        }
        this.f60844b = this.f60853k.H();
        this.f60845c = this.f60853k.v();
        this.f60846d = this.f60853k.x();
        this.f60847e = this.f60853k.x();
        this.f60848f = this.f60853k.x();
        int iH2 = this.f60853k.H();
        this.f60849g = iH2;
        this.f60850h = iH2 + 27;
        this.f60853k.Q(iH2);
        if (!C3283s.b(interfaceC3282q, this.f60853k.e(), 0, this.f60849g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f60849g; i10++) {
            this.f60852j[i10] = this.f60853k.H();
            this.f60851i += this.f60852j[i10];
        }
        return true;
    }

    public void b() {
        this.f60843a = 0;
        this.f60844b = 0;
        this.f60845c = 0L;
        this.f60846d = 0L;
        this.f60847e = 0L;
        this.f60848f = 0L;
        this.f60849g = 0;
        this.f60850h = 0;
        this.f60851i = 0;
    }

    public boolean c(InterfaceC3282q interfaceC3282q) throws IOException {
        return d(interfaceC3282q, -1L);
    }

    public boolean d(InterfaceC3282q interfaceC3282q, long j10) throws IOException {
        C1466a.a(interfaceC3282q.getPosition() == interfaceC3282q.j());
        this.f60853k.Q(4);
        while (true) {
            if ((j10 != -1 && interfaceC3282q.getPosition() + 4 >= j10) || !C3283s.b(interfaceC3282q, this.f60853k.e(), 0, 4, true)) {
                break;
            }
            this.f60853k.U(0);
            if (this.f60853k.J() == 1332176723) {
                interfaceC3282q.f();
                return true;
            }
            interfaceC3282q.m(1);
        }
        do {
            if (j10 != -1 && interfaceC3282q.getPosition() >= j10) {
                break;
            }
        } while (interfaceC3282q.a(1) != -1);
        return false;
    }
}
