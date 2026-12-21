package p275v0;

import p012ab.d;
import p012ab.p;
import p012ab.z;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: DataStoreInMemoryCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\t8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\u0004R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000eR\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lv0/k;", "T", "", "<init>", "()V", "Lv0/C;", "newState", "c", "(Lv0/C;)Lv0/C;", "Lab/p;", "a", "Lab/p;", "getCachedValue$annotations", "cachedValue", "()Lv0/C;", "currentState", "Lab/d;", "b", "()Lab/d;", "flow", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p<C<T>> cachedValue;

    public k() {
        G g10 = G.f56832b;
        C4448t.d(g10, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.cachedValue = z.a(g10);
    }

    public final C<T> a() {
        return this.cachedValue.getValue();
    }

    public final d<C<T>> b() {
        return this.cachedValue;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final C<T> c(C<T> newState) {
        C<T> value;
        C<T> c10;
        C4448t.f(newState, "newState");
        p<C<T>> pVar = this.cachedValue;
        do {
            value = pVar.getValue();
            c10 = value;
            if (c10 instanceof w ? true : C4448t.a(c10, G.f56832b)) {
                c10 = newState;
            } else if (c10 instanceof C5345e) {
                if (newState.getVersion() > c10.getVersion()) {
                    c10 = newState;
                }
            } else if (!(c10 instanceof q)) {
                throw new NoWhenBranchMatchedException();
            }
        } while (!pVar.c(value, c10));
        return c10;
    }
}
