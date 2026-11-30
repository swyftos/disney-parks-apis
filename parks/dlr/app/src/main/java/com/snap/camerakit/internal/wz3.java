package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wz3 implements Closeable {
    public static final Pattern o = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final lk2 p = new lk2();
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final long f;
    public BufferedWriter i;
    public int k;
    public long h = 0;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);
    public long l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final ma2 n = new ma2(this);
    public final int e = 1;
    public final int g = 1;

    public wz3(File file, long j) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
    }

    public static wz3 a(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file3)) {
                throw new IOException();
            }
        }
        wz3 wz3Var = new wz3(file, j);
        if (wz3Var.b.exists()) {
            try {
                wz3Var.O();
                wz3Var.K();
                wz3Var.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(wz3Var.b, true), zu2.a));
                return wz3Var;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                wz3Var.close();
                zu2.a(wz3Var.a);
            }
        }
        file.mkdirs();
        wz3 wz3Var2 = new wz3(file, j);
        wz3Var2.P();
        return wz3Var2;
    }

    public static void b(wz3 wz3Var, t43 t43Var, boolean z) {
        synchronized (wz3Var) {
            ve3 ve3Var = t43Var.a;
            if (ve3Var.d != t43Var) {
                throw new IllegalStateException();
            }
            if (z && !ve3Var.c) {
                for (int i = 0; i < wz3Var.g; i++) {
                    if (!t43Var.b[i]) {
                        b(t43Var.d, t43Var, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!ve3Var.b(i).exists()) {
                        b(t43Var.d, t43Var, false);
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < wz3Var.g; i2++) {
                File fileB = ve3Var.b(i2);
                if (z) {
                    if (fileB.exists()) {
                        File fileA = ve3Var.a(i2);
                        fileB.renameTo(fileA);
                        long j = ve3Var.b[i2];
                        long length = fileA.length();
                        ve3Var.b[i2] = length;
                        wz3Var.h = (wz3Var.h - j) + length;
                    }
                } else if (fileB.exists() && !fileB.delete()) {
                    throw new IOException();
                }
            }
            wz3Var.k++;
            ve3Var.d = null;
            if (ve3Var.c || z) {
                ve3Var.c = true;
                BufferedWriter bufferedWriter = wz3Var.i;
                StringBuilder sb = new StringBuilder("CLEAN ");
                sb.append(ve3Var.a);
                StringBuilder sb2 = new StringBuilder();
                for (long j2 : ve3Var.b) {
                    sb2.append(' ');
                    sb2.append(j2);
                }
                sb.append(sb2.toString());
                sb.append('\n');
                bufferedWriter.write(sb.toString());
                if (z) {
                    wz3Var.l++;
                }
            } else {
                wz3Var.j.remove(ve3Var.a);
                wz3Var.i.write("REMOVE " + ve3Var.a + '\n');
            }
            wz3Var.i.flush();
            if (wz3Var.h > wz3Var.f || wz3Var.H()) {
                wz3Var.m.submit(wz3Var.n);
            }
        }
    }

    public final synchronized void D(String str) {
        try {
            if (this.i == null) {
                throw new IllegalStateException("cache is closed");
            }
            if (!o.matcher(str).matches()) {
                throw new IllegalArgumentException(t74.a("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\""));
            }
            ve3 ve3Var = (ve3) this.j.get(str);
            if (ve3Var != null && ve3Var.d == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileA = ve3Var.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException("failed to delete " + fileA);
                    }
                    long j = this.h;
                    long[] jArr = ve3Var.b;
                    this.h = j - jArr[i];
                    jArr[i] = 0;
                }
                this.k++;
                this.i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.j.remove(str);
                if (H()) {
                    this.m.submit(this.n);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean H() {
        int i = this.k;
        return i >= 2000 && i >= this.j.size();
    }

    public final void K() throws IOException {
        File file = this.c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            ve3 ve3Var = (ve3) it.next();
            int i = 0;
            if (ve3Var.d == null) {
                while (i < this.g) {
                    this.h += ve3Var.b[i];
                    i++;
                }
            } else {
                ve3Var.d = null;
                while (i < this.g) {
                    File fileA = ve3Var.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException();
                    }
                    File fileB = ve3Var.b(i);
                    if (fileB.exists() && !fileB.delete()) {
                        throw new IOException();
                    }
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void O() {
        d13 d13Var = new d13(new FileInputStream(this.b), zu2.a);
        try {
            String strB = d13Var.b();
            String strB2 = d13Var.b();
            String strB3 = d13Var.b();
            String strB4 = d13Var.b();
            String strB5 = d13Var.b();
            if (!"libcore.io.DiskLruCache".equals(strB) || !"1".equals(strB2) || !Integer.toString(this.e).equals(strB3) || !Integer.toString(this.g).equals(strB4) || !Utils.Str.EMPTY_STRING.equals(strB5)) {
                throw new IOException("unexpected journal header: [" + strB + ", " + strB2 + ", " + strB4 + ", " + strB5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    w(d13Var.b());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    try {
                        d13Var.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                d13Var.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final synchronized void P() {
        try {
            BufferedWriter bufferedWriter = this.i;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), zu2.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (ve3 ve3Var : this.j.values()) {
                    if (ve3Var.d != null) {
                        bufferedWriter2.write("DIRTY " + ve3Var.a + '\n');
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("CLEAN ");
                        sb.append(ve3Var.a);
                        StringBuilder sb2 = new StringBuilder();
                        for (long j : ve3Var.b) {
                            sb2.append(' ');
                            sb2.append(j);
                        }
                        sb.append(sb2.toString());
                        sb.append('\n');
                        bufferedWriter2.write(sb.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.b.exists()) {
                    File file = this.b;
                    File file2 = this.d;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (!this.c.renameTo(this.b)) {
                    throw new IOException();
                }
                this.d.delete();
                this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), zu2.a));
            } catch (Throwable th) {
                bufferedWriter2.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.i == null) {
                return;
            }
            Iterator it = new ArrayList(this.j.values()).iterator();
            while (it.hasNext()) {
                t43 t43Var = ((ve3) it.next()).d;
                if (t43Var != null) {
                    b(t43Var.d, t43Var, false);
                }
            }
            while (this.h > this.f) {
                D((String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey());
            }
            this.i.close();
            this.i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long n() {
        return this.f;
    }

    public final t43 q(String str) {
        synchronized (this) {
            try {
                if (this.i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                if (!o.matcher(str).matches()) {
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
                }
                ve3 ve3Var = (ve3) this.j.get(str);
                if (ve3Var == null) {
                    ve3Var = new ve3(this, str);
                    this.j.put(str, ve3Var);
                } else if (ve3Var.d != null) {
                    return null;
                }
                t43 t43Var = new t43(this, ve3Var);
                ve3Var.d = t43Var;
                this.i.write("DIRTY " + str + '\n');
                this.i.flush();
                return t43Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized pp3 u(String str) {
        InputStream inputStream;
        if (this.i == null) {
            throw new IllegalStateException("cache is closed");
        }
        if (!o.matcher(str).matches()) {
            throw new IllegalArgumentException(t74.a("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\""));
        }
        ve3 ve3Var = (ve3) this.j.get(str);
        if (ve3Var == null) {
            return null;
        }
        if (!ve3Var.c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.g];
        for (int i = 0; i < this.g; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(ve3Var.a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.g && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    Charset charset = zu2.a;
                    try {
                        inputStream.close();
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                    }
                }
                return null;
            }
        }
        this.k++;
        this.i.append((CharSequence) ("READ " + str + '\n'));
        if (H()) {
            this.m.submit(this.n);
        }
        return new pp3(inputStreamArr, ve3Var.b);
    }

    public final void w(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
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
        ve3 ve3Var = (ve3) this.j.get(strSubstring);
        if (ve3Var == null) {
            ve3Var = new ve3(this, strSubstring);
            this.j.put(strSubstring, ve3Var);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                ve3Var.d = new t43(this, ve3Var);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(Constants.SINGLE_SPACE);
        ve3Var.c = true;
        ve3Var.d = null;
        if (strArrSplit.length != ve3Var.e.g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                ve3Var.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }
}
