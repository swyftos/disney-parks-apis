package p107v3;

import android.annotation.TargetApi;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f20388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f20389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f20390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f20391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f20393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f20394g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f20396i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20398k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f20395h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap<String, d> f20397j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f20399l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f20400m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable<Void> f20401n = new CallableC0217a();

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0217a implements Callable<Void> {
        CallableC0217a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                try {
                    if (a.this.f20396i == null) {
                        return null;
                    }
                    a.this.V0();
                    if (a.this.q0()) {
                        a.this.L0();
                        a.this.f20398k = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0217a callableC0217a) {
            this();
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f20403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f20404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20405c;

        /* synthetic */ c(a aVar, d dVar, CallableC0217a callableC0217a) {
            this(dVar);
        }

        public void a() throws IOException {
            a.this.R(this, false);
        }

        public void b() {
            if (this.f20405c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            a.this.R(this, true);
            this.f20405c = true;
        }

        public File f(int i5) throws IOException {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f20403a.f20412f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f20403a.f20411e) {
                        this.f20404b[i5] = true;
                    }
                    fileK = this.f20403a.k(i5);
                    a.this.f20388a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f20403a = dVar;
            this.f20404b = dVar.f20411e ? null : new boolean[a.this.f20394g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f20408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f20409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f20410d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f20411e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f20412f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f20413g;

        /* synthetic */ d(a aVar, String str, CallableC0217a callableC0217a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f20394g) {
                throw m(strArr);
            }
            for (int i5 = 0; i5 < strArr.length; i5++) {
                try {
                    this.f20408b[i5] = Long.parseLong(strArr[i5]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i5) {
            return this.f20409c[i5];
        }

        public File k(int i5) {
            return this.f20410d[i5];
        }

        public String l() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j5 : this.f20408b) {
                sb.append(' ');
                sb.append(j5);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f20407a = str;
            this.f20408b = new long[a.this.f20394g];
            this.f20409c = new File[a.this.f20394g];
            this.f20410d = new File[a.this.f20394g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i5 = 0; i5 < a.this.f20394g; i5++) {
                sb.append(i5);
                this.f20409c[i5] = new File(a.this.f20388a, sb.toString());
                sb.append(".tmp");
                this.f20410d[i5] = new File(a.this.f20388a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f20416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f20417c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f20418d;

        /* synthetic */ e(a aVar, String str, long j5, File[] fileArr, long[] jArr, CallableC0217a callableC0217a) {
            this(str, j5, fileArr, jArr);
        }

        public File a(int i5) {
            return this.f20418d[i5];
        }

        private e(String str, long j5, File[] fileArr, long[] jArr) {
            this.f20415a = str;
            this.f20416b = j5;
            this.f20418d = fileArr;
            this.f20417c = jArr;
        }
    }

    private a(File file, int i5, int i6, long j5) {
        this.f20388a = file;
        this.f20392e = i5;
        this.f20389b = new File(file, "journal");
        this.f20390c = new File(file, "journal.tmp");
        this.f20391d = new File(file, "journal.bkp");
        this.f20394g = i6;
        this.f20393f = j5;
    }

    private void E0() throws IOException {
        U(this.f20390c);
        Iterator<d> it = this.f20397j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i5 = 0;
            if (next.f20412f == null) {
                while (i5 < this.f20394g) {
                    this.f20395h += next.f20408b[i5];
                    i5++;
                }
            } else {
                next.f20412f = null;
                while (i5 < this.f20394g) {
                    U(next.j(i5));
                    U(next.k(i5));
                    i5++;
                }
                it.remove();
            }
        }
    }

    private void F0() throws IOException {
        p107v3.b bVar = new p107v3.b(new FileInputStream(this.f20389b), p107v3.c.f20426a);
        try {
            String strI = bVar.i();
            String strI2 = bVar.i();
            String strI3 = bVar.i();
            String strI4 = bVar.i();
            String strI5 = bVar.i();
            if (!"libcore.io.DiskLruCache".equals(strI) || !"1".equals(strI2) || !Integer.toString(this.f20392e).equals(strI3) || !Integer.toString(this.f20394g).equals(strI4) || !"".equals(strI5)) {
                throw new IOException("unexpected journal header: [" + strI + ", " + strI2 + ", " + strI4 + ", " + strI5 + "]");
            }
            int i5 = 0;
            while (true) {
                try {
                    K0(bVar.i());
                    i5++;
                } catch (EOFException unused) {
                    this.f20398k = i5 - this.f20397j.size();
                    if (bVar.h()) {
                        L0();
                    } else {
                        this.f20396i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f20389b, true), p107v3.c.f20426a));
                    }
                    p107v3.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            p107v3.c.a(bVar);
            throw th;
        }
    }

    private void K0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i5 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i5);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i5);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f20397j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i5, iIndexOf2);
        }
        d dVar = this.f20397j.get(strSubstring);
        CallableC0217a callableC0217a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0217a);
            this.f20397j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f20411e = true;
            dVar.f20412f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f20412f = new c(this, dVar, callableC0217a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void L0() throws IOException {
        try {
            Writer writer = this.f20396i;
            if (writer != null) {
                Q(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f20390c), p107v3.c.f20426a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f20392e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f20394g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f20397j.values()) {
                    if (dVar.f20412f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f20407a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f20407a + dVar.l() + '\n');
                    }
                }
                Q(bufferedWriter);
                if (this.f20389b.exists()) {
                    U0(this.f20389b, this.f20391d, true);
                }
                U0(this.f20390c, this.f20389b, false);
                this.f20391d.delete();
                this.f20396i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f20389b, true), p107v3.c.f20426a));
            } catch (Throwable th) {
                Q(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void P() {
        if (this.f20396i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    private static void Q(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void R(c cVar, boolean z4) throws IOException {
        d dVar = cVar.f20403a;
        if (dVar.f20412f != cVar) {
            throw new IllegalStateException();
        }
        if (z4 && !dVar.f20411e) {
            for (int i5 = 0; i5 < this.f20394g; i5++) {
                if (!cVar.f20404b[i5]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i5);
                }
                if (!dVar.k(i5).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i6 = 0; i6 < this.f20394g; i6++) {
            File fileK = dVar.k(i6);
            if (!z4) {
                U(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i6);
                fileK.renameTo(fileJ);
                long j5 = dVar.f20408b[i6];
                long length = fileJ.length();
                dVar.f20408b[i6] = length;
                this.f20395h = (this.f20395h - j5) + length;
            }
        }
        this.f20398k++;
        dVar.f20412f = null;
        if (dVar.f20411e || z4) {
            dVar.f20411e = true;
            this.f20396i.append((CharSequence) "CLEAN");
            this.f20396i.append(' ');
            this.f20396i.append((CharSequence) dVar.f20407a);
            this.f20396i.append((CharSequence) dVar.l());
            this.f20396i.append('\n');
            if (z4) {
                long j6 = this.f20399l;
                this.f20399l = 1 + j6;
                dVar.f20413g = j6;
            }
        } else {
            this.f20397j.remove(dVar.f20407a);
            this.f20396i.append((CharSequence) "REMOVE");
            this.f20396i.append(' ');
            this.f20396i.append((CharSequence) dVar.f20407a);
            this.f20396i.append('\n');
        }
        b0(this.f20396i);
        if (this.f20395h > this.f20393f || q0()) {
            this.f20400m.submit(this.f20401n);
        }
    }

    private static void U(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void U0(File file, File file2, boolean z4) throws IOException {
        if (z4) {
            U(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() throws IOException {
        while (this.f20395h > this.f20393f) {
            N0(this.f20397j.entrySet().iterator().next().getKey());
        }
    }

    private synchronized c Z(String str, long j5) throws IOException {
        P();
        d dVar = this.f20397j.get(str);
        CallableC0217a callableC0217a = null;
        if (j5 != -1 && (dVar == null || dVar.f20413g != j5)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0217a);
            this.f20397j.put(str, dVar);
        } else if (dVar.f20412f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0217a);
        dVar.f20412f = cVar;
        this.f20396i.append((CharSequence) "DIRTY");
        this.f20396i.append(' ');
        this.f20396i.append((CharSequence) str);
        this.f20396i.append('\n');
        b0(this.f20396i);
        return cVar;
    }

    @TargetApi(26)
    private static void b0(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q0() {
        int i5 = this.f20398k;
        return i5 >= 2000 && i5 >= this.f20397j.size();
    }

    public static a w0(File file, int i5, int i6, long j5) throws IOException {
        if (j5 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i6 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                U0(file2, file3, false);
            }
        }
        a aVar = new a(file, i5, i6, j5);
        if (aVar.f20389b.exists()) {
            try {
                aVar.F0();
                aVar.E0();
                return aVar;
            } catch (IOException e5) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e5.getMessage() + ", removing");
                aVar.T();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i5, i6, j5);
        aVar2.L0();
        return aVar2;
    }

    public synchronized boolean N0(String str) throws IOException {
        try {
            P();
            d dVar = this.f20397j.get(str);
            if (dVar != null && dVar.f20412f == null) {
                for (int i5 = 0; i5 < this.f20394g; i5++) {
                    File fileJ = dVar.j(i5);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f20395h -= dVar.f20408b[i5];
                    dVar.f20408b[i5] = 0;
                }
                this.f20398k++;
                this.f20396i.append((CharSequence) "REMOVE");
                this.f20396i.append(' ');
                this.f20396i.append((CharSequence) str);
                this.f20396i.append('\n');
                this.f20397j.remove(str);
                if (q0()) {
                    this.f20400m.submit(this.f20401n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void T() throws IOException {
        close();
        p107v3.c.b(this.f20388a);
    }

    public c Y(String str) throws IOException {
        return Z(str, -1L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f20396i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f20397j.values())) {
                if (dVar.f20412f != null) {
                    dVar.f20412f.a();
                }
            }
            V0();
            Q(this.f20396i);
            this.f20396i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized e j0(String str) throws IOException {
        Throwable th;
        try {
            try {
                P();
                d dVar = this.f20397j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f20411e) {
                    return null;
                }
                for (File file : dVar.f20409c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f20398k++;
                this.f20396i.append((CharSequence) "READ");
                this.f20396i.append(' ');
                this.f20396i.append((CharSequence) str);
                this.f20396i.append('\n');
                if (q0()) {
                    this.f20400m.submit(this.f20401n);
                }
                return new e(this, str, dVar.f20413g, dVar.f20409c, dVar.f20408b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }
}
