package j6;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import h6.q0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a extends b {
    private final AssetManager e;
    private Uri f;
    private InputStream g;
    private long h;
    private boolean i;

    /* JADX INFO: renamed from: j6.a$a, reason: collision with other inner class name */
    public static final class C0235a extends g {
        public C0235a(Throwable th2, int i) {
            super(th2, i);
        }
    }

    public a(Context context) {
        super(false);
        this.e = context.getAssets();
    }

    @Override // j6.f
    public long b(j jVar) throws C0235a {
        try {
            Uri uri = jVar.a;
            this.f = uri;
            String strSubstring = (String) com.google.common.base.s.s(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            h(jVar);
            InputStream inputStreamOpen = this.e.open(strSubstring, 1);
            this.g = inputStreamOpen;
            if (inputStreamOpen.skip(jVar.g) < jVar.g) {
                throw new C0235a(null, 2008);
            }
            long j = jVar.h;
            if (j != -1) {
                this.h = j;
            } else {
                long jAvailable = this.g.available();
                this.h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.h = -1L;
                }
            }
            this.i = true;
            i(jVar);
            return this.h;
        } catch (C0235a e) {
            throw e;
        } catch (IOException e2) {
            throw new C0235a(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // j6.f
    public void close() throws C0235a {
        this.f = null;
        try {
            try {
                InputStream inputStream = this.g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.g = null;
                if (this.i) {
                    this.i = false;
                    g();
                }
            } catch (IOException e) {
                throw new C0235a(e, 2000);
            }
        } catch (Throwable th2) {
            this.g = null;
            if (this.i) {
                this.i = false;
                g();
            }
            throw th2;
        }
    }

    @Override // j6.f
    public Uri getUri() {
        return this.f;
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) throws C0235a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.h;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C0235a(e, 2000);
            }
        }
        int i3 = ((InputStream) q0.i(this.g)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.h;
        if (j2 != -1) {
            this.h = j2 - ((long) i3);
        }
        f(i3);
        return i3;
    }
}
