package ln0;

import com.baidu.location.LocationConst;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z;
import rn0.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 i*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u00179Bp\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012?\b\u0002\u0010\u000e\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00060\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u0017\u001a\u00028\u000021\u0010\u0016\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\fH\u0082@¢\u0006\u0004\b!\u0010 J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\"\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b$\u0010%J\u001e\u0010\u0015\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0082@¢\u0006\u0004\b\u0015\u0010(J\u0010\u0010)\u001a\u00020\fH\u0082@¢\u0006\u0004\b)\u0010 J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\"\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b*\u0010%J\u0010\u0010+\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b+\u0010 JK\u0010.\u001a\u00028\u000021\u0010\u0016\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00062\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0004\b.\u0010/J\u001e\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000012\u0006\u00100\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b2\u0010%JI\u00106\u001a\u00028\u0001\"\u0004\b\u0001\u001032\u0006\u00100\u001a\u00020\u001a2\u001c\u00105\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r04H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00108R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010U\u001a\f0RR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\b]\u0010^R \u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR!\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000W8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bd\u0010e*\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lc5/k;", "T", "Lc5/i;", "Lc5/e0;", "storage", "", "Lkotlin/Function2;", "Lc5/s;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "Lc5/e;", "corruptionHandler", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lc5/e0;Ljava/util/List;Lc5/e;Lkotlinx/coroutines/p0;)V", "t", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newData", "", "updateCache", "", "B", "(Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "requireLock", "Lc5/d0;", "z", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc5/w$a;", "update", "(Lc5/w$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "w", "x", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "A", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasWriteFileLock", "Lc5/f;", "y", "R", "Lkotlin/Function1;", "block", "q", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc5/e0;", "b", "Lc5/e;", "c", "Lkotlinx/coroutines/p0;", "Lln0/i;", "d", "Lln0/i;", "getData", "()Lln0/i;", "data", "Lrn0/a;", "e", "Lrn0/a;", "collectorMutex", "f", "I", "collectorCounter", "Lkotlinx/coroutines/f2;", "g", "Lkotlinx/coroutines/f2;", "collectorJob", "Lc5/l;", "h", "Lc5/l;", "inMemoryCache", "Lc5/k$b;", "i", "Lc5/k$b;", "readAndInit", "Lkotlin/Lazy;", "Lc5/f0;", "j", "Lkotlin/Lazy;", "storageConnectionDelegate", "Lc5/t;", "k", "r", "()Lc5/t;", "coordinator", "Lc5/b0;", "l", "Lc5/b0;", "writeActor", "s", "()Lc5/f0;", "getStorageConnection$datastore_core_release$delegate", "(Lc5/k;)Ljava/lang/Object;", "storageConnection", "m", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n120#2,10:549\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl\n*L\n130#1:539,10\n148#1:549,10\n*E\n"})
public final class k<T> implements ln0.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e0<T> storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ln0.e<T> corruptionHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0 scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ln0.i<T> data;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a collectorMutex;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int collectorCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private f2 collectorJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ln0.l<T> inMemoryCache;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final k<T>.b readAndInit;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Lazy<f0<T>> storageConnectionDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Lazy coordinator;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final b0<c5.w.a<T>> writeActor;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001BF\u0012=\u0010\u000b\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00030\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH\u0094@¢\u0006\u0004\b\u000e\u0010\u000fRO\u0010\u0012\u001a;\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lc5/k$b;", "Lc5/z;", "", "Lkotlin/Function2;", "Lc5/s;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "<init>", "(Lc5/k;Ljava/util/List;)V", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Ljava/util/List;", "initTasks", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class b extends z {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private List<? extends Function2<? super ln0.s<T>, ? super Continuation<? super Unit>, ? extends Object>> initTasks;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k<T> f10657d;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", i = {0, 1}, l = {430, 434}, m = "doRun", n = {"this", "this"}, s = {"L$0", "L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f10658j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f10659k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ k<T>.b f10660l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f10661m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k<T>.b bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f10660l = bVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.f10659k = obj;
                this.f10661m |= Integer.MIN_VALUE;
                return this.f10660l.b(this);
            }
        }

        /* JADX INFO: renamed from: c5.k$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lc5/f;", "<anonymous>", "()Lc5/f;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {437, 458, 546, 468}, m = "invokeSuspend", n = {"updateLock", "initializationComplete", "currentData", "updateLock", "initializationComplete", "currentData", "api", "initializationComplete", "currentData", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
        @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n1855#2,2:539\n120#3,10:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n*L\n458#1:539,2\n461#1:541,10\n*E\n"})
        static final class C0159b extends SuspendLambda implements Function1<Continuation<? super ln0.f<T>>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f10662j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f10663k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f10664l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f10665m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f10666n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f10667o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f10668p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ k<T> f10669q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ k<T>.b f10670r;

            /* JADX INFO: renamed from: c5.k$b$b$a */
            @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JC\u0010\t\u001a\u00028\u000021\u0010\b\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"c5/k$b$b$a", "Lc5/s;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n*L\n441#1:539,10\n*E\n"})
            public static final class a implements ln0.s<T> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ rn0.a f10671a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Ref.BooleanRef f10672b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Ref.ObjectRef<T> f10673c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ k<T> f10674d;

                /* JADX INFO: renamed from: c5.k$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", i = {0, 0, 1, 2, 2}, l = {544, 447, 449}, m = "updateData", n = {"transform", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "newData"}, s = {"L$0", "L$1", "L$0", "L$0", "L$2"})
                static final class C0160a extends ContinuationImpl {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    Object f10675j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    Object f10676k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    Object f10677l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    Object f10678m;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    Object f10679n;

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    /* synthetic */ Object f10680o;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    int f10682q;

                    C0160a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.f10680o = obj;
                        this.f10682q |= Integer.MIN_VALUE;
                        return a.this.a(null, this);
                    }
                }

                a(rn0.a aVar, Ref.BooleanRef booleanRef, Ref.ObjectRef<T> objectRef, k<T> kVar) {
                    this.f10671a = aVar;
                    this.f10672b = booleanRef;
                    this.f10673c = objectRef;
                    this.f10674d = kVar;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0052, B:35:0x00b0, B:37:0x00b8), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
                /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // ln0.s
                public Object a(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
                    Continuation<? super Integer> c0160a;
                    rn0.a aVar;
                    Ref.BooleanRef booleanRef;
                    Ref.ObjectRef<T> objectRef;
                    k kVar;
                    k kVar2;
                    rn0.a aVar2;
                    rn0.a aVar3;
                    Ref.ObjectRef<T> objectRef2;
                    k kVar3;
                    Object obj;
                    if (continuation instanceof C0160a) {
                        c0160a = (C0160a) continuation;
                        int i6 = c0160a.f10682q;
                        if ((i6 & Integer.MIN_VALUE) != 0) {
                            c0160a.f10682q = i6 - Integer.MIN_VALUE;
                        } else {
                            c0160a = new C0160a(continuation);
                        }
                    } else {
                        c0160a = new C0160a(continuation);
                    }
                    Object obj2 = c0160a.f10680o;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i7 = c0160a.f10682q;
                    try {
                        if (i7 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            aVar = this.f10671a;
                            booleanRef = this.f10672b;
                            objectRef = this.f10673c;
                            kVar = (k<T>) this.f10674d;
                            c0160a.f10675j = function2;
                            c0160a.f10676k = aVar;
                            c0160a.f10677l = booleanRef;
                            c0160a.f10678m = objectRef;
                            c0160a.f10679n = kVar;
                            c0160a.f10682q = 1;
                            if (aVar.i((Object) null, c0160a) != coroutine_suspended) {
                            }
                            kVar2 = kVar;
                            return coroutine_suspended;
                        }
                        if (i7 != 1) {
                            if (i7 != 2) {
                                if (i7 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = c0160a.f10677l;
                                objectRef2 = (Ref.ObjectRef) c0160a.f10676k;
                                aVar2 = (rn0.a) c0160a.f10675j;
                                try {
                                    ResultKt.throwOnFailure(obj2);
                                    objectRef2.element = obj;
                                    Object obj3 = objectRef2.element;
                                    aVar2.k((Object) null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    aVar2.k((Object) null);
                                    throw th;
                                }
                            }
                            k kVar4 = (k) c0160a.f10677l;
                            objectRef2 = (Ref.ObjectRef) c0160a.f10676k;
                            aVar3 = (rn0.a) c0160a.f10675j;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                kVar3 = kVar4;
                                if (!Intrinsics.areEqual(obj2, objectRef2.element)) {
                                    c0160a.f10675j = aVar3;
                                    c0160a.f10676k = objectRef2;
                                    c0160a.f10677l = obj2;
                                    c0160a.f10682q = 3;
                                    if (kVar3.B(obj2, false, c0160a) != coroutine_suspended) {
                                        obj = obj2;
                                        aVar2 = aVar3;
                                        objectRef2.element = obj;
                                    }
                                    kVar2 = kVar;
                                    return coroutine_suspended;
                                }
                                aVar2 = aVar3;
                                Object obj4 = objectRef2.element;
                                aVar2.k((Object) null);
                                return obj4;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar2 = aVar3;
                                aVar2.k((Object) null);
                                throw th;
                            }
                        }
                        k kVar5 = (k<T>) ((k) c0160a.f10679n);
                        Ref.ObjectRef<T> objectRef3 = (Ref.ObjectRef) c0160a.f10678m;
                        booleanRef = (Ref.BooleanRef) c0160a.f10677l;
                        rn0.a aVar4 = (rn0.a) c0160a.f10676k;
                        Function2<? super T, ? super Continuation<? super T>, ? extends Object> function3 = (Function2) c0160a.f10675j;
                        ResultKt.throwOnFailure(obj2);
                        objectRef = objectRef3;
                        function2 = function3;
                        aVar = aVar4;
                        kVar2 = kVar5;
                        kVar2 = kVar;
                        if (booleanRef.element) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        Object obj5 = objectRef.element;
                        c0160a.f10675j = aVar;
                        c0160a.f10676k = objectRef;
                        c0160a.f10677l = kVar2;
                        c0160a.f10678m = null;
                        c0160a.f10679n = null;
                        c0160a.f10682q = 2;
                        Object objInvoke = function2.invoke(obj5, c0160a);
                        if (objInvoke != coroutine_suspended) {
                            aVar3 = aVar;
                            obj2 = objInvoke;
                            objectRef2 = objectRef;
                            kVar3 = kVar2;
                            if (!Intrinsics.areEqual(obj2, objectRef2.element)) {
                                c0160a.f10675j = aVar3;
                                c0160a.f10676k = objectRef2;
                                c0160a.f10677l = obj2;
                                c0160a.f10682q = 3;
                                if (kVar3.B(obj2, false, c0160a) != coroutine_suspended) {
                                    obj = obj2;
                                    aVar2 = aVar3;
                                    objectRef2.element = obj;
                                }
                            } else {
                                aVar2 = aVar3;
                            }
                            Object obj6 = objectRef2.element;
                            aVar2.k((Object) null);
                            return obj6;
                        }
                        kVar2 = kVar;
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar;
                        aVar2.k((Object) null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0159b(k<T> kVar, k<T>.b bVar, Continuation<? super C0159b> continuation) {
                super(1, continuation);
                this.f10669q = kVar;
                this.f10670r = bVar;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C0159b(this.f10669q, this.f10670r, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:39:0x010f  */
            /* JADX WARN: Code duplicated, block: B:48:0x010e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00ab->B:50:?, LOOP_END, SYNTHETIC] */
            public final Object invokeSuspend(Object obj) throws ln0.d {
                rn0.a aVarB;
                Ref.BooleanRef booleanRef;
                Ref.ObjectRef objectRef;
                Ref.ObjectRef objectRef2;
                Ref.BooleanRef booleanRef2;
                rn0.a aVar;
                Iterator<T> it;
                rn0.a aVar2;
                Ref.BooleanRef booleanRef3;
                Ref.ObjectRef objectRef3;
                a aVar3;
                Ref.ObjectRef objectRef4;
                Function2 function2;
                Object obj2;
                int iHashCode;
                Object objD;
                Object obj3;
                int i6;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i7 = this.f10668p;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVarB = rn0.g.b(false, 1, (Object) null);
                    booleanRef = new Ref.BooleanRef();
                    objectRef = new Ref.ObjectRef();
                    k<T> kVar = this.f10669q;
                    this.f10662j = aVarB;
                    this.f10663k = booleanRef;
                    this.f10664l = objectRef;
                    this.f10665m = objectRef;
                    this.f10668p = 1;
                    obj = kVar.y(true, this);
                    if (obj != coroutine_suspended) {
                        objectRef2 = objectRef;
                    }
                    return coroutine_suspended;
                }
                if (i7 == 1) {
                    objectRef = (Ref.ObjectRef) this.f10665m;
                    objectRef2 = (Ref.ObjectRef) this.f10664l;
                    booleanRef = (Ref.BooleanRef) this.f10663k;
                    aVarB = (rn0.a) this.f10662j;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i7 == 2) {
                        it = (Iterator) this.f10666n;
                        aVar3 = (a) this.f10665m;
                        objectRef3 = (Ref.ObjectRef) this.f10664l;
                        booleanRef3 = (Ref.BooleanRef) this.f10663k;
                        aVar2 = (rn0.a) this.f10662j;
                        ResultKt.throwOnFailure(obj);
                        while (it.hasNext()) {
                            function2 = (Function2) it.next();
                            this.f10662j = aVar2;
                            this.f10663k = booleanRef3;
                            this.f10664l = objectRef3;
                            this.f10665m = aVar3;
                            this.f10666n = it;
                            this.f10668p = 2;
                            if (function2.invoke(aVar3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objectRef2 = objectRef3;
                        booleanRef2 = booleanRef3;
                        aVar = aVar2;
                        ((b) this.f10670r).initTasks = null;
                        this.f10662j = booleanRef2;
                        this.f10663k = objectRef2;
                        this.f10664l = aVar;
                        this.f10665m = null;
                        this.f10666n = null;
                        this.f10668p = 3;
                        if (aVar.i((Object) null, this) != coroutine_suspended) {
                            objectRef4 = objectRef2;
                            booleanRef2.element = true;
                            Unit unit = Unit.INSTANCE;
                            aVar.k((Object) null);
                            obj2 = objectRef4.element;
                            if (obj2 != null) {
                            }
                            ln0.t tVarR = this.f10669q.r();
                            this.f10662j = obj2;
                            this.f10663k = null;
                            this.f10664l = null;
                            this.f10667o = iHashCode;
                            this.f10668p = 4;
                            objD = tVarR.d(this);
                            if (objD != coroutine_suspended) {
                                obj = objD;
                                obj3 = obj2;
                                i6 = iHashCode;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i7 == 3) {
                        aVar = (rn0.a) this.f10664l;
                        objectRef4 = (Ref.ObjectRef) this.f10663k;
                        booleanRef2 = (Ref.BooleanRef) this.f10662j;
                        ResultKt.throwOnFailure(obj);
                        try {
                            booleanRef2.element = true;
                            Unit unit2 = Unit.INSTANCE;
                            aVar.k((Object) null);
                            obj2 = objectRef4.element;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            ln0.t tVarR2 = this.f10669q.r();
                            this.f10662j = obj2;
                            this.f10663k = null;
                            this.f10664l = null;
                            this.f10667o = iHashCode;
                            this.f10668p = 4;
                            objD = tVarR2.d(this);
                            if (objD != coroutine_suspended) {
                                obj = objD;
                                obj3 = obj2;
                                i6 = iHashCode;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th) {
                            aVar.k((Object) null);
                            throw th;
                        }
                    }
                    if (i7 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i6 = this.f10667o;
                    obj3 = this.f10662j;
                    ResultKt.throwOnFailure(obj);
                }
                return new ln0.f(obj3, i6, ((Number) obj).intValue());
                objectRef.element = ((ln0.f) obj).c();
                a aVar4 = new a(aVarB, booleanRef, objectRef2, this.f10669q);
                List list = ((b) this.f10670r).initTasks;
                if (list != null) {
                    it = list.iterator();
                    aVar2 = aVarB;
                    booleanRef3 = booleanRef;
                    objectRef3 = objectRef2;
                    aVar3 = aVar4;
                    while (it.hasNext()) {
                        function2 = (Function2) it.next();
                        this.f10662j = aVar2;
                        this.f10663k = booleanRef3;
                        this.f10664l = objectRef3;
                        this.f10665m = aVar3;
                        this.f10666n = it;
                        this.f10668p = 2;
                        if (function2.invoke(aVar3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    objectRef2 = objectRef3;
                    booleanRef2 = booleanRef3;
                    aVar = aVar2;
                } else {
                    booleanRef2 = booleanRef;
                    aVar = aVarB;
                }
                ((b) this.f10670r).initTasks = null;
                this.f10662j = booleanRef2;
                this.f10663k = objectRef2;
                this.f10664l = aVar;
                this.f10665m = null;
                this.f10666n = null;
                this.f10668p = 3;
                if (aVar.i((Object) null, this) != coroutine_suspended) {
                    objectRef4 = objectRef2;
                    booleanRef2.element = true;
                    Unit unit3 = Unit.INSTANCE;
                    aVar.k((Object) null);
                    obj2 = objectRef4.element;
                    if (obj2 != null) {
                    }
                    ln0.t tVarR3 = this.f10669q.r();
                    this.f10662j = obj2;
                    this.f10663k = null;
                    this.f10664l = null;
                    this.f10667o = iHashCode;
                    this.f10668p = 4;
                    objD = tVarR3.d(this);
                    if (objD != coroutine_suspended) {
                        obj = objD;
                        obj3 = obj2;
                        i6 = iHashCode;
                        return new ln0.f(obj3, i6, ((Number) obj).intValue());
                    }
                }
                return coroutine_suspended;
            }

            public final Object invoke(Continuation<? super ln0.f<T>> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(k kVar, List<? extends Function2<? super ln0.s<T>, ? super Continuation<? super Unit>, ? extends Object>> list) {
            Intrinsics.checkNotNullParameter(list, "initTasksList");
            this.f10657d = kVar;
            this.initTasks = CollectionsKt.toList(list);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:25:0x006d  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
        
            if (r7 == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
        
            if (r7 == r1) goto L27;
         */
        @Override // ln0.z
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected Object b(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException, ln0.d {
            a aVar;
            ln0.f fVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i6 = aVar.f10661m;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    aVar.f10661m = i6 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object objY = aVar.f10659k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = aVar.f10661m;
            if (i7 == 0) {
                ResultKt.throwOnFailure(objY);
                List<? extends Function2<? super ln0.s<T>, ? super Continuation<? super Unit>, ? extends Object>> list = this.initTasks;
                if (list != null) {
                    Intrinsics.checkNotNull(list);
                    if (list.isEmpty()) {
                        k<T> kVar = this.f10657d;
                        aVar.f10658j = this;
                        aVar.f10661m = 1;
                        objY = kVar.y(false, aVar);
                    } else {
                        ln0.t tVarR = this.f10657d.r();
                        C0159b c0159b = new C0159b(this.f10657d, this, null);
                        aVar.f10658j = this;
                        aVar.f10661m = 2;
                        objY = tVarR.a(c0159b, aVar);
                    }
                } else {
                    k<T> kVar2 = this.f10657d;
                    aVar.f10658j = this;
                    aVar.f10661m = 1;
                    objY = kVar2.y(false, aVar);
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                this = (b) aVar.f10658j;
                ResultKt.throwOnFailure(objY);
                fVar = (ln0.f) objY;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (b) aVar.f10658j;
                ResultKt.throwOnFailure(objY);
                fVar = (ln0.f) objY;
            }
            ((k) this.f10657d).inMemoryCache.c(fVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lc5/t;", "a", "()Lc5/t;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function0<ln0.t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k<T> f10683a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k<T> kVar) {
            super(0);
            this.f10683a = kVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ln0.t invoke() {
            return this.f10683a.s().c();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lln0/j;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {72, 74, 100}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "startState"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,538:1\n53#2:539\n55#2:543\n50#3:540\n55#3:542\n107#4:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n108#1:539\n108#1:543\n108#1:540\n108#1:542\n108#1:541\n*E\n"})
    static final class d extends SuspendLambda implements Function2<ln0.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10684j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10685k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f10686l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f10687m;

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lln0/j;", "Lc5/d0;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_NO_DATA}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<ln0.j<? super d0<T>>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10688j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ k<T> f10689k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k<T> kVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10689k = kVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f10689k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10688j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f10689k;
                    this.f10688j = 1;
                    if (kVar.u(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(ln0.j<? super d0<T>> jVar, Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lc5/d0;", "it", "", "<anonymous>", "(Lc5/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<d0<T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10690j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f10691k;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(d0<T> d0Var, Continuation<? super Boolean> continuation) {
                return create(d0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.f10691k = obj;
                return bVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10690j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!(((d0) this.f10691k) instanceof ln0.r));
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lc5/d0;", "it", "", "<anonymous>", "(Lc5/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<d0<T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10692j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f10693k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ d0<T> f10694l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(d0<T> d0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f10694l = d0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(d0<T> d0Var, Continuation<? super Boolean> continuation) {
                return create(d0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f10694l, continuation);
                cVar.f10693k = obj;
                return cVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10692j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                d0 d0Var = (d0) this.f10693k;
                return Boxing.boxBoolean((d0Var instanceof ln0.f) && d0Var.getVersion() <= this.f10694l.getVersion());
            }
        }

        /* JADX INFO: renamed from: c5.k$d$d, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lln0/j;", "", "it", "", "<anonymous>", "(Lln0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
        static final class C0161d extends SuspendLambda implements Function3<ln0.j<? super T>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10695j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ k<T> f10696k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0161d(k<T> kVar, Continuation<? super C0161d> continuation) {
                super(3, continuation);
                this.f10696k = kVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ln0.j<? super T> jVar, Throwable th, Continuation<? super Unit> continuation) {
                return new C0161d(this.f10696k, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10695j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f10696k;
                    this.f10695j = 1;
                    if (kVar.p(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", "", "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
        public static final class e implements ln0.i<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ln0.i f10697a;

            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n1#1,222:1\n54#2:223\n109#3,5:224\n*E\n"})
            public static final class a<T> implements ln0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ ln0.j f10698a;

                /* JADX INFO: renamed from: c5.k$d$e$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                public static final class C0162a extends ContinuationImpl {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f10699j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f10700k;

                    public C0162a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.f10699j = obj;
                        this.f10700k |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(ln0.j jVar) {
                    this.f10698a = jVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    C0162a c0162a;
                    if (continuation instanceof C0162a) {
                        c0162a = (C0162a) continuation;
                        int i6 = c0162a.f10700k;
                        if ((i6 & Integer.MIN_VALUE) != 0) {
                            c0162a.f10700k = i6 - Integer.MIN_VALUE;
                        } else {
                            c0162a = new C0162a(continuation);
                        }
                    } else {
                        c0162a = new C0162a(continuation);
                    }
                    Object obj2 = c0162a.f10699j;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i7 = c0162a.f10700k;
                    if (i7 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.f10698a;
                        d0 d0Var = (d0) obj;
                        if (d0Var instanceof ln0.x) {
                            throw ((ln0.x) d0Var).getReadException();
                        }
                        if (!(d0Var instanceof ln0.f)) {
                            if (d0Var instanceof ln0.r ? true : d0Var instanceof h0) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Object objC = ((ln0.f) d0Var).c();
                        c0162a.f10700k = 1;
                        if (jVar.emit(objC, c0162a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public e(ln0.i iVar) {
                this.f10697a = iVar;
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = this.f10697a.collect(new a(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k<T> kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f10687m = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f10687m, continuation);
            dVar.f10686l = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (ln0.k.x(r1, r9, r8) == r0) goto L33;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ln0.j jVar;
            d0 d0Var;
            ln0.j jVar2;
            d0 d0Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10685k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.j jVar3 = (ln0.j) this.f10686l;
                k<T> kVar = this.f10687m;
                this.f10686l = jVar3;
                this.f10685k = 1;
                Object objZ = kVar.z(false, this);
                if (objZ != coroutine_suspended) {
                    jVar = jVar3;
                    obj = objZ;
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                jVar = (ln0.j) this.f10686l;
                ResultKt.throwOnFailure(obj);
            } else if (i6 == 2) {
                d0Var2 = (d0) this.f10684j;
                jVar2 = (ln0.j) this.f10686l;
                ResultKt.throwOnFailure(obj);
                d0Var = d0Var2;
                jVar = jVar2;
                ln0.i iVarS = ln0.k.S(new e(ln0.k.v(ln0.k.e0(ln0.k.U(((k) this.f10687m).inMemoryCache.b(), new a(this.f10687m, null)), new b(null)), new c(d0Var, null))), new C0161d(this.f10687m, null));
                this.f10686l = null;
                this.f10684j = null;
                this.f10685k = 3;
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            d0Var = (d0) obj;
            if (d0Var instanceof ln0.f) {
                Object objC = ((ln0.f) d0Var).c();
                this.f10686l = jVar;
                this.f10684j = d0Var;
                this.f10685k = 2;
                if (jVar.emit(objC, this) != coroutine_suspended) {
                    jVar2 = jVar;
                    d0Var2 = d0Var;
                    d0Var = d0Var2;
                    jVar = jVar2;
                    ln0.i iVarS2 = ln0.k.S(new e(ln0.k.v(ln0.k.e0(ln0.k.U(((k) this.f10687m).inMemoryCache.b(), new a(this.f10687m, null)), new b(null)), new c(d0Var, null))), new C0161d(this.f10687m, null));
                    this.f10686l = null;
                    this.f10684j = null;
                    this.f10685k = 3;
                }
            } else {
                if (d0Var instanceof h0) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (d0Var instanceof ln0.x) {
                    throw ((ln0.x) d0Var).getReadException();
                }
                if (d0Var instanceof ln0.r) {
                    return Unit.INSTANCE;
                }
                ln0.i iVarS3 = ln0.k.S(new e(ln0.k.v(ln0.k.e0(ln0.k.U(((k) this.f10687m).inMemoryCache.b(), new a(this.f10687m, null)), new b(null)), new c(d0Var, null))), new C0161d(this.f10687m, null));
                this.f10686l = null;
                this.f10684j = null;
                this.f10685k = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(ln0.j<? super T> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "decrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10702j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10703k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f10704l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f10705m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f10706n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(k<T> kVar, Continuation<? super e> continuation) {
            super(continuation);
            this.f10705m = kVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10704l = obj;
            this.f10706n |= Integer.MIN_VALUE;
            return this.f10705m.p(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
    static final class f<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10707j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f10708k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f10708k = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new f(this.f10708k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10707j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super R>, Object> function1 = this.f10708k;
            this.f10707j = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        public final Object invoke(Continuation<? super R> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {1, 1}, l = {237, 243, 246}, m = "handleUpdate", n = {"update", "$this$handleUpdate_u24lambda_u242"}, s = {"L$0", "L$1"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10709j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10710k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f10711l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f10712m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ k<T> f10713n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10714o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(k<T> kVar, Continuation<? super g> continuation) {
            super(continuation);
            this.f10713n = kVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10712m = obj;
            this.f10714o |= Integer.MIN_VALUE;
            return this.f10713n.t(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "incrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10715j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10716k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f10717l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f10718m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f10719n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(k<T> kVar, Continuation<? super h> continuation) {
            super(continuation);
            this.f10718m = kVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10717l = obj;
            this.f10719n |= Integer.MIN_VALUE;
            return this.f10718m.u(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", i = {}, l = {134, 135}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10720j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k<T> f10721k;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k<T> f10722a;

            a(k<T> kVar) {
                this.f10722a = kVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                Object objW;
                return ((((k) this.f10722a).inMemoryCache.a() instanceof ln0.r) || (objW = this.f10722a.w(true, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objW;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(k<T> kVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f10721k = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f10721k, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10720j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = ((k) this.f10721k).readAndInit;
                this.f10720j = 1;
                if (bVar.a(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            ln0.i iVarQ = ln0.k.q(this.f10721k.r().b());
            a aVar = new a(this.f10721k);
            this.f10720j = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {264, 266}, m = "readAndInitOrPropagateAndThrowFailure", n = {"this", "this", "preReadVersion"}, s = {"L$0", "L$0", "I$0"})
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10724k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f10725l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f10726m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f10727n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(k<T> kVar, Continuation<? super j> continuation) {
            super(continuation);
            this.f10726m = kVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10725l = obj;
            this.f10727n |= Integer.MIN_VALUE;
            return this.f10726m.v(this);
        }
    }

    /* JADX INFO: renamed from: c5.k$k, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 2}, l = {287, 296, 304}, m = "readDataAndUpdateCache", n = {"this", "currentState", "requireLock", "this", "this"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$0"})
    static final class C0163k extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10728j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10729k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f10730l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f10731m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ k<T> f10732n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10733o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0163k(k<T> kVar, Continuation<? super C0163k> continuation) {
            super(continuation);
            this.f10732n = kVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10731m = obj;
            this.f10733o |= Integer.MIN_VALUE;
            return this.f10732n.w(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/Pair;", "Lc5/d0;", "", "<anonymous>", "()Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", i = {}, l = {298, 300}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function1<Continuation<? super Pair<? extends d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10734j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10735k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f10736l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(k<T> kVar, Continuation<? super l> continuation) {
            super(1, continuation);
            this.f10736l = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new l(this.f10736l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th;
            d0 xVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10735k;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f10736l;
                    this.f10735k = 1;
                    obj = kVar.y(true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f10734j;
                        ResultKt.throwOnFailure(obj);
                        xVar = new ln0.x(th, ((Number) obj).intValue());
                        return TuplesKt.to(xVar, Boxing.boxBoolean(true));
                    }
                    ResultKt.throwOnFailure(obj);
                }
                xVar = (d0) obj;
            } catch (Throwable th2) {
                ln0.t tVarR = this.f10736l.r();
                this.f10734j = th2;
                this.f10735k = 2;
                Object objD = tVarR.d(this);
                if (objD != coroutine_suspended) {
                    obj = objD;
                    th = th2;
                }
                return coroutine_suspended;
            }
            return TuplesKt.to(xVar, Boxing.boxBoolean(true));
        }

        public final Object invoke(Continuation<? super Pair<? extends d0<T>, Boolean>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "locked", "Lkotlin/Pair;", "Lc5/d0;", "<anonymous>", "(Z)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", i = {0, 1}, l = {306, 309}, m = "invokeSuspend", n = {"locked", "locked"}, s = {"Z$0", "Z$0"})
    static final class m extends SuspendLambda implements Function2<Boolean, Continuation<? super Pair<? extends d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10737j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10738k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ boolean f10739l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f10740m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f10741n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(k<T> kVar, int i6, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f10740m = kVar;
            this.f10741n = i6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = new m(this.f10740m, this.f10741n, continuation);
            mVar.f10739l = ((Boolean) obj).booleanValue();
            return mVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Throwable th;
            boolean z6;
            d0 xVar;
            ?? r6;
            ?? r7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r8 = this.f10738k;
            try {
                if (r8 == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z7 = this.f10739l;
                    k<T> kVar = this.f10740m;
                    this.f10739l = z7;
                    this.f10738k = 1;
                    obj = kVar.y(z7, this);
                    r8 = z7;
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (r8 != 1) {
                        if (r8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z6 = this.f10739l;
                        th = (Throwable) this.f10737j;
                        ResultKt.throwOnFailure(obj);
                        iIntValue = ((Number) obj).intValue();
                        r7 = z6;
                        xVar = new ln0.x(th, iIntValue);
                        r6 = r7;
                        return TuplesKt.to(xVar, Boxing.boxBoolean((boolean) r6));
                    }
                    boolean z8 = this.f10739l;
                    ResultKt.throwOnFailure(obj);
                    r8 = z8;
                }
                xVar = (d0) obj;
                r6 = r8;
            } catch (Throwable th2) {
                if (r8 != 0) {
                    ln0.t tVarR = this.f10740m.r();
                    this.f10737j = th2;
                    this.f10739l = r8;
                    this.f10738k = 2;
                    Object objD = tVarR.d(this);
                    if (objD != coroutine_suspended) {
                        obj = objD;
                        th = th2;
                        z6 = r8 == true ? 1 : 0;
                    }
                    return coroutine_suspended;
                }
                iIntValue = this.f10741n;
                th = th2;
                r7 = r8;
            }
            return TuplesKt.to(xVar, Boxing.boxBoolean((boolean) r6));
        }

        public final Object invoke(boolean z6, Continuation<? super Pair<? extends d0<T>, Boolean>> continuation) {
            return create(Boolean.valueOf(z6), continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 4, 5, 5, 5}, l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption", n = {"this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "ex", "newData", "hasWriteFileLock", "ex", "newData", "version"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2"})
    static final class n extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10742j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10743k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f10744l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f10745m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f10746n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10747o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10748p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f10749q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10750r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(k<T> kVar, Continuation<? super n> continuation) {
            super(continuation);
            this.f10749q = kVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10748p = obj;
            this.f10750r |= Integer.MIN_VALUE;
            return this.f10749q.y(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "locked", "Lc5/f;", "<anonymous>", "(Z)Lc5/f;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", i = {0, 1}, l = {370, 371}, m = "invokeSuspend", n = {"locked", "data"}, s = {"Z$0", "L$0"})
    static final class o extends SuspendLambda implements Function2<Boolean, Continuation<? super ln0.f<T>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10751j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10752k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ boolean f10753l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f10754m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f10755n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(k<T> kVar, int i6, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f10754m = kVar;
            this.f10755n = i6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            o oVar = new o(this.f10754m, this.f10755n, continuation);
            oVar.f10753l = ((Boolean) obj).booleanValue();
            return oVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x005f  */
        public final Object invokeSuspend(Object obj) {
            boolean z6;
            int iIntValue;
            Object obj2;
            int iHashCode;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10752k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z6 = this.f10753l;
                k<T> kVar = this.f10754m;
                this.f10753l = z6;
                this.f10752k = 1;
                obj = kVar.x(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                z6 = this.f10753l;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f10751j;
                ResultKt.throwOnFailure(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new ln0.f(obj2, iHashCode, iIntValue);
            if (z6) {
                ln0.t tVarR = this.f10754m.r();
                this.f10751j = obj;
                this.f10752k = 2;
                Object objD = tVarR.d(this);
                if (objD != coroutine_suspended) {
                    Object obj3 = obj;
                    obj = objD;
                    obj2 = obj3;
                    iIntValue = ((Number) obj).intValue();
                }
                return coroutine_suspended;
            }
            Object obj4 = obj;
            iIntValue = this.f10755n;
            obj2 = obj4;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new ln0.f(obj2, iHashCode, iIntValue);
        }

        public final Object invoke(boolean z6, Continuation<? super ln0.f<T>> continuation) {
            return create(Boolean.valueOf(z6), continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", i = {}, l = {387, 388, 390}, m = "invokeSuspend", n = {}, s = {})
    static final class p extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10756j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10757k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<T> f10758l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f10759m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f10760n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Ref.ObjectRef<T> objectRef, k<T> kVar, Ref.IntRef intRef, Continuation<? super p> continuation) {
            super(1, continuation);
            this.f10758l = objectRef;
            this.f10759m = kVar;
            this.f10760n = intRef;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new p(this.f10758l, this.f10759m, this.f10760n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Ref.IntRef intRef;
            Ref.ObjectRef<T> objectRef;
            Ref.IntRef intRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10757k;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    objectRef = this.f10758l;
                    k<T> kVar = this.f10759m;
                    this.f10756j = objectRef;
                    this.f10757k = 1;
                    obj = kVar.x(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    objectRef = (Ref.ObjectRef) this.f10756j;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        intRef = (Ref.IntRef) this.f10756j;
                        ResultKt.throwOnFailure(obj);
                        intRef.element = ((Number) obj).intValue();
                        return Unit.INSTANCE;
                    }
                    intRef2 = (Ref.IntRef) this.f10756j;
                    ResultKt.throwOnFailure(obj);
                }
                intRef2.element = ((Number) obj).intValue();
                return Unit.INSTANCE;
                objectRef.element = obj;
                intRef2 = this.f10760n;
                ln0.t tVarR = this.f10759m.r();
                this.f10756j = intRef2;
                this.f10757k = 2;
                obj = tVarR.d(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef2.element = ((Number) obj).intValue();
            } catch (ln0.d unused) {
                Ref.IntRef intRef3 = this.f10760n;
                k<T> kVar2 = this.f10759m;
                Object obj2 = this.f10758l.element;
                this.f10756j = intRef3;
                this.f10757k = 3;
                Object objB = kVar2.B((T) obj2, true, (Continuation<? super Integer>) this);
                if (objB != coroutine_suspended) {
                    obj = objB;
                    intRef = intRef3;
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lc5/d0;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lc5/d0;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", i = {}, l = {218, 226}, m = "invokeSuspend", n = {}, s = {})
    static final class q extends SuspendLambda implements Function2<p0, Continuation<? super d0<T>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10761j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k<T> f10762k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f10763l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(k<T> kVar, boolean z6, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f10762k = kVar;
            this.f10763l = z6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f10762k, this.f10763l, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r5 == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10761j;
            try {
                if (i6 != 0) {
                    if (i6 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (d0) obj;
                }
                ResultKt.throwOnFailure(obj);
                if (((k) this.f10762k).inMemoryCache.a() instanceof ln0.r) {
                    return ((k) this.f10762k).inMemoryCache.a();
                }
                k<T> kVar = this.f10762k;
                this.f10761j = 1;
                if (kVar.v(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
                k<T> kVar2 = this.f10762k;
                boolean z6 = this.f10763l;
                this.f10761j = 2;
                obj = kVar2.w(z6, this);
            } catch (Throwable th) {
                return new ln0.x(th, -1);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super d0<T>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lc5/f0;", "a", "()Lc5/f0;"}, k = 3, mv = {1, 8, 0})
    static final class r extends Lambda implements Function0<f0<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k<T> f10764a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(k<T> kVar) {
            super(0);
            this.f10764a = kVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0<T> invoke() {
            return ((k) this.f10764a).storage.a();
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", i = {1, 2}, l = {330, 331, 337}, m = "invokeSuspend", n = {"curData", "newData"}, s = {"L$0", "L$0"})
    static final class s extends SuspendLambda implements Function1<Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10765j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10766k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f10767l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f10768m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f10769n;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", i = {}, l = {331}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10770j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function2<T, Continuation<? super T>, Object> f10771k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ ln0.f<T> f10772l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, ln0.f<T> fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10771k = function2;
                this.f10772l = fVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f10771k, this.f10772l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10770j;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Function2<T, Continuation<? super T>, Object> function2 = this.f10771k;
                T tC = this.f10772l.c();
                this.f10770j = 1;
                Object objInvoke = function2.invoke(tC, this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }

            public final Object invoke(p0 p0Var, Continuation<? super T> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(k<T> kVar, CoroutineContext coroutineContext, Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super s> continuation) {
            super(1, continuation);
            this.f10767l = kVar;
            this.f10768m = coroutineContext;
            this.f10769n = function2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new s(this.f10767l, this.f10768m, this.f10769n, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        public final Object invokeSuspend(Object obj) throws ln0.d {
            ln0.f fVar;
            k<T> kVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10766k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                k<T> kVar2 = this.f10767l;
                this.f10766k = 1;
                obj = kVar2.y(true, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    if (i6 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f10765j;
                    ResultKt.throwOnFailure(obj);
                    return obj2;
                }
                fVar = (ln0.f) this.f10765j;
                ResultKt.throwOnFailure(obj);
            }
            fVar.b();
            if (!Intrinsics.areEqual(fVar.c(), obj)) {
                kVar = this.f10767l;
                this.f10765j = obj;
                this.f10766k = 3;
                if (kVar.B((T) obj, true, (Continuation<? super Integer>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
            fVar = (ln0.f) obj;
            CoroutineContext coroutineContext = this.f10768m;
            a aVar = new a(this.f10769n, fVar, null);
            this.f10765j = fVar;
            this.f10766k = 2;
            obj = kotlinx.coroutines.i.g(coroutineContext, aVar, this);
            if (obj != coroutine_suspended) {
                fVar.b();
                if (!Intrinsics.areEqual(fVar.c(), obj)) {
                    kVar = this.f10767l;
                    this.f10765j = obj;
                    this.f10766k = 3;
                    if (kVar.B((T) obj, true, (Continuation<? super Integer>) this) == coroutine_suspended) {
                    }
                }
                return obj;
            }
            return coroutine_suspended;
        }

        public final Object invoke(Continuation<? super T> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    static final class t extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10773j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f10774k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f10775l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f10776m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        t(k<T> kVar, Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f10775l = kVar;
            this.f10776m = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            t tVar = new t(this.f10775l, this.f10776m, continuation);
            tVar.f10774k = obj;
            return tVar;
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10773j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            p0 p0Var = (p0) this.f10774k;
            kotlinx.coroutines.x xVarB = z.b((f2) null, 1, (Object) null);
            ((k) this.f10775l).writeActor.e(new c5.w.a(this.f10776m, xVarB, ((k) this.f10775l).inMemoryCache.a(), p0Var.getCoroutineContext()));
            this.f10773j = 1;
            Object objAwait = xVarB.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        public final Object invoke(p0 p0Var, Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class u extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k<T> f10777a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(k<T> kVar) {
            super(1);
            this.f10777a = kVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(Throwable th) throws NoWhenBranchMatchedException {
            if (th != null) {
                ((k) this.f10777a).inMemoryCache.c(new ln0.r(th));
            }
            if (((k) this.f10777a).storageConnectionDelegate.isInitialized()) {
                this.f10777a.s().close();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lc5/w$a;", "msg", "", "ex", "", "a", "(Lc5/w$a;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class v extends Lambda implements Function2<c5.w.a<T>, Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f10778a = new v();

        v() {
            super(2);
        }

        public final void a(c5.w.a<T> aVar, Throwable th) {
            Intrinsics.checkNotNullParameter(aVar, "msg");
            kotlinx.coroutines.x<T> xVarA = aVar.a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            xVarA.a(th);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((c5.w.a) obj, (Throwable) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lc5/w$a;", "msg", "", "<anonymous>", "(Lc5/w$a;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    static final class w extends SuspendLambda implements Function2<c5.w.a<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10779j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f10780k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f10781l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(k<T> kVar, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f10781l = kVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c5.w.a<T> aVar, Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            w wVar = new w(this.f10781l, continuation);
            wVar.f10780k = obj;
            return wVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10779j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                c5.w.a aVar = (c5.w.a) this.f10780k;
                k<T> kVar = this.f10781l;
                this.f10779j = 1;
                if (kVar.t(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0}, l = {348}, m = "writeData$datastore_core_release", n = {"newVersion"}, s = {"L$0"})
    static final class x extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10782j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f10783k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f10784l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f10785m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(k<T> kVar, Continuation<? super x> continuation) {
            super(continuation);
            this.f10784l = kVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10783k = obj;
            this.f10785m |= Integer.MIN_VALUE;
            return this.f10784l.B(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lc5/k0;", "", "<anonymous>", "(Lc5/k0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", i = {0}, l = {352, 353}, m = "invokeSuspend", n = {"$this$writeScope"}, s = {"L$0"})
    static final class y extends SuspendLambda implements Function2<k0<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10786j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10787k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f10788l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f10789m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ k<T> f10790n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ T f10791o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f10792p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(Ref.IntRef intRef, k<T> kVar, T t6, boolean z6, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f10789m = intRef;
            this.f10790n = kVar;
            this.f10791o = t6;
            this.f10792p = z6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(k0<T> k0Var, Continuation<? super Unit> continuation) {
            return create(k0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            y yVar = new y(this.f10789m, this.f10790n, this.f10791o, this.f10792p, continuation);
            yVar.f10788l = obj;
            return yVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.a(r7, r6) == r0) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Ref.IntRef intRef;
            k0 k0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10787k;
            if (i6 != 0) {
                if (i6 == 1) {
                    intRef = (Ref.IntRef) this.f10786j;
                    k0Var = (k0) this.f10788l;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (this.f10792p) {
                    ln0.l lVar = ((k) this.f10790n).inMemoryCache;
                    T t6 = this.f10791o;
                    lVar.c(new ln0.f(t6, t6 != null ? t6.hashCode() : 0, this.f10789m.element));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            k0 k0Var2 = (k0) this.f10788l;
            intRef = this.f10789m;
            ln0.t tVarR = this.f10790n.r();
            this.f10788l = k0Var2;
            this.f10786j = intRef;
            this.f10787k = 1;
            Object objE = tVarR.e(this);
            if (objE != coroutine_suspended) {
                k0Var = k0Var2;
                obj = objE;
            }
            return coroutine_suspended;
            intRef.element = ((Number) obj).intValue();
            T t7 = this.f10791o;
            this.f10788l = null;
            this.f10786j = null;
            this.f10787k = 2;
        }
    }

    public k(e0<T> e0Var, List<? extends Function2<? super ln0.s<T>, ? super Continuation<? super Unit>, ? extends Object>> list, ln0.e<T> eVar, p0 p0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "storage");
        Intrinsics.checkNotNullParameter(list, "initTasksList");
        Intrinsics.checkNotNullParameter(eVar, "corruptionHandler");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.storage = e0Var;
        this.corruptionHandler = eVar;
        this.scope = p0Var;
        this.data = ln0.k.J(new d(this, null));
        this.collectorMutex = rn0.g.b(false, 1, (Object) null);
        this.inMemoryCache = new ln0.l<>();
        this.readAndInit = new b(this, list);
        this.storageConnectionDelegate = LazyKt.lazy(new r(this));
        this.coordinator = LazyKt.lazy(new c(this));
        this.writeActor = new b0<>(p0Var, new u(this), v.f10778a, new w(this, null));
    }

    private final Object A(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, CoroutineContext coroutineContext, Continuation<? super T> continuation) {
        return r().a(new s(this, coroutineContext, function2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(Continuation<? super Unit> continuation) {
        e eVar;
        a aVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i6 = eVar.f10706n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                eVar.f10706n = i6 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object obj = eVar.f10704l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f10706n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.collectorMutex;
            eVar.f10702j = this;
            eVar.f10703k = aVar;
            eVar.f10706n = 1;
            if (aVar.i((Object) null, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) eVar.f10703k;
            k<T> kVar = (k) eVar.f10702j;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            this = kVar;
        }
        try {
            int i8 = this.collectorCounter - 1;
            this.collectorCounter = i8;
            if (i8 == 0) {
                f2 f2Var = this.collectorJob;
                if (f2Var != null) {
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                this.collectorJob = null;
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.k((Object) null);
        }
    }

    private final <R> Object q(boolean z6, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return z6 ? function1.invoke(continuation) : r().a(new f(function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ln0.t r() {
        return (ln0.t) this.coordinator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        if (r8 == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(c5.w.a<T> aVar, Continuation<? super Unit> continuation) {
        g gVar;
        Object obj;
        k<T> kVarA;
        Object objA;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i6 = gVar.f10714o;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                gVar.f10714o = i6 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, continuation);
            }
        } else {
            gVar = new g(this, continuation);
        }
        Object obj2 = gVar.f10712m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = gVar.f10714o;
        boolean z6 = true;
        try {
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 == 2) {
                        k<T> kVar = (kotlinx.coroutines.x) gVar.f10711l;
                        k<T> kVar2 = (k) gVar.f10710k;
                        c5.w.a<T> aVar2 = (c5.w.a) gVar.f10709j;
                        ResultKt.throwOnFailure(obj2);
                        kVarA = kVar;
                        this = kVar2;
                        aVar = aVar2;
                    } else if (i7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                this = (kotlinx.coroutines.x) gVar.f10709j;
                ResultKt.throwOnFailure(obj2);
                obj = Result.constructor-impl(obj2);
                z.c(this, obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj2);
            kVarA = aVar.a();
            try {
                Result.Companion companion = Result.Companion;
                d0<T> d0VarA = this.inMemoryCache.a();
                if (d0VarA instanceof ln0.f) {
                    Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2D = aVar.d();
                    CoroutineContext callerContext = aVar.getCallerContext();
                    gVar.f10709j = kVarA;
                    gVar.f10714o = 1;
                    objA = A(function2D, callerContext, gVar);
                    if (objA == coroutine_suspended) {
                    }
                    k<T> kVar3 = kVarA;
                    obj2 = objA;
                    this = kVar3;
                    obj = Result.constructor-impl(obj2);
                    z.c(this, obj);
                    return Unit.INSTANCE;
                }
                if (!(d0VarA instanceof ln0.x)) {
                    z6 = d0VarA instanceof h0;
                }
                if (!z6) {
                    if (d0VarA instanceof ln0.r) {
                        throw ((ln0.r) d0VarA).getFinalException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (d0VarA != aVar.c()) {
                    Intrinsics.checkNotNull(d0VarA, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                    throw ((ln0.x) d0VarA).getReadException();
                }
                gVar.f10709j = aVar;
                gVar.f10710k = this;
                gVar.f10711l = kVarA;
                gVar.f10714o = 2;
                if (v(gVar) == coroutine_suspended) {
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                th = th;
                this = kVarA;
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2D2 = aVar.d();
            CoroutineContext callerContext2 = aVar.getCallerContext();
            gVar.f10709j = kVarA;
            gVar.f10710k = null;
            gVar.f10711l = null;
            gVar.f10714o = 3;
            objA = this.A(function2D2, callerContext2, gVar);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(Continuation<? super Unit> continuation) {
        h hVar;
        a aVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i6 = hVar.f10719n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                hVar.f10719n = i6 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, continuation);
            }
        } else {
            hVar = new h(this, continuation);
        }
        Object obj = hVar.f10717l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = hVar.f10719n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.collectorMutex;
            hVar.f10715j = this;
            hVar.f10716k = aVar;
            hVar.f10719n = 1;
            if (aVar.i((Object) null, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) hVar.f10716k;
            k<T> kVar = (k) hVar.f10715j;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            this = kVar;
        }
        try {
            int i8 = this.collectorCounter + 1;
            this.collectorCounter = i8;
            if (i8 == 1) {
                this.collectorJob = kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new i(this, null), 3, (Object) null);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.k((Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r2.c(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Continuation<? super Unit> continuation) throws Throwable {
        j jVar;
        int iIntValue;
        k<T> kVar;
        int i6;
        Throwable th;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i7 = jVar.f10727n;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                jVar.f10727n = i7 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, continuation);
            }
        } else {
            jVar = new j(this, continuation);
        }
        Object objD = jVar.f10725l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = jVar.f10727n;
        try {
            if (i8 == 0) {
                ResultKt.throwOnFailure(objD);
                ln0.t tVarR = r();
                jVar.f10723j = this;
                jVar.f10727n = 1;
                objD = tVarR.d(jVar);
                if (objD != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = jVar.f10724k;
                kVar = (k) jVar.f10723j;
                try {
                    ResultKt.throwOnFailure(objD);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    kVar.inMemoryCache.c(new ln0.x(th, i6));
                    throw th;
                }
            }
            this = (k) jVar.f10723j;
            ResultKt.throwOnFailure(objD);
            k<T>.b bVar = this.readAndInit;
            jVar.f10723j = this;
            jVar.f10724k = iIntValue;
            jVar.f10727n = 2;
        } catch (Throwable th3) {
            kVar = this;
            i6 = iIntValue;
            th = th3;
            kVar.inMemoryCache.c(new ln0.x(th, i6));
            throw th;
        }
        iIntValue = ((Number) objD).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(boolean z6, Continuation<? super d0<T>> continuation) throws NoWhenBranchMatchedException {
        C0163k c0163k;
        k<T> kVar;
        d0<T> d0Var;
        k<T> kVar2;
        Pair pair;
        d0<T> d0Var2;
        if (continuation instanceof C0163k) {
            c0163k = (C0163k) continuation;
            int i6 = c0163k.f10733o;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0163k.f10733o = i6 - Integer.MIN_VALUE;
            } else {
                c0163k = new C0163k(this, continuation);
            }
        } else {
            c0163k = new C0163k(this, continuation);
        }
        Object objC = c0163k.f10731m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0163k.f10733o;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objC);
            d0<T> d0VarA = this.inMemoryCache.a();
            if (d0VarA instanceof h0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            ln0.t tVarR = r();
            c0163k.f10728j = this;
            c0163k.f10729k = d0VarA;
            c0163k.f10730l = z6;
            c0163k.f10733o = 1;
            Object objD = tVarR.d(c0163k);
            if (objD != coroutine_suspended) {
                kVar = this;
                d0Var = d0VarA;
                objC = objD;
            }
            return coroutine_suspended;
        }
        if (i7 != 1) {
            if (i7 == 2) {
                kVar2 = (k) c0163k.f10728j;
                ResultKt.throwOnFailure(objC);
                pair = (Pair) objC;
                d0Var2 = (d0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    kVar2.inMemoryCache.c(d0Var2);
                }
                return d0Var2;
            }
            if (i7 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar2 = (k) c0163k.f10728j;
            ResultKt.throwOnFailure(objC);
            pair = (Pair) objC;
            d0Var2 = (d0) pair.component1();
            if (((Boolean) pair.component2()).booleanValue()) {
                kVar2.inMemoryCache.c(d0Var2);
            }
            return d0Var2;
        }
        z6 = c0163k.f10730l;
        d0Var = (d0) c0163k.f10729k;
        kVar = (k) c0163k.f10728j;
        ResultKt.throwOnFailure(objC);
        int iIntValue = ((Number) objC).intValue();
        boolean z7 = d0Var instanceof ln0.f;
        int version = z7 ? d0Var.getVersion() : -1;
        if (z7 && iIntValue == version) {
            return d0Var;
        }
        if (z6) {
            ln0.t tVarR2 = kVar.r();
            l lVar = new l(kVar, null);
            c0163k.f10728j = kVar;
            c0163k.f10729k = null;
            c0163k.f10733o = 2;
            objC = tVarR2.a(lVar, c0163k);
            if (objC != coroutine_suspended) {
                kVar2 = kVar;
                pair = (Pair) objC;
                d0Var2 = (d0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    kVar2.inMemoryCache.c(d0Var2);
                }
                return d0Var2;
            }
        } else {
            ln0.t tVarR3 = kVar.r();
            m mVar = new m(kVar, version, null);
            c0163k.f10728j = kVar;
            c0163k.f10729k = null;
            c0163k.f10733o = 3;
            objC = tVarR3.c(mVar, c0163k);
            if (objC != coroutine_suspended) {
                kVar2 = kVar;
                pair = (Pair) objC;
                d0Var2 = (d0) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    kVar2.inMemoryCache.c(d0Var2);
                }
                return d0Var2;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object x(Continuation<? super T> continuation) {
        return g0.a(s(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[Catch: d -> 0x0063, TryCatch #2 {d -> 0x0063, blocks: (B:19:0x005e, B:54:0x0100, B:24:0x006c, B:51:0x00e3, B:32:0x0089, B:40:0x00a3, B:42:0x00a9, B:36:0x0092, B:48:0x00d1), top: B:78:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(boolean z6, Continuation<? super ln0.f<T>> continuation) throws ln0.d {
        n nVar;
        Ref.ObjectRef objectRef;
        ln0.d dVar;
        k<T> kVar;
        boolean z7;
        Ref.ObjectRef objectRef2;
        Ref.IntRef intRef;
        ln0.d dVar2;
        p pVar;
        Ref.IntRef intRef2;
        Ref.ObjectRef objectRef3;
        int iHashCode;
        Object objD;
        k<T> kVar2;
        int i6;
        Object obj;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i7 = nVar.f10750r;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                nVar.f10750r = i7 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, continuation);
            }
        } else {
            nVar = new n(this, continuation);
        }
        Object objD2 = nVar.f10748p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (nVar.f10750r) {
                case 0:
                    ResultKt.throwOnFailure(objD2);
                    if (z6) {
                        nVar.f10742j = this;
                        nVar.f10746n = z6;
                        nVar.f10750r = 1;
                        objD2 = x(nVar);
                        if (objD2 != coroutine_suspended) {
                            if (objD2 != null) {
                                iHashCode = objD2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            ln0.t tVarR = this.r();
                            nVar.f10742j = this;
                            nVar.f10743k = objD2;
                            nVar.f10746n = z6;
                            nVar.f10747o = iHashCode;
                            nVar.f10750r = 2;
                            objD = tVarR.d(nVar);
                            if (objD != coroutine_suspended) {
                                kVar2 = this;
                                i6 = iHashCode;
                                obj = objD2;
                                objD2 = objD;
                                return new ln0.f(obj, i6, ((Number) objD2).intValue());
                            }
                        }
                    } else {
                        ln0.t tVarR2 = r();
                        nVar.f10742j = this;
                        nVar.f10746n = z6;
                        nVar.f10750r = 3;
                        objD2 = tVarR2.d(nVar);
                        if (objD2 != coroutine_suspended) {
                            int iIntValue = ((Number) objD2).intValue();
                            ln0.t tVarR3 = this.r();
                            o oVar = new o(this, iIntValue, null);
                            nVar.f10742j = this;
                            nVar.f10746n = z6;
                            nVar.f10750r = 4;
                            objD2 = tVarR3.c(oVar, nVar);
                            if (objD2 == coroutine_suspended) {
                            }
                            return (ln0.f) objD2;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    z6 = nVar.f10746n;
                    this = (k) nVar.f10742j;
                    ResultKt.throwOnFailure(objD2);
                    if (objD2 != null) {
                        iHashCode = objD2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    ln0.t tVarR4 = this.r();
                    nVar.f10742j = this;
                    nVar.f10743k = objD2;
                    nVar.f10746n = z6;
                    nVar.f10747o = iHashCode;
                    nVar.f10750r = 2;
                    objD = tVarR4.d(nVar);
                    if (objD != coroutine_suspended) {
                        kVar2 = this;
                        i6 = iHashCode;
                        obj = objD2;
                        objD2 = objD;
                        return new ln0.f(obj, i6, ((Number) objD2).intValue());
                    }
                    return coroutine_suspended;
                case 2:
                    i6 = nVar.f10747o;
                    z6 = nVar.f10746n;
                    obj = nVar.f10743k;
                    kVar2 = (k) nVar.f10742j;
                    try {
                        ResultKt.throwOnFailure(objD2);
                        return new ln0.f(obj, i6, ((Number) objD2).intValue());
                    } catch (ln0.d e7) {
                        e = e7;
                        this = kVar2;
                        objectRef = new Ref.ObjectRef();
                        ln0.e<T> eVar = this.corruptionHandler;
                        nVar.f10742j = this;
                        nVar.f10743k = e;
                        nVar.f10744l = objectRef;
                        nVar.f10745m = objectRef;
                        nVar.f10746n = z6;
                        nVar.f10750r = 5;
                        Object objA = eVar.a(e, nVar);
                        if (objA != coroutine_suspended) {
                            dVar = e;
                            objD2 = objA;
                            kVar = this;
                            z7 = z6;
                            objectRef2 = objectRef;
                            objectRef2.element = objD2;
                            intRef = new Ref.IntRef();
                            try {
                                pVar = new p(objectRef, kVar, intRef, null);
                                nVar.f10742j = dVar;
                                nVar.f10743k = objectRef;
                                nVar.f10744l = intRef;
                                nVar.f10745m = null;
                                nVar.f10750r = 6;
                                if (kVar.q(z7, pVar, nVar) != coroutine_suspended) {
                                    intRef2 = intRef;
                                    objectRef3 = objectRef;
                                    Object obj2 = objectRef3.element;
                                    return new ln0.f(obj2, obj2 != null ? obj2.hashCode() : 0, intRef2.element);
                                }
                            } catch (Throwable th) {
                                th = th;
                                dVar2 = dVar;
                                ExceptionsKt.addSuppressed(dVar2, th);
                                throw dVar2;
                            }
                        }
                        return coroutine_suspended;
                    }
                case 3:
                    z6 = nVar.f10746n;
                    this = (k) nVar.f10742j;
                    ResultKt.throwOnFailure(objD2);
                    int iIntValue2 = ((Number) objD2).intValue();
                    ln0.t tVarR5 = this.r();
                    o oVar2 = new o(this, iIntValue2, null);
                    nVar.f10742j = this;
                    nVar.f10746n = z6;
                    nVar.f10750r = 4;
                    objD2 = tVarR5.c(oVar2, nVar);
                    if (objD2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (ln0.f) objD2;
                case 4:
                    boolean z8 = nVar.f10746n;
                    ResultKt.throwOnFailure(objD2);
                    return (ln0.f) objD2;
                case 5:
                    z7 = nVar.f10746n;
                    objectRef2 = (Ref.ObjectRef) nVar.f10745m;
                    objectRef = (Ref.ObjectRef) nVar.f10744l;
                    dVar = (ln0.d) nVar.f10743k;
                    kVar = (k) nVar.f10742j;
                    ResultKt.throwOnFailure(objD2);
                    objectRef2.element = objD2;
                    intRef = new Ref.IntRef();
                    pVar = new p(objectRef, kVar, intRef, null);
                    nVar.f10742j = dVar;
                    nVar.f10743k = objectRef;
                    nVar.f10744l = intRef;
                    nVar.f10745m = null;
                    nVar.f10750r = 6;
                    if (kVar.q(z7, pVar, nVar) != coroutine_suspended) {
                        intRef2 = intRef;
                        objectRef3 = objectRef;
                        Object obj3 = objectRef3.element;
                        return new ln0.f(obj3, obj3 != null ? obj3.hashCode() : 0, intRef2.element);
                    }
                    return coroutine_suspended;
                case 6:
                    intRef2 = (Ref.IntRef) nVar.f10744l;
                    objectRef3 = (Ref.ObjectRef) nVar.f10743k;
                    dVar2 = (ln0.d) nVar.f10742j;
                    try {
                        ResultKt.throwOnFailure(objD2);
                        Object obj4 = objectRef3.element;
                        return new ln0.f(obj4, obj4 != null ? obj4.hashCode() : 0, intRef2.element);
                    } catch (Throwable th2) {
                        th = th2;
                        ExceptionsKt.addSuppressed(dVar2, th);
                        throw dVar2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (ln0.d e8) {
            e = e8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(boolean z6, Continuation<? super d0<T>> continuation) {
        return kotlinx.coroutines.i.g(this.scope.getCoroutineContext(), new q(this, z6, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(T t6, boolean z6, Continuation<? super Integer> continuation) {
        x xVar;
        Ref.IntRef intRef;
        if (continuation instanceof x) {
            xVar = (x) continuation;
            int i6 = xVar.f10785m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                xVar.f10785m = i6 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, continuation);
            }
        } else {
            xVar = new x(this, continuation);
        }
        Object obj = xVar.f10783k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = xVar.f10785m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            f0<T> f0VarS = s();
            y yVar = new y(intRef2, this, t6, z6, null);
            xVar.f10782j = intRef2;
            xVar.f10785m = 1;
            if (f0VarS.b(yVar, xVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) xVar.f10782j;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxInt(intRef.element);
    }

    @Override // ln0.i
    public Object a(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        j0 j0Var = (j0) continuation.getContext().get(j0.Companion.C0158a.f10642a);
        if (j0Var != null) {
            j0Var.c(this);
        }
        return kotlinx.coroutines.i.g(new j0(j0Var, this), new t(this, function2, null), continuation);
    }

    @Override // ln0.i
    public ln0.i<T> getData() {
        return this.data;
    }

    public final f0<T> s() {
        return (f0) this.storageConnectionDelegate.getValue();
    }
}
