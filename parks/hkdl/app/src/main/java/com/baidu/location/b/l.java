package com.baidu.location.b;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f11405a = "Temp_in.dat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static File f11406b = new File(com.baidu.location.e.h.a, f11405a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static StringBuffer f11407c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f11408d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f11409e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f11410f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f11411g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f11412h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f11413i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static double f11414j = 0.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static double f11415k = 0.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f11416l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f11417m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f11418n = 0;

    public static String a() {
        File file = f11406b;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(f11406b, "rw");
            randomAccessFile.seek(0L);
            int i6 = randomAccessFile.readInt();
            int i7 = randomAccessFile.readInt();
            int i8 = randomAccessFile.readInt();
            if (!a(i6, i7, i8)) {
                randomAccessFile.close();
                c();
                return null;
            }
            if (i7 != 0 && i7 != i8) {
                long j6 = ((i7 - 1) * 1024) + 12;
                randomAccessFile.seek(j6);
                int i9 = randomAccessFile.readInt();
                byte[] bArr = new byte[i9];
                randomAccessFile.seek(j6 + 4);
                for (int i10 = 0; i10 < i9; i10++) {
                    bArr[i10] = randomAccessFile.readByte();
                }
                String str = new String(bArr);
                int i11 = com.baidu.location.e.i.C;
                int i12 = 1;
                if (i6 < i11 || i7 != i11) {
                    i12 = 1 + i7;
                }
                randomAccessFile.seek(4L);
                randomAccessFile.writeInt(i12);
                randomAccessFile.close();
                return str;
            }
            randomAccessFile.close();
            return null;
        } catch (IOException unused) {
        }
    }

    private static void b() {
        f11408d = true;
        f11407c = null;
        f11409e = 0;
        f11410f = 0;
        f11411g = 0L;
        f11412h = 0L;
        f11413i = 0L;
        f11414j = 0.0d;
        f11415k = 0.0d;
        f11416l = 0;
        f11417m = 0;
        f11418n = 0;
    }

    private static boolean c() {
        if (f11406b.exists()) {
            f11406b.delete();
        }
        if (!f11406b.getParentFile().exists()) {
            f11406b.getParentFile().mkdirs();
        }
        try {
            f11406b.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(f11406b, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(1);
            randomAccessFile.close();
            b();
            return f11406b.exists();
        } catch (IOException unused) {
            return false;
        }
    }

    private static boolean a(int i6, int i7, int i8) {
        int i9;
        int i10;
        return i6 >= 0 && i6 <= (i9 = com.baidu.location.e.i.C) && i7 >= 0 && i7 <= (i10 = i6 + 1) && i8 >= 1 && i8 <= i10 && i8 <= i9;
    }
}
