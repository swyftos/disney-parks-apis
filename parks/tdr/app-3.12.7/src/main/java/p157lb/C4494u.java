package p157lb;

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

/* JADX INFO: renamed from: lb.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012,\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R:\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Llb/u;", "T", "Llb/z0;", "Lkotlin/Function2;", "LQa/d;", "", "", "LQa/q;", "Lhb/b;", "compute", "<init>", "(LKa/p;)V", "key", "types", "Lza/r;", "a", "(LQa/d;Ljava/util/List;)Ljava/lang/Object;", "LKa/p;", "Llb/v;", "Llb/y0;", "b", "Llb/v;", "classValue", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C4494u<T> implements InterfaceC4505z0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p<d<Object>, List<? extends q>, b<T>> compute;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C4496v<C4503y0<T>> classValue;

    /* JADX INFO: renamed from: lb.u$a */
    /* JADX INFO: compiled from: Caching.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Ka.a<T> {
        @Override // Ka.a
        public final T invoke() {
            return (T) new C4503y0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4494u(p<? super d<Object>, ? super List<? extends q>, ? extends b<T>> compute) {
        C4448t.f(compute, "compute");
        this.compute = compute;
        this.classValue = new C4496v<>();
    }

    @Override // p157lb.InterfaceC4505z0
    public Object a(d<Object> key, List<? extends q> types) {
        Object objB;
        C4448t.f(key, "key");
        C4448t.f(types, "types");
        Object obj = this.classValue.get(Ja.a.b(key));
        C4448t.e(obj, "get(...)");
        C4480m0 c4480m0 = (C4480m0) obj;
        T t10 = c4480m0.reference.get();
        if (t10 == null) {
            t10 = (T) c4480m0.a(new a());
        }
        C4503y0 c4503y0 = t10;
        ArrayList arrayList = new ArrayList(C4423q.v(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(new Y((q) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = c4503y0.serializers;
        Object obj2 = concurrentHashMap.get(arrayList);
        if (obj2 == null) {
            try {
                r.Companion companion = r.INSTANCE;
                objB = r.b(this.compute.invoke(key, types));
            } catch (Throwable th) {
                r.Companion companion2 = r.INSTANCE;
                objB = r.b(s.a(th));
            }
            r rVarA = r.a(objB);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, rVarA);
            obj2 = objPutIfAbsent == null ? rVarA : objPutIfAbsent;
        }
        C4448t.e(obj2, "getOrPut(...)");
        return ((r) obj2).getValue();
    }
}
