package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class nk {

    @NotNull
    public final oa a;

    @NotNull
    public final gj.t b;

    @Nullable
    public a c;

    public static final class a {
        public final long a;
        public boolean b = false;

        public a(long j) {
            this.a = j;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public final int hashCode() {
            int iHashCode = Long.hashCode(this.a) * 31;
            boolean z = this.b;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        @NotNull
        public final String toString() {
            return "AnimationState(startedAt=" + this.a + ", hasTelemetryBeenSent=" + this.b + ')';
        }
    }

    public nk(@NotNull oa oaVar, @NotNull gj.t tVar) {
        Intrinsics.checkNotNullParameter(oaVar, "srQuickLink");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        this.a = oaVar;
        this.b = tVar;
    }
}
