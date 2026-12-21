package androidx.media3.datasource;

import M0.G;
import O0.a;
import O0.g;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class ContentDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f19283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f19284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f19285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FileInputStream f19286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f19287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19288j;

    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f19283e = context.getContentResolver();
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws ContentDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f19287i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new ContentDataSourceException(e10, 2000);
            }
        }
        int i12 = ((FileInputStream) G.h(this.f19286h)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f19287i;
        if (j11 != -1) {
            this.f19287i = j11 - ((long) i12);
        }
        p(i12);
        return i12;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // O0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws ContentDataSourceException {
        this.f19284f = null;
        try {
            FileInputStream fileInputStream = this.f19286h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f19286h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f19285g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f19285g = null;
                    if (this.f19288j) {
                        this.f19288j = false;
                        q();
                    }
                } catch (IOException e10) {
                    throw new ContentDataSourceException(e10, 2000);
                }
            } catch (Throwable th) {
                this.f19285g = null;
                if (this.f19288j) {
                    this.f19288j = false;
                    q();
                }
                throw th;
            }
        } catch (IOException e11) {
            throw new ContentDataSourceException(e11, 2000);
        }
    }

    @Override // O0.d
    public Uri getUri() {
        return this.f19284f;
    }

    @Override // O0.d
    public long i(g gVar) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = gVar.f9376a.normalizeScheme();
            this.f19284f = uriNormalizeScheme;
            r(gVar);
            if ("content".equals(uriNormalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f19283e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f19283e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f19285g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f19286h = fileInputStream;
            if (length != -1 && gVar.f9382g > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(gVar.f9382g + startOffset) - startOffset;
            if (jSkip != gVar.f9382g) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f19287i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f19287i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f19287i = j10;
                if (j10 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long jMin = gVar.f9383h;
            if (jMin != -1) {
                long j11 = this.f19287i;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f19287i = jMin;
            }
            this.f19288j = true;
            s(gVar);
            long j12 = gVar.f9383h;
            return j12 != -1 ? j12 : this.f19287i;
        } catch (ContentDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new ContentDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }
}
