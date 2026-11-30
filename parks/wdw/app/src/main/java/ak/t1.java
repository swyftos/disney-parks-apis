package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class t1 {

    public static final class a extends t1 {

        @NotNull
        public final b a;

        @NotNull
        public final String b;

        public a(@NotNull b bVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(bVar, "failureReason");
            Intrinsics.checkNotNullParameter(str, "screenName");
            this.a = bVar;
            this.b = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "Failed(failureReason=" + this.a + ", screenName=" + this.b + ')';
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            public static final a a = new a();
        }

        /* JADX INFO: renamed from: ak.t1$b$b, reason: collision with other inner class name */
        public static final class C0014b extends b {

            @NotNull
            public static final C0014b a = new C0014b();
        }

        public static final class c extends b {

            @NotNull
            public static final c a = new c();
        }

        public static final class d extends b {

            @NotNull
            public static final d a = new d();
        }

        public static final class e extends b {

            @NotNull
            public static final e a = new e();
        }

        public static final class f extends b {

            @NotNull
            public static final f a = new f();
        }
    }

    public static final class c extends t1 {

        @NotNull
        public static final c a = new c();
    }

    public static final class d extends t1 {

        @NotNull
        public static final d a = new d();
    }

    public static final class e extends t1 {
        public final int a;
        public final int b;
        public final int c;

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = (int) ((100.0f / i2) * (i + 1));
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.a == eVar.a && this.b == eVar.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
        }

        @NotNull
        public final String toString() {
            return "LongSnapshotProgress(snapshotIndex=" + this.a + ", numberOfSnapshots=" + this.b + ')';
        }
    }

    public static final class f extends t1 {

        @NotNull
        public static final f a = new f();
    }

    public static final class g extends t1 {

        @NotNull
        public static final g a = new g();
    }

    public static final class h extends t1 {

        @NotNull
        public final String a;

        public h(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "screenName");
            this.a = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.areEqual(this.a, ((h) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Success(screenName=" + this.a + ')';
        }
    }
}
