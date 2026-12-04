package androidx.media3.datasource;

import N0.G;
import P0.a;
import P0.g;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class ContentDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f9931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f9932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f9933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FileInputStream f9934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f9935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9936j;

    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i5) {
            super(iOException, i5);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f9931e = context.getContentResolver();
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws ContentDataSourceException {
        if (i6 == 0) {
            return 0;
        }
        long j5 = this.f9935i;
        if (j5 == 0) {
            return -1;
        }
        if (j5 != -1) {
            try {
                i6 = (int) Math.min(j5, i6);
            } catch (IOException e5) {
                throw new ContentDataSourceException(e5, 2000);
            }
        }
        int i7 = ((FileInputStream) G.h(this.f9934h)).read(bArr, i5, i6);
        if (i7 == -1) {
            return -1;
        }
        long j6 = this.f9935i;
        if (j6 != -1) {
            this.f9935i = j6 - ((long) i7);
        }
        p(i7);
        return i7;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // P0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws ContentDataSourceException {
        this.f9932f = null;
        try {
            FileInputStream fileInputStream = this.f9934h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f9934h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f9933g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f9933g = null;
                    if (this.f9936j) {
                        this.f9936j = false;
                        q();
                    }
                } catch (IOException e5) {
                    throw new ContentDataSourceException(e5, 2000);
                }
            } catch (Throwable th) {
                this.f9933g = null;
                if (this.f9936j) {
                    this.f9936j = false;
                    q();
                }
                throw th;
            }
        } catch (IOException e6) {
            throw new ContentDataSourceException(e6, 2000);
        }
    }

    @Override // P0.d
    public Uri getUri() {
        return this.f9932f;
    }

    @Override // P0.d
    public long h(g gVar) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = gVar.f3635a.normalizeScheme();
            this.f9932f = uriNormalizeScheme;
            r(gVar);
            if ("content".equals(uriNormalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f9931e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f9931e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f9933g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f9934h = fileInputStream;
            if (length != -1 && gVar.f3641g > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(gVar.f3641g + startOffset) - startOffset;
            if (jSkip != gVar.f3641g) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f9935i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f9935i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j5 = length - jSkip;
                this.f9935i = j5;
                if (j5 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long jMin = gVar.f3642h;
            if (jMin != -1) {
                long j6 = this.f9935i;
                if (j6 != -1) {
                    jMin = Math.min(j6, jMin);
                }
                this.f9935i = jMin;
            }
            this.f9936j = true;
            s(gVar);
            long j7 = gVar.f3642h;
            return j7 != -1 ? j7 : this.f9935i;
        } catch (ContentDataSourceException e5) {
            throw e5;
        } catch (IOException e6) {
            throw new ContentDataSourceException(e6, e6 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }
}
