package com.snap.camerakit.internal;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mb6 extends ec2 implements hx {
    public final /* synthetic */ File b;
    public final /* synthetic */ f8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb6(File file, f8 f8Var) {
        super(1);
        this.b = file;
        this.c = f8Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) throws IOException {
        hx hxVar = (hx) obj;
        vc0.j(hxVar, "converterTransformer");
        File file = this.b;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                randomAccessFile.writeInt(-2147483647);
                randomAccessFile.writeLong(4096L);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        try {
            return new zx2(new l41(file, randomAccessFile2), (ss1) hxVar.a(this.c));
        } catch (Throwable th2) {
            randomAccessFile2.close();
            throw th2;
        }
    }
}
