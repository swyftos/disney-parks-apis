package p039n7;

import io.reactivex.BackpressureStrategy;
import io.realm.C1508f0;
import io.realm.W;
import io.realm.Z;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: RealmObservableFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a implements p039n7.b {
    private static final BackpressureStrategy e = BackpressureStrategy.LATEST;
    private final boolean a;
    private ThreadLocal<d<C1508f0>> b = new C0094a();
    private ThreadLocal<d<W>> c = new b();
    private ThreadLocal<d<Z>> d = new c();

    /* JADX INFO: renamed from: n7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RealmObservableFactory.java */
    class C0094a extends ThreadLocal<d<C1508f0>> {
        C0094a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d<C1508f0> initialValue() {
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

    public a(boolean z) {
        this.a = z;
    }

    public boolean equals(Object obj) {
        return obj instanceof a;
    }

    public int hashCode() {
        return 37;
    }

    /* JADX INFO: compiled from: RealmObservableFactory.java */
    private static class d<K> {
        private final Map<K, Integer> a;

        private d() {
            this.a = new IdentityHashMap();
        }

        /* synthetic */ d(C0094a c0094a) {
            this();
        }
    }
}
