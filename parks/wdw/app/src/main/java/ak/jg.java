package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class jg {

    @NotNull
    public final int[] a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;

    public static final class a {
    }

    public jg(@NotNull int[] iArr, int i, int i2, float f, float f2) {
        Intrinsics.checkNotNullParameter(iArr, "pixels");
        this.a = iArr;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = f2;
    }
}
