package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class am {

    @NotNull
    public final String a;
    public final int b;

    @NotNull
    public final cj.c c;

    public am(String str) {
        cj.c cVar = new cj.c("SrmPayloadSplitter");
        Intrinsics.checkNotNullParameter(str, "appVersion");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = str;
        this.b = 8388608;
        this.c = cVar;
    }
}
