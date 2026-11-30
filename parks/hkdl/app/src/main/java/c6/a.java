package c6;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f10847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f10848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f10849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f10850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10851i;

    /* JADX INFO: renamed from: c6.a$a, reason: collision with other inner class name */
    public static final class C0164a extends h {
        @Deprecated
        public C0164a(IOException iOException) {
            super(iOException, 2000);
        }

        public C0164a(Throwable th, int i6) {
            super(th, i6);
        }
    }

    public a(Context context) {
        super(false);
        this.f10847e = context.getAssets();
    }

    @Override // c6.g
    public void close() throws C0164a {
        this.f10848f = null;
        try {
            try {
                InputStream inputStream = this.f10849g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f10849g = null;
                if (this.f10851i) {
                    this.f10851i = false;
                    r();
                }
            } catch (IOException e7) {
                throw new C0164a(e7, 2000);
            }
        } catch (Throwable th) {
            this.f10849g = null;
            if (this.f10851i) {
                this.f10851i = false;
                r();
            }
            throw th;
        }
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f10848f;
    }

    @Override // c6.g
    public long open(k kVar) throws C0164a {
        try {
            Uri uri = kVar.f10896a;
            this.f10848f = uri;
            String strSubstring = (String) com.google.common.base.p.s(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            s(kVar);
            InputStream inputStreamOpen = this.f10847e.open(strSubstring, 1);
            this.f10849g = inputStreamOpen;
            if (inputStreamOpen.skip(kVar.f10902g) < kVar.f10902g) {
                throw new C0164a(null, 2008);
            }
            long j6 = kVar.f10903h;
            if (j6 != -1) {
                this.f10850h = j6;
            } else {
                long jAvailable = this.f10849g.available();
                this.f10850h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f10850h = -1L;
                }
            }
            this.f10851i = true;
            t(kVar);
            return this.f10850h;
        } catch (C0164a e7) {
            throw e7;
        } catch (IOException e8) {
            throw new C0164a(e8, e8 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws C0164a {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f10850h;
        if (j6 == 0) {
            return -1;
        }
        if (j6 != -1) {
            try {
                i7 = (int) Math.min(j6, i7);
            } catch (IOException e7) {
                throw new C0164a(e7, 2000);
            }
        }
        int i8 = ((InputStream) t0.i(this.f10849g)).read(bArr, i6, i7);
        if (i8 == -1) {
            return -1;
        }
        long j7 = this.f10850h;
        if (j7 != -1) {
            this.f10850h = j7 - ((long) i8);
        }
        q(i8);
        return i8;
    }
}
