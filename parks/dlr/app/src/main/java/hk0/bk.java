package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bk {
    public final kg a;
    public final int b;

    public bk(kg codec, int i) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.a = codec;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk)) {
            return false;
        }
        bk bkVar = (bk) obj;
        return Intrinsics.areEqual(this.a, bkVar.a) && this.b == bkVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CodecInputData(codec=" + this.a + ", index=" + this.b + ')';
    }
}
