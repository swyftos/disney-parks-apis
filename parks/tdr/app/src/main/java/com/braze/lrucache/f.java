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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f14537o = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f14538p = BrazeLogger.getBrazeLogTag((Class<?>) f.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f14539q = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f14540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f14541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f14542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f14543d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f14548i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14550k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f14547h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f14549j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f14551l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f14552m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f14553n = new a(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14544e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14546g = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f14545f = 52428800;

    public f(File file) {
        this.f14540a = file;
        this.f14541b = new File(file, "journal");
        this.f14542c = new File(file, "journal.tmp");
        this.f14543d = new File(file, "journal.bkp");
    }

    public final d a(String str) {
        synchronized (this) {
            try {
                if (this.f14548i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                if (!f14537o.matcher(str).matches()) {
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
                }
                g gVar = (g) this.f14549j.get(str);
                if (gVar == null) {
                    gVar = new g(str, this.f14546g, this.f14540a);
                    this.f14549j.put(str, gVar);
                } else if (gVar.f14557d != null) {
                    return null;
                }
                d dVar = new d(this, gVar);
                gVar.f14557d = dVar;
                this.f14548i.write("DIRTY " + str + '\n');
                this.f14548i.flush();
                return dVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() throws IOException {
        File file = this.f14542c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.f14549j.values().iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            int i5 = 0;
            if (gVar.f14557d == null) {
                while (i5 < this.f14546g) {
                    this.f14547h += gVar.f14555b[i5];
                    i5++;
                }
            } else {
                gVar.f14557d = null;
                while (i5 < this.f14546g) {
                    File file2 = new File(gVar.f14559f, gVar.f14554a + "." + i5);
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    File fileA = gVar.a(i5);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException();
                    }
                    i5++;
                }
                it.remove();
            }
        }
    }

    public final void c() {
        i iVar = new i(new FileInputStream(this.f14541b), j.f14566a);
        try {
            String strA = iVar.a();
            String strA2 = iVar.a();
            String strA3 = iVar.a();
            String strA4 = iVar.a();
            String strA5 = iVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f14544e).equals(strA3) || !Integer.toString(this.f14546g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i5 = 0;
            while (true) {
                try {
                    c(iVar.a());
                    i5++;
                } catch (EOFException unused) {
                    this.f14550k = i5 - this.f14549j.size();
                    if (iVar.f14565e == -1) {
                        d();
                    } else {
                        this.f14548i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14541b, true), j.f14566a));
                    }
                    try {
                        iVar.close();
                        return;
                    } catch (RuntimeException e5) {
                        throw e5;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                iVar.close();
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final synchronized void d() {
        try {
            BufferedWriter bufferedWriter = this.f14548i;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14542c), j.f14566a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f14544e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f14546g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (g gVar : this.f14549j.values()) {
                    if (gVar.f14557d != null) {
                        bufferedWriter2.write("DIRTY " + gVar.f14554a + '\n');
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("CLEAN ");
                        sb.append(gVar.f14554a);
                        StringBuilder sb2 = new StringBuilder();
                        for (long j5 : gVar.f14555b) {
                            sb2.append(' ');
                            sb2.append(j5);
                        }
                        sb.append(sb2.toString());
                        sb.append('\n');
                        bufferedWriter2.write(sb.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.f14541b.exists()) {
                    File file = this.f14541b;
                    File file2 = this.f14543d;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (!this.f14542c.renameTo(this.f14541b)) {
                    throw new IOException();
                }
                this.f14543d.delete();
                this.f14548i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14541b, true), j.f14566a));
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

    public final synchronized void a(d dVar, boolean z4) {
        g gVar = dVar.f14532a;
        if (gVar.f14557d == dVar) {
            if (z4 && !gVar.f14556c) {
                for (int i5 = 0; i5 < this.f14546g; i5++) {
                    if (dVar.f14533b[i5]) {
                        if (!gVar.a(i5).exists()) {
                            dVar.f14535d.a(dVar, false);
                            return;
                        }
                    } else {
                        dVar.f14535d.a(dVar, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i5);
                    }
                }
            }
            for (int i6 = 0; i6 < this.f14546g; i6++) {
                File fileA = gVar.a(i6);
                if (z4) {
                    if (fileA.exists()) {
                        File file = new File(gVar.f14559f, gVar.f14554a + "." + i6);
                        fileA.renameTo(file);
                        long j5 = gVar.f14555b[i6];
                        long length = file.length();
                        gVar.f14555b[i6] = length;
                        this.f14547h = (this.f14547h - j5) + length;
                    }
                } else if (fileA.exists() && !fileA.delete()) {
                    throw new IOException();
                }
            }
            this.f14550k++;
            gVar.f14557d = null;
            if (gVar.f14556c | z4) {
                gVar.f14556c = true;
                BufferedWriter bufferedWriter = this.f14548i;
                StringBuilder sb = new StringBuilder("CLEAN ");
                sb.append(gVar.f14554a);
                StringBuilder sb2 = new StringBuilder();
                for (long j6 : gVar.f14555b) {
                    sb2.append(' ');
                    sb2.append(j6);
                }
                sb.append(sb2.toString());
                sb.append('\n');
                bufferedWriter.write(sb.toString());
                if (z4) {
                    this.f14551l++;
                }
            } else {
                this.f14549j.remove(gVar.f14554a);
                this.f14548i.write("REMOVE " + gVar.f14554a + '\n');
            }
            this.f14548i.flush();
            if (this.f14547h > this.f14545f || a()) {
                this.f14552m.submit(this.f14553n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public final synchronized e b(String str) {
        InputStream inputStream;
        if (this.f14548i != null) {
            if (f14537o.matcher(str).matches()) {
                g gVar = (g) this.f14549j.get(str);
                if (gVar == null) {
                    return null;
                }
                if (!gVar.f14556c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.f14546g];
                for (int i5 = 0; i5 < this.f14546g; i5++) {
                    try {
                        inputStreamArr[i5] = new FileInputStream(new File(gVar.f14559f, gVar.f14554a + "." + i5));
                    } catch (FileNotFoundException unused) {
                        for (int i6 = 0; i6 < this.f14546g && (inputStream = inputStreamArr[i6]) != null; i6++) {
                            Charset charset = j.f14566a;
                            try {
                                inputStream.close();
                            } catch (RuntimeException e5) {
                                throw e5;
                            } catch (Exception unused2) {
                            }
                        }
                        return null;
                    }
                }
                this.f14550k++;
                this.f14548i.append((CharSequence) ("READ " + str + '\n'));
                if (a()) {
                    this.f14552m.submit(this.f14553n);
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
            int i5 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(32, i5);
            if (iIndexOf2 == -1) {
                strSubstring = str.substring(i5);
                if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                    this.f14549j.remove(strSubstring);
                    return;
                }
            } else {
                strSubstring = str.substring(i5, iIndexOf2);
            }
            g gVar = (g) this.f14549j.get(strSubstring);
            if (gVar == null) {
                gVar = new g(strSubstring, this.f14546g, this.f14540a);
                this.f14549j.put(strSubstring, gVar);
            }
            if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
                String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
                gVar.f14556c = true;
                gVar.f14557d = null;
                if (strArrSplit.length == gVar.f14558e) {
                    for (int i6 = 0; i6 < strArrSplit.length; i6++) {
                        try {
                            gVar.f14555b[i6] = Long.parseLong(strArrSplit[i6]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                gVar.f14557d = new d(this, gVar);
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
            if (this.f14548i != null) {
                if (f14537o.matcher(str).matches()) {
                    g gVar = (g) this.f14549j.get(str);
                    if (gVar != null && gVar.f14557d == null) {
                        for (int i5 = 0; i5 < this.f14546g; i5++) {
                            File file = new File(gVar.f14559f, gVar.f14554a + "." + i5);
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j5 = this.f14547h;
                            long[] jArr = gVar.f14555b;
                            this.f14547h = j5 - jArr[i5];
                            jArr[i5] = 0;
                        }
                        this.f14550k++;
                        this.f14548i.append((CharSequence) ("REMOVE " + str + '\n'));
                        this.f14549j.remove(str);
                        if (a()) {
                            this.f14552m.submit(this.f14553n);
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
        int i5 = this.f14550k;
        return i5 >= 2000 && i5 >= this.f14549j.size();
    }
}
