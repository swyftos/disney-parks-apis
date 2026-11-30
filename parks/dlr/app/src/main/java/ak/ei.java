package ak;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ei {
    public final int a;

    @NotNull
    public final String b;
    public final int c;

    @NotNull
    public final ArrayList d;

    @NotNull
    public byte[] e;

    public ei(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "appVersion");
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = new ArrayList();
        this.e = new byte[0];
    }
}
