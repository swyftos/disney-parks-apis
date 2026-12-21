package p157lb;

import Ka.l;
import Qa.d;
import p104hb.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR/\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, d2 = {"Llb/t;", "T", "Llb/S0;", "Lkotlin/Function1;", "LQa/d;", "Lhb/b;", "compute", "<init>", "(LKa/l;)V", "", "key", "a", "(LQa/d;)Lhb/b;", "LKa/l;", "b", "()LKa/l;", "Llb/v;", "Llb/m;", "Llb/v;", "classValue", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C4492t<T> implements S0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<d<?>, b<T>> compute;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C4496v<C4479m<T>> classValue;

    /* JADX INFO: renamed from: lb.t$a */
    /* JADX INFO: compiled from: Caching.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Ka.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f47641b;

        public a(d dVar) {
            this.f47641b = dVar;
        }

        @Override // Ka.a
        public final T invoke() {
            return (T) new C4479m(C4492t.this.b().invoke(this.f47641b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4492t(l<? super d<?>, ? extends b<T>> compute) {
        C4448t.f(compute, "compute");
        this.compute = compute;
        this.classValue = new C4496v<>();
    }

    @Override // p157lb.S0
    public b<T> a(d<Object> key) {
        C4448t.f(key, "key");
        Object obj = this.classValue.get(Ja.a.b(key));
        C4448t.e(obj, "get(...)");
        C4480m0 c4480m0 = (C4480m0) obj;
        T t10 = c4480m0.reference.get();
        if (t10 == null) {
            t10 = (T) c4480m0.a(new a(key));
        }
        return t10.serializer;
    }

    public final l<d<?>, b<T>> b() {
        return this.compute;
    }
}
