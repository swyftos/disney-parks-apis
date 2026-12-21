package Xa;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\"\u0018\u0010\t\u001a\u00020\u0006*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"", "timeMillis", "Lza/G;", "a", "(JLCa/e;)Ljava/lang/Object;", "LCa/i;", "LXa/V;", "b", "(LCa/i;)LXa/V;", "delay", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class W {
    public static final Object a(long j10, Ca.e<? super p337za.G> eVar) {
        if (j10 <= 0) {
            return p337za.G.f62060a;
        }
        C2067p c2067p = new C2067p(Da.b.c(eVar), 1);
        c2067p.G();
        if (j10 < Long.MAX_VALUE) {
            b(c2067p.getContext()).y0(j10, c2067p);
        }
        Object objA = c2067p.A();
        if (objA == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objA == Da.b.f() ? objA : p337za.G.f62060a;
    }

    public static final V b(Ca.i iVar) {
        Ca.i.b bVar = iVar.get(Ca.f.INSTANCE);
        V v10 = bVar instanceof V ? (V) bVar : null;
        return v10 == null ? S.a() : v10;
    }
}
