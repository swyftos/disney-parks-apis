package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import com.baidu.mapapi.UIMsg;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m {
    private static final androidx.concurrent.futures.f<c> a = androidx.concurrent.futures.f.v();
    private static final Object b = new Object();
    private static c c = null;

    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    static class b {
        final int a;
        final int b;
        final long c;
        final long d;

        b(int i, int i2, long j, long j2) {
            this.a = i;
            this.b = i2;
            this.c = j;
            this.d = j2;
        }

        static b a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }

        void b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.a);
                dataOutputStream.writeInt(this.b);
                dataOutputStream.writeLong(this.c);
                dataOutputStream.writeLong(this.d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.b == bVar.b && this.c == bVar.c && this.a == bVar.a && this.d == bVar.d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.b), Long.valueOf(this.c), Integer.valueOf(this.a), Long.valueOf(this.d));
        }
    }

    public static class c {
        final int a;
        private final boolean b;
        private final boolean c;
        private final boolean d;

        c(int i, boolean z, boolean z2, boolean z3) {
            this.a = i;
            this.c = z2;
            this.b = z;
            this.d = z3;
        }
    }

    private static long a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i, boolean z, boolean z2, boolean z3) {
        c cVar = new c(i, z, z2, z3);
        c = cVar;
        a.r(cVar);
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0046 A[Catch: all -> 0x0012, TryCatch #1 {, blocks: (B:9:0x000c, B:11:0x0010, B:16:0x0019, B:22:0x002e, B:33:0x0040, B:35:0x0046, B:36:0x004c, B:38:0x004e, B:44:0x0071, B:50:0x0094, B:51:0x0098, B:53:0x00a9, B:62:0x00ba, B:64:0x00c0, B:79:0x00dc, B:82:0x00e2, B:85:0x00e9, B:87:0x00f2, B:92:0x00fe, B:93:0x0102, B:89:0x00f8, B:56:0x00b0, B:57:0x00b4, B:95:0x0104, B:96:0x010a, B:31:0x003e, B:30:0x003b), top: B:102:0x000c, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x004e A[Catch: all -> 0x0012, TryCatch #1 {, blocks: (B:9:0x000c, B:11:0x0010, B:16:0x0019, B:22:0x002e, B:33:0x0040, B:35:0x0046, B:36:0x004c, B:38:0x004e, B:44:0x0071, B:50:0x0094, B:51:0x0098, B:53:0x00a9, B:62:0x00ba, B:64:0x00c0, B:79:0x00dc, B:82:0x00e2, B:85:0x00e9, B:87:0x00f2, B:92:0x00fe, B:93:0x0102, B:89:0x00f8, B:56:0x00b0, B:57:0x00b4, B:95:0x0104, B:96:0x010a, B:31:0x003e, B:30:0x003b), top: B:102:0x000c, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    static c c(Context context, boolean z) {
        int i;
        boolean z2;
        File file;
        boolean z3;
        File file2;
        long length;
        boolean z4;
        File file3;
        b bVarA;
        b bVar;
        int i2;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        c cVar;
        if (!z && (cVar = c) != null) {
            return cVar;
        }
        synchronized (b) {
            if (z) {
                i = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                assetFileDescriptorOpenFd.close();
                if (Build.VERSION.SDK_INT == 30) {
                    return b(262144, false, false, z2);
                }
                file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length2 = file.length();
                if (file.exists()) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists()) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                long jA = a(context);
                file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    bVarA = b.a(file3);
                } else {
                    bVarA = null;
                }
                if (bVarA == null) {
                    if (!z2) {
                        i = 327680;
                    } else if (z3) {
                        i = 1;
                    } else if (z4) {
                        i = 2;
                    }
                } else if (!z2) {
                    i = 327680;
                } else if (z3) {
                    i = 1;
                } else if (z4) {
                    i = 2;
                }
                if (z) {
                    i = 2;
                }
                if (bVarA != null) {
                    i = 3;
                }
                int i3 = i;
                bVar = new b(1, i3, jA, length);
                if (bVarA != null) {
                    bVar.b(file3);
                } else {
                    bVar.b(file3);
                }
                return b(i3, z3, z4, z2);
            }
            c cVar2 = c;
            if (cVar2 != null) {
                return cVar2;
            }
            i = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                try {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th2) {
                    if (assetFileDescriptorOpenFd == null) {
                        throw th2;
                    }
                    try {
                        assetFileDescriptorOpenFd.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                z2 = false;
            }
            if (Build.VERSION.SDK_INT == 30) {
                return b(262144, false, false, z2);
            }
            file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
            long length3 = file.length();
            if (file.exists() || length3 <= 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
            length = file2.length();
            if (file2.exists() || length <= 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            try {
                long jA2 = a(context);
                file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    try {
                        bVarA = b.a(file3);
                    } catch (IOException unused2) {
                        return b(UIMsg.m_AppUI.MSG_CLOUD_SEARCH_RETURN_RESULT, z3, z4, z2);
                    }
                } else {
                    bVarA = null;
                }
                if (bVarA == null && bVarA.c == jA2 && (i2 = bVarA.b) != 2) {
                    i = i2;
                } else if (!z2) {
                    i = 327680;
                } else if (z3) {
                    i = 1;
                } else if (z4) {
                    i = 2;
                }
                if (z && z4 && i != 1) {
                    i = 2;
                }
                if (bVarA != null && bVarA.b == 2 && i == 1 && length3 < bVarA.d) {
                    i = 3;
                }
                int i4 = i;
                bVar = new b(1, i4, jA2, length);
                if (bVarA != null || !bVarA.equals(bVar)) {
                    try {
                        bVar.b(file3);
                    } catch (IOException unused3) {
                        i4 = 196608;
                    }
                }
                return b(i4, z3, z4, z2);
            } catch (PackageManager.NameNotFoundException unused4) {
                return b(65536, z3, z4, z2);
            }
            throw th;
        }
    }
}
