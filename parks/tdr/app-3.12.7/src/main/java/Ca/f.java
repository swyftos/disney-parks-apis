package Ca;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ContinuationInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"LCa/f;", "LCa/i$b;", "T", "LCa/e;", "continuation", "G0", "(LCa/e;)LCa/e;", "Lza/G;", "M0", "(LCa/e;)V", "K", "b", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f extends i.b {

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f1407a;

    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static <E extends i.b> E a(f fVar, i.c<E> key) {
            E e10;
            C4448t.f(key, "key");
            if (!(key instanceof b)) {
                if (f.INSTANCE != key) {
                    return null;
                }
                C4448t.d(fVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return fVar;
            }
            b bVar = (b) key;
            if (!bVar.a(fVar.getKey()) || (e10 = (E) bVar.b(fVar)) == null) {
                return null;
            }
            return e10;
        }

        public static i b(f fVar, i.c<?> key) {
            C4448t.f(key, "key");
            if (!(key instanceof b)) {
                return f.INSTANCE == key ? j.f1408a : fVar;
            }
            b bVar = (b) key;
            return (!bVar.a(fVar.getKey()) || bVar.b(fVar) == null) ? fVar : j.f1408a;
        }
    }

    /* JADX INFO: renamed from: Ca.f$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LCa/f$b;", "LCa/i$c;", "LCa/f;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements i.c<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f1407a = new Companion();

        private Companion() {
        }
    }

    <T> e<T> G0(e<? super T> continuation);

    void M0(e<?> continuation);
}
