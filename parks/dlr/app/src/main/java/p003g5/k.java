package p003g5;

import androidx.core.app.NotificationCompat;
import gn0.a;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 i*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u00179Bp\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012?\b\u0002\u0010\u000e\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00060\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u0017\u001a\u00028\u000021\u0010\u0016\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\fH\u0082@¢\u0006\u0004\b!\u0010 J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\"\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b$\u0010%J\u001e\u0010\u0015\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0082@¢\u0006\u0004\b\u0015\u0010(J\u0010\u0010)\u001a\u00020\fH\u0082@¢\u0006\u0004\b)\u0010 J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\"\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b*\u0010%J\u0010\u0010+\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b+\u0010 JK\u0010.\u001a\u00028\u000021\u0010\u0016\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00062\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0004\b.\u0010/J\u001e\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000012\u0006\u00100\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b2\u0010%JI\u00106\u001a\u00028\u0001\"\u0004\b\u0001\u001032\u0006\u00100\u001a\u00020\u001a2\u001c\u00105\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r04H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00108R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010U\u001a\f0RR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\b]\u0010^R \u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR!\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000W8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bd\u0010e*\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lg5/k;", "T", "Lg5/i;", "Lg5/e0;", "storage", "", "Lkotlin/Function2;", "Lg5/s;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "Lg5/e;", "corruptionHandler", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lg5/e0;Ljava/util/List;Lg5/e;Lkotlinx/coroutines/p0;)V", "t", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newData", "", "updateCache", "", "B", "(Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "requireLock", "Lg5/d0;", "z", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg5/w$a;", "update", "(Lg5/w$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "w", "x", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "A", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasWriteFileLock", "Lg5/f;", "y", "R", "Lkotlin/Function1;", "block", "q", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg5/e0;", "b", "Lg5/e;", "c", "Lkotlinx/coroutines/p0;", "Lzm0/i;", "d", "Lzm0/i;", "getData", "()Lzm0/i;", "data", "Lgn0/a;", "e", "Lgn0/a;", "collectorMutex", "f", "I", "collectorCounter", "Lkotlinx/coroutines/f2;", "g", "Lkotlinx/coroutines/f2;", "collectorJob", "Lg5/l;", "h", "Lg5/l;", "inMemoryCache", "Lg5/k$b;", "i", "Lg5/k$b;", "readAndInit", "Lkotlin/Lazy;", "Lg5/f0;", "j", "Lkotlin/Lazy;", "storageConnectionDelegate", "Lg5/t;", "k", "r", "()Lg5/t;", "coordinator", "Lg5/b0;", "l", "Lg5/b0;", "writeActor", "s", "()Lg5/f0;", "getStorageConnection$datastore_core_release$delegate", "(Lg5/k;)Ljava/lang/Object;", "storageConnection", "m", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n120#2,10:549\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl\n*L\n130#1:539,10\n148#1:549,10\n*E\n"})
public final class k<T> implements p003g5.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e0<T> storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p003g5.e<T> corruptionHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final zm0.i<T> data;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a collectorMutex;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int collectorCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f2 collectorJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p003g5.l<T> inMemoryCache;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k<T>.b readAndInit;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy<f0<T>> storageConnectionDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy coordinator;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b0<g5.w.a<T>> writeActor;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001BF\u0012=\u0010\u000b\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00030\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH\u0094@¢\u0006\u0004\b\u000e\u0010\u000fRO\u0010\u0012\u001a;\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lg5/k$b;", "Lg5/z;", "", "Lkotlin/Function2;", "Lg5/s;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "<init>", "(Lg5/k;Ljava/util/List;)V", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Ljava/util/List;", "initTasks", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class b extends z {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private List<? extends Function2<? super p003g5.s<T>, ? super Continuation<? super Unit>, ? extends Object>> initTasks;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k<T> f11816d;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", i = {0, 1}, l = {430, 434}, m = "doRun", n = {"this", "this"}, s = {"L$0", "L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f11817o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f11818p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ k<T>.b f11819q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f11820r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k<T>.b bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f11819q = bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f11818p = obj;
                this.f11820r |= androidx.customview.widget.a.INVALID_ID;
                return this.f11819q.b(this);
            }
        }

        /* JADX INFO: renamed from: g5.k$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lg5/f;", "<anonymous>", "()Lg5/f;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {437, 458, 546, 468}, m = "invokeSuspend", n = {"updateLock", "initializationComplete", "currentData", "updateLock", "initializationComplete", "currentData", "api", "initializationComplete", "currentData", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
        @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n1855#2,2:539\n120#3,10:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n*L\n458#1:539,2\n461#1:541,10\n*E\n"})
        static final class C0161b extends SuspendLambda implements Function1<Continuation<? super p003g5.f<T>>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f11821o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            Object f11822p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            Object f11823q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f11824r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f11825s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f11826t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f11827u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ k<T> f11828v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ k<T>.b f11829w;

            /* JADX INFO: renamed from: g5.k$b$b$a */
            @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JC\u0010\t\u001a\u00028\u000021\u0010\b\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"g5/k$b$b$a", "Lg5/s;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n*L\n441#1:539,10\n*E\n"})
            public static final class a implements p003g5.s<T> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ gn0.a f11830a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Ref.BooleanRef f11831b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Ref.ObjectRef<T> f11832c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ k<T> f11833d;

                /* JADX INFO: renamed from: g5.k$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", i = {0, 0, 1, 2, 2}, l = {544, 447, 449}, m = "updateData", n = {"transform", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "newData"}, s = {"L$0", "L$1", "L$0", "L$0", "L$2"})
                static final class C0162a extends ContinuationImpl {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    Object f11834o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    Object f11835p;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    Object f11836q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    Object f11837r;

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    Object f11838s;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    /* synthetic */ Object f11839t;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    int f11841v;

                    C0162a(Continuation continuation) {
                        super(continuation);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f11839t = obj;
                        this.f11841v |= androidx.customview.widget.a.INVALID_ID;
                        return a.this.a(null, this);
                    }
                }

                a(gn0.a aVar, Ref.BooleanRef booleanRef, Ref.ObjectRef<T> objectRef, k<T> kVar) {
                    this.f11830a = aVar;
                    this.f11831b = booleanRef;
                    this.f11832c = objectRef;
                    this.f11833d = kVar;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0052, B:35:0x00b0, B:37:0x00b8), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
                /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p003g5.s
                @Nullable
                public Object a(@NotNull Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
                    Continuation<? super Integer> c0162a;
                    gn0.a aVar;
                    Ref.BooleanRef booleanRef;
                    Ref.ObjectRef<T> objectRef;
                    k kVar;
                    k kVar2;
                    gn0.a aVar2;
                    gn0.a aVar3;
                    Ref.ObjectRef<T> objectRef2;
                    k kVar3;
                    Object obj;
                    if (continuation instanceof C0162a) {
                        c0162a = (C0162a) continuation;
                        int i6 = c0162a.f11841v;
                        if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                            c0162a.f11841v = i6 - androidx.customview.widget.a.INVALID_ID;
                        } else {
                            c0162a = new C0162a(continuation);
                        }
                    } else {
                        c0162a = new C0162a(continuation);
                    }
                    Object obj2 = c0162a.f11839t;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i7 = c0162a.f11841v;
                    try {
                        if (i7 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            aVar = this.f11830a;
                            booleanRef = this.f11831b;
                            objectRef = this.f11832c;
                            kVar = (k<T>) this.f11833d;
                            c0162a.f11834o = function2;
                            c0162a.f11835p = aVar;
                            c0162a.f11836q = booleanRef;
                            c0162a.f11837r = objectRef;
                            c0162a.f11838s = kVar;
                            c0162a.f11841v = 1;
                            if (aVar.q((Object) null, c0162a) != coroutine_suspended) {
                            }
                            kVar2 = kVar;
                            return coroutine_suspended;
                        }
                        if (i7 != 1) {
                            if (i7 != 2) {
                                if (i7 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = c0162a.f11836q;
                                objectRef2 = (Ref.ObjectRef) c0162a.f11835p;
                                aVar2 = (gn0.a) c0162a.f11834o;
                                try {
                                    ResultKt.throwOnFailure(obj2);
                                    objectRef2.element = obj;
                                    Object obj3 = objectRef2.element;
                                    aVar2.u((Object) null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    aVar2.u((Object) null);
                                    throw th;
                                }
                            }
                            k kVar4 = (k) c0162a.f11836q;
                            objectRef2 = (Ref.ObjectRef) c0162a.f11835p;
                            aVar3 = (gn0.a) c0162a.f11834o;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                kVar3 = kVar4;
                                if (!Intrinsics.areEqual(obj2, objectRef2.element)) {
                                    c0162a.f11834o = aVar3;
                                    c0162a.f11835p = objectRef2;
                                    c0162a.f11836q = obj2;
                                    c0162a.f11841v = 3;
                                    if (kVar3.B(obj2, false, c0162a) != coroutine_suspended) {
                                        obj = obj2;
                                        aVar2 = aVar3;
                                        objectRef2.element = obj;
                                    }
                                    kVar2 = kVar;
                                    return coroutine_suspended;
                                }
                                aVar2 = aVar3;
                                Object obj4 = objectRef2.element;
                                aVar2.u((Object) null);
                                return obj4;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar2 = aVar3;
                                aVar2.u((Object) null);
                                throw th;
                            }
                        }
                        k kVar5 = (k<T>) ((k) c0162a.f11838s);
                        Ref.ObjectRef<T> objectRef3 = (Ref.ObjectRef) c0162a.f11837r;
                        booleanRef = (Ref.BooleanRef) c0162a.f11836q;
                        gn0.a aVar4 = (gn0.a) c0162a.f11835p;
                        Function2<? super T, ? super Continuation<? super T>, ? extends Object> function3 = (Function2) c0162a.f11834o;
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
                        c0162a.f11834o = aVar;
                        c0162a.f11835p = objectRef;
                        c0162a.f11836q = kVar2;
                        c0162a.f11837r = null;
                        c0162a.f11838s = null;
                        c0162a.f11841v = 2;
                        Object objInvoke = function2.invoke(obj5, c0162a);
                        if (objInvoke != coroutine_suspended) {
                            aVar3 = aVar;
                            obj2 = objInvoke;
                            objectRef2 = objectRef;
                            kVar3 = kVar2;
                            if (!Intrinsics.areEqual(obj2, objectRef2.element)) {
                                c0162a.f11834o = aVar3;
                                c0162a.f11835p = objectRef2;
                                c0162a.f11836q = obj2;
                                c0162a.f11841v = 3;
                                if (kVar3.B(obj2, false, c0162a) != coroutine_suspended) {
                                    obj = obj2;
                                    aVar2 = aVar3;
                                    objectRef2.element = obj;
                                }
                            } else {
                                aVar2 = aVar3;
                            }
                            Object obj6 = objectRef2.element;
                            aVar2.u((Object) null);
                            return obj6;
                        }
                        kVar2 = kVar;
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar;
                        aVar2.u((Object) null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0161b(k<T> kVar, k<T>.b bVar, Continuation<? super C0161b> continuation) {
                super(1, continuation);
                this.f11828v = kVar;
                this.f11829w = bVar;
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new C0161b(this.f11828v, this.f11829w, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:39:0x010f  */
            /* JADX WARN: Code duplicated, block: B:48:0x010e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00ab->B:50:?, LOOP_END, SYNTHETIC] */
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws p003g5.d {
                gn0.a aVarB;
                Ref.BooleanRef booleanRef;
                Ref.ObjectRef objectRef;
                Ref.ObjectRef objectRef2;
                Ref.BooleanRef booleanRef2;
                gn0.a aVar;
                Iterator<T> it;
                gn0.a aVar2;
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
                int i7 = this.f11827u;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVarB = gn0.g.b(false, 1, (Object) null);
                    booleanRef = new Ref.BooleanRef();
                    objectRef = new Ref.ObjectRef();
                    k<T> kVar = this.f11828v;
                    this.f11821o = aVarB;
                    this.f11822p = booleanRef;
                    this.f11823q = objectRef;
                    this.f11824r = objectRef;
                    this.f11827u = 1;
                    obj = kVar.y(true, this);
                    if (obj != coroutine_suspended) {
                        objectRef2 = objectRef;
                    }
                    return coroutine_suspended;
                }
                if (i7 == 1) {
                    objectRef = (Ref.ObjectRef) this.f11824r;
                    objectRef2 = (Ref.ObjectRef) this.f11823q;
                    booleanRef = (Ref.BooleanRef) this.f11822p;
                    aVarB = (gn0.a) this.f11821o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i7 == 2) {
                        it = (Iterator) this.f11825s;
                        aVar3 = (a) this.f11824r;
                        objectRef3 = (Ref.ObjectRef) this.f11823q;
                        booleanRef3 = (Ref.BooleanRef) this.f11822p;
                        aVar2 = (gn0.a) this.f11821o;
                        ResultKt.throwOnFailure(obj);
                        while (it.hasNext()) {
                            function2 = (Function2) it.next();
                            this.f11821o = aVar2;
                            this.f11822p = booleanRef3;
                            this.f11823q = objectRef3;
                            this.f11824r = aVar3;
                            this.f11825s = it;
                            this.f11827u = 2;
                            if (function2.invoke(aVar3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objectRef2 = objectRef3;
                        booleanRef2 = booleanRef3;
                        aVar = aVar2;
                        ((b) this.f11829w).initTasks = null;
                        this.f11821o = booleanRef2;
                        this.f11822p = objectRef2;
                        this.f11823q = aVar;
                        this.f11824r = null;
                        this.f11825s = null;
                        this.f11827u = 3;
                        if (aVar.q((Object) null, this) != coroutine_suspended) {
                            objectRef4 = objectRef2;
                            booleanRef2.element = true;
                            Unit unit = Unit.INSTANCE;
                            aVar.u((Object) null);
                            obj2 = objectRef4.element;
                            if (obj2 != null) {
                            }
                            p003g5.t tVarR = this.f11828v.r();
                            this.f11821o = obj2;
                            this.f11822p = null;
                            this.f11823q = null;
                            this.f11826t = iHashCode;
                            this.f11827u = 4;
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
                        aVar = (gn0.a) this.f11823q;
                        objectRef4 = (Ref.ObjectRef) this.f11822p;
                        booleanRef2 = (Ref.BooleanRef) this.f11821o;
                        ResultKt.throwOnFailure(obj);
                        try {
                            booleanRef2.element = true;
                            Unit unit2 = Unit.INSTANCE;
                            aVar.u((Object) null);
                            obj2 = objectRef4.element;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            p003g5.t tVarR2 = this.f11828v.r();
                            this.f11821o = obj2;
                            this.f11822p = null;
                            this.f11823q = null;
                            this.f11826t = iHashCode;
                            this.f11827u = 4;
                            objD = tVarR2.d(this);
                            if (objD != coroutine_suspended) {
                                obj = objD;
                                obj3 = obj2;
                                i6 = iHashCode;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th) {
                            aVar.u((Object) null);
                            throw th;
                        }
                    }
                    if (i7 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i6 = this.f11826t;
                    obj3 = this.f11821o;
                    ResultKt.throwOnFailure(obj);
                }
                return new p003g5.f(obj3, i6, ((Number) obj).intValue());
                objectRef.element = ((p003g5.f) obj).c();
                a aVar4 = new a(aVarB, booleanRef, objectRef2, this.f11828v);
                List list = ((b) this.f11829w).initTasks;
                if (list != null) {
                    it = list.iterator();
                    aVar2 = aVarB;
                    booleanRef3 = booleanRef;
                    objectRef3 = objectRef2;
                    aVar3 = aVar4;
                    while (it.hasNext()) {
                        function2 = (Function2) it.next();
                        this.f11821o = aVar2;
                        this.f11822p = booleanRef3;
                        this.f11823q = objectRef3;
                        this.f11824r = aVar3;
                        this.f11825s = it;
                        this.f11827u = 2;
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
                ((b) this.f11829w).initTasks = null;
                this.f11821o = booleanRef2;
                this.f11822p = objectRef2;
                this.f11823q = aVar;
                this.f11824r = null;
                this.f11825s = null;
                this.f11827u = 3;
                if (aVar.q((Object) null, this) != coroutine_suspended) {
                    objectRef4 = objectRef2;
                    booleanRef2.element = true;
                    Unit unit3 = Unit.INSTANCE;
                    aVar.u((Object) null);
                    obj2 = objectRef4.element;
                    if (obj2 != null) {
                    }
                    p003g5.t tVarR3 = this.f11828v.r();
                    this.f11821o = obj2;
                    this.f11822p = null;
                    this.f11823q = null;
                    this.f11826t = iHashCode;
                    this.f11827u = 4;
                    objD = tVarR3.d(this);
                    if (objD != coroutine_suspended) {
                        obj = objD;
                        obj3 = obj2;
                        i6 = iHashCode;
                        return new p003g5.f(obj3, i6, ((Number) obj).intValue());
                    }
                }
                return coroutine_suspended;
            }

            @Nullable
            public final Object invoke(@Nullable Continuation<? super p003g5.f<T>> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(@NotNull k kVar, List<? extends Function2<? super p003g5.s<T>, ? super Continuation<? super Unit>, ? extends Object>> list) {
            Intrinsics.checkNotNullParameter(list, "initTasksList");
            this.f11816d = kVar;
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
        @Override // p003g5.z
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected Object b(@NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException, p003g5.d {
            a aVar;
            p003g5.f fVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i6 = aVar.f11820r;
                if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    aVar.f11820r = i6 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object objY = aVar.f11818p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = aVar.f11820r;
            if (i7 == 0) {
                ResultKt.throwOnFailure(objY);
                List<? extends Function2<? super p003g5.s<T>, ? super Continuation<? super Unit>, ? extends Object>> list = this.initTasks;
                if (list != null) {
                    Intrinsics.checkNotNull(list);
                    if (list.isEmpty()) {
                        k<T> kVar = this.f11816d;
                        aVar.f11817o = this;
                        aVar.f11820r = 1;
                        objY = kVar.y(false, aVar);
                    } else {
                        p003g5.t tVarR = this.f11816d.r();
                        C0161b c0161b = new C0161b(this.f11816d, this, null);
                        aVar.f11817o = this;
                        aVar.f11820r = 2;
                        objY = tVarR.a(c0161b, aVar);
                    }
                } else {
                    k<T> kVar2 = this.f11816d;
                    aVar.f11817o = this;
                    aVar.f11820r = 1;
                    objY = kVar2.y(false, aVar);
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                this = (b) aVar.f11817o;
                ResultKt.throwOnFailure(objY);
                fVar = (p003g5.f) objY;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (b) aVar.f11817o;
                ResultKt.throwOnFailure(objY);
                fVar = (p003g5.f) objY;
            }
            ((k) this.f11816d).inMemoryCache.c(fVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lg5/t;", "f", "()Lg5/t;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function0<p003g5.t> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f11842l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k<T> kVar) {
            super(0);
            this.f11842l = kVar;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final p003g5.t invoke() {
            return this.f11842l.s().c();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lzm0/j;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {72, 74, 100}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "startState"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,538:1\n53#2:539\n55#2:543\n50#3:540\n55#3:542\n107#4:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n108#1:539\n108#1:543\n108#1:540\n108#1:542\n108#1:541\n*E\n"})
    static final class d extends SuspendLambda implements Function2<zm0.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11843o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11844p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f11845q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11846r;

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lzm0/j;", "Lg5/d0;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<zm0.j<? super d0<T>>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11847o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k<T> f11848p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k<T> kVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11848p = kVar;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f11848p, continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f11847o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f11848p;
                    this.f11847o = 1;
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

            @Nullable
            public final Object invoke(@NotNull zm0.j<? super d0<T>> jVar, @Nullable Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lg5/d0;", "it", "", "<anonymous>", "(Lg5/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<d0<T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11849o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f11850p;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull d0<T> d0Var, @Nullable Continuation<? super Boolean> continuation) {
                return create(d0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.f11850p = obj;
                return bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11849o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!(((d0) this.f11850p) instanceof p003g5.r));
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lg5/d0;", "it", "", "<anonymous>", "(Lg5/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<d0<T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11851o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f11852p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ d0<T> f11853q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(d0<T> d0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f11853q = d0Var;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull d0<T> d0Var, @Nullable Continuation<? super Boolean> continuation) {
                return create(d0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(this.f11853q, continuation);
                cVar.f11852p = obj;
                return cVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11851o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                d0 d0Var = (d0) this.f11852p;
                return Boxing.boxBoolean((d0Var instanceof p003g5.f) && d0Var.getVersion() <= this.f11853q.getVersion());
            }
        }

        /* JADX INFO: renamed from: g5.k$d$d, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lzm0/j;", "", "it", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
        static final class C0163d extends SuspendLambda implements Function3<zm0.j<? super T>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11854o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k<T> f11855p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0163d(k<T> kVar, Continuation<? super C0163d> continuation) {
                super(3, continuation);
                this.f11855p = kVar;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull zm0.j<? super T> jVar, @Nullable Throwable th, @Nullable Continuation<? super Unit> continuation) {
                return new C0163d(this.f11855p, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f11854o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f11855p;
                    this.f11854o = 1;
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

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
        public static final class e implements zm0.i<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ zm0.i f11856a;

            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n1#1,222:1\n54#2:223\n109#3,5:224\n*E\n"})
            public static final class a<T> implements zm0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ zm0.j f11857a;

                /* JADX INFO: renamed from: g5.k$d$e$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                public static final class C0164a extends ContinuationImpl {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    /* synthetic */ Object f11858o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    int f11859p;

                    public C0164a(Continuation continuation) {
                        super(continuation);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f11858o = obj;
                        this.f11859p |= androidx.customview.widget.a.INVALID_ID;
                        return a.this.emit(null, this);
                    }
                }

                public a(zm0.j jVar) {
                    this.f11857a = jVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                    C0164a c0164a;
                    if (continuation instanceof C0164a) {
                        c0164a = (C0164a) continuation;
                        int i6 = c0164a.f11859p;
                        if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                            c0164a.f11859p = i6 - androidx.customview.widget.a.INVALID_ID;
                        } else {
                            c0164a = new C0164a(continuation);
                        }
                    } else {
                        c0164a = new C0164a(continuation);
                    }
                    Object obj2 = c0164a.f11858o;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i7 = c0164a.f11859p;
                    if (i7 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        zm0.j jVar = this.f11857a;
                        d0 d0Var = (d0) obj;
                        if (d0Var instanceof p003g5.x) {
                            throw ((p003g5.x) d0Var).getReadException();
                        }
                        if (!(d0Var instanceof p003g5.f)) {
                            if (d0Var instanceof p003g5.r ? true : d0Var instanceof h0) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Object objC = ((p003g5.f) d0Var).c();
                        c0164a.f11859p = 1;
                        if (jVar.emit(objC, c0164a) == coroutine_suspended) {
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

            public e(zm0.i iVar) {
                this.f11856a = iVar;
            }

            @Nullable
            public Object collect(@NotNull zm0.j jVar, @NotNull Continuation continuation) {
                Object objCollect = this.f11856a.collect(new a(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k<T> kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f11846r = kVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f11846r, continuation);
            dVar.f11845q = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (zm0.k.x(r1, r9, r8) == r0) goto L33;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            zm0.j jVar;
            d0 d0Var;
            zm0.j jVar2;
            d0 d0Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11844p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.j jVar3 = (zm0.j) this.f11845q;
                k<T> kVar = this.f11846r;
                this.f11845q = jVar3;
                this.f11844p = 1;
                Object objZ = kVar.z(false, this);
                if (objZ != coroutine_suspended) {
                    jVar = jVar3;
                    obj = objZ;
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                jVar = (zm0.j) this.f11845q;
                ResultKt.throwOnFailure(obj);
            } else if (i6 == 2) {
                d0Var2 = (d0) this.f11843o;
                jVar2 = (zm0.j) this.f11845q;
                ResultKt.throwOnFailure(obj);
                d0Var = d0Var2;
                jVar = jVar2;
                zm0.i iVarT = zm0.k.T(new e(zm0.k.v(zm0.k.g0(zm0.k.V(((k) this.f11846r).inMemoryCache.b(), new a(this.f11846r, null)), new b(null)), new c(d0Var, null))), new C0163d(this.f11846r, null));
                this.f11845q = null;
                this.f11843o = null;
                this.f11844p = 3;
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            d0Var = (d0) obj;
            if (d0Var instanceof p003g5.f) {
                Object objC = ((p003g5.f) d0Var).c();
                this.f11845q = jVar;
                this.f11843o = d0Var;
                this.f11844p = 2;
                if (jVar.emit(objC, this) != coroutine_suspended) {
                    jVar2 = jVar;
                    d0Var2 = d0Var;
                    d0Var = d0Var2;
                    jVar = jVar2;
                    zm0.i iVarT2 = zm0.k.T(new e(zm0.k.v(zm0.k.g0(zm0.k.V(((k) this.f11846r).inMemoryCache.b(), new a(this.f11846r, null)), new b(null)), new c(d0Var, null))), new C0163d(this.f11846r, null));
                    this.f11845q = null;
                    this.f11843o = null;
                    this.f11844p = 3;
                }
            } else {
                if (d0Var instanceof h0) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (d0Var instanceof p003g5.x) {
                    throw ((p003g5.x) d0Var).getReadException();
                }
                if (d0Var instanceof p003g5.r) {
                    return Unit.INSTANCE;
                }
                zm0.i iVarT3 = zm0.k.T(new e(zm0.k.v(zm0.k.g0(zm0.k.V(((k) this.f11846r).inMemoryCache.b(), new a(this.f11846r, null)), new b(null)), new c(d0Var, null))), new C0163d(this.f11846r, null));
                this.f11845q = null;
                this.f11843o = null;
                this.f11844p = 3;
            }
            return coroutine_suspended;
        }

        @Nullable
        public final Object invoke(@NotNull zm0.j<? super T> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "decrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11861o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11862p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11863q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11864r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11865s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(k<T> kVar, Continuation<? super e> continuation) {
            super(continuation);
            this.f11864r = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11863q = obj;
            this.f11865s |= androidx.customview.widget.a.INVALID_ID;
            return this.f11864r.p(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
    static final class f<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11866o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f11867p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f11867p = function1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new f(this.f11867p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11866o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super R>, Object> function1 = this.f11867p;
            this.f11866o = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Nullable
        public final Object invoke(@Nullable Continuation<? super R> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {1, 1}, l = {237, 243, 246}, m = "handleUpdate", n = {"update", "$this$handleUpdate_u24lambda_u242"}, s = {"L$0", "L$1"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11868o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11869p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f11870q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f11871r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<T> f11872s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11873t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(k<T> kVar, Continuation<? super g> continuation) {
            super(continuation);
            this.f11872s = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11871r = obj;
            this.f11873t |= androidx.customview.widget.a.INVALID_ID;
            return this.f11872s.t(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "incrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11874o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11875p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11876q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11877r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11878s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(k<T> kVar, Continuation<? super h> continuation) {
            super(continuation);
            this.f11877r = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11876q = obj;
            this.f11878s |= androidx.customview.widget.a.INVALID_ID;
            return this.f11877r.u(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", i = {}, l = {134, 135}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11879o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k<T> f11880p;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k<T> f11881a;

            a(k<T> kVar) {
                this.f11881a = kVar;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull Unit unit, @NotNull Continuation<? super Unit> continuation) {
                Object objW;
                return ((((k) this.f11881a).inMemoryCache.a() instanceof p003g5.r) || (objW = this.f11881a.w(true, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objW;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(k<T> kVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f11880p = kVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new i(this.f11880p, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11879o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = ((k) this.f11880p).readAndInit;
                this.f11879o = 1;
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
            zm0.i iVarQ = zm0.k.q(this.f11880p.r().b());
            a aVar = new a(this.f11880p);
            this.f11879o = 2;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {264, 266}, m = "readAndInitOrPropagateAndThrowFailure", n = {"this", "this", "preReadVersion"}, s = {"L$0", "L$0", "I$0"})
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11882o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11883p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11884q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11885r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11886s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(k<T> kVar, Continuation<? super j> continuation) {
            super(continuation);
            this.f11885r = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11884q = obj;
            this.f11886s |= androidx.customview.widget.a.INVALID_ID;
            return this.f11885r.v(this);
        }
    }

    /* JADX INFO: renamed from: g5.k$k, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 2}, l = {287, 296, 304}, m = "readDataAndUpdateCache", n = {"this", "currentState", "requireLock", "this", "this"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$0"})
    static final class C0165k extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11887o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11888p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f11889q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f11890r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<T> f11891s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11892t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0165k(k<T> kVar, Continuation<? super C0165k> continuation) {
            super(continuation);
            this.f11891s = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11890r = obj;
            this.f11892t |= androidx.customview.widget.a.INVALID_ID;
            return this.f11891s.w(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/Pair;", "Lg5/d0;", "", "<anonymous>", "()Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", i = {}, l = {298, 300}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function1<Continuation<? super Pair<? extends d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11893o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11894p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11895q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(k<T> kVar, Continuation<? super l> continuation) {
            super(1, continuation);
            this.f11895q = kVar;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new l(this.f11895q, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th;
            d0 xVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11894p;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f11895q;
                    this.f11894p = 1;
                    obj = kVar.y(true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f11893o;
                        ResultKt.throwOnFailure(obj);
                        xVar = new p003g5.x(th, ((Number) obj).intValue());
                        return TuplesKt.to(xVar, Boxing.boxBoolean(true));
                    }
                    ResultKt.throwOnFailure(obj);
                }
                xVar = (d0) obj;
            } catch (Throwable th2) {
                p003g5.t tVarR = this.f11895q.r();
                this.f11893o = th2;
                this.f11894p = 2;
                Object objD = tVarR.d(this);
                if (objD != coroutine_suspended) {
                    obj = objD;
                    th = th2;
                }
                return coroutine_suspended;
            }
            return TuplesKt.to(xVar, Boxing.boxBoolean(true));
        }

        @Nullable
        public final Object invoke(@Nullable Continuation<? super Pair<? extends d0<T>, Boolean>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "locked", "Lkotlin/Pair;", "Lg5/d0;", "<anonymous>", "(Z)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", i = {0, 1}, l = {306, 309}, m = "invokeSuspend", n = {"locked", "locked"}, s = {"Z$0", "Z$0"})
    static final class m extends SuspendLambda implements Function2<Boolean, Continuation<? super Pair<? extends d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11896o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11897p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ boolean f11898q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11899r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f11900s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(k<T> kVar, int i6, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f11899r = kVar;
            this.f11900s = i6;
        }

        @Nullable
        public final Object a(boolean z5, @Nullable Continuation<? super Pair<? extends d0<T>, Boolean>> continuation) {
            return create(Boolean.valueOf(z5), continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            m mVar = new m(this.f11899r, this.f11900s, continuation);
            mVar.f11898q = ((Boolean) obj).booleanValue();
            return mVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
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
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iIntValue;
            Throwable th;
            boolean z5;
            d0 xVar;
            ?? r6;
            ?? r7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r8 = this.f11897p;
            try {
                if (r8 == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z6 = this.f11898q;
                    k<T> kVar = this.f11899r;
                    this.f11898q = z6;
                    this.f11897p = 1;
                    obj = kVar.y(z6, this);
                    r8 = z6;
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (r8 != 1) {
                        if (r8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z5 = this.f11898q;
                        th = (Throwable) this.f11896o;
                        ResultKt.throwOnFailure(obj);
                        iIntValue = ((Number) obj).intValue();
                        r7 = z5;
                        xVar = new p003g5.x(th, iIntValue);
                        r6 = r7;
                        return TuplesKt.to(xVar, Boxing.boxBoolean((boolean) r6));
                    }
                    boolean z7 = this.f11898q;
                    ResultKt.throwOnFailure(obj);
                    r8 = z7;
                }
                xVar = (d0) obj;
                r6 = r8;
            } catch (Throwable th2) {
                if (r8 != 0) {
                    p003g5.t tVarR = this.f11899r.r();
                    this.f11896o = th2;
                    this.f11898q = r8;
                    this.f11897p = 2;
                    Object objD = tVarR.d(this);
                    if (objD != coroutine_suspended) {
                        obj = objD;
                        th = th2;
                        z5 = r8 == true ? 1 : 0;
                    }
                    return coroutine_suspended;
                }
                iIntValue = this.f11900s;
                th = th2;
                r7 = r8;
            }
            return TuplesKt.to(xVar, Boxing.boxBoolean((boolean) r6));
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 4, 5, 5, 5}, l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption", n = {"this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "ex", "newData", "hasWriteFileLock", "ex", "newData", "version"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2"})
    static final class n extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11901o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11902p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f11903q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f11904r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f11905s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11906t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f11907u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ k<T> f11908v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f11909w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(k<T> kVar, Continuation<? super n> continuation) {
            super(continuation);
            this.f11908v = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11907u = obj;
            this.f11909w |= androidx.customview.widget.a.INVALID_ID;
            return this.f11908v.y(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "locked", "Lg5/f;", "<anonymous>", "(Z)Lg5/f;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", i = {0, 1}, l = {370, 371}, m = "invokeSuspend", n = {"locked", "data"}, s = {"Z$0", "L$0"})
    static final class o extends SuspendLambda implements Function2<Boolean, Continuation<? super p003g5.f<T>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11910o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11911p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ boolean f11912q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11913r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f11914s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(k<T> kVar, int i6, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f11913r = kVar;
            this.f11914s = i6;
        }

        @Nullable
        public final Object a(boolean z5, @Nullable Continuation<? super p003g5.f<T>> continuation) {
            return create(Boolean.valueOf(z5), continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            o oVar = new o(this.f11913r, this.f11914s, continuation);
            oVar.f11912q = ((Boolean) obj).booleanValue();
            return oVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x005f  */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z5;
            int iIntValue;
            Object obj2;
            int iHashCode;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11911p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z5 = this.f11912q;
                k<T> kVar = this.f11913r;
                this.f11912q = z5;
                this.f11911p = 1;
                obj = kVar.x(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                z5 = this.f11912q;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f11910o;
                ResultKt.throwOnFailure(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new p003g5.f(obj2, iHashCode, iIntValue);
            if (z5) {
                p003g5.t tVarR = this.f11913r.r();
                this.f11910o = obj;
                this.f11911p = 2;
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
            iIntValue = this.f11914s;
            obj2 = obj4;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new p003g5.f(obj2, iHashCode, iIntValue);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", i = {}, l = {387, 388, 390}, m = "invokeSuspend", n = {}, s = {})
    static final class p extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11915o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11916p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<T> f11917q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11918r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f11919s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Ref.ObjectRef<T> objectRef, k<T> kVar, Ref.IntRef intRef, Continuation<? super p> continuation) {
            super(1, continuation);
            this.f11917q = objectRef;
            this.f11918r = kVar;
            this.f11919s = intRef;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new p(this.f11917q, this.f11918r, this.f11919s, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Ref.IntRef intRef;
            Ref.ObjectRef<T> objectRef;
            Ref.IntRef intRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11916p;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    objectRef = this.f11917q;
                    k<T> kVar = this.f11918r;
                    this.f11915o = objectRef;
                    this.f11916p = 1;
                    obj = kVar.x(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    objectRef = (Ref.ObjectRef) this.f11915o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        intRef = (Ref.IntRef) this.f11915o;
                        ResultKt.throwOnFailure(obj);
                        intRef.element = ((Number) obj).intValue();
                        return Unit.INSTANCE;
                    }
                    intRef2 = (Ref.IntRef) this.f11915o;
                    ResultKt.throwOnFailure(obj);
                }
                intRef2.element = ((Number) obj).intValue();
                return Unit.INSTANCE;
                objectRef.element = obj;
                intRef2 = this.f11919s;
                p003g5.t tVarR = this.f11918r.r();
                this.f11915o = intRef2;
                this.f11916p = 2;
                obj = tVarR.d(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef2.element = ((Number) obj).intValue();
            } catch (p003g5.d unused) {
                Ref.IntRef intRef3 = this.f11919s;
                k<T> kVar2 = this.f11918r;
                Object obj2 = this.f11917q.element;
                this.f11915o = intRef3;
                this.f11916p = 3;
                Object objB = kVar2.B((T) obj2, true, (Continuation<? super Integer>) this);
                if (objB != coroutine_suspended) {
                    obj = objB;
                    intRef = intRef3;
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lg5/d0;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lg5/d0;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", i = {}, l = {218, 226}, m = "invokeSuspend", n = {}, s = {})
    static final class q extends SuspendLambda implements Function2<p0, Continuation<? super d0<T>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11920o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k<T> f11921p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f11922q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(k<T> kVar, boolean z5, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f11921p = kVar;
            this.f11922q = z5;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new q(this.f11921p, this.f11922q, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r5 == r0) goto L20;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11920o;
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
                if (((k) this.f11921p).inMemoryCache.a() instanceof p003g5.r) {
                    return ((k) this.f11921p).inMemoryCache.a();
                }
                k<T> kVar = this.f11921p;
                this.f11920o = 1;
                if (kVar.v(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
                k<T> kVar2 = this.f11921p;
                boolean z5 = this.f11922q;
                this.f11920o = 2;
                obj = kVar2.w(z5, this);
            } catch (Throwable th) {
                return new p003g5.x(th, -1);
            }
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super d0<T>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lg5/f0;", "f", "()Lg5/f0;"}, k = 3, mv = {1, 8, 0})
    static final class r extends Lambda implements Function0<f0<T>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f11923l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(k<T> kVar) {
            super(0);
            this.f11923l = kVar;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final f0<T> invoke() {
            return ((k) this.f11923l).storage.a();
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", i = {1, 2}, l = {330, 331, 337}, m = "invokeSuspend", n = {"curData", "newData"}, s = {"L$0", "L$0"})
    static final class s extends SuspendLambda implements Function1<Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11924o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11925p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11926q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f11927r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f11928s;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", i = {}, l = {331}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11929o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ Function2<T, Continuation<? super T>, Object> f11930p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p003g5.f<T> f11931q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, p003g5.f<T> fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11930p = function2;
                this.f11931q = fVar;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f11930p, this.f11931q, continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f11929o;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Function2<T, Continuation<? super T>, Object> function2 = this.f11930p;
                T tC = this.f11931q.c();
                this.f11929o = 1;
                Object objInvoke = function2.invoke(tC, this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }

            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super T> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(k<T> kVar, CoroutineContext coroutineContext, Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super s> continuation) {
            super(1, continuation);
            this.f11926q = kVar;
            this.f11927r = coroutineContext;
            this.f11928s = function2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new s(this.f11926q, this.f11927r, this.f11928s, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws p003g5.d {
            p003g5.f fVar;
            k<T> kVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11925p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                k<T> kVar2 = this.f11926q;
                this.f11925p = 1;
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
                    Object obj2 = this.f11924o;
                    ResultKt.throwOnFailure(obj);
                    return obj2;
                }
                fVar = (p003g5.f) this.f11924o;
                ResultKt.throwOnFailure(obj);
            }
            fVar.b();
            if (!Intrinsics.areEqual(fVar.c(), obj)) {
                kVar = this.f11926q;
                this.f11924o = obj;
                this.f11925p = 3;
                if (kVar.B((T) obj, true, (Continuation<? super Integer>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
            fVar = (p003g5.f) obj;
            CoroutineContext coroutineContext = this.f11927r;
            a aVar = new a(this.f11928s, fVar, null);
            this.f11924o = fVar;
            this.f11925p = 2;
            obj = kotlinx.coroutines.i.g(coroutineContext, aVar, this);
            if (obj != coroutine_suspended) {
                fVar.b();
                if (!Intrinsics.areEqual(fVar.c(), obj)) {
                    kVar = this.f11926q;
                    this.f11924o = obj;
                    this.f11925p = 3;
                    if (kVar.B((T) obj, true, (Continuation<? super Integer>) this) == coroutine_suspended) {
                    }
                }
                return obj;
            }
            return coroutine_suspended;
        }

        @Nullable
        public final Object invoke(@Nullable Continuation<? super T> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    static final class t extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11932o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f11933p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11934q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f11935r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        t(k<T> kVar, Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f11934q = kVar;
            this.f11935r = function2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            t tVar = new t(this.f11934q, this.f11935r, continuation);
            tVar.f11933p = obj;
            return tVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11932o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            p0 p0Var = (p0) this.f11933p;
            kotlinx.coroutines.x xVarC = z.c((f2) null, 1, (Object) null);
            ((k) this.f11934q).writeActor.e(new g5.w.a(this.f11935r, xVarC, ((k) this.f11934q).inMemoryCache.a(), p0Var.getCoroutineContext()));
            this.f11932o = 1;
            Object objAwait = xVarC.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class u extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f11936l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(k<T> kVar) {
            super(1);
            this.f11936l = kVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(@Nullable Throwable th) throws NoWhenBranchMatchedException {
            if (th != null) {
                ((k) this.f11936l).inMemoryCache.c(new p003g5.r(th));
            }
            if (((k) this.f11936l).storageConnectionDelegate.isInitialized()) {
                this.f11936l.s().close();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lg5/w$a;", NotificationCompat.CATEGORY_MESSAGE, "", "ex", "", "a", "(Lg5/w$a;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class v extends Lambda implements Function2<g5.w.a<T>, Throwable, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final v f11937l = new v();

        v() {
            super(2);
        }

        public final void a(@NotNull g5.w.a<T> aVar, @Nullable Throwable th) {
            Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_MESSAGE);
            kotlinx.coroutines.x<T> xVarA = aVar.a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            xVarA.a(th);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((g5.w.a) obj, (Throwable) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lg5/w$a;", NotificationCompat.CATEGORY_MESSAGE, "", "<anonymous>", "(Lg5/w$a;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    static final class w extends SuspendLambda implements Function2<g5.w.a<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11938o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f11939p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11940q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(k<T> kVar, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f11940q = kVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull g5.w.a<T> aVar, @Nullable Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            w wVar = new w(this.f11940q, continuation);
            wVar.f11939p = obj;
            return wVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11938o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                g5.w.a aVar = (g5.w.a) this.f11939p;
                k<T> kVar = this.f11940q;
                this.f11938o = 1;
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11941o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f11942p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11943q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f11944r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(k<T> kVar, Continuation<? super x> continuation) {
            super(continuation);
            this.f11943q = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11942p = obj;
            this.f11944r |= androidx.customview.widget.a.INVALID_ID;
            return this.f11943q.B(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lg5/k0;", "", "<anonymous>", "(Lg5/k0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", i = {0}, l = {352, 353}, m = "invokeSuspend", n = {"$this$writeScope"}, s = {"L$0"})
    static final class y extends SuspendLambda implements Function2<k0<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11945o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11946p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f11947q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f11948r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<T> f11949s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ T f11950t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f11951u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(Ref.IntRef intRef, k<T> kVar, T t5, boolean z5, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f11948r = intRef;
            this.f11949s = kVar;
            this.f11950t = t5;
            this.f11951u = z5;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull k0<T> k0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(k0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            y yVar = new y(this.f11948r, this.f11949s, this.f11950t, this.f11951u, continuation);
            yVar.f11947q = obj;
            return yVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.a(r7, r6) == r0) goto L16;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws NoWhenBranchMatchedException {
            Ref.IntRef intRef;
            k0 k0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11946p;
            if (i6 != 0) {
                if (i6 == 1) {
                    intRef = (Ref.IntRef) this.f11945o;
                    k0Var = (k0) this.f11947q;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (this.f11951u) {
                    p003g5.l lVar = ((k) this.f11949s).inMemoryCache;
                    T t5 = this.f11950t;
                    lVar.c(new p003g5.f(t5, t5 != null ? t5.hashCode() : 0, this.f11948r.element));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            k0 k0Var2 = (k0) this.f11947q;
            intRef = this.f11948r;
            p003g5.t tVarR = this.f11949s.r();
            this.f11947q = k0Var2;
            this.f11945o = intRef;
            this.f11946p = 1;
            Object objE = tVarR.e(this);
            if (objE != coroutine_suspended) {
                k0Var = k0Var2;
                obj = objE;
            }
            return coroutine_suspended;
            intRef.element = ((Number) obj).intValue();
            T t6 = this.f11950t;
            this.f11947q = null;
            this.f11945o = null;
            this.f11946p = 2;
        }
    }

    public k(@NotNull e0<T> e0Var, @NotNull List<? extends Function2<? super p003g5.s<T>, ? super Continuation<? super Unit>, ? extends Object>> list, @NotNull p003g5.e<T> eVar, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "storage");
        Intrinsics.checkNotNullParameter(list, "initTasksList");
        Intrinsics.checkNotNullParameter(eVar, "corruptionHandler");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.storage = e0Var;
        this.corruptionHandler = eVar;
        this.scope = p0Var;
        this.data = zm0.k.K(new d(this, null));
        this.collectorMutex = gn0.g.b(false, 1, (Object) null);
        this.inMemoryCache = new p003g5.l<>();
        this.readAndInit = new b(this, list);
        this.storageConnectionDelegate = LazyKt.lazy(new r(this));
        this.coordinator = LazyKt.lazy(new c(this));
        this.writeActor = new b0<>(p0Var, new u(this), v.f11937l, new w(this, null));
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
            int i6 = eVar.f11865s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f11865s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object obj = eVar.f11863q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f11865s;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.collectorMutex;
            eVar.f11861o = this;
            eVar.f11862p = aVar;
            eVar.f11865s = 1;
            if (aVar.q((Object) null, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) eVar.f11862p;
            k<T> kVar = (k) eVar.f11861o;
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
            aVar.u((Object) null);
        }
    }

    private final <R> Object q(boolean z5, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return z5 ? function1.invoke(continuation) : r().a(new f(function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p003g5.t r() {
        return (p003g5.t) this.coordinator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        if (r8 == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(g5.w.a<T> aVar, Continuation<? super Unit> continuation) {
        g gVar;
        Object obj;
        k<T> kVarA;
        Object objA;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i6 = gVar.f11873t;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                gVar.f11873t = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                gVar = new g(this, continuation);
            }
        } else {
            gVar = new g(this, continuation);
        }
        Object obj2 = gVar.f11871r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = gVar.f11873t;
        boolean z5 = true;
        try {
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 == 2) {
                        k<T> kVar = (kotlinx.coroutines.x) gVar.f11870q;
                        k<T> kVar2 = (k) gVar.f11869p;
                        g5.w.a<T> aVar2 = (g5.w.a) gVar.f11868o;
                        ResultKt.throwOnFailure(obj2);
                        kVarA = kVar;
                        this = kVar2;
                        aVar = aVar2;
                    } else if (i7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                this = (kotlinx.coroutines.x) gVar.f11868o;
                ResultKt.throwOnFailure(obj2);
                obj = Result.constructor-impl(obj2);
                z.d(this, obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj2);
            kVarA = aVar.a();
            try {
                Result.Companion companion = Result.Companion;
                d0<T> d0VarA = this.inMemoryCache.a();
                if (d0VarA instanceof p003g5.f) {
                    Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2D = aVar.d();
                    CoroutineContext callerContext = aVar.getCallerContext();
                    gVar.f11868o = kVarA;
                    gVar.f11873t = 1;
                    objA = A(function2D, callerContext, gVar);
                    if (objA == coroutine_suspended) {
                    }
                    k<T> kVar3 = kVarA;
                    obj2 = objA;
                    this = kVar3;
                    obj = Result.constructor-impl(obj2);
                    z.d(this, obj);
                    return Unit.INSTANCE;
                }
                if (!(d0VarA instanceof p003g5.x)) {
                    z5 = d0VarA instanceof h0;
                }
                if (!z5) {
                    if (d0VarA instanceof p003g5.r) {
                        throw ((p003g5.r) d0VarA).getFinalException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (d0VarA != aVar.c()) {
                    Intrinsics.checkNotNull(d0VarA, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                    throw ((p003g5.x) d0VarA).getReadException();
                }
                gVar.f11868o = aVar;
                gVar.f11869p = this;
                gVar.f11870q = kVarA;
                gVar.f11873t = 2;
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
            gVar.f11868o = kVarA;
            gVar.f11869p = null;
            gVar.f11870q = null;
            gVar.f11873t = 3;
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
            int i6 = hVar.f11878s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f11878s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(this, continuation);
            }
        } else {
            hVar = new h(this, continuation);
        }
        Object obj = hVar.f11876q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = hVar.f11878s;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.collectorMutex;
            hVar.f11874o = this;
            hVar.f11875p = aVar;
            hVar.f11878s = 1;
            if (aVar.q((Object) null, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) hVar.f11875p;
            k<T> kVar = (k) hVar.f11874o;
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
            aVar.u((Object) null);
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
            int i7 = jVar.f11886s;
            if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
                jVar.f11886s = i7 - androidx.customview.widget.a.INVALID_ID;
            } else {
                jVar = new j(this, continuation);
            }
        } else {
            jVar = new j(this, continuation);
        }
        Object objD = jVar.f11884q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = jVar.f11886s;
        try {
            if (i8 == 0) {
                ResultKt.throwOnFailure(objD);
                p003g5.t tVarR = r();
                jVar.f11882o = this;
                jVar.f11886s = 1;
                objD = tVarR.d(jVar);
                if (objD != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = jVar.f11883p;
                kVar = (k) jVar.f11882o;
                try {
                    ResultKt.throwOnFailure(objD);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    kVar.inMemoryCache.c(new p003g5.x(th, i6));
                    throw th;
                }
            }
            this = (k) jVar.f11882o;
            ResultKt.throwOnFailure(objD);
            k<T>.b bVar = this.readAndInit;
            jVar.f11882o = this;
            jVar.f11883p = iIntValue;
            jVar.f11886s = 2;
        } catch (Throwable th3) {
            kVar = this;
            i6 = iIntValue;
            th = th3;
            kVar.inMemoryCache.c(new p003g5.x(th, i6));
            throw th;
        }
        iIntValue = ((Number) objD).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(boolean z5, Continuation<? super d0<T>> continuation) throws NoWhenBranchMatchedException {
        C0165k c0165k;
        k<T> kVar;
        d0<T> d0Var;
        k<T> kVar2;
        Pair pair;
        d0<T> d0Var2;
        if (continuation instanceof C0165k) {
            c0165k = (C0165k) continuation;
            int i6 = c0165k.f11892t;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0165k.f11892t = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0165k = new C0165k(this, continuation);
            }
        } else {
            c0165k = new C0165k(this, continuation);
        }
        Object objC = c0165k.f11890r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0165k.f11892t;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objC);
            d0<T> d0VarA = this.inMemoryCache.a();
            if (d0VarA instanceof h0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            p003g5.t tVarR = r();
            c0165k.f11887o = this;
            c0165k.f11888p = d0VarA;
            c0165k.f11889q = z5;
            c0165k.f11892t = 1;
            Object objD = tVarR.d(c0165k);
            if (objD != coroutine_suspended) {
                kVar = this;
                d0Var = d0VarA;
                objC = objD;
            }
            return coroutine_suspended;
        }
        if (i7 != 1) {
            if (i7 == 2) {
                kVar2 = (k) c0165k.f11887o;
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
            kVar2 = (k) c0165k.f11887o;
            ResultKt.throwOnFailure(objC);
            pair = (Pair) objC;
            d0Var2 = (d0) pair.component1();
            if (((Boolean) pair.component2()).booleanValue()) {
                kVar2.inMemoryCache.c(d0Var2);
            }
            return d0Var2;
        }
        z5 = c0165k.f11889q;
        d0Var = (d0) c0165k.f11888p;
        kVar = (k) c0165k.f11887o;
        ResultKt.throwOnFailure(objC);
        int iIntValue = ((Number) objC).intValue();
        boolean z6 = d0Var instanceof p003g5.f;
        int version = z6 ? d0Var.getVersion() : -1;
        if (z6 && iIntValue == version) {
            return d0Var;
        }
        if (z5) {
            p003g5.t tVarR2 = kVar.r();
            l lVar = new l(kVar, null);
            c0165k.f11887o = kVar;
            c0165k.f11888p = null;
            c0165k.f11892t = 2;
            objC = tVarR2.a(lVar, c0165k);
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
            p003g5.t tVarR3 = kVar.r();
            m mVar = new m(kVar, version, null);
            c0165k.f11887o = kVar;
            c0165k.f11888p = null;
            c0165k.f11892t = 3;
            objC = tVarR3.c(mVar, c0165k);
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
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[Catch: d -> 0x0063, TryCatch #1 {d -> 0x0063, blocks: (B:19:0x005e, B:54:0x0100, B:24:0x006c, B:51:0x00e3, B:32:0x0089, B:40:0x00a3, B:42:0x00a9, B:36:0x0092, B:48:0x00d1), top: B:76:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(boolean z5, Continuation<? super p003g5.f<T>> continuation) throws p003g5.d {
        n nVar;
        Ref.ObjectRef objectRef;
        p003g5.d dVar;
        k<T> kVar;
        boolean z6;
        Ref.ObjectRef objectRef2;
        Ref.IntRef intRef;
        p003g5.d dVar2;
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
            int i7 = nVar.f11909w;
            if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
                nVar.f11909w = i7 - androidx.customview.widget.a.INVALID_ID;
            } else {
                nVar = new n(this, continuation);
            }
        } else {
            nVar = new n(this, continuation);
        }
        Object objD2 = nVar.f11907u;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (nVar.f11909w) {
                case 0:
                    ResultKt.throwOnFailure(objD2);
                    if (z5) {
                        nVar.f11901o = this;
                        nVar.f11905s = z5;
                        nVar.f11909w = 1;
                        objD2 = x(nVar);
                        if (objD2 != coroutine_suspended) {
                            if (objD2 != null) {
                                iHashCode = objD2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            p003g5.t tVarR = this.r();
                            nVar.f11901o = this;
                            nVar.f11902p = objD2;
                            nVar.f11905s = z5;
                            nVar.f11906t = iHashCode;
                            nVar.f11909w = 2;
                            objD = tVarR.d(nVar);
                            if (objD != coroutine_suspended) {
                                kVar2 = this;
                                i6 = iHashCode;
                                obj = objD2;
                                objD2 = objD;
                                return new p003g5.f(obj, i6, ((Number) objD2).intValue());
                            }
                        }
                    } else {
                        p003g5.t tVarR2 = r();
                        nVar.f11901o = this;
                        nVar.f11905s = z5;
                        nVar.f11909w = 3;
                        objD2 = tVarR2.d(nVar);
                        if (objD2 != coroutine_suspended) {
                            int iIntValue = ((Number) objD2).intValue();
                            p003g5.t tVarR3 = this.r();
                            o oVar = new o(this, iIntValue, null);
                            nVar.f11901o = this;
                            nVar.f11905s = z5;
                            nVar.f11909w = 4;
                            objD2 = tVarR3.c(oVar, nVar);
                            if (objD2 == coroutine_suspended) {
                            }
                            return (p003g5.f) objD2;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    z5 = nVar.f11905s;
                    this = (k) nVar.f11901o;
                    ResultKt.throwOnFailure(objD2);
                    if (objD2 != null) {
                        iHashCode = objD2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    p003g5.t tVarR4 = this.r();
                    nVar.f11901o = this;
                    nVar.f11902p = objD2;
                    nVar.f11905s = z5;
                    nVar.f11906t = iHashCode;
                    nVar.f11909w = 2;
                    objD = tVarR4.d(nVar);
                    if (objD != coroutine_suspended) {
                        kVar2 = this;
                        i6 = iHashCode;
                        obj = objD2;
                        objD2 = objD;
                        return new p003g5.f(obj, i6, ((Number) objD2).intValue());
                    }
                    return coroutine_suspended;
                case 2:
                    i6 = nVar.f11906t;
                    z5 = nVar.f11905s;
                    obj = nVar.f11902p;
                    kVar2 = (k) nVar.f11901o;
                    try {
                        ResultKt.throwOnFailure(objD2);
                        return new p003g5.f(obj, i6, ((Number) objD2).intValue());
                    } catch (p003g5.d e6) {
                        e = e6;
                        this = kVar2;
                        objectRef = new Ref.ObjectRef();
                        p003g5.e<T> eVar = this.corruptionHandler;
                        nVar.f11901o = this;
                        nVar.f11902p = e;
                        nVar.f11903q = objectRef;
                        nVar.f11904r = objectRef;
                        nVar.f11905s = z5;
                        nVar.f11909w = 5;
                        Object objA = eVar.a(e, nVar);
                        if (objA != coroutine_suspended) {
                            dVar = e;
                            objD2 = objA;
                            kVar = this;
                            z6 = z5;
                            objectRef2 = objectRef;
                            objectRef2.element = objD2;
                            intRef = new Ref.IntRef();
                            try {
                                pVar = new p(objectRef, kVar, intRef, null);
                                nVar.f11901o = dVar;
                                nVar.f11902p = objectRef;
                                nVar.f11903q = intRef;
                                nVar.f11904r = null;
                                nVar.f11909w = 6;
                                if (kVar.q(z6, pVar, nVar) != coroutine_suspended) {
                                    intRef2 = intRef;
                                    objectRef3 = objectRef;
                                    Object obj2 = objectRef3.element;
                                    return new p003g5.f(obj2, obj2 != null ? obj2.hashCode() : 0, intRef2.element);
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
                    z5 = nVar.f11905s;
                    this = (k) nVar.f11901o;
                    ResultKt.throwOnFailure(objD2);
                    int iIntValue2 = ((Number) objD2).intValue();
                    p003g5.t tVarR5 = this.r();
                    o oVar2 = new o(this, iIntValue2, null);
                    nVar.f11901o = this;
                    nVar.f11905s = z5;
                    nVar.f11909w = 4;
                    objD2 = tVarR5.c(oVar2, nVar);
                    if (objD2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (p003g5.f) objD2;
                case 4:
                    boolean z7 = nVar.f11905s;
                    ResultKt.throwOnFailure(objD2);
                    return (p003g5.f) objD2;
                case 5:
                    z6 = nVar.f11905s;
                    objectRef2 = (Ref.ObjectRef) nVar.f11904r;
                    objectRef = (Ref.ObjectRef) nVar.f11903q;
                    dVar = (p003g5.d) nVar.f11902p;
                    kVar = (k) nVar.f11901o;
                    ResultKt.throwOnFailure(objD2);
                    objectRef2.element = objD2;
                    intRef = new Ref.IntRef();
                    pVar = new p(objectRef, kVar, intRef, null);
                    nVar.f11901o = dVar;
                    nVar.f11902p = objectRef;
                    nVar.f11903q = intRef;
                    nVar.f11904r = null;
                    nVar.f11909w = 6;
                    if (kVar.q(z6, pVar, nVar) != coroutine_suspended) {
                        intRef2 = intRef;
                        objectRef3 = objectRef;
                        Object obj3 = objectRef3.element;
                        return new p003g5.f(obj3, obj3 != null ? obj3.hashCode() : 0, intRef2.element);
                    }
                    return coroutine_suspended;
                case 6:
                    intRef2 = (Ref.IntRef) nVar.f11903q;
                    objectRef3 = (Ref.ObjectRef) nVar.f11902p;
                    dVar2 = (p003g5.d) nVar.f11901o;
                    try {
                        ResultKt.throwOnFailure(objD2);
                        Object obj4 = objectRef3.element;
                        return new p003g5.f(obj4, obj4 != null ? obj4.hashCode() : 0, intRef2.element);
                    } catch (Throwable th2) {
                        th = th2;
                        ExceptionsKt.addSuppressed(dVar2, th);
                        throw dVar2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (p003g5.d e7) {
            e = e7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(boolean z5, Continuation<? super d0<T>> continuation) {
        return kotlinx.coroutines.i.g(this.scope.getCoroutineContext(), new q(this, z5, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object B(T t5, boolean z5, @NotNull Continuation<? super Integer> continuation) {
        x xVar;
        Ref.IntRef intRef;
        if (continuation instanceof x) {
            xVar = (x) continuation;
            int i6 = xVar.f11944r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                xVar.f11944r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                xVar = new x(this, continuation);
            }
        } else {
            xVar = new x(this, continuation);
        }
        Object obj = xVar.f11942p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = xVar.f11944r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            f0<T> f0VarS = s();
            y yVar = new y(intRef2, this, t5, z5, null);
            xVar.f11941o = intRef2;
            xVar.f11944r = 1;
            if (f0VarS.b(yVar, xVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) xVar.f11941o;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxInt(intRef.element);
    }

    @Override // p003g5.i
    @Nullable
    public Object a(@NotNull Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        j0 j0Var = (j0) continuation.getContext().get(j0.Companion.C0160a.f11801a);
        if (j0Var != null) {
            j0Var.d(this);
        }
        return kotlinx.coroutines.i.g(new j0(j0Var, this), new t(this, function2, null), continuation);
    }

    @Override // p003g5.i
    @NotNull
    public zm0.i<T> getData() {
        return this.data;
    }

    @NotNull
    public final f0<T> s() {
        return (f0) this.storageConnectionDelegate.getValue();
    }
}
