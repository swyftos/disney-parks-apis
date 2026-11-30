package rrdmyaixwdidvtq;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0003!\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\t2\u001c\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "<init>", "()V", "", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "newEvals", "", "cacheEvals", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", "getCachedEvals", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;", "key", "restoreValue", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;)Ljava/lang/Object;", ServicesConstants.VALUE, "storeValue", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;Ljava/lang/Object;)V", "Lgn0/a;", "cacheMutex", "Lgn0/a;", "", "evaluationCache", "Ljava/util/Map;", "Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "generalCache", "Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "CacheKey", "ContextCache", "Key", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataContext.kt\ncom/inmobile/sse/datacollection/providers/DataContext\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,88:1\n107#2,10:89\n107#2,10:99\n*S KotlinDebug\n*F\n+ 1 DataContext.kt\ncom/inmobile/sse/datacollection/providers/DataContext\n*L\n31#1:89,10\n41#1:99,10\n*E\n"})
public final class m extends AbstractCoroutineContextElement {

    @NotNull
    public static final b i;
    public static int j = 81;
    public static int k = 0;
    public static int l = 1;
    public static int m = 2;

    @NotNull
    private final Map<jq0.o<?>, rrdmyaixwdidvtq.c> f;

    @NotNull
    private final gn0.a g;

    @NotNull
    private final d h;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.providers.DataContext", f = "DataContext.kt", i = {0, 0, 0}, l = {94}, m = "getCachedEvals", n = {"this", "ids", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public /* synthetic */ Object r;
        public int t;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 67;
        }

        public static int n() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return m.this.P(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/inmobile/sse/datacollection/providers/DataContext;", "<init>", "()V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b implements CoroutineContext.Key<m> {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010&\n\u0000\u0010\u0000\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function1<Map.Entry<? extends jq0.o<?>, ? extends rrdmyaixwdidvtq.c>, Pair<? extends jq0.o<?>, ? extends rrdmyaixwdidvtq.c>> {
        public static final c l = new c();

        static {
            int iH = h();
            int i = (iH * (i() + iH)) % g();
        }

        public c() {
            super(1);
        }

        public static int f() {
            return 0;
        }

        public static int g() {
            return 2;
        }

        public static int h() {
            return 74;
        }

        public static int i() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Pair<jq0.o<?>, rrdmyaixwdidvtq.c> pairJ = j((Map.Entry) obj);
            int iH = ((h() + i()) * h()) % g();
            f();
            return pairJ;
        }

        @NotNull
        public final Pair<jq0.o<?>, rrdmyaixwdidvtq.c> j(@NotNull Map.Entry<? extends jq0.o<?>, ? extends rrdmyaixwdidvtq.c> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return TuplesKt.to(entry.getKey(), entry.getValue());
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u000e\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "", "<init>", "()V", "T", "Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;", "key", "get", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;)Ljava/lang/Object;", ServicesConstants.VALUE, "", "put", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;Ljava/lang/Object;)V", "", "pairs", "Ljava/util/Map;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d {

        @NotNull
        private final Map<Object, Object> a = new LinkedHashMap();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "it", "", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class e extends Lambda implements Function1<Map.Entry<? extends jq0.o<?>, ? extends rrdmyaixwdidvtq.c>, Boolean> {
        public final /* synthetic */ Collection<jq0.o<?>> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Collection<? extends jq0.o<?>> collection) {
            super(1);
            this.l = collection;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 0;
        }

        public static int h() {
            return 82;
        }

        public static int i() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iH = ((h() + f()) * h()) % i();
            g();
            return j((Map.Entry) obj);
        }

        @NotNull
        public final Boolean j(@NotNull Map.Entry<? extends jq0.o<?>, ? extends rrdmyaixwdidvtq.c> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            Collection<jq0.o<?>> collection = this.l;
            int iH = h();
            if ((iH * (f() + iH)) % i() != 0) {
                int iH2 = h();
                int iF = (iH2 * (f() + iH2)) % i();
            }
            return Boolean.valueOf(collection.contains(entry.getKey()));
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.providers.DataContext", f = "DataContext.kt", i = {0, 0, 0}, l = {94}, m = "cacheEvals", n = {"this", "newEvals", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class f extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public /* synthetic */ Object r;
        public int t;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 87;
        }

        public static int n() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            int i = this.t;
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            this.t = i | Integer.MIN_VALUE;
            return m.this.Q(null, this);
        }
    }

    static {
        b bVar = new b(null);
        int i2 = j;
        if (((l + i2) * i2) % m != k) {
            j = K();
            k = K();
        }
        int i3 = j;
        if (((l + i3) * i3) % m != k) {
            j = K();
            k = 85;
        }
        i = bVar;
    }

    public m() {
        super(i);
        this.f = new LinkedHashMap();
        this.g = gn0.g.b(false, 1, (Object) null);
        this.h = new d();
    }

    public static int K() {
        return 13;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object P(@NotNull Collection<? extends jq0.o<?>> collection, @NotNull Continuation<? super List<? extends Pair<? extends jq0.o<?>, ? extends rrdmyaixwdidvtq.c>>> continuation) {
        a aVar;
        gn0.a aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.t = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar.t;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar2 = this.g;
            aVar.o = this;
            aVar.p = collection;
            aVar.q = aVar2;
            aVar.t = 1;
            if (aVar2.q((Object) null, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gn0.a aVar3 = (gn0.a) aVar.q;
            collection = (Collection) aVar.p;
            Object obj2 = aVar.o;
            int i4 = j;
            if ((i4 * (l + i4)) % m != 0) {
                j = K();
                k = 80;
            }
            ResultKt.throwOnFailure(obj);
            aVar2 = aVar3;
            this = (m) obj2;
        }
        try {
            List list = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(MapsKt.asSequence(this.f), new e(collection)), c.l));
            aVar2.u((Object) null);
            int i5 = j;
            if (((l + i5) * i5) % m != k) {
                j = K();
                k = K();
            }
            return list;
        } catch (Throwable th) {
            aVar2.u((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object Q(@NotNull List<? extends Pair<? extends jq0.o<?>, ? extends rrdmyaixwdidvtq.c>> list, @NotNull Continuation<? super Unit> continuation) {
        f fVar;
        gn0.a aVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.t = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        int i3 = j;
        if (((l + i3) * i3) % m != k) {
            j = K();
            k = K();
        }
        Object obj = fVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = fVar.t;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.g;
            int i5 = j;
            if (((l + i5) * i5) % m != k) {
                j = K();
                k = K();
            }
            fVar.o = this;
            fVar.p = list;
            fVar.q = aVar;
            fVar.t = 1;
            if (aVar.q((Object) null, fVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gn0.a aVar2 = (gn0.a) fVar.q;
            list = (List) fVar.p;
            m mVar = (m) fVar.o;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            this = mVar;
        }
        try {
            MapsKt.putAll(this.f, list);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.u((Object) null);
        }
    }
}
