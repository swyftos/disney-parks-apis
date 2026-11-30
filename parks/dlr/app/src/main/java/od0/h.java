package od0;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class h {
    private final String a;
    private m b;
    private com.google.zxing.f c;
    private com.google.zxing.f d;
    private final StringBuilder e;
    int f;
    private int g;
    private l h;
    private int i;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & 255);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.a = sb.toString();
        this.b = m.FORCE_NONE;
        this.e = new StringBuilder(str.length());
        this.g = -1;
    }

    private int h() {
        return this.a.length() - this.i;
    }

    public int a() {
        return this.e.length();
    }

    public StringBuilder b() {
        return this.e;
    }

    public char c() {
        return this.a.charAt(this.f);
    }

    public String d() {
        return this.a;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return h() - this.f;
    }

    public l g() {
        return this.h;
    }

    public boolean i() {
        return this.f < h();
    }

    public void j() {
        this.g = -1;
    }

    public void k() {
        this.h = null;
    }

    public void l(com.google.zxing.f fVar, com.google.zxing.f fVar2) {
        this.c = fVar;
        this.d = fVar2;
    }

    public void m(int i) {
        this.i = i;
    }

    public void n(m mVar) {
        this.b = mVar;
    }

    public void o(int i) {
        this.g = i;
    }

    public void p() {
        q(a());
    }

    public void q(int i) {
        l lVar = this.h;
        if (lVar == null || i > lVar.a()) {
            this.h = l.l(i, this.b, this.c, this.d, true);
        }
    }

    public void r(char c) {
        this.e.append(c);
    }

    public void s(String str) {
        this.e.append(str);
    }
}
