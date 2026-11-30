package com.braze.events.internal.dispatchmanager;

import com.braze.models.q;
import com.braze.requests.n;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public static final a e = new a();
    public final b a;
    public final List b;
    public final q c;
    public final n d;

    public c(b bVar, List list, q qVar, com.braze.requests.b bVar2, int i) {
        list = (i & 2) != 0 ? CollectionsKt.emptyList() : list;
        qVar = (i & 4) != 0 ? null : qVar;
        bVar2 = (i & 8) != 0 ? null : bVar2;
        Intrinsics.checkNotNullParameter(bVar, "commandType");
        Intrinsics.checkNotNullParameter(list, "brazeEvents");
        this.a = bVar;
        this.b = list;
        this.c = qVar;
        this.d = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && Intrinsics.areEqual(this.b, cVar.b) && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual(this.d, cVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        q qVar = this.c;
        int iHashCode2 = (iHashCode + (qVar == null ? 0 : qVar.a.hashCode())) * 31;
        n nVar = this.d;
        return iHashCode2 + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "DispatchCommandEvent(commandType=" + this.a + ", brazeEvents=" + this.b + ", sessionId=" + this.c + ", brazeRequest=" + this.d + ")";
    }
}
