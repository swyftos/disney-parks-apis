package androidx.media3.datasource;

import M0.C1466a;
import M0.G;
import O0.a;
import O0.g;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class AssetDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f19278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f19279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f19280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f19281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19282i;

    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f19278e = context.getAssets();
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws AssetDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f19281h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new AssetDataSourceException(e10, 2000);
            }
        }
        int i12 = ((InputStream) G.h(this.f19280g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f19281h;
        if (j11 != -1) {
            this.f19281h = j11 - ((long) i12);
        }
        p(i12);
        return i12;
    }

    @Override // O0.d
    public void close() throws AssetDataSourceException {
        this.f19279f = null;
        try {
            try {
                InputStream inputStream = this.f19280g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f19280g = null;
                if (this.f19282i) {
                    this.f19282i = false;
                    q();
                }
            } catch (IOException e10) {
                throw new AssetDataSourceException(e10, 2000);
            }
        } catch (Throwable th) {
            this.f19280g = null;
            if (this.f19282i) {
                this.f19282i = false;
                q();
            }
            throw th;
        }
    }

    @Override // O0.d
    public Uri getUri() {
        return this.f19279f;
    }

    @Override // O0.d
    public long i(g gVar) throws AssetDataSourceException {
        try {
            Uri uri = gVar.f9376a;
            this.f19279f = uri;
            String strSubstring = (String) C1466a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            r(gVar);
            InputStream inputStreamOpen = this.f19278e.open(strSubstring, 1);
            this.f19280g = inputStreamOpen;
            if (inputStreamOpen.skip(gVar.f9382g) < gVar.f9382g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j10 = gVar.f9383h;
            if (j10 != -1) {
                this.f19281h = j10;
            } else {
                long jAvailable = this.f19280g.available();
                this.f19281h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f19281h = -1L;
                }
            }
            this.f19282i = true;
            s(gVar);
            return this.f19281h;
        } catch (AssetDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new AssetDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }
}
