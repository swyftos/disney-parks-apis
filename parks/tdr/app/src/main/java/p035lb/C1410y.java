package p035lb;

import Ja.a;
import Ka.l;
import Qa.d;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR,\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR*\u0010\u0013\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Llb/y;", "T", "Llb/S0;", "Lkotlin/Function1;", "LQa/d;", "Lhb/b;", "compute", "<init>", "(LKa/l;)V", "", "key", "a", "(LQa/d;)Lhb/b;", "LKa/l;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Llb/m;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C1410y<T> implements S0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l<d<?>, b<T>> compute;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ConcurrentHashMap<Class<?>, C1387m<T>> cache;

    /* JADX WARN: Multi-variable type inference failed */
    public C1410y(l<? super d<?>, ? extends b<T>> compute) {
        C1346t.f(compute, "compute");
        this.compute = compute;
        this.cache = new ConcurrentHashMap<>();
    }

    @Override // p035lb.S0
    public b<T> a(d<Object> key) {
        C1387m<T> c1387mPutIfAbsent;
        C1346t.f(key, "key");
        ConcurrentHashMap<Class<?>, C1387m<T>> concurrentHashMap = this.cache;
        Class<?> clsB = a.b(key);
        C1387m<T> c1387m = concurrentHashMap.get(clsB);
        if (c1387m == null && (c1387mPutIfAbsent = concurrentHashMap.putIfAbsent(clsB, (c1387m = new C1387m<>(this.compute.invoke(key))))) != null) {
            c1387m = c1387mPutIfAbsent;
        }
        return c1387m.serializer;
    }
}
