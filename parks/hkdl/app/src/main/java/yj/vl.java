package yj;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface vl {

    public static final class a {
        public final w3<View> a;
        public final int b;
        public final int c;

        public a(w3<View> w3Var, int i, int i2) {
            Intrinsics.checkNotNullParameter(w3Var, "capturedTargetsList");
            this.a = w3Var;
            this.b = i;
            this.c = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "Request(capturedTargetsList=" + this.a + ", touchX=" + this.b + ", touchY=" + this.c + ')';
        }
    }

    dl a(a aVar);
}
