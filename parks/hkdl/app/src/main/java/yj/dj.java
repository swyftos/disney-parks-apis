package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class dj {
    public final int a;
    public final Lambda b;

    public dj(int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "onClick");
        this.a = i;
        this.b = (Lambda) function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj)) {
            return false;
        }
        dj djVar = (dj) obj;
        return this.a == djVar.a && Intrinsics.areEqual(this.b, djVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ButtonConfig(stringRes=" + this.a + ", onClick=" + this.b + ')';
    }
}
