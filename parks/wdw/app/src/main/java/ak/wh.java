package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class wh {

    public static final class a extends wh {

        @NotNull
        public static final a a = new a();
    }

    public static final class b extends wh {

        @NotNull
        public final String a;

        public b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "source");
            this.a = str;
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
            return "Mask(source=" + this.a + ')';
        }
    }

    public static final class c extends wh {

        @NotNull
        public final String a;

        public c(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "source");
            this.a = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "UnMask(source=" + this.a + ')';
        }
    }
}
