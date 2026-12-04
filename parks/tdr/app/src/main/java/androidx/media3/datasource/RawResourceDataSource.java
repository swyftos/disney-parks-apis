package androidx.media3.datasource;

import N0.C0574a;
import N0.G;
import P0.a;
import P0.g;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class RawResourceDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f9949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f9950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f9951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InputStream f9952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f9953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9954j;

    public static class RawResourceDataSourceException extends DataSourceException {
        @Deprecated
        public RawResourceDataSourceException(String str) {
            super(str, null, 2000);
        }

        public RawResourceDataSourceException(String str, Throwable th, int i5) {
            super(str, th, i5);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f9949e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i5) {
        return Uri.parse("rawresource:///" + i5);
    }

    private static AssetFileDescriptor t(Context context, g gVar) throws RawResourceDataSourceException {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = gVar.f3635a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new RawResourceDataSourceException("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = u(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new RawResourceDataSourceException("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String strSubstring = (String) C0574a.e(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e5) {
                    throw new RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e5, 2005);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = u(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new RawResourceDataSourceException("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new RawResourceDataSourceException("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e6) {
            throw new RawResourceDataSourceException(null, e6, 2005);
        }
    }

    private static int u(String str) throws RawResourceDataSourceException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws RawResourceDataSourceException {
        if (i6 == 0) {
            return 0;
        }
        long j5 = this.f9953i;
        if (j5 == 0) {
            return -1;
        }
        if (j5 != -1) {
            try {
                i6 = (int) Math.min(j5, i6);
            } catch (IOException e5) {
                throw new RawResourceDataSourceException(null, e5, 2000);
            }
        }
        int i7 = ((InputStream) G.h(this.f9952h)).read(bArr, i5, i6);
        if (i7 == -1) {
            if (this.f9953i == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j6 = this.f9953i;
        if (j6 != -1) {
            this.f9953i = j6 - ((long) i7);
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
    public void close() throws RawResourceDataSourceException {
        this.f9950f = null;
        try {
            InputStream inputStream = this.f9952h;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f9952h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f9951g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f9951g = null;
                    if (this.f9954j) {
                        this.f9954j = false;
                        q();
                    }
                } catch (IOException e5) {
                    throw new RawResourceDataSourceException(null, e5, 2000);
                }
            } catch (Throwable th) {
                this.f9951g = null;
                if (this.f9954j) {
                    this.f9954j = false;
                    q();
                }
                throw th;
            }
        } catch (IOException e6) {
            throw new RawResourceDataSourceException(null, e6, 2000);
        }
    }

    @Override // P0.d
    public Uri getUri() {
        g gVar = this.f9950f;
        if (gVar != null) {
            return gVar.f3635a;
        }
        return null;
    }

    @Override // P0.d
    public long h(g gVar) throws RawResourceDataSourceException {
        this.f9950f = gVar;
        r(gVar);
        AssetFileDescriptor assetFileDescriptorT = t(this.f9949e, gVar);
        this.f9951g = assetFileDescriptorT;
        long length = assetFileDescriptorT.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f9951g.getFileDescriptor());
        this.f9952h = fileInputStream;
        if (length != -1) {
            try {
                if (gVar.f3641g > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            } catch (RawResourceDataSourceException e5) {
                throw e5;
            } catch (IOException e6) {
                throw new RawResourceDataSourceException(null, e6, 2000);
            }
        }
        long startOffset = this.f9951g.getStartOffset();
        long jSkip = fileInputStream.skip(gVar.f3641g + startOffset) - startOffset;
        if (jSkip != gVar.f3641g) {
            throw new RawResourceDataSourceException(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f9953i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f9953i = size;
                if (size < 0) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            }
        } else {
            long j5 = length - jSkip;
            this.f9953i = j5;
            if (j5 < 0) {
                throw new DataSourceException(2008);
            }
        }
        long jMin = gVar.f3642h;
        if (jMin != -1) {
            long j6 = this.f9953i;
            if (j6 != -1) {
                jMin = Math.min(j6, jMin);
            }
            this.f9953i = jMin;
        }
        this.f9954j = true;
        s(gVar);
        long j7 = gVar.f3642h;
        return j7 != -1 ? j7 : this.f9953i;
    }
}
