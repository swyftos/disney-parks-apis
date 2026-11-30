package ak;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class h1 {

    public static final class a extends h1 {

        @NotNull
        public static final a a = new a();
    }

    public static final class b extends h1 {

        @NotNull
        public final List<q8> a;

        public b(@NotNull List<q8> list) {
            Intrinsics.checkNotNullParameter(list, "children");
            this.a = list;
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
            return "ScreenGraphNodes(children=" + this.a + ')';
        }
    }
}
