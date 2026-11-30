package ak;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class zd extends l6 {

    public static final class a extends zd {

        @NotNull
        public final View a;

        public a(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "scrollContainer");
            this.a = view;
        }

        @Override // ak.zd
        @NotNull
        public final View a() {
            return this.a;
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
            return "LongHorizontal(scrollContainer=" + this.a + ')';
        }
    }

    public static final class b extends zd {

        @NotNull
        public final View a;

        public b(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "scrollContainer");
            this.a = view;
        }

        @Override // ak.zd
        @NotNull
        public final View a() {
            return this.a;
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
            return "LongVertical(scrollContainer=" + this.a + ')';
        }
    }

    public static final class c extends zd {

        @NotNull
        public final View a;

        public c(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "scrollContainer");
            this.a = view;
        }

        @Override // ak.zd
        @NotNull
        public final View a() {
            return this.a;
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
            return "LongVerticalHorizontal(scrollContainer=" + this.a + ')';
        }
    }

    @NotNull
    public abstract View a();
}
