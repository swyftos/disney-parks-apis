package Xa;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LXa/L;", "LCa/i;", "context", "k", "(LXa/L;LCa/i;)LCa/i;", "addedContext", "j", "(LCa/i;LCa/i;)LCa/i;", "", "h", "(LCa/i;)Z", "originalContext", "appendContext", "isNewCoroutine", "d", "(LCa/i;LCa/i;Z)LCa/i;", "LCa/e;", "", "oldValue", "LXa/Y0;", "m", "(LCa/e;LCa/i;Ljava/lang/Object;)LXa/Y0;", "Lkotlin/coroutines/jvm/internal/e;", "l", "(Lkotlin/coroutines/jvm/internal/e;)LXa/Y0;", "", "g", "(LCa/i;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class I {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final Ca.i d(Ca.i iVar, Ca.i iVar2, final boolean z10) {
        boolean zH = h(iVar);
        boolean zH2 = h(iVar2);
        if (!zH && !zH2) {
            return iVar.plus(iVar2);
        }
        final p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        n10.f47257a = iVar2;
        Ca.j jVar = Ca.j.f1408a;
        Ca.i iVar3 = (Ca.i) iVar.fold(jVar, new Ka.p() { // from class: Xa.G
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return I.e(n10, z10, (Ca.i) obj, (Ca.i.b) obj2);
            }
        });
        if (zH2) {
            n10.f47257a = ((Ca.i) n10.f47257a).fold(jVar, new Ka.p() { // from class: Xa.H
                @Override // Ka.p
                public final Object invoke(Object obj, Object obj2) {
                    return I.f((Ca.i) obj, (Ca.i.b) obj2);
                }
            });
        }
        return iVar3.plus((Ca.i) n10.f47257a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v3, types: [Ca.i, T] */
    public static final Ca.i e(p144kotlin.jvm.internal.N n10, boolean z10, Ca.i iVar, Ca.i.b bVar) {
        if (!(bVar instanceof E)) {
            return iVar.plus(bVar);
        }
        Ca.i.b bVar2 = ((Ca.i) n10.f47257a).get(bVar.getKey());
        if (bVar2 == null) {
            return iVar.plus(z10 ? ((E) bVar).R() : (E) bVar);
        }
        n10.f47257a = ((Ca.i) n10.f47257a).minusKey(bVar.getKey());
        return iVar.plus(((E) bVar).H(bVar2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ca.i f(Ca.i iVar, Ca.i.b bVar) {
        return bVar instanceof E ? iVar.plus(((E) bVar).R()) : iVar.plus(bVar);
    }

    public static final String g(Ca.i iVar) {
        return null;
    }

    private static final boolean h(Ca.i iVar) {
        return ((Boolean) iVar.fold(Boolean.FALSE, new Ka.p() { // from class: Xa.F
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(I.i(((Boolean) obj).booleanValue(), (Ca.i.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z10, Ca.i.b bVar) {
        return z10 || (bVar instanceof E);
    }

    public static final Ca.i j(Ca.i iVar, Ca.i iVar2) {
        return !h(iVar2) ? iVar.plus(iVar2) : d(iVar, iVar2, false);
    }

    public static final Ca.i k(L l10, Ca.i iVar) {
        Ca.i iVarD = d(l10.getCoroutineContext(), iVar, true);
        return (iVarD == C2042c0.a() || iVarD.get(Ca.f.INSTANCE) != null) ? iVarD : iVarD.plus(C2042c0.a());
    }

    public static final Y0<?> l(p144kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof Y) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof Y0) {
                return (Y0) eVar;
            }
        }
        return null;
    }

    public static final Y0<?> m(Ca.e<?> eVar, Ca.i iVar, Object obj) {
        if (!(eVar instanceof p144kotlin.coroutines.jvm.internal.e) || iVar.get(Z0.f13393a) == null) {
            return null;
        }
        Y0<?> y0L = l((p144kotlin.coroutines.jvm.internal.e) eVar);
        if (y0L != null) {
            y0L.V0(iVar, obj);
        }
        return y0L;
    }
}
