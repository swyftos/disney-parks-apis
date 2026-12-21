package p126j7;

import io.reactivex.BackpressureStrategy;
import io.realm.C3483f0;
import io.realm.W;
import io.realm.Z;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: RealmObservableFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a implements p126j7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BackpressureStrategy f37604e = BackpressureStrategy.LATEST;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadLocal<d<C3483f0>> f37606b = new C0350a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThreadLocal<d<W>> f37607c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ThreadLocal<d<Z>> f37608d = new c();

    /* JADX INFO: renamed from: j7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RealmObservableFactory.java */
    class C0350a extends ThreadLocal<d<C3483f0>> {
        C0350a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d<C3483f0> initialValue() {
            return new d<>(null);
        }
    }

    /* JADX INFO: compiled from: RealmObservableFactory.java */
    class b extends ThreadLocal<d<W>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d<W> initialValue() {
            return new d<>(null);
        }
    }

    /* JADX INFO: compiled from: RealmObservableFactory.java */
    class c extends ThreadLocal<d<Z>> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d<Z> initialValue() {
            return new d<>(null);
        }
    }

    public a(boolean z10) {
        this.f37605a = z10;
    }

    public boolean equals(Object obj) {
        return obj instanceof a;
    }

    public int hashCode() {
        return 37;
    }

    /* JADX INFO: compiled from: RealmObservableFactory.java */
    private static class d<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<K, Integer> f37612a;

        private d() {
            this.f37612a = new IdentityHashMap();
        }

        /* synthetic */ d(C0350a c0350a) {
            this();
        }
    }
}
