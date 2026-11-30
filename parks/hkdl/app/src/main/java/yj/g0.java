package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class g0 extends l6 {

    public static final class a extends g0 {
        public final si.d a;

        public a(si.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "scroller");
            this.a = dVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "LongVertical(scroller=" + this.a + ')';
        }
    }
}
