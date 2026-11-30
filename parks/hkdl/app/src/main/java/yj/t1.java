package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class t1 {

    public static final class a extends t1 {
        public final b a;
        public final String b;

        public a(b bVar, String str) {
            Intrinsics.checkNotNullParameter(bVar, "failureReason");
            Intrinsics.checkNotNullParameter(str, "screenName");
            this.a = bVar;
            this.b = str;
        }

        public final boolean equals(Object obj) {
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

        public final String toString() {
            return "Failed(failureReason=" + this.a + ", screenName=" + this.b + ')';
        }
    }

    public static abstract class b {

        public static final class a extends b {
            public static final a a = new a();
        }

        /* JADX INFO: renamed from: yj.t1$b$b, reason: collision with other inner class name */
        public static final class C0323b extends b {
            public static final C0323b a = new C0323b();
        }

        public static final class c extends b {
            public static final c a = new c();
        }

        public static final class d extends b {
            public static final d a = new d();
        }

        public static final class e extends b {
            public static final e a = new e();
        }

        public static final class f extends b {
            public static final f a = new f();
        }
    }

    public static final class c extends t1 {
        public static final c a = new c();
    }

    public static final class d extends t1 {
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

        public final boolean equals(Object obj) {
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

        public final String toString() {
            return "LongSnapshotProgress(snapshotIndex=" + this.a + ", numberOfSnapshots=" + this.b + ')';
        }
    }

    public static final class f extends t1 {
        public static final f a = new f();
    }

    public static final class g extends t1 {
        public static final g a = new g();
    }

    public static final class h extends t1 {
        public final String a;

        public h(String str) {
            Intrinsics.checkNotNullParameter(str, "screenName");
            this.a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.areEqual(this.a, ((h) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "Success(screenName=" + this.a + ')';
        }
    }
}
