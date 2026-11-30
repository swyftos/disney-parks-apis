package c6;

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
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a0 extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f10852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f10853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f10854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InputStream f10855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f10857j;

    public static class a extends h {
        @Deprecated
        public a(String str) {
            super(str, null, 2000);
        }

        public a(String str, Throwable th, int i6) {
            super(str, th, i6);
        }
    }

    public a0(Context context) {
        super(false);
        this.f10852e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i6) {
        return Uri.parse("rawresource:///" + i6);
    }

    private static AssetFileDescriptor u(Context context, k kVar) throws a {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = kVar.f10896a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new a("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = v(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new a("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String strSubstring = (String) com.google.common.base.p.s(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e7) {
                    throw new a("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e7, 2005);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = v(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new a("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new a("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e8) {
            throw new a(null, e8, 2005);
        }
    }

    private static int v(String str) throws a {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new a("Resource identifier must be an integer.", null, 1004);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // c6.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws a {
        this.f10853f = null;
        try {
            InputStream inputStream = this.f10855h;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f10855h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f10854g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f10854g = null;
                    if (this.f10857j) {
                        this.f10857j = false;
                        r();
                    }
                } catch (IOException e7) {
                    throw new a(null, e7, 2000);
                }
            } catch (Throwable th) {
                this.f10854g = null;
                if (this.f10857j) {
                    this.f10857j = false;
                    r();
                }
                throw th;
            }
        } catch (IOException e8) {
            throw new a(null, e8, 2000);
        }
    }

    @Override // c6.g
    public Uri getUri() {
        k kVar = this.f10853f;
        if (kVar != null) {
            return kVar.f10896a;
        }
        return null;
    }

    @Override // c6.g
    public long open(k kVar) throws a {
        this.f10853f = kVar;
        s(kVar);
        AssetFileDescriptor assetFileDescriptorU = u(this.f10852e, kVar);
        this.f10854g = assetFileDescriptorU;
        long length = assetFileDescriptorU.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f10854g.getFileDescriptor());
        this.f10855h = fileInputStream;
        if (length != -1) {
            try {
                if (kVar.f10902g > length) {
                    throw new a(null, null, 2008);
                }
            } catch (a e7) {
                throw e7;
            } catch (IOException e8) {
                throw new a(null, e8, 2000);
            }
        }
        long startOffset = this.f10854g.getStartOffset();
        long jSkip = fileInputStream.skip(kVar.f10902g + startOffset) - startOffset;
        if (jSkip != kVar.f10902g) {
            throw new a(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f10856i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f10856i = size;
                if (size < 0) {
                    throw new a(null, null, 2008);
                }
            }
        } else {
            long j6 = length - jSkip;
            this.f10856i = j6;
            if (j6 < 0) {
                throw new h(2008);
            }
        }
        long jMin = kVar.f10903h;
        if (jMin != -1) {
            long j7 = this.f10856i;
            if (j7 != -1) {
                jMin = Math.min(j7, jMin);
            }
            this.f10856i = jMin;
        }
        this.f10857j = true;
        t(kVar);
        long j8 = kVar.f10903h;
        return j8 != -1 ? j8 : this.f10856i;
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws a {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f10856i;
        if (j6 == 0) {
            return -1;
        }
        if (j6 != -1) {
            try {
                i7 = (int) Math.min(j6, i7);
            } catch (IOException e7) {
                throw new a(null, e7, 2000);
            }
        }
        int i8 = ((InputStream) t0.i(this.f10855h)).read(bArr, i6, i7);
        if (i8 == -1) {
            if (this.f10856i == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j7 = this.f10856i;
        if (j7 != -1) {
            this.f10856i = j7 - ((long) i8);
        }
        q(i8);
        return i8;
    }
}
