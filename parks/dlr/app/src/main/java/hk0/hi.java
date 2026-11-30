package hk0;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hi {
    public final String a;
    public final g b;
    public final s9 c;
    public final AtomicReference d;

    public hi(String name, g task, s9 s9Var) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(task, "task");
        this.a = name;
        this.b = task;
        this.c = s9Var;
        this.d = new AtomicReference(fj.WAITING);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi)) {
            return false;
        }
        hi hiVar = (hi) obj;
        return Intrinsics.areEqual(this.a, hiVar.a) && Intrinsics.areEqual(this.b, hiVar.b) && Intrinsics.areEqual(this.c, hiVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        s9 s9Var = this.c;
        return iHashCode + (s9Var == null ? 0 : s9Var.hashCode());
    }

    public final String toString() {
        return "Vertex{" + this.a + '}';
    }
}
