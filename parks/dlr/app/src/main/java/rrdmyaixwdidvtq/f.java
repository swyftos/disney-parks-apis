package rrdmyaixwdidvtq;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0012\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "", "", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "evals", "<init>", "(Ljava/util/List;)V", "T", OrionDeepLinkConstants.ID_KEY, "Lkotlin/Function1;", "fallback", "getOrElse", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getOrNull", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;)Ljava/lang/Object;", "getOrThrow", "getRaw", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;)Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", "results", "Ljava/util/Map;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {
    public static int b = 78;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    @NotNull
    private final Map<jq0.o<?>, c> a;

    public f(@NotNull List<? extends Pair<? extends jq0.o<?>, ? extends c>> list) {
        Intrinsics.checkNotNullParameter(list, "evals");
        this.a = MapsKt.toMap(list);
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

    @Nullable
    public final <T> c d(@NotNull jq0.o<T> oVar) {
        Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
        Map<jq0.o<?>, c> map = this.a;
        int i = b;
        if ((i * (a() + i)) % e != 0) {
            b = b();
            c = 63;
        }
        return map.get(oVar);
    }

    @Nullable
    public final <T> T e(@NotNull jq0.o<T> oVar) {
        Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
        c cVar = this.a.get(oVar);
        int i = b;
        if ((i * (d + i)) % e != 0) {
            b = b();
            c = 15;
        }
        if (cVar instanceof jq0.k) {
            return (T) ((jq0.k) cVar).b();
        }
        if (cVar == null) {
            throw new NoSuchElementException(oVar + " was not collected");
        }
        if (!(cVar instanceof jq0.b)) {
            s0.a.o("Datum " + oVar + " unavailable due to " + cVar, new Object[0]);
            return null;
        }
        int i2 = b;
        if ((i2 * (d + i2)) % e != 0) {
            b = b();
            c = b();
        }
        s0.a.h("Datum " + oVar + " unavailable due to " + cVar, new Object[0]);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final <T> T f(@NotNull jq0.o<T> oVar) throws Exception {
        Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
        c cVar = this.a.get(oVar);
        if (cVar instanceof jq0.k) {
            return (T) ((jq0.k) cVar).b();
        }
        if (cVar instanceof jq0.j) {
            throw ((jq0.j) cVar).a();
        }
        if (cVar instanceof jq0.b) {
            IllegalStateException illegalStateException = new IllegalStateException((oVar + " unavialable due an error: " + ((jq0.b) cVar).a()).toString());
            int i = b;
            if (((d + i) * i) % e == c) {
                throw illegalStateException;
            }
            b = 74;
            c = 25;
            throw illegalStateException;
        }
        if (cVar instanceof jq0.g) {
            throw new IllegalStateException((oVar + " unavailable due to missing disclosure: " + ((jq0.g) cVar).a()).toString());
        }
        if (cVar instanceof jq0.i) {
            throw new IllegalStateException((oVar + " unavailable due to missing permission: " + ((jq0.i) cVar).a()).toString());
        }
        if (Intrinsics.areEqual(cVar, jq0.a.f) ? true : Intrinsics.areEqual(cVar, jq0.l.f)) {
            throw new Exception("Datum " + oVar + " is not available on this device");
        }
        if (cVar instanceof jq0.n) {
            throw new IllegalStateException(("No DataProvider found for " + oVar).toString());
        }
        if (cVar == null) {
            throw new NoSuchElementException(oVar + " was not collected");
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

    public final <T> T g(@NotNull jq0.o<T> oVar, @NotNull Function1<? super c, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
        Intrinsics.checkNotNullParameter(function1, "fallback");
        c cVar = this.a.get(oVar);
        if (cVar instanceof jq0.k) {
            T t = (T) ((jq0.k) cVar).b();
            int i = b;
            if (((d + i) * i) % e != c) {
                b = 91;
                c = b();
            }
            return t;
        }
        if (cVar == null) {
            throw new NoSuchElementException(oVar + " was not collected");
        }
        int i2 = b;
        if (((d + i2) * i2) % c() != c) {
            b = b();
            c = 91;
        }
        return (T) function1.invoke(cVar);
    }
}
