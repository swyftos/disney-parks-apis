package ak;

import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class yi {

    @NotNull
    public static final String f = "srm" + File.separator + "files";

    @NotNull
    public final gj.h a;

    @NotNull
    public final gj.t b;

    @NotNull
    public final cj.c c;

    @NotNull
    public final AtomicInteger d;

    @NotNull
    public final String e;

    @JvmOverloads
    public yi(@NotNull gj.h hVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(str, "filesLocation");
        gj.t tVar = new gj.t();
        cj.c cVar = new cj.c("SrmFileStorage");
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
