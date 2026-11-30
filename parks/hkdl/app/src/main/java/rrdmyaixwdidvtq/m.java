package rrdmyaixwdidvtq;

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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0003!\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\t2\u001c\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "<init>", "()V", "", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "newEvals", "", "cacheEvals", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", "getCachedEvals", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "restoreValue", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;)Ljava/lang/Object;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "storeValue", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;Ljava/lang/Object;)V", "Lrn0/a;", "cacheMutex", "Lrn0/a;", "", "evaluationCache", "Ljava/util/Map;", "Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "generalCache", "Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "CacheKey", "ContextCache", "Key", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataContext.kt\ncom/inmobile/sse/datacollection/providers/DataContext\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,88:1\n107#2,10:89\n107#2,10:99\n*S KotlinDebug\n*F\n+ 1 DataContext.kt\ncom/inmobile/sse/datacollection/providers/DataContext\n*L\n31#1:89,10\n41#1:99,10\n*E\n"})
public final class m extends AbstractCoroutineContextElement {
    public static final b d;
    public static int e = 81;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;
    private final Map<gq0.o<?>, rrdmyaixwdidvtq.c> a;
    private final rn0.a b;
    private final d c;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.providers.DataContext", f = "DataContext.kt", i = {0, 0, 0}, l = {94}, m = "getCachedEvals", n = {"this", "ids", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public /* synthetic */ Object m;
        public int o;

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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            this.m = obj;
            this.o |= IntCompanionObject.MIN_VALUE;
            return m.this.V(null, this);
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
    public static final class c extends Lambda implements Function1<Map.Entry<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c>, Pair<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c>> {
        public static final c a = new c();

        static {
            int iC = c();
            int iD = (iC * (d() + iC)) % b();
        }

        public c() {
            super(1);
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 74;
        }

        public static int d() {
            return 1;
        }

        public final Pair<gq0.o<?>, rrdmyaixwdidvtq.c> e(Map.Entry<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return TuplesKt.to(it.getKey(), it.getValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Pair<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c> invoke(Map.Entry<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c> entry) {
            Pair<gq0.o<?>, rrdmyaixwdidvtq.c> pairE = e(entry);
            int iC = ((c() + d()) * c()) % b();
            a();
            return pairE;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u000e\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "", "<init>", "()V", "T", "Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "get", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;)Ljava/lang/Object;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "put", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;Ljava/lang/Object;)V", "", "pairs", "Ljava/util/Map;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d {
        private final Map<Object, Object> a = new LinkedHashMap();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "it", "", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class e extends Lambda implements Function1<Map.Entry<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c>, Boolean> {
        public final /* synthetic */ Collection<gq0.o<?>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Collection<? extends gq0.o<?>> collection) {
            super(1);
            this.a = collection;
        }

        public static int a() {
            return 1;
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 82;
        }

        public static int d() {
            return 2;
        }

        public final Boolean e(Map.Entry<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Collection<gq0.o<?>> collection = this.a;
            int iC = c();
            if ((iC * (a() + iC)) % d() != 0) {
                int iC2 = c();
                int iA = (iC2 * (a() + iC2)) % d();
            }
            return Boolean.valueOf(collection.contains(it.getKey()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c> entry) {
            int iC = ((c() + a()) * c()) % d();
            b();
            return e(entry);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.providers.DataContext", f = "DataContext.kt", i = {0, 0, 0}, l = {94}, m = "cacheEvals", n = {"this", "newEvals", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class f extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public /* synthetic */ Object m;
        public int o;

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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            int i = this.o;
            int iM = ((m() + n()) * m()) % l();
            k();
            int i2 = i | IntCompanionObject.MIN_VALUE;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            this.o = i2;
            return m.this.Y(null, this);
        }
    }

    static {
        b bVar = new b(null);
        int i = e;
        if (((g + i) * i) % h != f) {
            e = O();
            f = O();
        }
        int i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = O();
            f = 85;
        }
        d = bVar;
    }

    public m() {
        super(d);
        this.a = new LinkedHashMap();
        this.b = rn0.g.b(false, 1, null);
        this.c = new d();
    }

    public static int O() {
        return 13;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object V(Collection<? extends gq0.o<?>> collection, Continuation<? super List<? extends Pair<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c>>> continuation) {
        a aVar;
        rn0.a aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.o;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.o = i - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.o;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar2 = this.b;
            aVar.j = this;
            aVar.k = collection;
            aVar.l = aVar2;
            aVar.o = 1;
            if (aVar2.i(null, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rn0.a aVar3 = (rn0.a) aVar.l;
            collection = (Collection) aVar.k;
            Object obj2 = aVar.j;
            int i3 = e;
            if ((i3 * (g + i3)) % h != 0) {
                e = O();
                f = 80;
            }
            ResultKt.throwOnFailure(obj);
            aVar2 = aVar3;
            this = (m) obj2;
        }
        try {
            List list = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(MapsKt.asSequence(this.a), new e(collection)), c.a));
            aVar2.k(null);
            int i4 = e;
            if (((g + i4) * i4) % h != f) {
                e = O();
                f = O();
            }
            return list;
        } catch (Throwable th) {
            aVar2.k(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Y(List<? extends Pair<? extends gq0.o<?>, ? extends rrdmyaixwdidvtq.c>> list, Continuation<? super Unit> continuation) {
        f fVar;
        rn0.a aVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.o;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                fVar.o = i - IntCompanionObject.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        int i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = O();
            f = O();
        }
        Object obj = fVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.o;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.b;
            int i4 = e;
            if (((g + i4) * i4) % h != f) {
                e = O();
                f = O();
            }
            fVar.j = this;
            fVar.k = list;
            fVar.l = aVar;
            fVar.o = 1;
            if (aVar.i(null, fVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rn0.a aVar2 = (rn0.a) fVar.l;
            list = (List) fVar.k;
            m mVar = (m) fVar.j;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            this = mVar;
        }
        try {
            MapsKt.putAll(this.a, list);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.k(null);
        }
    }
}
