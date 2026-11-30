package com.baidu.location.b;

import android.location.Location;
import com.baidu.location.Jni;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ArrayList<String> f11115a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList<String> f11116b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ArrayList<String> f11117c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f11118d = com.baidu.location.e.h.a + "/yo.dat";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f11119e = com.baidu.location.e.h.a + "/yoh.dat";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f11120f = com.baidu.location.e.h.a + "/yom.dat";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f11121g = com.baidu.location.e.h.a + "/yol.dat";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f11122h = com.baidu.location.e.h.a + "/yor.dat";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static File f11123i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f11124j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f11125k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f11126l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f11127m = 2048;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static double f11128n = 0.0d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static double f11129o = 0.1d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static double f11130p = 30.0d;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static double f11131q = 100.0d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f11132r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f11133s = 64;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f11134t = 128;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Location f11135u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Location f11136v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Location f11137w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static com.baidu.location.c.m f11138x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static b0 f11139y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static long f11140z = 0;
    private a A;
    private int B;
    long C = 0;

    private class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f11141o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11142p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f11143q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private ArrayList<String> f11144r = new ArrayList<>();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f11145s = true;

        public a() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        public void a() {
            Map map;
            StringBuilder sb;
            String str;
            if (this.f11142p != 1) {
                ((com.baidu.location.e.g) this).c = com.baidu.location.e.i.d();
            }
            ((com.baidu.location.e.g) this).d = 2;
            if (this.f11144r != null) {
                for (int i6 = 0; i6 < this.f11144r.size(); i6++) {
                    if (this.f11142p == 1) {
                        map = ((com.baidu.location.e.g) this).g;
                        sb = new StringBuilder();
                        str = "cldc[";
                    } else {
                        map = ((com.baidu.location.e.g) this).g;
                        sb = new StringBuilder();
                        str = "cltr[";
                    }
                    sb.append(str);
                    sb.append(i6);
                    sb.append("]");
                    map.put(sb.toString(), this.f11144r.get(i6));
                }
                ((com.baidu.location.e.g) this).g.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
                if (this.f11142p != 1) {
                    ((com.baidu.location.e.g) this).g.put("qt", "cltrg");
                }
            }
        }

        public synchronized void b() {
            ExecutorService executorServiceC;
            String strD;
            String strD2;
            int i6;
            try {
                if (this.f11141o) {
                    return;
                }
                int i7 = com.baidu.location.e.g.b;
                if (i7 > 4 && (i6 = this.f11143q) < i7) {
                    this.f11143q = i6 + 1;
                    return;
                }
                this.f11143q = 0;
                this.f11141o = true;
                this.f11142p = 0;
                try {
                    ArrayList<String> arrayList = this.f11144r;
                    if (arrayList == null || arrayList.size() < 1) {
                        if (this.f11144r == null) {
                            this.f11144r = new ArrayList<>();
                        }
                        this.f11142p = 0;
                        int length = 0;
                        while (true) {
                            String strA = null;
                            String strB = this.f11142p < 2 ? b0.b() : null;
                            if (strB == null && this.f11142p != 1 && this.f11145s) {
                                this.f11142p = 2;
                                try {
                                    strA = l.a();
                                } catch (Exception unused) {
                                }
                            } else {
                                this.f11142p = 1;
                                strA = strB;
                            }
                            if (strA == null) {
                                break;
                            }
                            if (!strA.contains("err!")) {
                                this.f11144r.add(strA);
                                length += strA.length();
                                if (length >= com.baidu.location.e.b.d) {
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList<String> arrayList2 = this.f11144r;
                    if (arrayList2 == null || arrayList2.size() < 1) {
                        ArrayList<String> arrayList3 = this.f11144r;
                        if (arrayList3 != null) {
                            arrayList3.clear();
                        }
                        this.f11141o = false;
                        return;
                    }
                    if (this.f11142p != 1) {
                        executorServiceC = z.a().c();
                        if (executorServiceC != null) {
                            strD2 = com.baidu.location.e.i.d();
                            a(executorServiceC, strD2);
                        } else {
                            strD = com.baidu.location.e.i.d();
                            b(strD);
                        }
                    } else {
                        executorServiceC = z.a().c();
                        if (executorServiceC != null) {
                            strD2 = com.baidu.location.e.e.b;
                            a(executorServiceC, strD2);
                        } else {
                            strD = com.baidu.location.e.e.b;
                            b(strD);
                        }
                    }
                } catch (Exception unused2) {
                    ArrayList<String> arrayList4 = this.f11144r;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public void a(boolean z6) {
            if (z6 && ((com.baidu.location.e.g) this).e != null) {
                ArrayList<String> arrayList = this.f11144r;
                if (arrayList != null) {
                    arrayList.clear();
                }
                try {
                    JSONObject jSONObject = new JSONObject(((com.baidu.location.e.g) this).e);
                    if (jSONObject.has("ison") && jSONObject.getInt("ison") == 0) {
                        this.f11145s = false;
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
            this.f11141o = false;
        }
    }

    private b0() {
        this.A = null;
        this.B = 0;
        this.A = new a();
        this.B = 0;
        String strI = com.baidu.location.e.i.i();
        if (strI != null) {
            f11118d = strI + "/yo2.dat";
            f11119e = strI + "/yoh2.dat";
            f11120f = strI + "/yom2.dat";
            f11121g = strI + "/yol2.dat";
            f11122h = strI + "/yor2.dat";
        }
    }

    private static synchronized int a(List<String> list, int i6) {
        if (list != null && i6 <= 256) {
            if (i6 >= 0) {
                try {
                    if (f11123i == null) {
                        File file = new File(f11118d);
                        f11123i = file;
                        if (!file.exists()) {
                            f11123i = null;
                            return -2;
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(f11123i, "rw");
                    if (randomAccessFile.length() < 1) {
                        randomAccessFile.close();
                        return -3;
                    }
                    long j6 = i6;
                    randomAccessFile.seek(j6);
                    int i7 = randomAccessFile.readInt();
                    int i8 = randomAccessFile.readInt();
                    int i9 = randomAccessFile.readInt();
                    int i10 = randomAccessFile.readInt();
                    long j7 = randomAccessFile.readLong();
                    if (a(i7, i8, i9, i10, j7)) {
                        int i11 = 1;
                        if (i8 >= 1) {
                            byte[] bArr = new byte[f11127m];
                            int i12 = f11124j;
                            while (i12 > 0 && i8 > 0) {
                                randomAccessFile.seek(((long) ((((i7 + i8) - i11) % i9) * i10)) + j7);
                                int i13 = randomAccessFile.readInt();
                                if (i13 > 0 && i13 < i10) {
                                    randomAccessFile.read(bArr, 0, i13);
                                    int i14 = i13 - 1;
                                    if (bArr[i14] == 0) {
                                        list.add(new String(bArr, 0, i14));
                                    }
                                }
                                i12--;
                                i8--;
                                i11 = 1;
                            }
                            randomAccessFile.seek(j6);
                            randomAccessFile.writeInt(i7);
                            randomAccessFile.writeInt(i8);
                            randomAccessFile.writeInt(i9);
                            randomAccessFile.writeInt(i10);
                            randomAccessFile.writeLong(j7);
                            randomAccessFile.close();
                            return f11124j - i12;
                        }
                    }
                    randomAccessFile.close();
                    return -4;
                } catch (Exception e7) {
                    e7.printStackTrace();
                    return -5;
                }
            }
        }
        return -1;
    }

    public static String b() {
        return f();
    }

    public static void d() {
        f11125k = 0;
        a(1, false);
        a(2, false);
        a(3, false);
        f11125k = 8;
    }

    public static String e() {
        File file = new File(f11120f);
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(20L);
                int i6 = randomAccessFile.readInt();
                if (i6 > 128) {
                    String str = "&p1=" + i6;
                    randomAccessFile.seek(20L);
                    randomAccessFile.writeInt(0);
                    randomAccessFile.close();
                    return str;
                }
                randomAccessFile.close();
            } catch (Exception unused) {
            }
        }
        File file2 = new File(f11121g);
        if (file2.exists()) {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                randomAccessFile2.seek(20L);
                int i7 = randomAccessFile2.readInt();
                if (i7 > 256) {
                    String str2 = "&p2=" + i7;
                    randomAccessFile2.seek(20L);
                    randomAccessFile2.writeInt(0);
                    randomAccessFile2.close();
                    return str2;
                }
                randomAccessFile2.close();
            } catch (Exception unused2) {
            }
        }
        File file3 = new File(f11122h);
        if (file3.exists()) {
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(file3, "rw");
                randomAccessFile3.seek(20L);
                int i8 = randomAccessFile3.readInt();
                if (i8 > 512) {
                    String str3 = "&p3=" + i8;
                    randomAccessFile3.seek(20L);
                    randomAccessFile3.writeInt(0);
                    randomAccessFile3.close();
                    return str3;
                }
                randomAccessFile3.close();
            } catch (Exception unused3) {
            }
        }
        return null;
    }

    private static String f() {
        String strA = null;
        for (int i6 = 1; i6 < 5; i6++) {
            strA = a(i6);
            if (strA != null) {
                return strA;
            }
        }
        a(f11117c, f11133s);
        try {
            if (f11117c.size() > 0) {
                String str = f11117c.get(0);
                try {
                    f11117c.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                strA = str;
            }
        } catch (ArrayIndexOutOfBoundsException unused2) {
        }
        if (strA != null) {
            return strA;
        }
        a(f11117c, f11132r);
        try {
            if (f11117c.size() > 0) {
                String str2 = f11117c.get(0);
                try {
                    f11117c.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused3) {
                }
                strA = str2;
            }
        } catch (ArrayIndexOutOfBoundsException unused4) {
        }
        if (strA != null) {
            return strA;
        }
        a(f11117c, f11134t);
        try {
            if (f11117c.size() <= 0) {
                return strA;
            }
            String str3 = f11117c.get(0);
            try {
                f11117c.remove(0);
            } catch (ArrayIndexOutOfBoundsException unused5) {
            }
            return str3;
        } catch (ArrayIndexOutOfBoundsException unused6) {
            return strA;
        }
    }

    public void c() {
        if (com.baidu.location.c.h.a().l() && !com.baidu.location.e.i.b()) {
            this.A.b();
        }
    }

    public static synchronized b0 a() {
        try {
            if (f11139y == null) {
                f11139y = new b0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11139y;
    }

    private static void b(String str) {
        e(str);
    }

    private static void c(String str) {
        e(str);
    }

    private static void d(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return;
            }
            File file2 = new File(com.baidu.location.e.h.a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.createNewFile()) {
                file = null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(32);
            randomAccessFile.writeInt(2048);
            randomAccessFile.writeInt(5120);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private static synchronized void e(String str) {
        ArrayList<String> arrayList;
        try {
            if (str.contains("err!")) {
                return;
            }
            int i6 = com.baidu.location.e.i.m;
            if (i6 == 1) {
                arrayList = f11115a;
            } else if (i6 == 2) {
                arrayList = f11116b;
            } else if (i6 != 3) {
                return;
            } else {
                arrayList = f11117c;
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() <= f11126l) {
                arrayList.add(str);
            }
            if (arrayList.size() >= f11126l) {
                a(i6, false);
            }
            while (arrayList.size() > f11126l) {
                arrayList.remove(0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String a(int i6) {
        String str;
        ArrayList<String> arrayList;
        String str2 = null;
        if (i6 == 1) {
            str = f11119e;
            arrayList = f11115a;
        } else if (i6 == 2) {
            str = f11120f;
            arrayList = f11116b;
        } else {
            if (i6 == 3) {
                str = f11121g;
            } else {
                if (i6 != 4) {
                    return null;
                }
                str = f11122h;
            }
            arrayList = f11117c;
        }
        if (arrayList == null) {
            return null;
        }
        if (arrayList.size() < 1) {
            a(str, arrayList);
        }
        synchronized (b0.class) {
            int size = arrayList.size();
            if (size > 0) {
                int i7 = size - 1;
                try {
                    String str3 = arrayList.get(i7);
                    try {
                        arrayList.remove(i7);
                    } catch (Exception unused) {
                    }
                    str2 = str3;
                } catch (Exception unused2) {
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0031  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x005f A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:24:0x0034, B:25:0x0058, B:28:0x005f, B:30:0x0063, B:35:0x00c5, B:32:0x0094, B:37:0x00c9, B:40:0x00de), top: B:43:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:24:0x0034, B:25:0x0058, B:28:0x005f, B:30:0x0063, B:35:0x00c5, B:32:0x0094, B:37:0x00c9, B:40:0x00de), top: B:43:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:24:0x0034, B:25:0x0058, B:28:0x005f, B:30:0x0063, B:35:0x00c5, B:32:0x0094, B:37:0x00c9, B:40:0x00de), top: B:43:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c9 A[EDGE_INSN: B:45:0x00c9->B:37:0x00c9 BREAK  A[LOOP:0: B:25:0x0058->B:35:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0063, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0094, please report this as an issue */
    private static void a(int i6, boolean z6) {
        String str;
        ArrayList<String> arrayList;
        File file;
        RandomAccessFile randomAccessFile;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int size;
        boolean z7;
        try {
            if (i6 != 1) {
                if (i6 == 2) {
                    str = f11120f;
                    if (z6) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        d(str);
                    }
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    i7 = randomAccessFile.readInt();
                    i8 = randomAccessFile.readInt();
                    i9 = randomAccessFile.readInt();
                    i10 = randomAccessFile.readInt();
                    i11 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        z7 = false;
                        if (size <= f11125k) {
                            break;
                        }
                        if (z6) {
                            i11++;
                        }
                        if (i9 >= i7) {
                            if (!z6) {
                                z7 = true;
                                break;
                            }
                            randomAccessFile.seek((i10 * i8) + 128);
                            byte[] bytes = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes.length);
                            randomAccessFile.write(bytes, 0, bytes.length);
                            arrayList.remove(0);
                            i10++;
                            if (i10 > i9) {
                                i10 = 0;
                            }
                        } else {
                            randomAccessFile.seek((i8 * i9) + 128);
                            byte[] bytes2 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes2.length);
                            randomAccessFile.write(bytes2, 0, bytes2.length);
                            arrayList.remove(0);
                            i9++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i9);
                    randomAccessFile.writeInt(i10);
                    randomAccessFile.writeInt(i11);
                    randomAccessFile.close();
                    if (z7 || i6 >= 4) {
                        return;
                    }
                    a(i6 + 1, true);
                    return;
                }
                if (i6 == 3) {
                    str = f11121g;
                    if (z6) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        d(str);
                    }
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    i7 = randomAccessFile.readInt();
                    i8 = randomAccessFile.readInt();
                    i9 = randomAccessFile.readInt();
                    i10 = randomAccessFile.readInt();
                    i11 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        z7 = false;
                        if (size <= f11125k) {
                            break;
                            break;
                        }
                        if (z6) {
                            i11++;
                        }
                        if (i9 >= i7) {
                            if (!z6) {
                                z7 = true;
                                break;
                            }
                            randomAccessFile.seek((i10 * i8) + 128);
                            byte[] bytes3 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes3.length);
                            randomAccessFile.write(bytes3, 0, bytes3.length);
                            arrayList.remove(0);
                            i10++;
                            if (i10 > i9) {
                                i10 = 0;
                            }
                        } else {
                            randomAccessFile.seek((i8 * i9) + 128);
                            byte[] bytes4 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes4.length);
                            randomAccessFile.write(bytes4, 0, bytes4.length);
                            arrayList.remove(0);
                            i9++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i9);
                    randomAccessFile.writeInt(i10);
                    randomAccessFile.writeInt(i11);
                    randomAccessFile.close();
                    if (z7) {
                        return;
                    } else {
                        return;
                    }
                }
                if (i6 != 4) {
                    return;
                }
                str = f11122h;
                if (!z6) {
                    return;
                }
                arrayList = f11117c;
                file = new File(str);
                if (!file.exists()) {
                    d(str);
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                i7 = randomAccessFile.readInt();
                i8 = randomAccessFile.readInt();
                i9 = randomAccessFile.readInt();
                i10 = randomAccessFile.readInt();
                i11 = randomAccessFile.readInt();
                size = arrayList.size();
                while (true) {
                    z7 = false;
                    if (size <= f11125k) {
                        break;
                        break;
                    }
                    if (z6) {
                        i11++;
                    }
                    if (i9 >= i7) {
                        if (!z6) {
                            z7 = true;
                            break;
                        }
                        randomAccessFile.seek((i10 * i8) + 128);
                        byte[] bytes5 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes5.length);
                        randomAccessFile.write(bytes5, 0, bytes5.length);
                        arrayList.remove(0);
                        i10++;
                        if (i10 > i9) {
                            i10 = 0;
                        }
                    } else {
                        randomAccessFile.seek((i8 * i9) + 128);
                        byte[] bytes6 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes6.length);
                        randomAccessFile.write(bytes6, 0, bytes6.length);
                        arrayList.remove(0);
                        i9++;
                    }
                    size--;
                }
                randomAccessFile.seek(12L);
                randomAccessFile.writeInt(i9);
                randomAccessFile.writeInt(i10);
                randomAccessFile.writeInt(i11);
                randomAccessFile.close();
                if (z7) {
                    return;
                } else {
                    return;
                }
                arrayList = f11116b;
                file = new File(str);
                if (!file.exists()) {
                    d(str);
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                i7 = randomAccessFile.readInt();
                i8 = randomAccessFile.readInt();
                i9 = randomAccessFile.readInt();
                i10 = randomAccessFile.readInt();
                i11 = randomAccessFile.readInt();
                size = arrayList.size();
                while (true) {
                    z7 = false;
                    if (size <= f11125k) {
                        break;
                        break;
                    }
                    if (z6) {
                        i11++;
                    }
                    if (i9 >= i7) {
                        if (!z6) {
                            z7 = true;
                            break;
                        }
                        randomAccessFile.seek((i10 * i8) + 128);
                        byte[] bytes7 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes7.length);
                        randomAccessFile.write(bytes7, 0, bytes7.length);
                        arrayList.remove(0);
                        i10++;
                        if (i10 > i9) {
                            i10 = 0;
                        }
                    } else {
                        randomAccessFile.seek((i8 * i9) + 128);
                        byte[] bytes8 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes8.length);
                        randomAccessFile.write(bytes8, 0, bytes8.length);
                        arrayList.remove(0);
                        i9++;
                    }
                    size--;
                }
                randomAccessFile.seek(12L);
                randomAccessFile.writeInt(i9);
                randomAccessFile.writeInt(i10);
                randomAccessFile.writeInt(i11);
                randomAccessFile.close();
                if (z7) {
                    return;
                } else {
                    return;
                }
            }
            str = f11119e;
            if (z6) {
                return;
            }
            randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            i7 = randomAccessFile.readInt();
            i8 = randomAccessFile.readInt();
            i9 = randomAccessFile.readInt();
            i10 = randomAccessFile.readInt();
            i11 = randomAccessFile.readInt();
            size = arrayList.size();
            while (true) {
                z7 = false;
                if (size <= f11125k) {
                    break;
                    break;
                }
                if (z6) {
                    i11++;
                }
                if (i9 >= i7) {
                    if (!z6) {
                        z7 = true;
                        break;
                    }
                    randomAccessFile.seek((i10 * i8) + 128);
                    byte[] bytes9 = (arrayList.get(0) + (char) 0).getBytes();
                    randomAccessFile.writeInt(bytes9.length);
                    randomAccessFile.write(bytes9, 0, bytes9.length);
                    arrayList.remove(0);
                    i10++;
                    if (i10 > i9) {
                        i10 = 0;
                    }
                } else {
                    randomAccessFile.seek((i8 * i9) + 128);
                    byte[] bytes10 = (arrayList.get(0) + (char) 0).getBytes();
                    randomAccessFile.writeInt(bytes10.length);
                    randomAccessFile.write(bytes10, 0, bytes10.length);
                    arrayList.remove(0);
                    i9++;
                }
                size--;
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i9);
            randomAccessFile.writeInt(i10);
            randomAccessFile.writeInt(i11);
            randomAccessFile.close();
            if (z7) {
                return;
            } else {
                return;
            }
        } catch (Exception unused) {
            return;
        }
        arrayList = f11115a;
        file = new File(str);
        if (!file.exists()) {
            d(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0155  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static void a(com.baidu.location.c.b bVar, com.baidu.location.c.m mVar, Location location, String str, String str2) {
        StringBuilder sb;
        String str3;
        StringBuilder sb2;
        String str4;
        if ((com.baidu.location.e.i.n == 3 && !a(location, mVar) && !a(location, false)) || bVar == null || bVar.c()) {
            return;
        }
        if (bVar.a()) {
            if (!a(location, mVar)) {
                mVar = null;
            }
            String str5 = com.baidu.location.e.i.a(bVar, mVar, location, str, 1) + str2;
            if (str5 != null) {
                a(Jni.encodeTp4(str5));
                f11136v = location;
                f11135u = location;
                if (mVar != null) {
                    f11138x = mVar;
                    return;
                }
                return;
            }
            return;
        }
        if (mVar != null && mVar.c() && a(location, mVar)) {
            if (a(location) || com.baidu.location.c.h.a().e()) {
                if (!a(location) && com.baidu.location.c.h.a().e()) {
                    sb2 = new StringBuilder();
                    sb2.append("&cfr=3");
                } else if (com.baidu.location.c.h.a().e()) {
                    str = "&cfr=2" + str;
                }
                str4 = com.baidu.location.e.i.a(bVar, mVar, location, str, 2) + str2;
                if (str4 != null) {
                    b(Jni.encodeTp4(str4));
                    f11137w = location;
                    f11135u = location;
                    f11138x = mVar;
                    return;
                }
                return;
            }
            sb2 = new StringBuilder();
            sb2.append("&cfr=1");
            sb2.append(str);
            str = sb2.toString();
            str4 = com.baidu.location.e.i.a(bVar, mVar, location, str, 2) + str2;
            if (str4 != null) {
                b(Jni.encodeTp4(str4));
                f11137w = location;
                f11135u = location;
                f11138x = mVar;
                return;
            }
            return;
        }
        if (a(location) || com.baidu.location.c.h.a().e()) {
            if (!a(location) && com.baidu.location.c.h.a().e()) {
                sb = new StringBuilder();
                sb.append("&cfr=3");
            } else if (com.baidu.location.c.h.a().e()) {
                str = "&cfr=2" + str;
            }
            if (!a(location, mVar)) {
                mVar = null;
            }
            str3 = com.baidu.location.e.i.a(bVar, mVar, location, str, 3) + str2;
            if (str3 != null) {
                c(Jni.encodeTp4(str3));
                f11135u = location;
                if (mVar != null) {
                    f11138x = mVar;
                }
            }
        }
        sb = new StringBuilder();
        sb.append("&cfr=1");
        sb.append(str);
        str = sb.toString();
        if (!a(location, mVar)) {
            mVar = null;
        }
        str3 = com.baidu.location.e.i.a(bVar, mVar, location, str, 3) + str2;
        if (str3 != null) {
            c(Jni.encodeTp4(str3));
            f11135u = location;
            if (mVar != null) {
                f11138x = mVar;
            }
        }
    }

    private static void a(String str) {
        e(str);
    }

    private static boolean a(int i6, int i7, int i8, int i9, long j6) {
        return i6 >= 0 && i6 < i8 && i7 >= 0 && i7 <= i8 && i8 >= 0 && i8 <= 1024 && i9 >= 128 && i9 <= 1024;
    }

    private static boolean a(Location location) {
        if (location == null) {
            return false;
        }
        Location location2 = f11136v;
        if (location2 == null || f11135u == null) {
            f11136v = location;
            return true;
        }
        double dDistanceTo = location.distanceTo(location2);
        return ((double) location.distanceTo(f11135u)) > (((((double) com.baidu.location.e.i.w) * dDistanceTo) * dDistanceTo) + (((double) com.baidu.location.e.i.x) * dDistanceTo)) + ((double) com.baidu.location.e.i.y);
    }

    private static boolean a(Location location, com.baidu.location.c.m mVar) {
        List list;
        boolean z6 = false;
        if (location != null && mVar != null && (list = mVar.a) != null && !list.isEmpty()) {
            if (mVar.a(f11138x)) {
                return false;
            }
            z6 = true;
            if (f11137w == null) {
                f11137w = location;
            }
        }
        return z6;
    }

    public static boolean a(Location location, boolean z6) {
        return com.baidu.location.c.f.a(f11135u, location, z6);
    }

    private static boolean a(String str, List<String> list) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(8L);
            int i6 = randomAccessFile.readInt();
            int i7 = randomAccessFile.readInt();
            int i8 = randomAccessFile.readInt();
            byte[] bArr = new byte[f11127m];
            int i9 = f11125k + 1;
            boolean z6 = false;
            while (i9 > 0 && i7 > 0) {
                if (i7 < i8) {
                    i8 = 0;
                }
                try {
                    randomAccessFile.seek(((i7 - 1) * i6) + 128);
                    int i10 = randomAccessFile.readInt();
                    if (i10 > 0 && i10 < i6) {
                        randomAccessFile.read(bArr, 0, i10);
                        int i11 = i10 - 1;
                        if (bArr[i11] == 0) {
                            list.add(0, new String(bArr, 0, i11));
                            z6 = true;
                        }
                    }
                    i9--;
                    i7--;
                } catch (Exception unused) {
                    return z6;
                }
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i7);
            randomAccessFile.writeInt(i8);
            randomAccessFile.close();
            return z6;
        } catch (Exception unused2) {
            return false;
        }
    }
}
