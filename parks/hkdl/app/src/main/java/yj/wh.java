package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class wh {

    public static final class a extends wh {
        public static final a a = new a();
    }

    public static final class b extends wh {
        public final String a;

        public b(String str) {
            Intrinsics.checkNotNullParameter(str, "source");
            this.a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "Mask(source=" + this.a + ')';
        }
    }

    public static final class c extends wh {
        public final String a;

        public c(String str) {
            Intrinsics.checkNotNullParameter(str, "source");
            this.a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "UnMask(source=" + this.a + ')';
        }
    }
}
