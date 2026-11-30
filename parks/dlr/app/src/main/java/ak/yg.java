package ak;

import kotlin.ULong;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class yg {
    public final long a;
    public final long b;
    public final int c;

    public yg(long j, long j2, int i) {
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yg)) {
            return false;
        }
        yg ygVar = (yg) obj;
        return this.a == ygVar.a && this.b == ygVar.b && this.c == ygVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((ULong.hashCode-impl(this.b) + (ULong.hashCode-impl(this.a) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "PerceptualHash(alphaHash=" + ((Object) ULong.toString-impl(this.a)) + ", grayscaleHash=" + ((Object) ULong.toString-impl(this.b)) + ", averageColor=" + this.c + ')';
    }
}
