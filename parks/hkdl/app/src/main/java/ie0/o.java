package ie0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class o extends c {
    o() {
    }

    @Override // ie0.c, ie0.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (hVar.i()) {
            char c = hVar.c();
            hVar.f++;
            c(c, sb);
            if (sb.length() % 3 == 0) {
                c.h(hVar, sb);
                if (j.n(hVar.d(), hVar.f, f()) != f()) {
                    hVar.o(0);
                    break;
                }
            }
        }
        g(hVar, sb);
    }

    @Override // ie0.c
    int c(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
        } else if (c == ' ') {
            sb.append((char) 3);
        } else if (c == '*') {
            sb.append((char) 1);
        } else if (c == '>') {
            sb.append((char) 2);
        } else if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
        } else if (c < 'A' || c > 'Z') {
            j.e(c);
        } else {
            sb.append((char) (c - '3'));
        }
        return 1;
    }

    @Override // ie0.c
    public int f() {
        return 3;
    }

    @Override // ie0.c
    void g(h hVar, StringBuilder sb) {
        hVar.p();
        int iA = hVar.g().a() - hVar.a();
        hVar.f -= sb.length();
        if (hVar.f() > 1 || iA > 1 || hVar.f() != iA) {
            hVar.r((char) 254);
        }
        if (hVar.e() < 0) {
            hVar.o(0);
        }
    }
}
