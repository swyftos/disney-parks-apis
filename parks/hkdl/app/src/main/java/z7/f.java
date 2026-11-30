package z7;

import com.google.common.base.p;
import e7.r;
import e7.t;
import java.io.IOException;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    private final e0 k = new e0(255);

    f() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public boolean a(r rVar, boolean z) throws w, IOException {
        b();
        this.k.b0(27);
        if (!t.c(rVar, this.k.f(), 0, 27, z) || this.k.S() != 1332176723) {
            return false;
        }
        int iQ = this.k.Q();
        this.a = iQ;
        if (iQ != 0) {
            if (z) {
                return false;
            }
            throw w.e("unsupported bit stream revision");
        }
        this.b = this.k.Q();
        this.c = this.k.E();
        this.d = this.k.G();
        this.e = this.k.G();
        this.f = this.k.G();
        int iQ2 = this.k.Q();
        this.g = iQ2;
        this.h = iQ2 + 27;
        this.k.b0(iQ2);
        if (!t.c(rVar, this.k.f(), 0, this.g, z)) {
            return false;
        }
        for (int i = 0; i < this.g; i++) {
            this.j[i] = this.k.Q();
            this.i += this.j[i];
        }
        return true;
    }

    public void b() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean c(r rVar) throws IOException {
        return d(rVar, -1L);
    }

    public boolean d(r rVar, long j) throws IOException {
        p.d(rVar.getPosition() == rVar.l());
        this.k.b0(4);
        while (true) {
            if ((j != -1 && rVar.getPosition() + 4 >= j) || !t.c(rVar, this.k.f(), 0, 4, true)) {
                break;
            }
            this.k.f0(0);
            if (this.k.S() == 1332176723) {
                rVar.i();
                return true;
            }
            rVar.o(1);
        }
        do {
            if (j != -1 && rVar.getPosition() >= j) {
                break;
            }
        } while (rVar.a(1) != -1);
        return false;
    }
}
