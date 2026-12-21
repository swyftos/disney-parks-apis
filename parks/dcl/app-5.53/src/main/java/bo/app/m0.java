package bo.app;

import android.content.res.AssetFileDescriptor;
import com.braze.support.BrazeLogger;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class m0 {
    static final Pattern o = Pattern.compile("[a-z0-9_-]{1,120}");
    private static final String p = BrazeLogger.getBrazeLogTag(m0.class);
    private static final OutputStream q = new b();
    private final File a;
    private final File b;
    private final File c;
    private final File d;
    private final int e;
    private long f;
    private final int g;
    private Writer i;
    private int k;
    private long h = 0;
    private final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);
    private long l = 0;
    final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final Callable n = new a();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (m0.this) {
                try {
                    if (m0.this.i == null) {
                        return null;
                    }
                    m0.this.i();
                    if (m0.this.e()) {
                        m0.this.h();
                        m0.this.k = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }
    }

    public final class c {
        private final z0 a;
        private final boolean[] b;
        private boolean c;
        private boolean d;

        private class a extends FilterOutputStream {
            /* synthetic */ a(c cVar, OutputStream outputStream, a aVar) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            private a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }
        }

        /* synthetic */ c(m0 m0Var, z0 z0Var, a aVar) {
            this(z0Var);
        }

        private c(z0 z0Var) {
            this.a = z0Var;
            this.b = z0Var.c ? null : new boolean[m0.this.g];
        }

        public void b() {
            if (this.c) {
                m0.this.a(this, false);
                m0.this.d(this.a.a);
            } else {
                m0.this.a(this, true);
            }
            this.d = true;
        }

        public OutputStream a(int i) {
            FileOutputStream fileOutputStream;
            a aVar;
            if (i < 0 || i >= m0.this.g) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + m0.this.g);
            }
            synchronized (m0.this) {
                try {
                    z0 z0Var = this.a;
                    if (z0Var.d == this) {
                        if (!z0Var.c) {
                            this.b[i] = true;
                        }
                        File fileB = z0Var.b(i);
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused) {
                            m0.this.a.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(fileB);
                            } catch (FileNotFoundException unused2) {
                                return m0.q;
                            }
                        }
                        aVar = new a(this, fileOutputStream, null);
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public void a() {
            m0.this.a(this, false);
        }
    }

    public final class d implements Closeable {
        private final String a;
        private final long b;
        private final InputStream[] c;
        private final long[] d;

        /* synthetic */ d(m0 m0Var, String str, long j, InputStream[] inputStreamArr, long[] jArr, a aVar) {
            this(str, j, inputStreamArr, jArr);
        }

        public InputStream a(int i) {
            return this.c[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.c) {
                y6.a(inputStream);
            }
        }

        private d(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.a = str;
            this.b = j;
            this.c = inputStreamArr;
            this.d = jArr;
        }
    }

    private m0(File file, int i, int i2, long j) {
        this.a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.g = i2;
        this.f = j;
    }

    private void g() {
        x5 x5Var = new x5(new FileInputStream(this.b), y6.a);
        try {
            String strC = x5Var.c();
            String strC2 = x5Var.c();
            String strC3 = x5Var.c();
            String strC4 = x5Var.c();
            String strC5 = x5Var.c();
            if (!"libcore.io.DiskLruCache".equals(strC) || !"1".equals(strC2) || !Integer.toString(this.e).equals(strC3) || !Integer.toString(this.g).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + ", " + strC2 + ", " + strC4 + ", " + strC5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    c(x5Var.c());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    if (x5Var.b()) {
                        h();
                    } else {
                        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), y6.a));
                    }
                    y6.a(x5Var);
                    return;
                }
            }
        } catch (Throwable th) {
            y6.a(x5Var);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        try {
            Writer writer = this.i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), y6.a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (z0 z0Var : this.j.values()) {
                    if (z0Var.d != null) {
                        bufferedWriter.write("DIRTY " + z0Var.a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + z0Var.a + z0Var.a() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.b.exists()) {
                    a(this.b, this.d, true);
                }
                a(this.c, this.b, false);
                this.d.delete();
                this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), y6.a));
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        while (this.h > this.f) {
            d((String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey());
        }
    }

    private void c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        z0 z0Var = (z0) this.j.get(strSubstring);
        if (z0Var == null) {
            z0Var = new z0(strSubstring, this.g, this.a);
            this.j.put(strSubstring, z0Var);
        }
        a aVar = null;
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            z0Var.c = true;
            z0Var.d = null;
            z0Var.b(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            z0Var.d = new c(this, z0Var, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        int i = this.k;
        return i >= 2000 && i >= this.j.size();
    }

    private void f() throws IOException {
        a(this.c);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            z0 z0Var = (z0) it.next();
            int i = 0;
            if (z0Var.d == null) {
                while (i < this.g) {
                    this.h += z0Var.b[i];
                    i++;
                }
            } else {
                z0Var.d = null;
                while (i < this.g) {
                    a(z0Var.a(i));
                    a(z0Var.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized d b(String str) throws Throwable {
        Object fileInputStream;
        Throwable th;
        AssetFileDescriptor.AutoCloseInputStream autoCloseInputStream;
        try {
            b();
            e(str);
            z0 z0Var = (z0) this.j.get(str);
            if (z0Var == null) {
                return null;
            }
            if (!z0Var.c) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.g];
            for (int i = 0; i < this.g; i++) {
                try {
                    try {
                        try {
                            fileInputStream = new FileInputStream(z0Var.a(i));
                            inputStreamArr[i] = fileInputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = this;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                    }
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < this.g && (autoCloseInputStream = inputStreamArr[i2]) != 0; i2++) {
                        y6.a(autoCloseInputStream);
                    }
                    return null;
                }
            }
            this.k++;
            this.i.append((CharSequence) ("READ " + str + '\n'));
            if (e()) {
                this.m.submit(this.n);
            }
            return new d(this, str, z0Var.e, inputStreamArr, z0Var.b, null);
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = this;
        }
        th = th;
        throw th;
    }

    public synchronized boolean d(String str) {
        try {
            b();
            e(str);
            z0 z0Var = (z0) this.j.get(str);
            if (z0Var != null && z0Var.d == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileA = z0Var.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException("failed to delete " + fileA);
                    }
                    long j = this.h;
                    long[] jArr = z0Var.b;
                    this.h = j - jArr[i];
                    jArr[i] = 0;
                }
                this.k++;
                this.i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.j.remove(str);
                if (e()) {
                    this.m.submit(this.n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void e(String str) {
        if (o.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public static m0 a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    a(file2, file3, false);
                }
            }
            m0 m0Var = new m0(file, i, i2, j);
            if (m0Var.b.exists()) {
                try {
                    m0Var.g();
                    m0Var.f();
                    return m0Var;
                } catch (IOException e) {
                    BrazeLogger.w(p, "DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    m0Var.d();
                }
            }
            file.mkdirs();
            m0 m0Var2 = new m0(file, i, i2, j);
            m0Var2.h();
            return m0Var2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public void d() throws IOException {
        c();
        y6.a(this.a);
    }

    private static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized void c() {
        try {
            if (this.i == null) {
                return;
            }
            Iterator it = new ArrayList(this.j.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((z0) it.next()).d;
                if (cVar != null) {
                    cVar.a();
                }
            }
            i();
            this.i.close();
            this.i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public c a(String str) {
        return a(str, -1L);
    }

    private synchronized c a(String str, long j) {
        b();
        e(str);
        z0 z0Var = (z0) this.j.get(str);
        a aVar = null;
        if (j != -1 && (z0Var == null || z0Var.e != j)) {
            return null;
        }
        if (z0Var == null) {
            z0Var = new z0(str, this.g, this.a);
            this.j.put(str, z0Var);
        } else if (z0Var.d != null) {
            return null;
        }
        c cVar = new c(this, z0Var, aVar);
        z0Var.d = cVar;
        this.i.write("DIRTY " + str + '\n');
        this.i.flush();
        return cVar;
    }

    private void b() {
        if (this.i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(c cVar, boolean z) {
        z0 z0Var = cVar.a;
        if (z0Var.d == cVar) {
            if (z && !z0Var.c) {
                for (int i = 0; i < this.g; i++) {
                    if (cVar.b[i]) {
                        if (!z0Var.b(i).exists()) {
                            cVar.a();
                            return;
                        }
                    } else {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                }
            }
            for (int i2 = 0; i2 < this.g; i2++) {
                File fileB = z0Var.b(i2);
                if (z) {
                    if (fileB.exists()) {
                        File fileA = z0Var.a(i2);
                        fileB.renameTo(fileA);
                        long j = z0Var.b[i2];
                        long length = fileA.length();
                        z0Var.b[i2] = length;
                        this.h = (this.h - j) + length;
                    }
                } else {
                    a(fileB);
                }
            }
            this.k++;
            z0Var.d = null;
            if (z0Var.c | z) {
                z0Var.c = true;
                this.i.write("CLEAN " + z0Var.a + z0Var.a() + '\n');
                if (z) {
                    long j2 = this.l;
                    this.l = 1 + j2;
                    z0Var.e = j2;
                }
            } else {
                this.j.remove(z0Var.a);
                this.i.write("REMOVE " + z0Var.a + '\n');
            }
            this.i.flush();
            if (this.h > this.f || e()) {
                this.m.submit(this.n);
            }
            return;
        }
        throw new IllegalStateException();
    }
}
