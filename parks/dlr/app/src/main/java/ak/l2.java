package ak;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class l2 {

    @NotNull
    public final Rect a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;

    public l2(@NotNull Rect rect, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
        this.a = rect;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return Intrinsics.areEqual(this.a, l2Var.a) && this.b == l2Var.b && this.c == l2Var.c && this.d == l2Var.d && this.e == l2Var.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31)) * 31;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.e;
        return i + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        return "AppendPageContext(scrollContainerRect=" + this.a + ", initialOffset=" + this.b + ", numberOfSnapshots=" + this.c + ", isFirstSnapshot=" + this.d + ", isLastSnapshot=" + this.e + ')';
    }
}
