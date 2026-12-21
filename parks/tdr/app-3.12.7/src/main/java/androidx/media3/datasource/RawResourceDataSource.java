package androidx.media3.datasource;

import M0.C1466a;
import M0.G;
import O0.a;
import O0.g;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class RawResourceDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f19301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f19302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f19303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InputStream f19304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f19305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19306j;

    public static class RawResourceDataSourceException extends DataSourceException {
        @Deprecated
        public RawResourceDataSourceException(String str) {
            super(str, null, 2000);
        }

        public RawResourceDataSourceException(String str, Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f19301e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    private static AssetFileDescriptor t(Context context, g gVar) throws RawResourceDataSourceException {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = gVar.f9376a.normalizeScheme();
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
            String strSubstring = (String) C1466a.e(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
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
        } catch (Resources.NotFoundException e11) {
            throw new RawResourceDataSourceException(null, e11, 2005);
        }
    }

    private static int u(String str) throws RawResourceDataSourceException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws RawResourceDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f19305i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new RawResourceDataSourceException(null, e10, 2000);
            }
        }
        int i12 = ((InputStream) G.h(this.f19304h)).read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f19305i == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.f19305i;
        if (j11 != -1) {
            this.f19305i = j11 - ((long) i12);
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
    public void close() throws RawResourceDataSourceException {
        this.f19302f = null;
        try {
            InputStream inputStream = this.f19304h;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f19304h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f19303g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f19303g = null;
                    if (this.f19306j) {
                        this.f19306j = false;
                        q();
                    }
                } catch (IOException e10) {
                    throw new RawResourceDataSourceException(null, e10, 2000);
                }
            } catch (Throwable th) {
                this.f19303g = null;
                if (this.f19306j) {
                    this.f19306j = false;
                    q();
                }
                throw th;
            }
        } catch (IOException e11) {
            throw new RawResourceDataSourceException(null, e11, 2000);
        }
    }

    @Override // O0.d
    public Uri getUri() {
        g gVar = this.f19302f;
        if (gVar != null) {
            return gVar.f9376a;
        }
        return null;
    }

    @Override // O0.d
    public long i(g gVar) throws RawResourceDataSourceException {
        this.f19302f = gVar;
        r(gVar);
        AssetFileDescriptor assetFileDescriptorT = t(this.f19301e, gVar);
        this.f19303g = assetFileDescriptorT;
        long length = assetFileDescriptorT.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f19303g.getFileDescriptor());
        this.f19304h = fileInputStream;
        if (length != -1) {
            try {
                if (gVar.f9382g > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            } catch (RawResourceDataSourceException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(null, e11, 2000);
            }
        }
        long startOffset = this.f19303g.getStartOffset();
        long jSkip = fileInputStream.skip(gVar.f9382g + startOffset) - startOffset;
        if (jSkip != gVar.f9382g) {
            throw new RawResourceDataSourceException(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f19305i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f19305i = size;
                if (size < 0) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            }
        } else {
            long j10 = length - jSkip;
            this.f19305i = j10;
            if (j10 < 0) {
                throw new DataSourceException(2008);
            }
        }
        long jMin = gVar.f9383h;
        if (jMin != -1) {
            long j11 = this.f19305i;
            if (j11 != -1) {
                jMin = Math.min(j11, jMin);
            }
            this.f19305i = jMin;
        }
        this.f19306j = true;
        s(gVar);
        long j12 = gVar.f9383h;
        return j12 != -1 ? j12 : this.f19305i;
    }
}
