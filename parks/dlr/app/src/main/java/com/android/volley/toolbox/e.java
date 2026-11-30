package com.android.volley.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.android.volley.v;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class e implements com.android.volley.b {
    private final Map<String, a> a = new LinkedHashMap(16, 0.75f, true);
    private long b = 0;
    private final File c;
    private final int d;

    public e(File file, int i) {
        this.c = file;
        this.d = i;
    }

    private String e(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    private void f(int i) {
        long j = i;
        if (this.b + j < this.d) {
            return;
        }
        int i2 = 0;
        if (v.b) {
            v.e("Pruning old cache entries.", new Object[0]);
        }
        long j2 = this.b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (d(value.b).delete()) {
                this.b -= value.a;
            } else {
                String str = value.b;
                v.b("Could not delete cache entry for key=%s, filename=%s", str, e(str));
            }
            it.remove();
            i2++;
            if (this.b + j < this.d * 0.9f) {
                break;
            }
        }
        if (v.b) {
            v.e("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.b - j2), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    private void g(String str, a aVar) {
        if (this.a.containsKey(str)) {
            this.b += aVar.a - this.a.get(str).a;
        } else {
            this.b += aVar.a;
        }
        this.a.put(str, aVar);
    }

    private static int h(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    static List<com.android.volley.g> i(b bVar) throws IOException {
        int iJ = j(bVar);
        List<com.android.volley.g> arrayList = iJ == 0 ? Collections.EMPTY_LIST : new ArrayList<>(iJ);
        for (int i = 0; i < iJ; i++) {
            arrayList.add(new com.android.volley.g(l(bVar).intern(), l(bVar).intern()));
        }
        return arrayList;
    }

    static int j(InputStream inputStream) throws IOException {
        return (h(inputStream) << 24) | h(inputStream) | (h(inputStream) << 8) | (h(inputStream) << 16);
    }

    static long k(InputStream inputStream) throws IOException {
        return (((long) h(inputStream)) & 255) | ((((long) h(inputStream)) & 255) << 8) | ((((long) h(inputStream)) & 255) << 16) | ((((long) h(inputStream)) & 255) << 24) | ((((long) h(inputStream)) & 255) << 32) | ((((long) h(inputStream)) & 255) << 40) | ((((long) h(inputStream)) & 255) << 48) | ((255 & ((long) h(inputStream))) << 56);
    }

    static String l(b bVar) throws IOException {
        return new String(o(bVar, k(bVar)), "UTF-8");
    }

    private void n(String str) {
        a aVarRemove = this.a.remove(str);
        if (aVarRemove != null) {
            this.b -= aVarRemove.a;
        }
    }

    static byte[] o(b bVar, long j) throws IOException {
        long jB = bVar.b();
        if (j >= 0 && j <= jB) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j + ", maxLength=" + jB);
    }

    static void p(List<com.android.volley.g> list, OutputStream outputStream) throws IOException {
        if (list == null) {
            q(outputStream, 0);
            return;
        }
        q(outputStream, list.size());
        for (com.android.volley.g gVar : list) {
            s(outputStream, gVar.a());
            s(outputStream, gVar.b());
        }
    }

    static void q(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static void r(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) j);
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static void s(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        r(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    @Override // com.android.volley.b
    public synchronized void a(String str, com.android.volley.b.a aVar) {
        f(aVar.a.length);
        File fileD = d(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(c(fileD));
            a aVar2 = new a(str, aVar);
            if (!aVar2.d(bufferedOutputStream)) {
                bufferedOutputStream.close();
                v.b("Failed to write header for %s", fileD.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.a);
            bufferedOutputStream.close();
            g(str, aVar2);
        } catch (IOException unused) {
            if (fileD.delete()) {
                return;
            }
            v.b("Could not clean up file %s", fileD.getAbsolutePath());
        }
    }

    InputStream b(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    OutputStream c(File file) throws FileNotFoundException {
        return new FileOutputStream(file);
    }

    public File d(String str) {
        return new File(this.c, e(str));
    }

    @Override // com.android.volley.b
    public synchronized com.android.volley.b.a get(String str) {
        a aVar = this.a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileD = d(str);
        try {
            b bVar = new b(new BufferedInputStream(b(fileD)), fileD.length());
            try {
                a aVarB = a.b(bVar);
                if (TextUtils.equals(str, aVarB.b)) {
                    com.android.volley.b.a aVarC = aVar.c(o(bVar, bVar.b()));
                    bVar.close();
                    return aVarC;
                }
                v.b("%s: key=%s, found=%s", fileD.getAbsolutePath(), str, aVarB.b);
                n(str);
                bVar.close();
                return null;
            } catch (Throwable th) {
                bVar.close();
                throw th;
            }
        } catch (IOException e) {
            v.b("%s: %s", fileD.getAbsolutePath(), e.toString());
            m(str);
            return null;
        }
    }

    @Override // com.android.volley.b
    public synchronized void initialize() {
        try {
            if (!this.c.exists()) {
                if (!this.c.mkdirs()) {
                    v.c("Unable to create cache dir %s", this.c.getAbsolutePath());
                }
                return;
            }
            File[] fileArrListFiles = this.c.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    long length = file.length();
                    b bVar = new b(new BufferedInputStream(b(file)), length);
                    try {
                        a aVarB = a.b(bVar);
                        aVarB.a = length;
                        g(aVarB.b, aVarB);
                        bVar.close();
                    } catch (Throwable th) {
                        bVar.close();
                        throw th;
                    }
                } catch (IOException unused) {
                    file.delete();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void m(String str) {
        boolean zDelete = d(str).delete();
        n(str);
        if (!zDelete) {
            v.b("Could not delete cache entry for key=%s, filename=%s", str, e(str));
        }
    }

    static class b extends FilterInputStream {
        private final long a;
        private long b;

        b(InputStream inputStream, long j) {
            super(inputStream);
            this.a = j;
        }

        long b() {
            return this.a - this.b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.b++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.b += (long) i3;
            }
            return i3;
        }
    }

    static class a {
        long a;
        final String b;
        final String c;
        final long d;
        final long e;
        final long f;
        final long g;
        final List<com.android.volley.g> h;

        private a(String str, String str2, long j, long j2, long j3, long j4, List<com.android.volley.g> list) {
            this.b = str;
            this.c = "".equals(str2) ? null : str2;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = list;
        }

        private static List<com.android.volley.g> a(com.android.volley.b.a aVar) {
            List<com.android.volley.g> list = aVar.h;
            return list != null ? list : f.g(aVar.g);
        }

        static a b(b bVar) throws IOException {
            if (e.j(bVar) == 538247942) {
                return new a(e.l(bVar), e.l(bVar), e.k(bVar), e.k(bVar), e.k(bVar), e.k(bVar), e.i(bVar));
            }
            throw new IOException();
        }

        com.android.volley.b.a c(byte[] bArr) {
            com.android.volley.b.a aVar = new com.android.volley.b.a();
            aVar.a = bArr;
            aVar.b = this.c;
            aVar.c = this.d;
            aVar.d = this.e;
            aVar.e = this.f;
            aVar.f = this.g;
            aVar.g = f.h(this.h);
            aVar.h = Collections.unmodifiableList(this.h);
            return aVar;
        }

        boolean d(OutputStream outputStream) {
            try {
                e.q(outputStream, 538247942);
                e.s(outputStream, this.b);
                String str = this.c;
                if (str == null) {
                    str = "";
                }
                e.s(outputStream, str);
                e.r(outputStream, this.d);
                e.r(outputStream, this.e);
                e.r(outputStream, this.f);
                e.r(outputStream, this.g);
                e.p(this.h, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e) {
                v.b("%s", e.toString());
                return false;
            }
        }

        a(String str, com.android.volley.b.a aVar) {
            this(str, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, a(aVar));
            this.a = aVar.a.length;
        }
    }
}
