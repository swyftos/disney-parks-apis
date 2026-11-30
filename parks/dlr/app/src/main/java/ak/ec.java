package ak;

import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ec {

    @NotNull
    public final gj.h a;
    public final long b;

    @NotNull
    public final cj.c c;

    @NotNull
    public final AtomicInteger d;

    @NotNull
    public final String e;

    public ec(String str) {
        gj.h hVar = new gj.h();
        Intrinsics.checkNotNullParameter(str, "appFilesLocation");
        Intrinsics.checkNotNullParameter(hVar, "storageUtil");
        this.a = hVar;
        this.b = 20971520L;
        this.c = new cj.c("BatchWriterReader");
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
