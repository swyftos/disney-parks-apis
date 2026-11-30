package rrdmyaixwdidvtq;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0012\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "", "", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "evals", "<init>", "(Ljava/util/List;)V", "T", "id", "Lkotlin/Function1;", "fallback", "getOrElse", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getOrNull", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;)Ljava/lang/Object;", "getOrThrow", "getRaw", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;)Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", "results", "Ljava/util/Map;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {
    public static int b = 78;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;
    private final Map<gq0.o<?>, c> a;

    public f(List<? extends Pair<? extends gq0.o<?>, ? extends c>> evals) {
        Intrinsics.checkNotNullParameter(evals, "evals");
        this.a = MapsKt.toMap(evals);
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 62;
    }

    public static int c() {
        return 2;
    }

    public final <T> c d(gq0.o<T> id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<gq0.o<?>, c> map = this.a;
        int i = b;
        if ((i * (a() + i)) % e != 0) {
            b = b();
            c = 63;
        }
        return map.get(id);
    }

    public final <T> T e(gq0.o<T> id) {
        Intrinsics.checkNotNullParameter(id, "id");
        c cVar = this.a.get(id);
        int i = b;
        if ((i * (d + i)) % e != 0) {
            b = b();
            c = 15;
        }
        if (cVar instanceof gq0.k) {
            return (T) ((gq0.k) cVar).b();
        }
        if (cVar == null) {
            throw new NoSuchElementException(id + " was not collected");
        }
        if (!(cVar instanceof gq0.b)) {
            s0.a.o("Datum " + id + " unavailable due to " + cVar, new Object[0]);
            return null;
        }
        int i2 = b;
        if ((i2 * (d + i2)) % e != 0) {
            b = b();
            c = b();
        }
        s0.a.h("Datum " + id + " unavailable due to " + cVar, new Object[0]);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public final <T> T f(gq0.o<T> id) throws Exception {
        Intrinsics.checkNotNullParameter(id, "id");
        c cVar = this.a.get(id);
        if (cVar instanceof gq0.k) {
            return (T) ((gq0.k) cVar).b();
        }
        if (cVar instanceof gq0.j) {
            throw ((gq0.j) cVar).a();
        }
        if (cVar instanceof gq0.b) {
            IllegalStateException illegalStateException = new IllegalStateException((id + " unavialable due an error: " + ((gq0.b) cVar).a()).toString());
            int i = b;
            if (((d + i) * i) % e == c) {
                throw illegalStateException;
            }
            b = 74;
            c = 25;
            throw illegalStateException;
        }
        if (cVar instanceof gq0.g) {
            throw new IllegalStateException((id + " unavailable due to missing disclosure: " + ((gq0.g) cVar).a()).toString());
        }
        if (cVar instanceof gq0.i) {
            throw new IllegalStateException((id + " unavailable due to missing permission: " + ((gq0.i) cVar).a()).toString());
        }
        if (Intrinsics.areEqual(cVar, gq0.a.f) ? true : Intrinsics.areEqual(cVar, gq0.l.f)) {
            throw new Exception("Datum " + id + " is not available on this device");
        }
        if (cVar instanceof gq0.n) {
            throw new IllegalStateException(("No DataProvider found for " + id).toString());
        }
        if (cVar == null) {
            throw new NoSuchElementException(id + " was not collected");
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        int i2 = b;
        if (((d + i2) * i2) % e == c) {
            throw noWhenBranchMatchedException;
        }
        b = b();
        c = 60;
        throw noWhenBranchMatchedException;
    }

    public final <T> T g(gq0.o<T> id, Function1<? super c, ? extends T> fallback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        c cVar = this.a.get(id);
        if (cVar instanceof gq0.k) {
            T t = (T) ((gq0.k) cVar).b();
            int i = b;
            if (((d + i) * i) % e != c) {
                b = 91;
                c = b();
            }
            return t;
        }
        if (cVar == null) {
            throw new NoSuchElementException(id + " was not collected");
        }
        int i2 = b;
        if (((d + i2) * i2) % c() != c) {
            b = b();
            c = 91;
        }
        return fallback.invoke(cVar);
    }
}
