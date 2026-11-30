package z6;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class x implements c6.g {
    private final c6.g a;
    private final int b;
    private final a c;
    private final byte[] d;
    private int e;

    public interface a {
        void b(z5.e0 e0Var);
    }

    public x(c6.g gVar, int i, a aVar) {
        com.google.common.base.p.d(i > 0);
        this.a = gVar;
        this.b = i;
        this.c = aVar;
        this.d = new byte[1];
        this.e = i;
    }

    private boolean k() throws IOException {
        if (this.a.read(this.d, 0, 1) == -1) {
            return false;
        }
        int i = (this.d[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int i4 = this.a.read(bArr, i3, i2);
            if (i4 == -1) {
                return false;
            }
            i3 += i4;
            i2 -= i4;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.c.b(new z5.e0(bArr, i));
        }
        return true;
    }

    public void addTransferListener(c6.d0 d0Var) {
        com.google.common.base.p.s(d0Var);
        this.a.addTransferListener(d0Var);
    }

    public void close() {
        throw new UnsupportedOperationException();
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    public Uri getUri() {
        return this.a.getUri();
    }

    public long open(c6.k kVar) {
        throw new UnsupportedOperationException();
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            if (!k()) {
                return -1;
            }
            this.e = this.b;
        }
        int i3 = this.a.read(bArr, i, Math.min(this.e, i2));
        if (i3 != -1) {
            this.e -= i3;
        }
        return i3;
    }
}
