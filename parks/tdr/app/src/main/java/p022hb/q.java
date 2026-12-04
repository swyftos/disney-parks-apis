package p022hb;

import Ka.a;
import Ka.l;
import Ka.p;
import Qa.d;
import Qa.e;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p035lb.A0;
import p035lb.C1391o;
import p035lb.InterfaceC1413z0;
import p035lb.S0;

/* JADX INFO: compiled from: SerializersCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\"(\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\"\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0017\u0010\u0014\"\"\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00198\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u0014\"\"\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00198\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u0012\u0004\b\u001f\u0010\u0014¨\u0006!"}, d2 = {"LQa/d;", "", "clazz", "", "isNullable", "Lhb/b;", "m", "(LQa/d;Z)Lhb/b;", "", "LQa/q;", "types", "Lza/r;", "n", "(LQa/d;Ljava/util/List;Z)Ljava/lang/Object;", "Llb/S0;", "a", "Llb/S0;", "getSERIALIZERS_CACHE", "()Llb/S0;", "getSERIALIZERS_CACHE$annotations", "()V", "SERIALIZERS_CACHE", "b", "getSERIALIZERS_CACHE_NULLABLE$annotations", "SERIALIZERS_CACHE_NULLABLE", "Llb/z0;", "c", "Llb/z0;", "getPARAMETRIZED_SERIALIZERS_CACHE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE", "d", "getPARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q {
    private static final S0<? extends Object> a = C1391o.a(new l() { // from class: hb.k
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return q.k((d) obj);
        }
    });
    private static final S0<Object> b = C1391o.a(new l() { // from class: hb.l
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return q.l((d) obj);
        }
    });
    private static final InterfaceC1413z0<? extends Object> c = C1391o.b(new p() { // from class: hb.m
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return q.g((d) obj, (List) obj2);
        }
    });
    private static final InterfaceC1413z0<Object> d = C1391o.b(new p() { // from class: hb.n
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return q.i((d) obj, (List) obj2);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final b g(d clazz, final List types) {
        C1346t.f(clazz, "clazz");
        C1346t.f(types, "types");
        List<b<Object>> listE = r.e(p044ob.d.a(), types, true);
        C1346t.c(listE);
        return r.a(clazz, listE, new a() { // from class: hb.o
            @Override // Ka.a
            public final Object invoke() {
                return q.h(types);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e h(List list) {
        return ((Qa.q) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b i(d clazz, final List types) {
        b bVarT;
        C1346t.f(clazz, "clazz");
        C1346t.f(types, "types");
        List<b<Object>> listE = r.e(p044ob.d.a(), types, true);
        C1346t.c(listE);
        b<? extends Object> bVarA = r.a(clazz, listE, new a() { // from class: hb.p
            @Override // Ka.a
            public final Object invoke() {
                return q.j(types);
            }
        });
        if (bVarA == null || (bVarT = p025ib.a.t(bVarA)) == null) {
            return null;
        }
        return bVarT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e j(List list) {
        return ((Qa.q) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b k(d it) {
        C1346t.f(it, "it");
        b bVarC = r.c(it);
        if (bVarC != null) {
            return bVarC;
        }
        if (A0.l(it)) {
            return new f(it);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b l(d it) {
        b bVarT;
        C1346t.f(it, "it");
        b bVarC = r.c(it);
        if (bVarC == null) {
            bVarC = A0.l(it) ? new f(it) : null;
        }
        if (bVarC == null || (bVarT = p025ib.a.t(bVarC)) == null) {
            return null;
        }
        return bVarT;
    }

    public static final b<Object> m(d<Object> clazz, boolean z) {
        C1346t.f(clazz, "clazz");
        if (z) {
            return b.a(clazz);
        }
        b<? extends Object> bVarA = a.a(clazz);
        if (bVarA != null) {
            return bVarA;
        }
        return null;
    }

    public static final Object n(d<Object> clazz, List<? extends Qa.q> types, boolean z) {
        C1346t.f(clazz, "clazz");
        C1346t.f(types, "types");
        return !z ? c.a(clazz, types) : d.a(clazz, types);
    }
}
