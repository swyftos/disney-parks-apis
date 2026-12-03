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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.d<c> f11921a = androidx.concurrent.futures.d.z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f11922b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f11923c = null;

    /* JADX INFO: compiled from: ProfileVerifier.java */
    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f11924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f11926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f11927d;

        b(int i5, int i6, long j5, long j6) {
            this.f11924a = i5;
            this.f11925b = i6;
            this.f11926c = j5;
            this.f11927d = j6;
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
                dataOutputStream.writeInt(this.f11924a);
                dataOutputStream.writeInt(this.f11925b);
                dataOutputStream.writeLong(this.f11926c);
                dataOutputStream.writeLong(this.f11927d);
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
                if (this.f11925b == bVar.f11925b && this.f11926c == bVar.f11926c && this.f11924a == bVar.f11924a && this.f11927d == bVar.f11927d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f11925b), Long.valueOf(this.f11926c), Integer.valueOf(this.f11924a), Long.valueOf(this.f11927d));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f11928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f11929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f11930c;

        c(int i5, boolean z4, boolean z5) {
            this.f11928a = i5;
            this.f11930c = z5;
            this.f11929b = z4;
        }
    }

    private static long a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i5, boolean z4, boolean z5) {
        c cVar = new c(i5, z4, z5);
        f11923c = cVar;
        f11921a.v(cVar);
        return f11923c;
    }

    static c c(Context context, boolean z4) {
        b bVarA;
        int i5;
        c cVar;
        if (!z4 && (cVar = f11923c) != null) {
            return cVar;
        }
        synchronized (f11922b) {
            if (!z4) {
                try {
                    c cVar2 = f11923c;
                    if (cVar2 != null) {
                        return cVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i6 = 0;
            if (Build.VERSION.SDK_INT == 30) {
                return b(262144, false, false);
            }
            File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
            long length = file.length();
            boolean z5 = file.exists() && length > 0;
            File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
            long length2 = file2.length();
            boolean z6 = file2.exists() && length2 > 0;
            try {
                long jA = a(context);
                File file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    try {
                        bVarA = b.a(file3);
                    } catch (IOException unused) {
                        return b(131072, z5, z6);
                    }
                } else {
                    bVarA = null;
                }
                if (bVarA != null && bVarA.f11926c == jA && (i5 = bVarA.f11925b) != 2) {
                    i6 = i5;
                } else if (z5) {
                    i6 = 1;
                } else if (z6) {
                    i6 = 2;
                }
                if (z4 && z6 && i6 != 1) {
                    i6 = 2;
                }
                if (bVarA != null && bVarA.f11925b == 2 && i6 == 1 && length < bVarA.f11927d) {
                    i6 = 3;
                }
                int i7 = i6;
                b bVar = new b(1, i7, jA, length2);
                if (bVarA == null || !bVarA.equals(bVar)) {
                    try {
                        bVar.b(file3);
                    } catch (IOException unused2) {
                        i7 = 196608;
                    }
                }
                return b(i7, z5, z6);
            } catch (PackageManager.NameNotFoundException unused3) {
                return b(65536, z5, z6);
            }
        }
    }
}
