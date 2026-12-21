package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: ProfileVerifier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.d<c> f21273a = androidx.concurrent.futures.d.B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f21274b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f21275c = null;

    /* JADX INFO: compiled from: ProfileVerifier.java */
    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f21276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f21277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f21278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f21279d;

        b(int i10, int i11, long j10, long j11) {
            this.f21276a = i10;
            this.f21277b = i11;
            this.f21278c = j10;
            this.f21279d = j11;
        }

        static b a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }

        void b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f21276a);
                dataOutputStream.writeInt(this.f21277b);
                dataOutputStream.writeLong(this.f21278c);
                dataOutputStream.writeLong(this.f21279d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f21277b == bVar.f21277b && this.f21278c == bVar.f21278c && this.f21276a == bVar.f21276a && this.f21279d == bVar.f21279d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f21277b), Long.valueOf(this.f21278c), Integer.valueOf(this.f21276a), Long.valueOf(this.f21279d));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f21280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f21281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f21282c;

        c(int i10, boolean z10, boolean z11) {
            this.f21280a = i10;
            this.f21282c = z11;
            this.f21281b = z10;
        }
    }

    private static long a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i10, boolean z10, boolean z11) {
        c cVar = new c(i10, z10, z11);
        f21275c = cVar;
        f21273a.v(cVar);
        return f21275c;
    }

    static c c(Context context, boolean z10) {
        b bVarA;
        int i10;
        c cVar;
        if (!z10 && (cVar = f21275c) != null) {
            return cVar;
        }
        synchronized (f21274b) {
            if (!z10) {
                try {
                    c cVar2 = f21275c;
                    if (cVar2 != null) {
                        return cVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i11 = 0;
            if (Build.VERSION.SDK_INT == 30) {
                return b(262144, false, false);
            }
            File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
            long length = file.length();
            boolean z11 = file.exists() && length > 0;
            File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
            long length2 = file2.length();
            boolean z12 = file2.exists() && length2 > 0;
            try {
                long jA = a(context);
                File file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    try {
                        bVarA = b.a(file3);
                    } catch (IOException unused) {
                        return b(131072, z11, z12);
                    }
                } else {
                    bVarA = null;
                }
                if (bVarA != null && bVarA.f21278c == jA && (i10 = bVarA.f21277b) != 2) {
                    i11 = i10;
                } else if (z11) {
                    i11 = 1;
                } else if (z12) {
                    i11 = 2;
                }
                if (z10 && z12 && i11 != 1) {
                    i11 = 2;
                }
                if (bVarA != null && bVarA.f21277b == 2 && i11 == 1 && length < bVarA.f21279d) {
                    i11 = 3;
                }
                int i12 = i11;
                b bVar = new b(1, i12, jA, length2);
                if (bVarA == null || !bVarA.equals(bVar)) {
                    try {
                        bVar.b(file3);
                    } catch (IOException unused2) {
                        i12 = 196608;
                    }
                }
                return b(i12, z11, z12);
            } catch (PackageManager.NameNotFoundException unused3) {
                return b(65536, z11, z12);
            }
        }
    }
}
