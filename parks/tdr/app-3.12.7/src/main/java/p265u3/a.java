package p265u3;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f54966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f54967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f54968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f54969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f54970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f54971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f54972g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f54974i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f54976k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f54973h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap<String, d> f54975j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f54977l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f54978m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable<Void> f54979n = new CallableC0505a();

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0505a implements Callable<Void> {
        CallableC0505a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                try {
                    if (a.this.f54974i == null) {
                        return null;
                    }
                    a.this.V0();
                    if (a.this.m0()) {
                        a.this.L0();
                        a.this.f54976k = 0;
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

        /* synthetic */ b(CallableC0505a callableC0505a) {
            this();
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f54981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f54982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f54983c;

        /* synthetic */ c(a aVar, d dVar, CallableC0505a callableC0505a) {
            this(dVar);
        }

        public void a() throws IOException {
            a.this.S(this, false);
        }

        public void b() {
            if (this.f54983c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            a.this.S(this, true);
            this.f54983c = true;
        }

        public File f(int i10) throws IOException {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f54981a.f54990f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f54981a.f54989e) {
                        this.f54982b[i10] = true;
                    }
                    fileK = this.f54981a.k(i10);
                    a.this.f54966a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f54981a = dVar;
            this.f54982b = dVar.f54989e ? null : new boolean[a.this.f54972g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f54985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f54986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f54987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f54988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f54989e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f54990f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f54991g;

        /* synthetic */ d(a aVar, String str, CallableC0505a callableC0505a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f54972g) {
                throw m(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f54986b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i10) {
            return this.f54987c[i10];
        }

        public File k(int i10) {
            return this.f54988d[i10];
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f54986b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f54985a = str;
            this.f54986b = new long[a.this.f54972g];
            this.f54987c = new File[a.this.f54972g];
            this.f54988d = new File[a.this.f54972g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < a.this.f54972g; i10++) {
                sb2.append(i10);
                this.f54987c[i10] = new File(a.this.f54966a, sb2.toString());
                sb2.append(".tmp");
                this.f54988d[i10] = new File(a.this.f54966a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f54993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f54994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f54995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f54996d;

        /* synthetic */ e(a aVar, String str, long j10, File[] fileArr, long[] jArr, CallableC0505a callableC0505a) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f54996d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f54993a = str;
            this.f54994b = j10;
            this.f54996d = fileArr;
            this.f54995c = jArr;
        }
    }

    private a(File file, int i10, int i11, long j10) {
        this.f54966a = file;
        this.f54970e = i10;
        this.f54967b = new File(file, "journal");
        this.f54968c = new File(file, "journal.tmp");
        this.f54969d = new File(file, "journal.bkp");
        this.f54972g = i11;
        this.f54971f = j10;
    }

    private void G0() throws IOException {
        p265u3.b bVar = new p265u3.b(new FileInputStream(this.f54967b), p265u3.c.f55004a);
        try {
            String strI = bVar.i();
            String strI2 = bVar.i();
            String strI3 = bVar.i();
            String strI4 = bVar.i();
            String strI5 = bVar.i();
            if (!"libcore.io.DiskLruCache".equals(strI) || !"1".equals(strI2) || !Integer.toString(this.f54970e).equals(strI3) || !Integer.toString(this.f54972g).equals(strI4) || !"".equals(strI5)) {
                throw new IOException("unexpected journal header: [" + strI + ", " + strI2 + ", " + strI4 + ", " + strI5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    H0(bVar.i());
                    i10++;
                } catch (EOFException unused) {
                    this.f54976k = i10 - this.f54975j.size();
                    if (bVar.h()) {
                        L0();
                    } else {
                        this.f54974i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f54967b, true), p265u3.c.f55004a));
                    }
                    p265u3.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            p265u3.c.a(bVar);
            throw th;
        }
    }

    private void H0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f54975j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = this.f54975j.get(strSubstring);
        CallableC0505a callableC0505a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0505a);
            this.f54975j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f54989e = true;
            dVar.f54990f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f54990f = new c(this, dVar, callableC0505a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private void K() {
        if (this.f54974i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void L0() throws IOException {
        try {
            Writer writer = this.f54974i;
            if (writer != null) {
                R(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f54968c), p265u3.c.f55004a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f54970e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f54972g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f54975j.values()) {
                    if (dVar.f54990f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f54985a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f54985a + dVar.l() + '\n');
                    }
                }
                R(bufferedWriter);
                if (this.f54967b.exists()) {
                    N0(this.f54967b, this.f54969d, true);
                }
                N0(this.f54968c, this.f54967b, false);
                this.f54969d.delete();
                this.f54974i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f54967b, true), p265u3.c.f55004a));
            } catch (Throwable th) {
                R(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void N0(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            U(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    private static void R(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void S(c cVar, boolean z10) throws IOException {
        d dVar = cVar.f54981a;
        if (dVar.f54990f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f54989e) {
            for (int i10 = 0; i10 < this.f54972g; i10++) {
                if (!cVar.f54982b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.k(i10).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f54972g; i11++) {
            File fileK = dVar.k(i11);
            if (!z10) {
                U(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i11);
                fileK.renameTo(fileJ);
                long j10 = dVar.f54986b[i11];
                long length = fileJ.length();
                dVar.f54986b[i11] = length;
                this.f54973h = (this.f54973h - j10) + length;
            }
        }
        this.f54976k++;
        dVar.f54990f = null;
        if (dVar.f54989e || z10) {
            dVar.f54989e = true;
            this.f54974i.append((CharSequence) "CLEAN");
            this.f54974i.append(' ');
            this.f54974i.append((CharSequence) dVar.f54985a);
            this.f54974i.append((CharSequence) dVar.l());
            this.f54974i.append('\n');
            if (z10) {
                long j11 = this.f54977l;
                this.f54977l = 1 + j11;
                dVar.f54991g = j11;
            }
        } else {
            this.f54975j.remove(dVar.f54985a);
            this.f54974i.append((CharSequence) "REMOVE");
            this.f54974i.append(' ');
            this.f54974i.append((CharSequence) dVar.f54985a);
            this.f54974i.append('\n');
        }
        b0(this.f54974i);
        if (this.f54973h > this.f54971f || m0()) {
            this.f54978m.submit(this.f54979n);
        }
    }

    private static void U(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() throws IOException {
        while (this.f54973h > this.f54971f) {
            M0(this.f54975j.entrySet().iterator().next().getKey());
        }
    }

    private synchronized c X(String str, long j10) throws IOException {
        K();
        d dVar = this.f54975j.get(str);
        CallableC0505a callableC0505a = null;
        if (j10 != -1 && (dVar == null || dVar.f54991g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0505a);
            this.f54975j.put(str, dVar);
        } else if (dVar.f54990f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0505a);
        dVar.f54990f = cVar;
        this.f54974i.append((CharSequence) "DIRTY");
        this.f54974i.append(' ');
        this.f54974i.append((CharSequence) str);
        this.f54974i.append('\n');
        b0(this.f54974i);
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
    public boolean m0() {
        int i10 = this.f54976k;
        return i10 >= 2000 && i10 >= this.f54975j.size();
    }

    public static a t0(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                N0(file2, file3, false);
            }
        }
        a aVar = new a(file, i10, i11, j10);
        if (aVar.f54967b.exists()) {
            try {
                aVar.G0();
                aVar.y0();
                return aVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                aVar.T();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i10, i11, j10);
        aVar2.L0();
        return aVar2;
    }

    private void y0() throws IOException {
        U(this.f54968c);
        Iterator<d> it = this.f54975j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i10 = 0;
            if (next.f54990f == null) {
                while (i10 < this.f54972g) {
                    this.f54973h += next.f54986b[i10];
                    i10++;
                }
            } else {
                next.f54990f = null;
                while (i10 < this.f54972g) {
                    U(next.j(i10));
                    U(next.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    public synchronized boolean M0(String str) throws IOException {
        try {
            K();
            d dVar = this.f54975j.get(str);
            if (dVar != null && dVar.f54990f == null) {
                for (int i10 = 0; i10 < this.f54972g; i10++) {
                    File fileJ = dVar.j(i10);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f54973h -= dVar.f54986b[i10];
                    dVar.f54986b[i10] = 0;
                }
                this.f54976k++;
                this.f54974i.append((CharSequence) "REMOVE");
                this.f54974i.append(' ');
                this.f54974i.append((CharSequence) str);
                this.f54974i.append('\n');
                this.f54975j.remove(str);
                if (m0()) {
                    this.f54978m.submit(this.f54979n);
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
        p265u3.c.b(this.f54966a);
    }

    public c W(String str) throws IOException {
        return X(str, -1L);
    }

    public synchronized e c0(String str) throws IOException {
        Throwable th;
        try {
            try {
                K();
                d dVar = this.f54975j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f54989e) {
                    return null;
                }
                for (File file : dVar.f54987c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f54976k++;
                this.f54974i.append((CharSequence) "READ");
                this.f54974i.append(' ');
                this.f54974i.append((CharSequence) str);
                this.f54974i.append('\n');
                if (m0()) {
                    this.f54978m.submit(this.f54979n);
                }
                return new e(this, str, dVar.f54991g, dVar.f54987c, dVar.f54986b, null);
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f54974i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f54975j.values())) {
                if (dVar.f54990f != null) {
                    dVar.f54990f.a();
                }
            }
            V0();
            R(this.f54974i);
            this.f54974i = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
