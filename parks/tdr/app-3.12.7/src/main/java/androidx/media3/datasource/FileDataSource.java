package androidx.media3.datasource;

import M0.C1466a;
import M0.G;
import O0.g;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class FileDataSource extends O0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f19290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f19291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f19292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19293h;

    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }

        public FileDataSourceException(String str, Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    public FileDataSource() {
        super(false);
    }

    private static RandomAccessFile t(Uri uri) throws FileDataSourceException {
        try {
            return new RandomAccessFile((String) C1466a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e10, (G.f7399a < 21 || !a.b(e10.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new FileDataSourceException(e11, 2006);
        } catch (RuntimeException e12) {
            throw new FileDataSourceException(e12, 2000);
        }
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws FileDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f19292g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) G.h(this.f19290e)).read(bArr, i10, (int) Math.min(this.f19292g, i11));
            if (i12 > 0) {
                this.f19292g -= (long) i12;
                p(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }

    @Override // O0.d
    public void close() throws FileDataSourceException {
        this.f19291f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f19290e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f19290e = null;
                if (this.f19293h) {
                    this.f19293h = false;
                    q();
                }
            } catch (IOException e10) {
                throw new FileDataSourceException(e10, 2000);
            }
        } catch (Throwable th) {
            this.f19290e = null;
            if (this.f19293h) {
                this.f19293h = false;
                q();
            }
            throw th;
        }
    }

    @Override // O0.d
    public Uri getUri() {
        return this.f19291f;
    }

    @Override // O0.d
    public long i(g gVar) throws FileDataSourceException {
        Uri uri = gVar.f9376a;
        this.f19291f = uri;
        r(gVar);
        RandomAccessFile randomAccessFileT = t(uri);
        this.f19290e = randomAccessFileT;
        try {
            randomAccessFileT.seek(gVar.f9382g);
            long length = gVar.f9383h;
            if (length == -1) {
                length = this.f19290e.length() - gVar.f9382g;
            }
            this.f19292g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f19293h = true;
            s(gVar);
            return this.f19292g;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }
}
