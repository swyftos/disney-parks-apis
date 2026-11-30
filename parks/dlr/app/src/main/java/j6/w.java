package j6;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class w implements f {
    private final f a;
    private long b;
    private Uri c = Uri.EMPTY;
    private Map<String, List<String>> d = Collections.EMPTY_MAP;

    public w(f fVar) {
        this.a = (f) com.google.common.base.s.s(fVar);
    }

    @Override // j6.f
    public void a(x xVar) {
        com.google.common.base.s.s(xVar);
        this.a.a(xVar);
    }

    @Override // j6.f
    public long b(j jVar) throws IOException {
        this.c = jVar.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return this.a.b(jVar);
        } finally {
            Uri uri = getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = getResponseHeaders();
        }
    }

    @Override // j6.f
    public void close() throws IOException {
        this.a.close();
    }

    public long d() {
        return this.b;
    }

    public Uri f() {
        return this.c;
    }

    public Map<String, List<String>> g() {
        return this.d;
    }

    @Override // j6.f
    public Map<String, List<String>> getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // j6.f
    public Uri getUri() {
        return this.a.getUri();
    }

    public void h() {
        this.b = 0L;
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += (long) i3;
        }
        return i3;
    }
}
