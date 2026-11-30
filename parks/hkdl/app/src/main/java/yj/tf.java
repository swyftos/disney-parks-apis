package yj;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class tf {
    public final ml.b a;
    public final ml.c b;
    public final ml.d c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public tf(ml.b bVar, ml.c cVar, ml.d dVar) {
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

    public final boolean equals(Object obj) {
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

    public final String toString() {
        return "WindowCallbacks(onDraw=" + this.a + ", onLayout=" + this.b + ", onMotionEvent=" + this.c + ')';
    }
}
