package p035lb;

import Ja.a;
import Ka.p;
import Qa.d;
import Qa.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.r;
import p079za.s;

/* JADX INFO: renamed from: lb.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012,\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R:\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R*\u0010\u0017\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Llb/z;", "T", "Llb/z0;", "Lkotlin/Function2;", "LQa/d;", "", "", "LQa/q;", "Lhb/b;", "compute", "<init>", "(LKa/p;)V", "key", "types", "Lza/r;", "a", "(LQa/d;Ljava/util/List;)Ljava/lang/Object;", "LKa/p;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Llb/y0;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C1412z<T> implements InterfaceC1413z0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p<d<Object>, List<? extends q>, b<T>> compute;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ConcurrentHashMap<Class<?>, C1411y0<T>> cache;

    /* JADX WARN: Multi-variable type inference failed */
    public C1412z(p<? super d<Object>, ? super List<? extends q>, ? extends b<T>> compute) {
        C1346t.f(compute, "compute");
        this.compute = compute;
        this.cache = new ConcurrentHashMap<>();
    }

    @Override // p035lb.InterfaceC1413z0
    public Object a(d<Object> key, List<? extends q> types) {
        Object objB;
        C1411y0<T> c1411y0PutIfAbsent;
        C1346t.f(key, "key");
        C1346t.f(types, "types");
        ConcurrentHashMap<Class<?>, C1411y0<T>> concurrentHashMap = this.cache;
        Class<?> clsB = a.b(key);
        C1411y0<T> c1411y0 = concurrentHashMap.get(clsB);
        if (c1411y0 == null && (c1411y0PutIfAbsent = concurrentHashMap.putIfAbsent(clsB, (c1411y0 = new C1411y0<>()))) != null) {
            c1411y0 = c1411y0PutIfAbsent;
        }
        C1411y0<T> c1411y1 = c1411y0;
        ArrayList arrayList = new ArrayList(C1321q.v(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(new Y((q) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = ((C1411y0) c1411y1).serializers;
        Object obj = concurrentHashMap2.get(arrayList);
        if (obj == null) {
            try {
                r.Companion companion = r.INSTANCE;
                objB = r.b(this.compute.invoke(key, types));
            } catch (Throwable th) {
                r.Companion companion2 = r.INSTANCE;
                objB = r.b(s.a(th));
            }
            r rVarA = r.a(objB);
            Object objPutIfAbsent = concurrentHashMap2.putIfAbsent(arrayList, rVarA);
            obj = objPutIfAbsent == null ? rVarA : objPutIfAbsent;
        }
        C1346t.e(obj, "getOrPut(...)");
        return ((r) obj).getValue();
    }
}
