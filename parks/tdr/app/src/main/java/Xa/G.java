package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LXa/J;", "LCa/i;", "context", "k", "(LXa/J;LCa/i;)LCa/i;", "addedContext", "j", "(LCa/i;LCa/i;)LCa/i;", "", "h", "(LCa/i;)Z", "originalContext", "appendContext", "isNewCoroutine", "d", "(LCa/i;LCa/i;Z)LCa/i;", "LCa/e;", "", "oldValue", "LXa/W0;", "m", "(LCa/e;LCa/i;Ljava/lang/Object;)LXa/W0;", "Lkotlin/coroutines/jvm/internal/e;", "l", "(Lkotlin/coroutines/jvm/internal/e;)LXa/W0;", "", "g", "(LCa/i;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final Ca.i d(Ca.i iVar, Ca.i iVar2, final boolean z) {
        boolean zH = h(iVar);
        boolean zH2 = h(iVar2);
        if (!zH && !zH2) {
            return iVar.plus(iVar2);
        }
        final p032kotlin.jvm.internal.N n = new p032kotlin.jvm.internal.N();
        n.a = iVar2;
        Ca.j jVar = Ca.j.a;
        Ca.i iVar3 = (Ca.i) iVar.fold(jVar, new Ka.p() { // from class: Xa.E
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return G.e(n, z, (Ca.i) obj, (Ca.i.b) obj2);
            }
        });
        if (zH2) {
            n.a = ((Ca.i) n.a).fold(jVar, new Ka.p() { // from class: Xa.F
                @Override // Ka.p
                public final Object invoke(Object obj, Object obj2) {
                    return G.f((Ca.i) obj, (Ca.i.b) obj2);
                }
            });
        }
        return iVar3.plus((Ca.i) n.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v3, types: [Ca.i, T] */
    public static final Ca.i e(p032kotlin.jvm.internal.N n, boolean z, Ca.i iVar, Ca.i.b bVar) {
        if (!(bVar instanceof C)) {
            return iVar.plus(bVar);
        }
        Ca.i.b bVar2 = ((Ca.i) n.a).get(bVar.getKey());
        if (bVar2 == null) {
            return iVar.plus(z ? ((C) bVar).O() : (C) bVar);
        }
        n.a = ((Ca.i) n.a).minusKey(bVar.getKey());
        return iVar.plus(((C) bVar).k(bVar2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ca.i f(Ca.i iVar, Ca.i.b bVar) {
        return bVar instanceof C ? iVar.plus(((C) bVar).O()) : iVar.plus(bVar);
    }

    public static final String g(Ca.i iVar) {
        return null;
    }

    private static final boolean h(Ca.i iVar) {
        return ((Boolean) iVar.fold(Boolean.FALSE, new Ka.p() { // from class: Xa.D
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(G.i(((Boolean) obj).booleanValue(), (Ca.i.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z, Ca.i.b bVar) {
        return z || (bVar instanceof C);
    }

    public static final Ca.i j(Ca.i iVar, Ca.i iVar2) {
        return !h(iVar2) ? iVar.plus(iVar2) : d(iVar, iVar2, false);
    }

    public static final Ca.i k(J j, Ca.i iVar) {
        Ca.i iVarD = d(j.getCoroutineContext(), iVar, true);
        return (iVarD == C0525a0.a() || iVarD.get(Ca.f.INSTANCE) != null) ? iVarD : iVarD.plus(C0525a0.a());
    }

    public static final W0<?> l(p032kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof W) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof W0) {
                return (W0) eVar;
            }
        }
        return null;
    }

    public static final W0<?> m(Ca.e<?> eVar, Ca.i iVar, Object obj) {
        if (!(eVar instanceof p032kotlin.coroutines.jvm.internal.e) || iVar.get(X0.a) == null) {
            return null;
        }
        W0<?> w0L = l((p032kotlin.coroutines.jvm.internal.e) eVar);
        if (w0L != null) {
            w0L.S0(iVar, obj);
        }
        return w0L;
    }
}
