package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class z2 {
    public final long a;
    public final long b;
    public final boolean c;

    @NotNull
    public final String d;

    public z2(@NotNull String str, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "endpoint");
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = str;
    }
}
