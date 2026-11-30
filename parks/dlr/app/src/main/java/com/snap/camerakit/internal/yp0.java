package com.snap.camerakit.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class yp0 {
    public static final dl1 a(cs1 cs1Var, r8 r8Var, wj3 wj3Var) {
        vc0.j(cs1Var, "$operationalMetricEventReporter");
        vc0.j(r8Var, "$systemClock");
        vc0.j(wj3Var, "upstream");
        return wj3Var.C(o50.a).e(new lf0(cs1Var, r8Var)).w(qi1.a);
    }

    public static final fp2 b(final bg2 bg2Var, a5 a5Var, final hc hcVar) {
        vc0.j(hcVar, "idProvider");
        return wj3.k(new Callable() { // from class: com.snap.camerakit.internal.rp0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return yp0.d(bg2Var, hcVar);
            }
        }).t(a5Var.i);
    }

    public static final d56 c(final cs1 cs1Var, final r8 r8Var) {
        vc0.j(r8Var, "systemClock");
        return new d56() { // from class: com.snap.camerakit.internal.qp0
            @Override // com.snap.camerakit.internal.d56
            public final dl1 a(wj3 wj3Var) {
                return yp0.a(cs1Var, r8Var, wj3Var);
            }
        };
    }

    public static final String d(hc hcVar, hc hcVar2) throws InterruptedException, IOException {
        String str;
        vc0.j(hcVar, "$storageDirectoryProvider");
        vc0.j(hcVar2, "$idProvider");
        File file = (File) hcVar.a();
        File file2 = new File(file, "app_vendor_id");
        File file3 = new File(file, "app_vendor_id.lock");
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
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    str = new String(o41.b(fileInputStream), hn0.a);
                    wd0.a(fileInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wd0.a(fileInputStream, th);
                        throw th2;
                    }
                }
            } else {
                Object objA = hcVar2.a();
                String str2 = (String) objA;
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bytes = str2.getBytes(hn0.a);
                    vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
                    fileOutputStream.write(bytes);
                    wd0.a(fileOutputStream, null);
                    str = (String) objA;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        wd0.a(fileOutputStream, th3);
                        throw th4;
                    }
                }
            }
            fileLockA.release();
            randomAccessFile.close();
            return str;
        } catch (Throwable th5) {
            fileLockA.release();
            randomAccessFile.close();
            throw th5;
        }
    }
}
