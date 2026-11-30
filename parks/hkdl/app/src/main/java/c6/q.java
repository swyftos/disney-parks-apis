package c6;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class q extends c6.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f10960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f10961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f10962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10963h;

    public static final class a implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d0 f10964a;

        @Override // c6.g.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q createDataSource() {
            q qVar = new q();
            d0 d0Var = this.f10964a;
            if (d0Var != null) {
                qVar.addTransferListener(d0Var);
            }
            return qVar;
        }
    }

    public static class b extends h {
        @Deprecated
        public b(Exception exc) {
            super(exc, 2000);
        }

        public b(Throwable th, int i6) {
            super(th, i6);
        }

        public b(String str, Throwable th, int i6) {
            super(str, th, i6);
        }
    }

    public q() {
        super(false);
    }

    private static RandomAccessFile u(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) com.google.common.base.p.s(uri.getPath()), "r");
        } catch (FileNotFoundException e7) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new b(e7, ((e7.getCause() instanceof ErrnoException) && ((ErrnoException) e7.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e7, 1004);
        } catch (SecurityException e8) {
            throw new b(e8, 2006);
        } catch (RuntimeException e9) {
            throw new b(e9, 2000);
        }
    }

    @Override // c6.g
    public void close() throws b {
        this.f10961f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f10960e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f10960e = null;
                if (this.f10963h) {
                    this.f10963h = false;
                    r();
                }
            } catch (IOException e7) {
                throw new b(e7, 2000);
            }
        } catch (Throwable th) {
            this.f10960e = null;
            if (this.f10963h) {
                this.f10963h = false;
                r();
            }
            throw th;
        }
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f10961f;
    }

    @Override // c6.g
    public long open(k kVar) throws b {
        Uri uri = kVar.f10896a;
        this.f10961f = uri;
        s(kVar);
        RandomAccessFile randomAccessFileU = u(uri);
        this.f10960e = randomAccessFileU;
        try {
            randomAccessFileU.seek(kVar.f10902g);
            long length = kVar.f10903h;
            if (length == -1) {
                length = this.f10960e.length() - kVar.f10902g;
            }
            this.f10962g = length;
            if (length < 0) {
                throw new b(null, null, 2008);
            }
            this.f10963h = true;
            t(kVar);
            return this.f10962g;
        } catch (IOException e7) {
            throw new b(e7, 2000);
        }
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws b {
        if (i7 == 0) {
            return 0;
        }
        if (this.f10962g == 0) {
            return -1;
        }
        try {
            int i8 = ((RandomAccessFile) t0.i(this.f10960e)).read(bArr, i6, (int) Math.min(this.f10962g, i7));
            if (i8 > 0) {
                this.f10962g -= (long) i8;
                q(i8);
            }
            return i8;
        } catch (IOException e7) {
            throw new b(e7, 2000);
        }
    }
}
