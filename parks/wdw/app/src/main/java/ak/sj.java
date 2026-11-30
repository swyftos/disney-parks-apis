package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class sj {

    @Nullable
    public final kk a;

    @Nullable
    public final kk b;

    @Nullable
    public final s1 c;

    @Nullable
    public final dj d;

    @Nullable
    public final dj e;

    public sj() {
        this(null, null, null, null, null, 31);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj)) {
            return false;
        }
        sj sjVar = (sj) obj;
        return Intrinsics.areEqual(this.a, sjVar.a) && Intrinsics.areEqual(this.b, sjVar.b) && Intrinsics.areEqual(this.c, sjVar.c) && Intrinsics.areEqual(this.d, sjVar.d) && Intrinsics.areEqual(this.e, sjVar.e);
    }

    public final int hashCode() {
        kk kkVar = this.a;
        int iHashCode = (kkVar == null ? 0 : kkVar.hashCode()) * 31;
        kk kkVar2 = this.b;
        int iHashCode2 = (iHashCode + (kkVar2 == null ? 0 : kkVar2.hashCode())) * 31;
        s1 s1Var = this.c;
        int iHashCode3 = (iHashCode2 + (s1Var == null ? 0 : s1Var.hashCode())) * 31;
        dj djVar = this.d;
        int iHashCode4 = (iHashCode3 + (djVar == null ? 0 : djVar.hashCode())) * 31;
        dj djVar2 = this.e;
        return iHashCode4 + (djVar2 != null ? djVar2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DialogState(titleText=" + this.a + ", summaryText=" + this.b + ", progressType=" + this.c + ", primaryButton=" + this.d + ", secondaryButton=" + this.e + ')';
    }

    public sj(kk.a aVar, kk kkVar, s1 s1Var, dj djVar, dj djVar2, int i) {
        aVar = (i & 1) != 0 ? null : aVar;
        kkVar = (i & 2) != 0 ? null : kkVar;
        s1Var = (i & 4) != 0 ? null : s1Var;
        djVar = (i & 8) != 0 ? null : djVar;
        djVar2 = (i & 16) != 0 ? null : djVar2;
        this.a = aVar;
        this.b = kkVar;
        this.c = s1Var;
        this.d = djVar;
        this.e = djVar2;
    }
}
