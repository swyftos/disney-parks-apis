package ak;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class tf {

    @NotNull
    public final ml.b a;

    @NotNull
    public final ml.c b;

    @NotNull
    public final ml.d c;

    @NotNull
    public final Lazy d;

    @NotNull
    public final Lazy e;

    @NotNull
    public final Lazy f;

    public tf(@NotNull ml.b bVar, @NotNull ml.c cVar, @NotNull ml.d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "onDraw");
        Intrinsics.checkNotNullParameter(cVar, "onLayout");
        Intrinsics.checkNotNullParameter(dVar, "onMotionEvent");
        this.a = bVar;
        this.b = cVar;
        this.c = dVar;
        this.d = LazyKt.lazy(new gf(this));
        this.e = LazyKt.lazy(new ee(this));
        this.f = LazyKt.lazy(new te(this));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf)) {
            return false;
        }
        tf tfVar = (tf) obj;
        return Intrinsics.areEqual(this.a, tfVar.a) && Intrinsics.areEqual(this.b, tfVar.b) && Intrinsics.areEqual(this.c, tfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "WindowCallbacks(onDraw=" + this.a + ", onLayout=" + this.b + ", onMotionEvent=" + this.c + ')';
    }
}
