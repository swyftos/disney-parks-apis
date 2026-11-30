package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class x7 implements l7 {

    @NotNull
    public final l7[] a;

    public x7(@NotNull l7... l7VarArr) {
        Intrinsics.checkNotNullParameter(l7VarArr, "resolvers");
        this.a = l7VarArr;
    }

    @Override // ak.l7
    @Nullable
    public final j0 a(@NotNull dl dlVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(dlVar, "gestureTarget");
        l7[] l7VarArr = this.a;
        for (int i3 = 0; i3 < 2; i3++) {
            j0 j0VarA = l7VarArr[i3].a(dlVar, i, i2);
            if (j0VarA != null) {
                return j0VarA;
            }
        }
        return null;
    }
}
