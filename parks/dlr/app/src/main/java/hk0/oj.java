package hk0;

import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oj {
    public final th a;
    public final ArrayList b;

    public oj(th metricBase, ArrayList dimensions) {
        Intrinsics.checkNotNullParameter(metricBase, "metricBase");
        Intrinsics.checkNotNullParameter(dimensions, "dimensions");
        this.a = metricBase;
        this.b = dimensions;
    }

    public final oj a(String shortKey, String shortValue) throws qi {
        Intrinsics.checkNotNullParameter(shortKey, "shortKey");
        Intrinsics.checkNotNullParameter(shortValue, "shortValue");
        if (this.b.size() > 12) {
            throw new qi();
        }
        this.b.add(shortKey);
        this.b.add(shortValue);
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oj) {
            oj ojVar = (oj) obj;
            if (Intrinsics.areEqual(this.a, ojVar.a) && Intrinsics.areEqual(this.b, ojVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return this.a + " with " + this.b;
    }
}
