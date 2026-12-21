package com.contentsquare.android.sdk;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class U {

    @NotNull
    public final V a;

    public U(@NotNull V v) {
        Intrinsics.checkNotNullParameter(v, "batchWriterReader");
        this.a = v;
    }

    public final void a(long j) {
        V v = this.a;
        String str = v.e + File.separator + j;
        v.c.d("deleting file on path: " + str);
        if (v.a.deleteFileOrFolder(str)) {
            return;
        }
        v.c.e("failed to delete file for, file " + j + " in path " + str);
    }

    public final void a(@NotNull Q q) {
        Intrinsics.checkNotNullParameter(q, "batchToStore");
        T6 t6 = new T6(q.b, q.a);
        V v = this.a;
        v.getClass();
        Intrinsics.checkNotNullParameter(t6, "storedBatch");
        String str = v.e + File.separator + ((((long) v.d.incrementAndGet()) % ((long) 524288)) + (System.currentTimeMillis() << 19));
        v.c.d("Storing file to path: " + str);
        v.a.mkdirs(v.e);
        v.a.writeBytesToFile(str, t6.a(), true);
        V v2 = this.a;
        long physicalSize = v2.a.getPhysicalSize(v2.e);
        v2.c.d("current size of path " + v2.e + " is " + physicalSize + " bytes");
        if (v2.b < physicalSize) {
            v2.c.d("space used on path " + v2.e + " has reached " + physicalSize + " bytes. it will be deleted");
            v2.a.deleteRecursive(new File(v2.e));
        }
    }
}
