package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class pm implements dl.b {
    public final si.e a;

    public pm(si.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "node");
        this.a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pm) && Intrinsics.areEqual(this.a, ((pm) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComposeGestureTargetPayload(node=" + this.a + ')';
    }
}
