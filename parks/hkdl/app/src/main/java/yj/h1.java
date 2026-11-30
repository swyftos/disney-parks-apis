package yj;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class h1 {

    public static final class a extends h1 {
        public static final a a = new a();
    }

    public static final class b extends h1 {
        public final List<q8> a;

        public b(List<q8> list) {
            Intrinsics.checkNotNullParameter(list, "children");
            this.a = list;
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
            return "ScreenGraphNodes(children=" + this.a + ')';
        }
    }
}
