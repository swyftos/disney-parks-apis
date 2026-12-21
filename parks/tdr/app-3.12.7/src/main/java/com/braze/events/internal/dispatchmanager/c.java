package com.braze.events.internal.dispatchmanager;

import com.braze.models.q;
import com.braze.requests.o;
import java.util.List;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23935e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f23936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f23937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f23938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f23939d;

    public c(b commandType, List brazeEvents, q qVar, com.braze.requests.b bVar, int i10) {
        brazeEvents = (i10 & 2) != 0 ? C4423q.k() : brazeEvents;
        qVar = (i10 & 4) != 0 ? null : qVar;
        bVar = (i10 & 8) != 0 ? null : bVar;
        C4448t.f(commandType, "commandType");
        C4448t.f(brazeEvents, "brazeEvents");
        this.f23936a = commandType;
        this.f23937b = brazeEvents;
        this.f23938c = qVar;
        this.f23939d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f23936a == cVar.f23936a && C4448t.a(this.f23937b, cVar.f23937b) && C4448t.a(this.f23938c, cVar.f23938c) && C4448t.a(this.f23939d, cVar.f23939d);
    }

    public final int hashCode() {
        int iHashCode = (this.f23937b.hashCode() + (this.f23936a.hashCode() * 31)) * 31;
        q qVar = this.f23938c;
        int iHashCode2 = (iHashCode + (qVar == null ? 0 : qVar.f24316a.hashCode())) * 31;
        o oVar = this.f23939d;
        return iHashCode2 + (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        return "DispatchCommandEvent(commandType=" + this.f23936a + ", brazeEvents=" + this.f23937b + ", sessionId=" + this.f23938c + ", brazeRequest=" + this.f23939d + ")";
    }
}
