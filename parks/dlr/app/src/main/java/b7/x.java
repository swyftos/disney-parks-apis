package b7;

import android.net.Uri;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
final class x implements j6.f {
    private final j6.f a;
    private final int b;
    private final a c;
    private final byte[] d;
    private int e;

    public interface a {
        void a(h6.c0 c0Var);
    }

    public x(j6.f fVar, int i, a aVar) {
        com.google.common.base.s.d(i > 0);
        this.a = fVar;
        this.b = i;
        this.c = aVar;
        this.d = new byte[1];
        this.e = i;
    }

    private boolean d() throws IOException {
        if (this.a.read(this.d, 0, 1) == -1) {
            return false;
        }
        int i = (this.d[0] & ApduCommand.APDU_DATA_MAX_LENGTH) << 4;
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
            this.c.a(new h6.c0(bArr, i));
        }
        return true;
    }

    @Override // j6.f
    public void a(j6.x xVar) {
        com.google.common.base.s.s(xVar);
        this.a.a(xVar);
    }

    @Override // j6.f
    public long b(j6.j jVar) {
        throw new UnsupportedOperationException();
    }

    @Override // j6.f
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // j6.f
    public Map<String, List<String>> getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // j6.f
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            if (!d()) {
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
