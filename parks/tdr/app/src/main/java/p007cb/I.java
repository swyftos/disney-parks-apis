package p007cb;

import Ca.i;
import Ka.p;
import Xa.R0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"2\u0010\u0017\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"LCa/i;", "context", "", "g", "(LCa/i;)Ljava/lang/Object;", "countOrElement", "i", "(LCa/i;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "Lza/G;", "f", "(LCa/i;Ljava/lang/Object;)V", "Lcb/B;", "a", "Lcb/B;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "LCa/i$b;", "b", "LKa/p;", "countAll", "LXa/R0;", "c", "findOne", "Lcb/M;", "d", "updateState", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class I {
    public static final B a = new B("NO_THREAD_ELEMENTS");
    private static final p<Object, i.b, Object> b = new p() { // from class: cb.F
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return I.d(obj, (i.b) obj2);
        }
    };
    private static final p<R0<?>, i.b, R0<?>> c = new p() { // from class: cb.G
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return I.e((R0) obj, (i.b) obj2);
        }
    };
    private static final p<M, i.b, M> d = new p() { // from class: cb.H
        @Override // Ka.p
        public final Object invoke(Object obj, Object obj2) {
            return I.h((M) obj, (i.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, i.b bVar) {
        if (!(bVar instanceof R0)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R0<?> e(R0<?> r0, i.b bVar) {
        if (r0 != null) {
            return r0;
        }
        if (bVar instanceof R0) {
            return (R0) bVar;
        }
        return null;
    }

    public static final void f(i iVar, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof M) {
            ((M) obj).b(iVar);
            return;
        }
        Object objFold = iVar.fold(null, c);
        C1346t.d(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((R0) objFold).P(iVar, obj);
    }

    public static final Object g(i iVar) {
        Object objFold = iVar.fold(0, b);
        C1346t.c(objFold);
        return objFold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final M h(M m, i.b bVar) {
        if (bVar instanceof R0) {
            R0<?> r0 = (R0) bVar;
            m.a(r0, r0.E(m.context));
        }
        return m;
    }

    public static final Object i(i iVar, Object obj) {
        if (obj == null) {
            obj = g(iVar);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return iVar.fold(new M(iVar, ((Number) obj).intValue()), d);
        }
        C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((R0) obj).E(iVar);
    }
}
