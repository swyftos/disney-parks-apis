package p124z1;

import N0.C0574a;
import N0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import p023e1.C1163s;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: OggPageHeader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f21833j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f21834k = new v(255);

    f() {
    }

    public boolean a(InterfaceC1162q interfaceC1162q, boolean z4) throws IOException {
        b();
        this.f21834k.Q(27);
        if (!C1163s.b(interfaceC1162q, this.f21834k.e(), 0, 27, z4) || this.f21834k.J() != 1332176723) {
            return false;
        }
        int iH = this.f21834k.H();
        this.f21824a = iH;
        if (iH != 0) {
            if (z4) {
                return false;
            }
            throw ParserException.c("unsupported bit stream revision");
        }
        this.f21825b = this.f21834k.H();
        this.f21826c = this.f21834k.v();
        this.f21827d = this.f21834k.x();
        this.f21828e = this.f21834k.x();
        this.f21829f = this.f21834k.x();
        int iH2 = this.f21834k.H();
        this.f21830g = iH2;
        this.f21831h = iH2 + 27;
        this.f21834k.Q(iH2);
        if (!C1163s.b(interfaceC1162q, this.f21834k.e(), 0, this.f21830g, z4)) {
            return false;
        }
        for (int i5 = 0; i5 < this.f21830g; i5++) {
            this.f21833j[i5] = this.f21834k.H();
            this.f21832i += this.f21833j[i5];
        }
        return true;
    }

    public void b() {
        this.f21824a = 0;
        this.f21825b = 0;
        this.f21826c = 0L;
        this.f21827d = 0L;
        this.f21828e = 0L;
        this.f21829f = 0L;
        this.f21830g = 0;
        this.f21831h = 0;
        this.f21832i = 0;
    }

    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return d(interfaceC1162q, -1L);
    }

    public boolean d(InterfaceC1162q interfaceC1162q, long j5) throws IOException {
        C0574a.a(interfaceC1162q.getPosition() == interfaceC1162q.j());
        this.f21834k.Q(4);
        while (true) {
            if ((j5 != -1 && interfaceC1162q.getPosition() + 4 >= j5) || !C1163s.b(interfaceC1162q, this.f21834k.e(), 0, 4, true)) {
                break;
            }
            this.f21834k.U(0);
            if (this.f21834k.J() == 1332176723) {
                interfaceC1162q.g();
                return true;
            }
            interfaceC1162q.m(1);
        }
        do {
            if (j5 != -1 && interfaceC1162q.getPosition() >= j5) {
                break;
            }
        } while (interfaceC1162q.a(1) != -1);
        return false;
    }
}
