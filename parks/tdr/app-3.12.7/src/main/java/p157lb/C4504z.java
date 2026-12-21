package p157lb;

import Ja.a;
import Ka.p;
import Qa.d;
import Qa.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p104hb.b;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.r;
import p337za.s;

/* JADX INFO: renamed from: lb.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012,\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R:\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R*\u0010\u0017\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Llb/z;", "T", "Llb/z0;", "Lkotlin/Function2;", "LQa/d;", "", "", "LQa/q;", "Lhb/b;", "compute", "<init>", "(LKa/p;)V", "key", "types", "Lza/r;", "a", "(LQa/d;Ljava/util/List;)Ljava/lang/Object;", "LKa/p;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Llb/y0;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C4504z<T> implements InterfaceC4505z0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p<d<Object>, List<? extends q>, b<T>> compute;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ConcurrentHashMap<Class<?>, C4503y0<T>> cache;

    /* JADX WARN: Multi-variable type inference failed */
    public C4504z(p<? super d<Object>, ? super List<? extends q>, ? extends b<T>> compute) {
        C4448t.f(compute, "compute");
        this.compute = compute;
        this.cache = new ConcurrentHashMap<>();
    }

    @Override // p157lb.InterfaceC4505z0
    public Object a(d<Object> key, List<? extends q> types) {
        Object objB;
        C4503y0<T> c4503y0PutIfAbsent;
        C4448t.f(key, "key");
        C4448t.f(types, "types");
        ConcurrentHashMap<Class<?>, C4503y0<T>> concurrentHashMap = this.cache;
        Class<?> clsB = a.b(key);
        C4503y0<T> c4503y0 = concurrentHashMap.get(clsB);
        if (c4503y0 == null && (c4503y0PutIfAbsent = concurrentHashMap.putIfAbsent(clsB, (c4503y0 = new C4503y0<>()))) != null) {
            c4503y0 = c4503y0PutIfAbsent;
        }
        C4503y0<T> c4503y1 = c4503y0;
        ArrayList arrayList = new ArrayList(C4423q.v(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(new Y((q) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = ((C4503y0) c4503y1).serializers;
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
        C4448t.e(obj, "getOrPut(...)");
        return ((r) obj).getValue();
    }
}
