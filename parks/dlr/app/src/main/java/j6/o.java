package j6;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import h6.q0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class o extends b {
    private RandomAccessFile e;
    private Uri f;
    private long g;
    private boolean h;

    public static class a extends g {
        public a(Throwable th2, int i) {
            super(th2, i);
        }

        public a(String str, Throwable th2, int i) {
            super(str, th2, i);
        }
    }

    public o() {
        super(false);
    }

    private static RandomAccessFile j(Uri uri) throws a {
        try {
            return new RandomAccessFile((String) com.google.common.base.s.s(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new a(e, ((e.getCause() instanceof ErrnoException) && ((ErrnoException) e.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new a(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e, 1004);
        } catch (SecurityException e2) {
            throw new a(e2, 2006);
        } catch (RuntimeException e3) {
            throw new a(e3, 2000);
        }
    }

    @Override // j6.f
    public long b(j jVar) throws a {
        Uri uri = jVar.a;
        this.f = uri;
        h(jVar);
        RandomAccessFile randomAccessFileJ = j(uri);
        this.e = randomAccessFileJ;
        try {
            randomAccessFileJ.seek(jVar.g);
            long length = jVar.h;
            if (length == -1) {
                length = this.e.length() - jVar.g;
            }
            this.g = length;
            if (length < 0) {
                throw new a(null, null, 2008);
            }
            this.h = true;
            i(jVar);
            return this.g;
        } catch (IOException e) {
            throw new a(e, 2000);
        }
    }

    @Override // j6.f
    public void close() throws a {
        this.f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.e = null;
                if (this.h) {
                    this.h = false;
                    g();
                }
            } catch (IOException e) {
                throw new a(e, 2000);
            }
        } catch (Throwable th2) {
            this.e = null;
            if (this.h) {
                this.h = false;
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
    public int read(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        if (this.g == 0) {
            return -1;
        }
        try {
            int i3 = ((RandomAccessFile) q0.i(this.e)).read(bArr, i, (int) Math.min(this.g, i2));
            if (i3 > 0) {
                this.g -= (long) i3;
                f(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new a(e, 2000);
        }
    }
}
