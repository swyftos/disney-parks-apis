package p022hb;

import Ka.a;
import Qa.d;
import Qa.e;
import Qa.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p035lb.A0;
import p035lb.B0;
import p035lb.C1366b0;
import p035lb.C1370d0;
import p035lb.C1373f;
import p035lb.O0;
import p035lb.Q;
import p044ob.c;
import p079za.q;
import p079za.r;
import p079za.v;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a!\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006\u001a-\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0018\u00010\f*\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0010*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aI\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\f2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001aI\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\f2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0019\u001a3\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\"\b\b\u0000\u0010\u0010*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lob/c;", "LQa/q;", "type", "Lhb/b;", "", "f", "(Lob/c;LQa/q;)Lhb/b;", "j", "", "failOnMissingTypeArgSerializer", "g", "(Lob/c;LQa/q;Z)Lhb/b;", "", "typeArguments", "k", "(Lob/c;Ljava/util/List;Z)Ljava/util/List;", "T", "LQa/d;", "i", "(LQa/d;)Lhb/b;", "serializers", "Lkotlin/Function0;", "LQa/e;", "elementClassifierIfArray", "e", "(LQa/d;Ljava/util/List;LKa/a;)Lhb/b;", "c", "(LQa/d;Ljava/util/List;)Lhb/b;", "b", "shouldBeNullable", "d", "(Lhb/b;Z)Lhb/b;", "kotlinx-serialization-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/serialization/SerializersKt")
final /* synthetic */ class t {
    private static final b<? extends Object> b(d<Object> dVar, List<? extends b<Object>> list, a<? extends e> aVar) {
        if (C1346t.a(dVar, O.b(Collection.class)) || C1346t.a(dVar, O.b(List.class)) || C1346t.a(dVar, O.b(List.class)) || C1346t.a(dVar, O.b(ArrayList.class))) {
            return new C1373f(list.get(0));
        }
        if (C1346t.a(dVar, O.b(HashSet.class))) {
            return new Q(list.get(0));
        }
        if (C1346t.a(dVar, O.b(Set.class)) || C1346t.a(dVar, O.b(Set.class)) || C1346t.a(dVar, O.b(LinkedHashSet.class))) {
            return new C1370d0(list.get(0));
        }
        if (C1346t.a(dVar, O.b(HashMap.class))) {
            return new p035lb.O(list.get(0), list.get(1));
        }
        if (C1346t.a(dVar, O.b(Map.class)) || C1346t.a(dVar, O.b(Map.class)) || C1346t.a(dVar, O.b(LinkedHashMap.class))) {
            return new C1366b0(list.get(0), list.get(1));
        }
        if (C1346t.a(dVar, O.b(Map.Entry.class))) {
            return p025ib.a.j(list.get(0), list.get(1));
        }
        if (C1346t.a(dVar, O.b(q.class))) {
            return p025ib.a.m(list.get(0), list.get(1));
        }
        if (C1346t.a(dVar, O.b(v.class))) {
            return p025ib.a.o(list.get(0), list.get(1), list.get(2));
        }
        if (!A0.o(dVar)) {
            return null;
        }
        e eVarInvoke = aVar.invoke();
        C1346t.d(eVarInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return p025ib.a.a((d) eVarInvoke, list.get(0));
    }

    private static final b<? extends Object> c(d<Object> dVar, List<? extends b<Object>> list) {
        b[] bVarArr = (b[]) list.toArray(new b[0]);
        return A0.c(dVar, (b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    private static final <T> b<T> d(b<T> bVar, boolean z) {
        if (z) {
            return p025ib.a.t(bVar);
        }
        C1346t.d(bVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return bVar;
    }

    public static final b<? extends Object> e(d<Object> dVar, List<? extends b<Object>> serializers, a<? extends e> elementClassifierIfArray) {
        C1346t.f(dVar, "<this>");
        C1346t.f(serializers, "serializers");
        C1346t.f(elementClassifierIfArray, "elementClassifierIfArray");
        b<? extends Object> bVarB = b(dVar, serializers, elementClassifierIfArray);
        return bVarB == null ? c(dVar, serializers) : bVarB;
    }

    public static final b<Object> f(c cVar, Qa.q type) {
        C1346t.f(cVar, "<this>");
        C1346t.f(type, "type");
        b<Object> bVarG = g(cVar, type, true);
        if (bVarG != null) {
            return bVarG;
        }
        A0.p(B0.c(type));
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    private static final b<Object> g(c cVar, Qa.q qVar, boolean z) {
        b<Object> bVarM;
        b<? extends Object> bVarA;
        f fVar;
        d<Object> dVarC = B0.c(qVar);
        boolean zIsMarkedNullable = qVar.isMarkedNullable();
        List<s> arguments = qVar.getArguments();
        final ArrayList arrayList = new ArrayList(C1321q.v(arguments, 10));
        Iterator<T> it = arguments.iterator();
        while (it.hasNext()) {
            arrayList.add(B0.g((s) it.next()));
        }
        if (arrayList.isEmpty()) {
            if (!A0.l(dVarC) || c.b(cVar, dVarC, null, 2, null) == null) {
                bVarM = q.m(dVarC, zIsMarkedNullable);
            } else {
                bVarM = null;
            }
        } else if (cVar.getHasInterfaceContextualSerializers()) {
            bVarM = null;
        } else {
            Object objN = q.n(dVarC, arrayList, zIsMarkedNullable);
            if (r.g(objN)) {
                objN = null;
            }
            bVarM = (b) objN;
        }
        if (bVarM != null) {
            return bVarM;
        }
        if (arrayList.isEmpty()) {
            bVarA = r.c(dVarC);
            if (bVarA == null && (bVarA = c.b(cVar, dVarC, null, 2, null)) == null) {
                if (A0.l(dVarC)) {
                    fVar = new f(dVarC);
                    bVarA = fVar;
                } else {
                    bVarA = null;
                }
            }
        } else {
            List<b<Object>> listE = r.e(cVar, arrayList, z);
            if (listE == null) {
                return null;
            }
            b<? extends Object> bVarA2 = r.a(dVarC, listE, new a() { // from class: hb.s
                @Override // Ka.a
                public final Object invoke() {
                    return t.h(arrayList);
                }
            });
            if (bVarA2 == null) {
                bVarA = cVar.a(dVarC, listE);
                if (bVarA == null) {
                    if (A0.l(dVarC)) {
                        fVar = new f(dVarC);
                        bVarA = fVar;
                    } else {
                        bVarA = null;
                    }
                }
            } else {
                bVarA = bVarA2;
            }
        }
        if (bVarA != null) {
            return d(bVarA, zIsMarkedNullable);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e h(List list) {
        return ((Qa.q) list.get(0)).getClassifier();
    }

    public static final <T> b<T> i(d<T> dVar) {
        C1346t.f(dVar, "<this>");
        b<T> bVarB = A0.b(dVar);
        return bVarB == null ? O0.b(dVar) : bVarB;
    }

    public static final b<Object> j(c cVar, Qa.q type) {
        C1346t.f(cVar, "<this>");
        C1346t.f(type, "type");
        return g(cVar, type, false);
    }

    public static final List<b<Object>> k(c cVar, List<? extends Qa.q> typeArguments, boolean z) {
        C1346t.f(cVar, "<this>");
        C1346t.f(typeArguments, "typeArguments");
        if (z) {
            ArrayList arrayList = new ArrayList(C1321q.v(typeArguments, 10));
            Iterator<T> it = typeArguments.iterator();
            while (it.hasNext()) {
                arrayList.add(r.b(cVar, (Qa.q) it.next()));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(typeArguments, 10));
        Iterator<T> it2 = typeArguments.iterator();
        while (it2.hasNext()) {
            b<Object> bVarD = r.d(cVar, (Qa.q) it2.next());
            if (bVarD == null) {
                return null;
            }
            arrayList2.add(bVarD);
        }
        return arrayList2;
    }
}
