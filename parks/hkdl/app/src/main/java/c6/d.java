package c6;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f10870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f10871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f10872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FileInputStream f10873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f10875j;

    public static class a extends h {
        public a(IOException iOException, int i6) {
            super(iOException, i6);
        }
    }

    public d(Context context) {
        super(false);
        this.f10870e = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // c6.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws a {
        this.f10871f = null;
        try {
            FileInputStream fileInputStream = this.f10873h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f10873h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f10872g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f10872g = null;
                    if (this.f10875j) {
                        this.f10875j = false;
                        r();
                    }
                } catch (IOException e7) {
                    throw new a(e7, 2000);
                }
            } catch (Throwable th) {
                this.f10872g = null;
                if (this.f10875j) {
                    this.f10875j = false;
                    r();
                }
                throw th;
            }
        } catch (IOException e8) {
            throw new a(e8, 2000);
        }
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f10871f;
    }

    @Override // c6.g
    public long open(k kVar) throws a {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = kVar.f10896a.normalizeScheme();
            this.f10871f = uriNormalizeScheme;
            s(kVar);
            if (Objects.equals(uriNormalizeScheme.getScheme(), "content")) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f10870e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f10870e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f10872g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new a(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f10873h = fileInputStream;
            if (length != -1 && kVar.f10902g > length) {
                throw new a(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(kVar.f10902g + startOffset) - startOffset;
            if (jSkip != kVar.f10902g) {
                throw new a(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f10874i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f10874i = jPosition;
                    if (jPosition < 0) {
                        throw new a(null, 2008);
                    }
                }
            } else {
                long j6 = length - jSkip;
                this.f10874i = j6;
                if (j6 < 0) {
                    throw new a(null, 2008);
                }
            }
            long jMin = kVar.f10903h;
            if (jMin != -1) {
                long j7 = this.f10874i;
                if (j7 != -1) {
                    jMin = Math.min(j7, jMin);
                }
                this.f10874i = jMin;
            }
            this.f10875j = true;
            t(kVar);
            long j8 = kVar.f10903h;
            return j8 != -1 ? j8 : this.f10874i;
        } catch (a e7) {
            throw e7;
        } catch (IOException e8) {
            throw new a(e8, e8 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws a {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f10874i;
        if (j6 == 0) {
            return -1;
        }
        if (j6 != -1) {
            try {
                i7 = (int) Math.min(j6, i7);
            } catch (IOException e7) {
                throw new a(e7, 2000);
            }
        }
        int i8 = ((FileInputStream) t0.i(this.f10873h)).read(bArr, i6, i7);
        if (i8 == -1) {
            return -1;
        }
        long j7 = this.f10874i;
        if (j7 != -1) {
            this.f10874i = j7 - ((long) i8);
        }
        q(i8);
        return i8;
    }
}
