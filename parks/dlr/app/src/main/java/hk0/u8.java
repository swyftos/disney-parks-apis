package hk0;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u8 extends sa {
    public final int a;
    public final int b;

    public /* synthetic */ u8() {
        this(IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u8)) {
            return false;
        }
        u8 u8Var = (u8) obj;
        return this.a == u8Var.a && this.b == u8Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SetupThreadConfig(priority=" + this.a + ", count=" + this.b + ')';
    }

    public u8(int i, int i2) {
        super(0);
        this.a = i;
        this.b = i2;
    }
}
