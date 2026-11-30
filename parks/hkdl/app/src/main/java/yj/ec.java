package yj;

import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ec {
    public final ej.h a;
    public final long b;
    public final aj.c c;
    public final AtomicInteger d;
    public final String e;

    public ec(String str) {
        ej.h hVar = new ej.h();
        Intrinsics.checkNotNullParameter(str, "appFilesLocation");
        Intrinsics.checkNotNullParameter(hVar, "storageUtil");
        this.a = hVar;
        this.b = 20971520L;
        this.c = new aj.c("BatchWriterReader");
        this.d = new AtomicInteger(0);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append("replay");
        this.e = sb.toString();
    }
}
