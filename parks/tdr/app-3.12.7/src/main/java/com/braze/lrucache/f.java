package com.braze.lrucache;

import com.braze.support.BrazeLogger;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f24015o = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f24016p = BrazeLogger.getBrazeLogTag((Class<?>) f.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f24017q = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f24018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f24019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f24020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f24021d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f24026i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f24028k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f24025h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f24027j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f24029l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f24030m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f24031n = new a(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24022e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24024g = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24023f = 52428800;

    public f(File file) {
        this.f24018a = file;
        this.f24019b = new File(file, "journal");
        this.f24020c = new File(file, "journal.tmp");
        this.f24021d = new File(file, "journal.bkp");
    }

    public final d a(String str) {
        synchronized (this) {
            try {
                if (this.f24026i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                if (!f24015o.matcher(str).matches()) {
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
                }
                g gVar = (g) this.f24027j.get(str);
                if (gVar == null) {
                    gVar = new g(str, this.f24024g, this.f24018a);
                    this.f24027j.put(str, gVar);
                } else if (gVar.f24035d != null) {
                    return null;
                }
                d dVar = new d(this, gVar);
                gVar.f24035d = dVar;
                this.f24026i.write("DIRTY " + str + '\n');
                this.f24026i.flush();
                return dVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() throws IOException {
        File file = this.f24020c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.f24027j.values().iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            int i10 = 0;
            if (gVar.f24035d == null) {
                while (i10 < this.f24024g) {
                    this.f24025h += gVar.f24033b[i10];
                    i10++;
                }
            } else {
                gVar.f24035d = null;
                while (i10 < this.f24024g) {
                    File file2 = new File(gVar.f24037f, gVar.f24032a + "." + i10);
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    File fileA = gVar.a(i10);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException();
                    }
                    i10++;
                }
                it.remove();
            }
        }
    }

    public final void c() {
        i iVar = new i(new FileInputStream(this.f24019b), j.f24044a);
        try {
            String strA = iVar.a();
            String strA2 = iVar.a();
            String strA3 = iVar.a();
            String strA4 = iVar.a();
            String strA5 = iVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f24022e).equals(strA3) || !Integer.toString(this.f24024g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    c(iVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.f24028k = i10 - this.f24027j.size();
                    if (iVar.f24043e == -1) {
                        d();
                    } else {
                        this.f24026i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24019b, true), j.f24044a));
                    }
                    try {
                        iVar.close();
                        return;
                    } catch (RuntimeException e10) {
                        throw e10;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                iVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final synchronized void d() {
        try {
            BufferedWriter bufferedWriter = this.f24026i;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24020c), j.f24044a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f24022e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f24024g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (g gVar : this.f24027j.values()) {
                    if (gVar.f24035d != null) {
                        bufferedWriter2.write("DIRTY " + gVar.f24032a + '\n');
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("CLEAN ");
                        sb2.append(gVar.f24032a);
                        StringBuilder sb3 = new StringBuilder();
                        for (long j10 : gVar.f24033b) {
                            sb3.append(' ');
                            sb3.append(j10);
                        }
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        bufferedWriter2.write(sb2.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.f24019b.exists()) {
                    File file = this.f24019b;
                    File file2 = this.f24021d;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (!this.f24020c.renameTo(this.f24019b)) {
                    throw new IOException();
                }
                this.f24021d.delete();
                this.f24026i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24019b, true), j.f24044a));
            } catch (Throwable th) {
                try {
                    bufferedWriter2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized void a(d dVar, boolean z10) {
        g gVar = dVar.f24010a;
        if (gVar.f24035d == dVar) {
            if (z10 && !gVar.f24034c) {
                for (int i10 = 0; i10 < this.f24024g; i10++) {
                    if (dVar.f24011b[i10]) {
                        if (!gVar.a(i10).exists()) {
                            dVar.f24013d.a(dVar, false);
                            return;
                        }
                    } else {
                        dVar.f24013d.a(dVar, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f24024g; i11++) {
                File fileA = gVar.a(i11);
                if (z10) {
                    if (fileA.exists()) {
                        File file = new File(gVar.f24037f, gVar.f24032a + "." + i11);
                        fileA.renameTo(file);
                        long j10 = gVar.f24033b[i11];
                        long length = file.length();
                        gVar.f24033b[i11] = length;
                        this.f24025h = (this.f24025h - j10) + length;
                    }
                } else if (fileA.exists() && !fileA.delete()) {
                    throw new IOException();
                }
            }
            this.f24028k++;
            gVar.f24035d = null;
            if (gVar.f24034c | z10) {
                gVar.f24034c = true;
                BufferedWriter bufferedWriter = this.f24026i;
                StringBuilder sb2 = new StringBuilder("CLEAN ");
                sb2.append(gVar.f24032a);
                StringBuilder sb3 = new StringBuilder();
                for (long j11 : gVar.f24033b) {
                    sb3.append(' ');
                    sb3.append(j11);
                }
                sb2.append(sb3.toString());
                sb2.append('\n');
                bufferedWriter.write(sb2.toString());
                if (z10) {
                    this.f24029l++;
                }
            } else {
                this.f24027j.remove(gVar.f24032a);
                this.f24026i.write("REMOVE " + gVar.f24032a + '\n');
            }
            this.f24026i.flush();
            if (this.f24025h > this.f24023f || a()) {
                this.f24030m.submit(this.f24031n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public final synchronized e b(String str) {
        InputStream inputStream;
        if (this.f24026i != null) {
            if (f24015o.matcher(str).matches()) {
                g gVar = (g) this.f24027j.get(str);
                if (gVar == null) {
                    return null;
                }
                if (!gVar.f24034c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.f24024g];
                for (int i10 = 0; i10 < this.f24024g; i10++) {
                    try {
                        inputStreamArr[i10] = new FileInputStream(new File(gVar.f24037f, gVar.f24032a + "." + i10));
                    } catch (FileNotFoundException unused) {
                        for (int i11 = 0; i11 < this.f24024g && (inputStream = inputStreamArr[i11]) != null; i11++) {
                            Charset charset = j.f24044a;
                            try {
                                inputStream.close();
                            } catch (RuntimeException e10) {
                                throw e10;
                            } catch (Exception unused2) {
                            }
                        }
                        return null;
                    }
                }
                this.f24028k++;
                this.f24026i.append((CharSequence) ("READ " + str + '\n'));
                if (a()) {
                    this.f24030m.submit(this.f24031n);
                }
                return new e(inputStreamArr);
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
        throw new IllegalStateException("cache is closed");
    }

    public final void c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf != -1) {
            int i10 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(32, i10);
            if (iIndexOf2 == -1) {
                strSubstring = str.substring(i10);
                if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                    this.f24027j.remove(strSubstring);
                    return;
                }
            } else {
                strSubstring = str.substring(i10, iIndexOf2);
            }
            g gVar = (g) this.f24027j.get(strSubstring);
            if (gVar == null) {
                gVar = new g(strSubstring, this.f24024g, this.f24018a);
                this.f24027j.put(strSubstring, gVar);
            }
            if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
                String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
                gVar.f24034c = true;
                gVar.f24035d = null;
                if (strArrSplit.length == gVar.f24036e) {
                    for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                        try {
                            gVar.f24033b[i11] = Long.parseLong(strArrSplit[i11]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                gVar.f24035d = new d(this, gVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized void d(String str) {
        try {
            if (this.f24026i != null) {
                if (f24015o.matcher(str).matches()) {
                    g gVar = (g) this.f24027j.get(str);
                    if (gVar != null && gVar.f24035d == null) {
                        for (int i10 = 0; i10 < this.f24024g; i10++) {
                            File file = new File(gVar.f24037f, gVar.f24032a + "." + i10);
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j10 = this.f24025h;
                            long[] jArr = gVar.f24033b;
                            this.f24025h = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.f24028k++;
                        this.f24026i.append((CharSequence) ("REMOVE " + str + '\n'));
                        this.f24027j.remove(str);
                        if (a()) {
                            this.f24030m.submit(this.f24031n);
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
            }
            throw new IllegalStateException("cache is closed");
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean a() {
        int i10 = this.f24028k;
        return i10 >= 2000 && i10 >= this.f24027j.size();
    }
}
