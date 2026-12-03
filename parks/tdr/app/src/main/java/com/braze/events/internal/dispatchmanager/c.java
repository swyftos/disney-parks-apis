package com.braze.events.internal.dispatchmanager;

import com.braze.models.q;
import com.braze.requests.o;
import java.util.List;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f14457e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f14459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f14460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f14461d;

    public c(b bVar, List list, q qVar, com.braze.requests.b bVar2, int i5) {
        list = (i5 & 2) != 0 ? kotlin.collections.q.k() : list;
        qVar = (i5 & 4) != 0 ? null : qVar;
        bVar2 = (i5 & 8) != 0 ? null : bVar2;
        t.f(bVar, "commandType");
        t.f(list, "brazeEvents");
        this.f14458a = bVar;
        this.f14459b = list;
        this.f14460c = qVar;
        this.f14461d = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f14458a == cVar.f14458a && t.a(this.f14459b, cVar.f14459b) && t.a(this.f14460c, cVar.f14460c) && t.a(this.f14461d, cVar.f14461d);
    }

    public final int hashCode() {
        int iHashCode = (this.f14459b.hashCode() + (this.f14458a.hashCode() * 31)) * 31;
        q qVar = this.f14460c;
        int iHashCode2 = (iHashCode + (qVar == null ? 0 : qVar.f14838a.hashCode())) * 31;
        o oVar = this.f14461d;
        return iHashCode2 + (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        return "DispatchCommandEvent(commandType=" + this.f14458a + ", brazeEvents=" + this.f14459b + ", sessionId=" + this.f14460c + ", brazeRequest=" + this.f14461d + ")";
    }
}
