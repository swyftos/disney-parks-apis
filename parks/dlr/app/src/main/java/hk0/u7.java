package hk0;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u7 extends sa {
    public final int a;
    public final int b;

    public /* synthetic */ u7() {
        this(IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7)) {
            return false;
        }
        u7 u7Var = (u7) obj;
        return this.a == u7Var.a && this.b == u7Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RunningThreadConfig(videoThreadPriority=" + this.a + ", audioThreadPriority=" + this.b + ')';
    }

    public u7(int i, int i2) {
        super(0);
        this.a = i;
        this.b = i2;
    }
}
