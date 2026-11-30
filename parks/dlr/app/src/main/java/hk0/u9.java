package hk0;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u9 extends sa {
    public final int a;

    public /* synthetic */ u9() {
        this(IntCompanionObject.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u9) && this.a == ((u9) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "WarmUpThreadConfig(priority=" + this.a + ')';
    }

    public u9(int i) {
        super(0);
        this.a = i;
    }
}
