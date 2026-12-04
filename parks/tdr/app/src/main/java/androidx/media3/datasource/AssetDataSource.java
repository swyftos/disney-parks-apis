package androidx.media3.datasource;

import N0.C0574a;
import N0.G;
import P0.a;
import P0.g;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class AssetDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f9926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f9927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f9928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9930i;

    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i5) {
            super(th, i5);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f9926e = context.getAssets();
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws AssetDataSourceException {
        if (i6 == 0) {
            return 0;
        }
        long j5 = this.f9929h;
        if (j5 == 0) {
            return -1;
        }
        if (j5 != -1) {
            try {
                i6 = (int) Math.min(j5, i6);
            } catch (IOException e5) {
                throw new AssetDataSourceException(e5, 2000);
            }
        }
        int i7 = ((InputStream) G.h(this.f9928g)).read(bArr, i5, i6);
        if (i7 == -1) {
            return -1;
        }
        long j6 = this.f9929h;
        if (j6 != -1) {
            this.f9929h = j6 - ((long) i7);
        }
        p(i7);
        return i7;
    }

    @Override // P0.d
    public void close() throws AssetDataSourceException {
        this.f9927f = null;
        try {
            try {
                InputStream inputStream = this.f9928g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f9928g = null;
                if (this.f9930i) {
                    this.f9930i = false;
                    q();
                }
            } catch (IOException e5) {
                throw new AssetDataSourceException(e5, 2000);
            }
        } catch (Throwable th) {
            this.f9928g = null;
            if (this.f9930i) {
                this.f9930i = false;
                q();
            }
            throw th;
        }
    }

    @Override // P0.d
    public Uri getUri() {
        return this.f9927f;
    }

    @Override // P0.d
    public long h(g gVar) throws AssetDataSourceException {
        try {
            Uri uri = gVar.f3635a;
            this.f9927f = uri;
            String strSubstring = (String) C0574a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            r(gVar);
            InputStream inputStreamOpen = this.f9926e.open(strSubstring, 1);
            this.f9928g = inputStreamOpen;
            if (inputStreamOpen.skip(gVar.f3641g) < gVar.f3641g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j5 = gVar.f3642h;
            if (j5 != -1) {
                this.f9929h = j5;
            } else {
                long jAvailable = this.f9928g.available();
                this.f9929h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f9929h = -1L;
                }
            }
            this.f9930i = true;
            s(gVar);
            return this.f9929h;
        } catch (AssetDataSourceException e5) {
            throw e5;
        } catch (IOException e6) {
            throw new AssetDataSourceException(e6, e6 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }
}
