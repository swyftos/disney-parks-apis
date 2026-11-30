package ak;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class dl {

    @NotNull
    public static final a d = new a();

    @NotNull
    public final View a;

    @NotNull
    public final b b;
    public final boolean c;

    public static final class a implements b {
    }

    public interface b {
    }

    public dl(@NotNull View view, @NotNull b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bVar, "payload");
        this.a = view;
        this.b = bVar;
        this.c = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl)) {
            return false;
        }
        dl dlVar = (dl) obj;
        return Intrinsics.areEqual(this.a, dlVar.a) && Intrinsics.areEqual(this.b, dlVar.b) && this.c == dlVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    @NotNull
    public final String toString() {
        return "GestureTarget(view=" + this.a + ", payload=" + this.b + ", isUnresponsive=" + this.c + ')';
    }
}
