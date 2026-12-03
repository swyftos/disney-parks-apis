package androidx.media3.datasource;

import N0.C0574a;
import N0.G;
import P0.g;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class FileDataSource extends P0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f9938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f9939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f9940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9941h;

    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(Throwable th, int i5) {
            super(th, i5);
        }

        public FileDataSourceException(String str, Throwable th, int i5) {
            super(str, th, i5);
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
            return new RandomAccessFile((String) C0574a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e5) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e5, (G.f3052a < 21 || !a.b(e5.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e5, 1004);
        } catch (SecurityException e6) {
            throw new FileDataSourceException(e6, 2006);
        } catch (RuntimeException e7) {
            throw new FileDataSourceException(e7, 2000);
        }
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws FileDataSourceException {
        if (i6 == 0) {
            return 0;
        }
        if (this.f9940g == 0) {
            return -1;
        }
        try {
            int i7 = ((RandomAccessFile) G.h(this.f9938e)).read(bArr, i5, (int) Math.min(this.f9940g, i6));
            if (i7 > 0) {
                this.f9940g -= (long) i7;
                p(i7);
            }
            return i7;
        } catch (IOException e5) {
            throw new FileDataSourceException(e5, 2000);
        }
    }

    @Override // P0.d
    public void close() throws FileDataSourceException {
        this.f9939f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f9938e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f9938e = null;
                if (this.f9941h) {
                    this.f9941h = false;
                    q();
                }
            } catch (IOException e5) {
                throw new FileDataSourceException(e5, 2000);
            }
        } catch (Throwable th) {
            this.f9938e = null;
            if (this.f9941h) {
                this.f9941h = false;
                q();
            }
            throw th;
        }
    }

    @Override // P0.d
    public Uri getUri() {
        return this.f9939f;
    }

    @Override // P0.d
    public long h(g gVar) throws FileDataSourceException {
        Uri uri = gVar.f3635a;
        this.f9939f = uri;
        r(gVar);
        RandomAccessFile randomAccessFileT = t(uri);
        this.f9938e = randomAccessFileT;
        try {
            randomAccessFileT.seek(gVar.f3641g);
            long length = gVar.f3642h;
            if (length == -1) {
                length = this.f9938e.length() - gVar.f3641g;
            }
            this.f9940g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f9941h = true;
            s(gVar);
            return this.f9940g;
        } catch (IOException e5) {
            throw new FileDataSourceException(e5, 2000);
        }
    }
}
