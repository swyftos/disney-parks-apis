package p157lb;

import Ja.a;
import Ka.l;
import Qa.d;
import java.util.concurrent.ConcurrentHashMap;
import p104hb.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR,\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR*\u0010\u0013\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Llb/y;", "T", "Llb/S0;", "Lkotlin/Function1;", "LQa/d;", "Lhb/b;", "compute", "<init>", "(LKa/l;)V", "", "key", "a", "(LQa/d;)Lhb/b;", "LKa/l;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Llb/m;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C4502y<T> implements S0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<d<?>, b<T>> compute;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ConcurrentHashMap<Class<?>, C4479m<T>> cache;

    /* JADX WARN: Multi-variable type inference failed */
    public C4502y(l<? super d<?>, ? extends b<T>> compute) {
        C4448t.f(compute, "compute");
        this.compute = compute;
        this.cache = new ConcurrentHashMap<>();
    }

    @Override // p157lb.S0
    public b<T> a(d<Object> key) {
        C4479m<T> c4479mPutIfAbsent;
        C4448t.f(key, "key");
        ConcurrentHashMap<Class<?>, C4479m<T>> concurrentHashMap = this.cache;
        Class<?> clsB = a.b(key);
        C4479m<T> c4479m = concurrentHashMap.get(clsB);
        if (c4479m == null && (c4479mPutIfAbsent = concurrentHashMap.putIfAbsent(clsB, (c4479m = new C4479m<>(this.compute.invoke(key))))) != null) {
            c4479m = c4479mPutIfAbsent;
        }
        return c4479m.serializer;
    }
}
