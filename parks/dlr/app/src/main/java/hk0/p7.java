package hk0;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p7 extends p8 {
    public final String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(String outputPath) {
        super(0);
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        this.a = outputPath;
    }

    public final List a() {
        return CollectionsKt.listOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p7) && Intrinsics.areEqual(this.a, ((p7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SingleFile(outputPath=" + this.a + ')';
    }
}
