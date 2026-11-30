package com.snap.camerakit.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class km1 implements tt5 {
    public final jw5 a;
    public final hc b;
    public final d66 c;
    public final hx d;
    public final ou4 e;
    public final a5 f;

    public km1(jw5 jw5Var, d66 d66Var, em5 em5Var, ou4 ou4Var, a5 a5Var) {
        dc1 dc1Var = dc1.b;
        this.a = jw5Var;
        this.b = dc1Var;
        this.c = d66Var;
        this.d = em5Var;
        this.e = ou4Var;
        this.f = a5Var;
    }

    public static final void b(km1 km1Var, int i, int i2, int i3, long j, Object obj) throws InterruptedException, IOException {
        js0 js0Var;
        js0 js0Var2;
        vc0.j(km1Var, "this$0");
        File file = (File) km1Var.a.a();
        File file2 = new File(file, "session_details.json");
        File file3 = new File(file, "session_details.json.lock");
        File parentFile = file3.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        FileChannel channel = randomAccessFile.getChannel();
        vc0.i(channel, "lockRaf.channel");
        FileLock fileLockA = vi3.a(channel);
        try {
            if (file2.exists()) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        js0Var = (js0) km1Var.e.a(fileInputStream, js0.class);
                        wd0.a(fileInputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            wd0.a(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    fu0.a.d("SessionTrackers", e, "Failure while reading session details from file: " + file2, new Object[0]);
                    js0Var = null;
                }
            } else {
                js0Var = null;
            }
            if (js0Var != null && js0Var.getDay() == i && js0Var.getMonth() == i2 && js0Var.getYear() == i3) {
                js0Var2 = new js0(js0Var.getCount() + 1, false, i, i2, i3);
            } else {
                js0Var2 = new js0(1L, (js0Var != null && i2 == js0Var.getMonth() && i3 == js0Var.getYear()) ? false : true, i, i2, i3);
            }
            try {
                String strB = km1Var.e.b(js0Var2);
                if (strB != null) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bytes = strB.getBytes(hn0.a);
                        vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
                        fileOutputStream.write(bytes);
                        wd0.a(fileOutputStream, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            wd0.a(fileOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                km1Var.c.a(obj, new wj5(js0Var2.getCount(), js0Var2.getFirstWithinMonth(), js0Var2.getDay(), js0Var2.getMonth(), js0Var2.getYear(), j));
            } catch (IOException e2) {
                fu0.a.d("SessionTrackers", e2, "Failure while writing session details to file: " + file2, new Object[0]);
            }
            fileLockA.release();
            randomAccessFile.close();
        } catch (Throwable th5) {
            fileLockA.release();
            randomAccessFile.close();
            throw th5;
        }
    }

    public final kj5 a() {
        final u92 u92Var = u92.a;
        final long jLongValue = ((Number) this.d.a(TimeUnit.MILLISECONDS)).longValue();
        Calendar calendar = (Calendar) this.b.a();
        final int i = calendar.get(5);
        final int i2 = calendar.get(2) + 1;
        final int i3 = calendar.get(1);
        return ep4.f(new Runnable() { // from class: com.snap.camerakit.internal.jm1
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException, IOException {
                km1.b(this.a, i, i2, i3, jLongValue, u92Var);
            }
        }).n().k(this.f.i);
    }
}
