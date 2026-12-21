package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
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
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰνΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0003!\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\t2\u001c\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "<init>", "()V", "", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "newEvals", "", "cacheEvals", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", "getCachedEvals", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;", "key", "restoreValue", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;)Ljava/lang/Object;", "value", "storeValue", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;Ljava/lang/Object;)V", "Lkotlinx/coroutines/sync/Mutex;", "cacheMutex", "Lkotlinx/coroutines/sync/Mutex;", "", "evaluationCache", "Ljava/util/Map;", "Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "generalCache", "Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "CacheKey", "ContextCache", "Key", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDataContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataContext.kt\ncom/inmobile/sse/datacollection/providers/DataContext\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,88:1\n107#2,10:89\n107#2,10:99\n*S KotlinDebug\n*F\n+ 1 DataContext.kt\ncom/inmobile/sse/datacollection/providers/DataContext\n*L\n31#1:89,10\n41#1:99,10\n*E\n"})
public final class C0102 extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: ы044B044B044Bыыы, reason: contains not printable characters */
    public static int f320044B044B044B = 2;

    /* JADX INFO: renamed from: ы044Bы044Bыыы, reason: contains not printable characters */
    public static int f321044B044B = 0;

    /* JADX INFO: renamed from: ыы044B044Bыыы, reason: contains not printable characters */
    public static int f322044B044B = 1;

    /* JADX INFO: renamed from: ыыы044Bыыы, reason: contains not printable characters */
    public static int f323044B = 81;

    /* JADX INFO: renamed from: ѓѓѓѓѓѓ0453, reason: contains not printable characters */
    public static final C0104 f3240453;

    /* JADX INFO: renamed from: ѓ04530453ѓѓѓ0453, reason: contains not printable characters */
    private final C0106 f325045304530453;

    /* JADX INFO: renamed from: ѓ0453ѓѓѓѓ0453, reason: contains not printable characters */
    private final Map<C0114<?>, InterfaceC0064> f32604530453;

    /* JADX INFO: renamed from: ѓѓ0453ѓѓѓ0453, reason: contains not printable characters */
    private final Mutex f32704530453;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰνΰ$ΰΰΰνννΰ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.providers.DataContext", f = "DataContext.kt", i = {0, 0, 0}, l = {94}, m = "getCachedEvals", n = {"this", "ids", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class C0103 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѓ04530453ѓ0453ѓ0453, reason: contains not printable characters */
        public Object f3290453045304530453;

        /* JADX INFO: renamed from: ѓ0453ѓ04530453ѓ0453, reason: contains not printable characters */
        public Object f3300453045304530453;

        /* JADX INFO: renamed from: ѓѓ045304530453ѓ0453, reason: contains not printable characters */
        public /* synthetic */ Object f3310453045304530453;

        /* JADX INFO: renamed from: ѓѓѓ04530453ѓ0453, reason: contains not printable characters */
        public Object f332045304530453;

        /* JADX INFO: renamed from: ѓѓѓѓѓ04530453, reason: contains not printable characters */
        public int f33304530453;

        public C0103(Continuation<? super C0103> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ы044B044B044B044Bыы, reason: contains not printable characters */
        public static int m2139044B044B044B044B() {
            return 0;
        }

        /* JADX INFO: renamed from: ы044Bыыы044Bы, reason: contains not printable characters */
        public static int m2140044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: ыы044B044B044Bыы, reason: contains not printable characters */
        public static int m2141044B044B044B() {
            return 67;
        }

        /* JADX INFO: renamed from: ыыыыы044Bы, reason: contains not printable characters */
        public static int m2142044B() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            if (((m2141044B044B044B() + m2142044B()) * m2141044B044B044B()) % m2140044B044B() != m2139044B044B044B044B()) {
                int iM2141044B044B044B = m2141044B044B044B();
                int iM2142044B = (iM2141044B044B044B * (m2142044B() + iM2141044B044B044B)) % m2140044B044B();
            }
            this.f3310453045304530453 = obj;
            this.f33304530453 |= Integer.MIN_VALUE;
            return C0102.this.m2137045404540454(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰνΰ$ΰΰνΰννΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/inmobile/sse/datacollection/providers/DataContext;", "()V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0104 implements CoroutineContext.Key<C0102> {
        private C0104() {
        }

        public /* synthetic */ C0104(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰνΰ$ΰΰννννΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010&\n\u0000\u0010\u0000\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0105 extends Lambda implements Function1<Map.Entry<? extends C0114<?>, ? extends InterfaceC0064>, Pair<? extends C0114<?>, ? extends InterfaceC0064>> {

        /* JADX INFO: renamed from: ѓѓ0453ѓѓ04530453, reason: contains not printable characters */
        public static final C0105 f334045304530453 = new C0105();

        static {
            int iM2145044B044B044B = m2145044B044B044B();
            int iM2146044B044B = (iM2145044B044B044B * (m2146044B044B() + iM2145044B044B044B)) % m2144044B044B044B();
        }

        public C0105() {
            super(1);
        }

        /* JADX INFO: renamed from: ы044B044B044Bы044Bы, reason: contains not printable characters */
        public static int m2143044B044B044B044B() {
            return 0;
        }

        /* JADX INFO: renamed from: ы044Bыы044B044Bы, reason: contains not printable characters */
        public static int m2144044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: ыы044B044Bы044Bы, reason: contains not printable characters */
        public static int m2145044B044B044B() {
            return 74;
        }

        /* JADX INFO: renamed from: ыыыы044B044Bы, reason: contains not printable characters */
        public static int m2146044B044B() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Pair<C0114<?>, InterfaceC0064> pairM2147045404540454 = m2147045404540454((Map.Entry) obj);
            int iM2145044B044B044B = ((m2145044B044B044B() + m2146044B044B()) * m2145044B044B044B()) % m2144044B044B044B();
            m2143044B044B044B044B();
            return pairM2147045404540454;
        }

        /* JADX INFO: renamed from: є04540454єє0454є, reason: contains not printable characters */
        public final Pair<C0114<?>, InterfaceC0064> m2147045404540454(Map.Entry<? extends C0114<?>, ? extends InterfaceC0064> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return TuplesKt.to(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰνΰ$ΰνΰΰννΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\u0004\b\u0000\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005H\u0086\u0002¢\u0006\u0002\u0010\tJ)\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u00052\b\u0010\f\u001a\u0004\u0018\u0001H\u0007¢\u0006\u0002\u0010\rR \u0010\u0003\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataContext$ContextCache;", "", "()V", "pairs", "", "Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;", "get", "T", "key", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;)Ljava/lang/Object;", "put", "", "value", "(Lcom/inmobile/sse/datacollection/providers/DataContext$CacheKey;Ljava/lang/Object;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0106 {

        /* JADX INFO: renamed from: ѓѓѓ0453ѓѓ0453, reason: contains not printable characters */
        private final Map<Object, Object> f33504530453 = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰνΰ$ΰνΰνννΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "it", "", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0107 extends Lambda implements Function1<Map.Entry<? extends C0114<?>, ? extends InterfaceC0064>, Boolean> {

        /* JADX INFO: renamed from: ѓ0453ѓѓѓ04530453, reason: contains not printable characters */
        public final /* synthetic */ Collection<C0114<?>> f336045304530453;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0107(Collection<? extends C0114<?>> collection) {
            super(1);
            this.f336045304530453 = collection;
        }

        /* JADX INFO: renamed from: ы044B044Bыы044Bы, reason: contains not printable characters */
        public static int m2148044B044B044B() {
            return 1;
        }

        /* JADX INFO: renamed from: ы044Bы044Bы044Bы, reason: contains not printable characters */
        public static int m2149044B044B044B() {
            return 0;
        }

        /* JADX INFO: renamed from: ыы044Bыы044Bы, reason: contains not printable characters */
        public static int m2150044B044B() {
            return 82;
        }

        /* JADX INFO: renamed from: ыыы044Bы044Bы, reason: contains not printable characters */
        public static int m2151044B044B() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM2150044B044B = ((m2150044B044B() + m2148044B044B044B()) * m2150044B044B()) % m2151044B044B();
            m2149044B044B044B();
            return m215204540454((Map.Entry) obj);
        }

        /* JADX INFO: renamed from: єє0454єє0454є, reason: contains not printable characters */
        public final Boolean m215204540454(Map.Entry<? extends C0114<?>, ? extends InterfaceC0064> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            Collection<C0114<?>> collection = this.f336045304530453;
            int iM2150044B044B = m2150044B044B();
            if ((iM2150044B044B * (m2148044B044B044B() + iM2150044B044B)) % m2151044B044B() != 0) {
                int iM2150044B044B2 = m2150044B044B();
                int iM2148044B044B044B = (iM2150044B044B2 * (m2148044B044B044B() + iM2150044B044B2)) % m2151044B044B();
            }
            return Boolean.valueOf(collection.contains(entry.getKey()));
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰνΰ$ΰννΰννΰ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.providers.DataContext", f = "DataContext.kt", i = {0, 0, 0}, l = {94}, m = "cacheEvals", n = {"this", "newEvals", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class C0108 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѓ045304530453ѓѓ0453, reason: contains not printable characters */
        public Object f3370453045304530453;

        /* JADX INFO: renamed from: ѓ0453ѓ0453ѓѓ0453, reason: contains not printable characters */
        public Object f338045304530453;

        /* JADX INFO: renamed from: ѓѓ04530453ѓѓ0453, reason: contains not printable characters */
        public Object f340045304530453;

        /* JADX INFO: renamed from: ѓѓ0453ѓ0453ѓ0453, reason: contains not printable characters */
        public int f341045304530453;

        /* JADX INFO: renamed from: ѓѓѓѓ0453ѓ0453, reason: contains not printable characters */
        public /* synthetic */ Object f34204530453;

        public C0108(Continuation<? super C0108> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ы044B044Bы044Bыы, reason: contains not printable characters */
        public static int m2153044B044B044B() {
            return 0;
        }

        /* JADX INFO: renamed from: ы044Bы044B044Bыы, reason: contains not printable characters */
        public static int m2154044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: ыы044Bы044Bыы, reason: contains not printable characters */
        public static int m2155044B044B() {
            return 87;
        }

        /* JADX INFO: renamed from: ыыы044B044Bыы, reason: contains not printable characters */
        public static int m2156044B044B() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f34204530453 = obj;
            int i = this.f341045304530453;
            int iM2155044B044B = ((m2155044B044B() + m2156044B044B()) * m2155044B044B()) % m2154044B044B044B();
            m2153044B044B044B();
            int iM2155044B044B2 = ((m2155044B044B() + m2156044B044B()) * m2155044B044B()) % m2154044B044B044B();
            m2153044B044B044B();
            this.f341045304530453 = i | Integer.MIN_VALUE;
            return C0102.this.m213804540454(null, this);
        }
    }

    static {
        C0104 c0104 = new C0104(null);
        int i = f323044B;
        if (((f322044B044B + i) * i) % f320044B044B044B != f321044B044B) {
            f323044B = m2136044B();
            f321044B044B = m2136044B();
        }
        int i2 = f323044B;
        if (((f322044B044B + i2) * i2) % f320044B044B044B != f321044B044B) {
            f323044B = m2136044B();
            f321044B044B = 85;
        }
        f3240453 = c0104;
    }

    public C0102() {
        super(f3240453);
        this.f32604530453 = new LinkedHashMap();
        this.f32704530453 = MutexKt.Mutex$default(false, 1, (Object) null);
        this.f325045304530453 = new C0106();
    }

    /* JADX INFO: renamed from: ыыыы044Bыы, reason: contains not printable characters */
    public static int m2136044B() {
        return 13;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: є0454є0454є0454є, reason: contains not printable characters */
    public final Object m2137045404540454(Collection<? extends C0114<?>> collection, Continuation<? super List<? extends Pair<? extends C0114<?>, ? extends InterfaceC0064>>> continuation) {
        C0103 c0103;
        Mutex mutex;
        if (continuation instanceof C0103) {
            c0103 = (C0103) continuation;
            int i = c0103.f33304530453;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0103.f33304530453 = i - Integer.MIN_VALUE;
            } else {
                c0103 = new C0103(continuation);
            }
        } else {
            c0103 = new C0103(continuation);
        }
        Object obj = c0103.f3310453045304530453;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0103.f33304530453;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.f32704530453;
            c0103.f3290453045304530453 = this;
            c0103.f332045304530453 = collection;
            c0103.f3300453045304530453 = mutex;
            c0103.f33304530453 = 1;
            if (mutex.lock((Object) null, c0103) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c0103.f3300453045304530453;
            collection = (Collection) c0103.f332045304530453;
            Object obj2 = c0103.f3290453045304530453;
            int i3 = f323044B;
            if ((i3 * (f322044B044B + i3)) % f320044B044B044B != 0) {
                f323044B = m2136044B();
                f321044B044B = 80;
            }
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            this = (C0102) obj2;
        }
        try {
            List list = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(MapsKt.asSequence(this.f32604530453), new C0107(collection)), C0105.f334045304530453));
            mutex.unlock((Object) null);
            int i4 = f323044B;
            if (((f322044B044B + i4) * i4) % f320044B044B044B != f321044B044B) {
                f323044B = m2136044B();
                f321044B044B = m2136044B();
            }
            return list;
        } catch (Throwable th) {
            mutex.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: єєє0454є0454є, reason: contains not printable characters */
    public final Object m213804540454(List<? extends Pair<? extends C0114<?>, ? extends InterfaceC0064>> list, Continuation<? super Unit> continuation) {
        C0108 c0108;
        Mutex mutex;
        if (continuation instanceof C0108) {
            c0108 = (C0108) continuation;
            int i = c0108.f341045304530453;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0108.f341045304530453 = i - Integer.MIN_VALUE;
            } else {
                c0108 = new C0108(continuation);
            }
        } else {
            c0108 = new C0108(continuation);
        }
        int i2 = f323044B;
        if (((f322044B044B + i2) * i2) % f320044B044B044B != f321044B044B) {
            f323044B = m2136044B();
            f321044B044B = m2136044B();
        }
        Object obj = c0108.f34204530453;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0108.f341045304530453;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.f32704530453;
            int i4 = f323044B;
            if (((f322044B044B + i4) * i4) % f320044B044B044B != f321044B044B) {
                f323044B = m2136044B();
                f321044B044B = m2136044B();
            }
            c0108.f338045304530453 = this;
            c0108.f340045304530453 = list;
            c0108.f3370453045304530453 = mutex;
            c0108.f341045304530453 = 1;
            if (mutex.lock((Object) null, c0108) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c0108.f3370453045304530453;
            list = (List) c0108.f340045304530453;
            C0102 c0102 = (C0102) c0108.f338045304530453;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            this = c0102;
        }
        try {
            MapsKt.putAll(this.f32604530453, list);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock((Object) null);
        }
    }
}
