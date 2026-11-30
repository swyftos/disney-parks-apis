package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class l6 {

    public static final class a extends l6 {

        @NotNull
        public static final a a = new a();
    }

    public static final class b extends l6 {

        @NotNull
        public final String a;

        public b() {
            Intrinsics.checkNotNullParameter("No decorView found, no view hierarchy", "errorMessage");
            this.a = "No decorView found, no view hierarchy";
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Unknown(errorMessage=" + this.a + ')';
        }
    }
}
