package yj;

import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class yi {
    public static final String f = "srm" + File.separator + "files";
    public final ej.h a;
    public final ej.t b;
    public final aj.c c;
    public final AtomicInteger d;
    public final String e;

    @JvmOverloads
    public yi(ej.h hVar, String str) {
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(str, "filesLocation");
        ej.t tVar = new ej.t();
        aj.c cVar = new aj.c("SrmFileStorage");
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(str, "filesLocation");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = hVar;
        this.b = tVar;
        this.c = cVar;
        this.d = new AtomicInteger(0);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append(f);
        this.e = sb.toString();
    }
}
