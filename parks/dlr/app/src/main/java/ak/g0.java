package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class g0 extends l6 {

    public static final class a extends g0 {

        @NotNull
        public final ui.d a;

        public a(@NotNull ui.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "scroller");
            this.a = dVar;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "LongVertical(scroller=" + this.a + ')';
        }
    }
}
