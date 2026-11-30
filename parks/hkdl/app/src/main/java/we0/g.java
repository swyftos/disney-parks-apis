package we0;

import com.google.zxing.qrcode.decoder.h;
import com.google.zxing.qrcode.decoder.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class g {
    private h a;
    private com.google.zxing.qrcode.decoder.f b;
    private j c;
    private int d = -1;
    private b e;

    public static boolean b(int i) {
        return i >= 0 && i < 8;
    }

    public b a() {
        return this.e;
    }

    public void c(com.google.zxing.qrcode.decoder.f fVar) {
        this.b = fVar;
    }

    public void d(int i) {
        this.d = i;
    }

    public void e(b bVar) {
        this.e = bVar;
    }

    public void f(h hVar) {
        this.a = hVar;
    }

    public void g(j jVar) {
        this.c = jVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.a);
        sb.append("\n ecLevel: ");
        sb.append(this.b);
        sb.append("\n version: ");
        sb.append(this.c);
        sb.append("\n maskPattern: ");
        sb.append(this.d);
        if (this.e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
