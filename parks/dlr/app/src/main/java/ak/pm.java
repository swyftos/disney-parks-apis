package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class pm implements dl.b {

    @NotNull
    public final ui.e a;

    public pm(@NotNull ui.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "node");
        this.a = eVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pm) && Intrinsics.areEqual(this.a, ((pm) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ComposeGestureTargetPayload(node=" + this.a + ')';
    }
}
