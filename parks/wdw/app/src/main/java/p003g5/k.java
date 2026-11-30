package p003g5;

import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import wo0.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 i*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u00179Bp\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012?\b\u0002\u0010\u000e\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00060\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u0017\u001a\u00028\u000021\u0010\u0016\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\fH\u0082@¢\u0006\u0004\b!\u0010 J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\"\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b$\u0010%J\u001e\u0010\u0015\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0082@¢\u0006\u0004\b\u0015\u0010(J\u0010\u0010)\u001a\u00020\fH\u0082@¢\u0006\u0004\b)\u0010 J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\"\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b*\u0010%J\u0010\u0010+\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b+\u0010 JK\u0010.\u001a\u00028\u000021\u0010\u0016\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00062\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0004\b.\u0010/J\u001e\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000012\u0006\u00100\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b2\u0010%JI\u00106\u001a\u00028\u0001\"\u0004\b\u0001\u001032\u0006\u00100\u001a\u00020\u001a2\u001c\u00105\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r04H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00108R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010U\u001a\f0RR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\b]\u0010^R \u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR!\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000W8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bd\u0010e*\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lg5/k;", "T", "Lg5/i;", "Lg5/e0;", "storage", "", "Lkotlin/Function2;", "Lg5/s;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "Lg5/e;", "corruptionHandler", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lg5/e0;Ljava/util/List;Lg5/e;Lkotlinx/coroutines/p0;)V", "t", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newData", "", "updateCache", "", "B", "(Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "requireLock", "Lg5/d0;", "z", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg5/w$a;", "update", "(Lg5/w$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "w", "x", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "A", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasWriteFileLock", "Lg5/f;", "y", "R", "Lkotlin/Function1;", "block", "q", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg5/e0;", "b", "Lg5/e;", "c", "Lkotlinx/coroutines/p0;", "Lpo0/i;", "d", "Lpo0/i;", "getData", "()Lpo0/i;", "data", "Lwo0/a;", "e", "Lwo0/a;", "collectorMutex", "f", "I", "collectorCounter", "Lkotlinx/coroutines/f2;", "g", "Lkotlinx/coroutines/f2;", "collectorJob", "Lg5/l;", "h", "Lg5/l;", "inMemoryCache", "Lg5/k$b;", "i", "Lg5/k$b;", "readAndInit", "Lkotlin/Lazy;", "Lg5/f0;", "j", "Lkotlin/Lazy;", "storageConnectionDelegate", "Lg5/t;", "k", "r", "()Lg5/t;", "coordinator", "Lg5/b0;", "l", "Lg5/b0;", "writeActor", "s", "()Lg5/f0;", "getStorageConnection$datastore_core_release$delegate", "(Lg5/k;)Ljava/lang/Object;", "storageConnection", "m", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    private final po0.i<T> data;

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
        final /* synthetic */ k<T> f11578d;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", i = {0, 1}, l = {430, 434}, m = "doRun", n = {"this", "this"}, s = {"L$0", "L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f11579o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f11580p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ k<T>.b f11581q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f11582r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k<T>.b bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f11581q = bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f11580p = obj;
                this.f11582r |= androidx.customview.widget.a.INVALID_ID;
                return this.f11581q.b(this);
            }
        }

        /* JADX INFO: renamed from: g5.k$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lg5/f;", "<anonymous>", "()Lg5/f;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {437, 458, 546, 468}, m = "invokeSuspend", n = {"updateLock", "initializationComplete", "currentData", "updateLock", "initializationComplete", "currentData", "api", "initializationComplete", "currentData", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
        @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n1855#2,2:539\n120#3,10:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n*L\n458#1:539,2\n461#1:541,10\n*E\n"})
        static final class C0161b extends SuspendLambda implements Function1<Continuation<? super p003g5.f<T>>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f11583o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            Object f11584p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            Object f11585q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f11586r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f11587s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f11588t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f11589u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ k<T> f11590v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ k<T>.b f11591w;

            /* JADX INFO: renamed from: g5.k$b$b$a */
            @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JC\u0010\t\u001a\u00028\u000021\u0010\b\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"g5/k$b$b$a", "Lg5/s;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n*L\n441#1:539,10\n*E\n"})
            public static final class a implements p003g5.s<T> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ wo0.a f11592a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Ref.BooleanRef f11593b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Ref.ObjectRef<T> f11594c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ k<T> f11595d;

                /* JADX INFO: renamed from: g5.k$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", i = {0, 0, 1, 2, 2}, l = {544, 447, 449}, m = "updateData", n = {"transform", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "newData"}, s = {"L$0", "L$1", "L$0", "L$0", "L$2"})
                static final class C0162a extends ContinuationImpl {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    Object f11596o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    Object f11597p;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    Object f11598q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    Object f11599r;

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    Object f11600s;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    /* synthetic */ Object f11601t;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    int f11603v;

                    C0162a(Continuation continuation) {
                        super(continuation);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f11601t = obj;
                        this.f11603v |= androidx.customview.widget.a.INVALID_ID;
                        return a.this.a(null, this);
                    }
                }

                a(wo0.a aVar, Ref.BooleanRef booleanRef, Ref.ObjectRef<T> objectRef, k<T> kVar) {
                    this.f11592a = aVar;
                    this.f11593b = booleanRef;
                    this.f11594c = objectRef;
                    this.f11595d = kVar;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0052, B:35:0x00b0, B:37:0x00b8), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
                /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p003g5.s
                @Nullable
                public Object a(@NotNull Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
                    Continuation<? super Integer> c0162a;
                    wo0.a aVar;
                    Ref.BooleanRef booleanRef;
                    Ref.ObjectRef<T> objectRef;
                    k kVar;
                    k kVar2;
                    wo0.a aVar2;
                    wo0.a aVar3;
                    Ref.ObjectRef<T> objectRef2;
                    k kVar3;
                    Object obj;
                    if (continuation instanceof C0162a) {
                        c0162a = (C0162a) continuation;
                        int i6 = c0162a.f11603v;
                        if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                            c0162a.f11603v = i6 - androidx.customview.widget.a.INVALID_ID;
                        } else {
                            c0162a = new C0162a(continuation);
                        }
                    } else {
                        c0162a = new C0162a(continuation);
                    }
                    Object obj2 = c0162a.f11601t;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i7 = c0162a.f11603v;
                    try {
                        if (i7 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            aVar = this.f11592a;
                            booleanRef = this.f11593b;
                            objectRef = this.f11594c;
                            kVar = (k<T>) this.f11595d;
                            c0162a.f11596o = function2;
                            c0162a.f11597p = aVar;
                            c0162a.f11598q = booleanRef;
                            c0162a.f11599r = objectRef;
                            c0162a.f11600s = kVar;
                            c0162a.f11603v = 1;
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
                                obj = c0162a.f11598q;
                                objectRef2 = (Ref.ObjectRef) c0162a.f11597p;
                                aVar2 = (wo0.a) c0162a.f11596o;
                                try {
                                    ResultKt.throwOnFailure(obj2);
                                    objectRef2.element = obj;
                                    Object obj3 = objectRef2.element;
                                    aVar2.E((Object) null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    aVar2.E((Object) null);
                                    throw th;
                                }
                            }
                            k kVar4 = (k) c0162a.f11598q;
                            objectRef2 = (Ref.ObjectRef) c0162a.f11597p;
                            aVar3 = (wo0.a) c0162a.f11596o;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                kVar3 = kVar4;
                                if (!Intrinsics.areEqual(obj2, objectRef2.element)) {
                                    c0162a.f11596o = aVar3;
                                    c0162a.f11597p = objectRef2;
                                    c0162a.f11598q = obj2;
                                    c0162a.f11603v = 3;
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
                                aVar2.E((Object) null);
                                return obj4;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar2 = aVar3;
                                aVar2.E((Object) null);
                                throw th;
                            }
                        }
                        k kVar5 = (k<T>) ((k) c0162a.f11600s);
                        Ref.ObjectRef<T> objectRef3 = (Ref.ObjectRef) c0162a.f11599r;
                        booleanRef = (Ref.BooleanRef) c0162a.f11598q;
                        wo0.a aVar4 = (wo0.a) c0162a.f11597p;
                        Function2<? super T, ? super Continuation<? super T>, ? extends Object> function3 = (Function2) c0162a.f11596o;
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
                        c0162a.f11596o = aVar;
                        c0162a.f11597p = objectRef;
                        c0162a.f11598q = kVar2;
                        c0162a.f11599r = null;
                        c0162a.f11600s = null;
                        c0162a.f11603v = 2;
                        Object objInvoke = function2.invoke(obj5, c0162a);
                        if (objInvoke != coroutine_suspended) {
                            aVar3 = aVar;
                            obj2 = objInvoke;
                            objectRef2 = objectRef;
                            kVar3 = kVar2;
                            if (!Intrinsics.areEqual(obj2, objectRef2.element)) {
                                c0162a.f11596o = aVar3;
                                c0162a.f11597p = objectRef2;
                                c0162a.f11598q = obj2;
                                c0162a.f11603v = 3;
                                if (kVar3.B(obj2, false, c0162a) != coroutine_suspended) {
                                    obj = obj2;
                                    aVar2 = aVar3;
                                    objectRef2.element = obj;
                                }
                            } else {
                                aVar2 = aVar3;
                            }
                            Object obj6 = objectRef2.element;
                            aVar2.E((Object) null);
                            return obj6;
                        }
                        kVar2 = kVar;
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar;
                        aVar2.E((Object) null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0161b(k<T> kVar, k<T>.b bVar, Continuation<? super C0161b> continuation) {
                super(1, continuation);
                this.f11590v = kVar;
                this.f11591w = bVar;
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new C0161b(this.f11590v, this.f11591w, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:39:0x010f  */
            /* JADX WARN: Code duplicated, block: B:48:0x010e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00ab->B:50:?, LOOP_END, SYNTHETIC] */
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws p003g5.d {
                wo0.a aVarB;
                Ref.BooleanRef booleanRef;
                Ref.ObjectRef objectRef;
                Ref.ObjectRef objectRef2;
                Ref.BooleanRef booleanRef2;
                wo0.a aVar;
                Iterator<T> it;
                wo0.a aVar2;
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
                int i7 = this.f11589u;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVarB = wo0.g.b(false, 1, (Object) null);
                    booleanRef = new Ref.BooleanRef();
                    objectRef = new Ref.ObjectRef();
                    k<T> kVar = this.f11590v;
                    this.f11583o = aVarB;
                    this.f11584p = booleanRef;
                    this.f11585q = objectRef;
                    this.f11586r = objectRef;
                    this.f11589u = 1;
                    obj = kVar.y(true, this);
                    if (obj != coroutine_suspended) {
                        objectRef2 = objectRef;
                    }
                    return coroutine_suspended;
                }
                if (i7 == 1) {
                    objectRef = (Ref.ObjectRef) this.f11586r;
                    objectRef2 = (Ref.ObjectRef) this.f11585q;
                    booleanRef = (Ref.BooleanRef) this.f11584p;
                    aVarB = (wo0.a) this.f11583o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i7 == 2) {
                        it = (Iterator) this.f11587s;
                        aVar3 = (a) this.f11586r;
                        objectRef3 = (Ref.ObjectRef) this.f11585q;
                        booleanRef3 = (Ref.BooleanRef) this.f11584p;
                        aVar2 = (wo0.a) this.f11583o;
                        ResultKt.throwOnFailure(obj);
                        while (it.hasNext()) {
                            function2 = (Function2) it.next();
                            this.f11583o = aVar2;
                            this.f11584p = booleanRef3;
                            this.f11585q = objectRef3;
                            this.f11586r = aVar3;
                            this.f11587s = it;
                            this.f11589u = 2;
                            if (function2.invoke(aVar3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objectRef2 = objectRef3;
                        booleanRef2 = booleanRef3;
                        aVar = aVar2;
                        ((b) this.f11591w).initTasks = null;
                        this.f11583o = booleanRef2;
                        this.f11584p = objectRef2;
                        this.f11585q = aVar;
                        this.f11586r = null;
                        this.f11587s = null;
                        this.f11589u = 3;
                        if (aVar.q((Object) null, this) != coroutine_suspended) {
                            objectRef4 = objectRef2;
                            booleanRef2.element = true;
                            Unit unit = Unit.INSTANCE;
                            aVar.E((Object) null);
                            obj2 = objectRef4.element;
                            if (obj2 != null) {
                            }
                            p003g5.t tVarR = this.f11590v.r();
                            this.f11583o = obj2;
                            this.f11584p = null;
                            this.f11585q = null;
                            this.f11588t = iHashCode;
                            this.f11589u = 4;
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
                        aVar = (wo0.a) this.f11585q;
                        objectRef4 = (Ref.ObjectRef) this.f11584p;
                        booleanRef2 = (Ref.BooleanRef) this.f11583o;
                        ResultKt.throwOnFailure(obj);
                        try {
                            booleanRef2.element = true;
                            Unit unit2 = Unit.INSTANCE;
                            aVar.E((Object) null);
                            obj2 = objectRef4.element;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            p003g5.t tVarR2 = this.f11590v.r();
                            this.f11583o = obj2;
                            this.f11584p = null;
                            this.f11585q = null;
                            this.f11588t = iHashCode;
                            this.f11589u = 4;
                            objD = tVarR2.d(this);
                            if (objD != coroutine_suspended) {
                                obj = objD;
                                obj3 = obj2;
                                i6 = iHashCode;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th) {
                            aVar.E((Object) null);
                            throw th;
                        }
                    }
                    if (i7 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i6 = this.f11588t;
                    obj3 = this.f11583o;
                    ResultKt.throwOnFailure(obj);
                }
                return new p003g5.f(obj3, i6, ((Number) obj).intValue());
                objectRef.element = ((p003g5.f) obj).c();
                a aVar4 = new a(aVarB, booleanRef, objectRef2, this.f11590v);
                List list = ((b) this.f11591w).initTasks;
                if (list != null) {
                    it = list.iterator();
                    aVar2 = aVarB;
                    booleanRef3 = booleanRef;
                    objectRef3 = objectRef2;
                    aVar3 = aVar4;
                    while (it.hasNext()) {
                        function2 = (Function2) it.next();
                        this.f11583o = aVar2;
                        this.f11584p = booleanRef3;
                        this.f11585q = objectRef3;
                        this.f11586r = aVar3;
                        this.f11587s = it;
                        this.f11589u = 2;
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
                ((b) this.f11591w).initTasks = null;
                this.f11583o = booleanRef2;
                this.f11584p = objectRef2;
                this.f11585q = aVar;
                this.f11586r = null;
                this.f11587s = null;
                this.f11589u = 3;
                if (aVar.q((Object) null, this) != coroutine_suspended) {
                    objectRef4 = objectRef2;
                    booleanRef2.element = true;
                    Unit unit3 = Unit.INSTANCE;
                    aVar.E((Object) null);
                    obj2 = objectRef4.element;
                    if (obj2 != null) {
                    }
                    p003g5.t tVarR3 = this.f11590v.r();
                    this.f11583o = obj2;
                    this.f11584p = null;
                    this.f11585q = null;
                    this.f11588t = iHashCode;
                    this.f11589u = 4;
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
            this.f11578d = kVar;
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
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws kotlin.NoWhenBranchMatchedException, p003g5.d {
            /*
                r6 = this;
                boolean r0 = r7 instanceof g5.k.b.a
                if (r0 == 0) goto L13
                r0 = r7
                g5.k$b$a r0 = (g5.k.b.a) r0
                int r1 = r0.f11582r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f11582r = r1
                goto L18
            L13:
                g5.k$b$a r0 = new g5.k$b$a
                r0.<init>(r6, r7)
            L18:
                java.lang.Object r7 = r0.f11580p
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.f11582r
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r6 = r0.f11579o
                g5.k$b r6 = (g5.k.b) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6a
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                java.lang.Object r6 = r0.f11579o
                g5.k$b r6 = (g5.k.b) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7b
            L40:
                kotlin.ResultKt.throwOnFailure(r7)
                java.util.List<? extends kotlin.jvm.functions.Function2<? super g5.s<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>> r7 = r6.initTasks
                if (r7 == 0) goto L6d
                kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L51
                goto L6d
            L51:
                g5.k<T> r7 = r6.f11578d
                g5.t r7 = p003g5.k.c(r7)
                g5.k$b$b r2 = new g5.k$b$b
                g5.k<T> r4 = r6.f11578d
                r5 = 0
                r2.<init>(r4, r6, r5)
                r0.f11579o = r6
                r0.f11582r = r3
                java.lang.Object r7 = r7.a(r2, r0)
                if (r7 != r1) goto L6a
                goto L7a
            L6a:
                g5.f r7 = (p003g5.f) r7
                goto L7d
            L6d:
                g5.k<T> r7 = r6.f11578d
                r0.f11579o = r6
                r0.f11582r = r4
                r2 = 0
                java.lang.Object r7 = p003g5.k.n(r7, r2, r0)
                if (r7 != r1) goto L7b
            L7a:
                return r1
            L7b:
                g5.f r7 = (p003g5.f) r7
            L7d:
                g5.k<T> r6 = r6.f11578d
                g5.l r6 = p003g5.k.d(r6)
                r6.c(r7)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: g5.k.b.b(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lg5/t;", "f", "()Lg5/t;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function0<p003g5.t> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f11604l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k<T> kVar) {
            super(0);
            this.f11604l = kVar;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final p003g5.t invoke() {
            return this.f11604l.s().c();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lpo0/j;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {72, 74, 100}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "startState"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,538:1\n53#2:539\n55#2:543\n50#3:540\n55#3:542\n107#4:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n108#1:539\n108#1:543\n108#1:540\n108#1:542\n108#1:541\n*E\n"})
    static final class d extends SuspendLambda implements Function2<po0.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11605o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11606p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f11607q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11608r;

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lpo0/j;", "Lg5/d0;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<po0.j<? super d0<T>>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11609o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k<T> f11610p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k<T> kVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11610p = kVar;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f11610p, continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f11609o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f11610p;
                    this.f11609o = 1;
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
            public final Object invoke(@NotNull po0.j<? super d0<T>> jVar, @Nullable Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lg5/d0;", "it", "", "<anonymous>", "(Lg5/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<d0<T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11611o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f11612p;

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
                bVar.f11612p = obj;
                return bVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11611o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!(((d0) this.f11612p) instanceof p003g5.r));
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lg5/d0;", "it", "", "<anonymous>", "(Lg5/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<d0<T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11613o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f11614p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ d0<T> f11615q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(d0<T> d0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f11615q = d0Var;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull d0<T> d0Var, @Nullable Continuation<? super Boolean> continuation) {
                return create(d0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(this.f11615q, continuation);
                cVar.f11614p = obj;
                return cVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11613o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                d0 d0Var = (d0) this.f11614p;
                return Boxing.boxBoolean((d0Var instanceof p003g5.f) && d0Var.getVersion() <= this.f11615q.getVersion());
            }
        }

        /* JADX INFO: renamed from: g5.k$d$d, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lpo0/j;", "", "it", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
        static final class C0163d extends SuspendLambda implements Function3<po0.j<? super T>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11616o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k<T> f11617p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0163d(k<T> kVar, Continuation<? super C0163d> continuation) {
                super(3, continuation);
                this.f11617p = kVar;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull po0.j<? super T> jVar, @Nullable Throwable th, @Nullable Continuation<? super Unit> continuation) {
                return new C0163d(this.f11617p, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f11616o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f11617p;
                    this.f11616o = 1;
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

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
        public static final class e implements po0.i<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ po0.i f11618a;

            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n1#1,222:1\n54#2:223\n109#3,5:224\n*E\n"})
            public static final class a<T> implements po0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ po0.j f11619a;

                /* JADX INFO: renamed from: g5.k$d$e$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                public static final class C0164a extends ContinuationImpl {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    /* synthetic */ Object f11620o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    int f11621p;

                    public C0164a(Continuation continuation) {
                        super(continuation);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f11620o = obj;
                        this.f11621p |= androidx.customview.widget.a.INVALID_ID;
                        return a.this.emit(null, this);
                    }
                }

                public a(po0.j jVar) {
                    this.f11619a = jVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                    C0164a c0164a;
                    if (continuation instanceof C0164a) {
                        c0164a = (C0164a) continuation;
                        int i6 = c0164a.f11621p;
                        if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                            c0164a.f11621p = i6 - androidx.customview.widget.a.INVALID_ID;
                        } else {
                            c0164a = new C0164a(continuation);
                        }
                    } else {
                        c0164a = new C0164a(continuation);
                    }
                    Object obj2 = c0164a.f11620o;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i7 = c0164a.f11621p;
                    if (i7 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        po0.j jVar = this.f11619a;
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
                        c0164a.f11621p = 1;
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

            public e(po0.i iVar) {
                this.f11618a = iVar;
            }

            @Nullable
            public Object collect(@NotNull po0.j jVar, @NotNull Continuation continuation) {
                Object objCollect = this.f11618a.collect(new a(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k<T> kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f11608r = kVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f11608r, continuation);
            dVar.f11607q = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (po0.k.x(r1, r9, r8) == r0) goto L33;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: g5.k.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull po0.j<? super T> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "decrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11623o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11624p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11625q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11626r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11627s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(k<T> kVar, Continuation<? super e> continuation) {
            super(continuation);
            this.f11626r = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11625q = obj;
            this.f11627s |= androidx.customview.widget.a.INVALID_ID;
            return this.f11626r.p(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
    static final class f<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11628o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f11629p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f11629p = function1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new f(this.f11629p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11628o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super R>, Object> function1 = this.f11629p;
            this.f11628o = 1;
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
        Object f11630o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11631p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f11632q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f11633r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<T> f11634s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11635t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(k<T> kVar, Continuation<? super g> continuation) {
            super(continuation);
            this.f11634s = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11633r = obj;
            this.f11635t |= androidx.customview.widget.a.INVALID_ID;
            return this.f11634s.t(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "incrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11636o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11637p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11638q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11639r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11640s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(k<T> kVar, Continuation<? super h> continuation) {
            super(continuation);
            this.f11639r = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11638q = obj;
            this.f11640s |= androidx.customview.widget.a.INVALID_ID;
            return this.f11639r.u(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", i = {}, l = {134, 135}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11641o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k<T> f11642p;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements po0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k<T> f11643a;

            a(k<T> kVar) {
                this.f11643a = kVar;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull Unit unit, @NotNull Continuation<? super Unit> continuation) {
                Object objW;
                return ((((k) this.f11643a).inMemoryCache.a() instanceof p003g5.r) || (objW = this.f11643a.w(true, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objW;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(k<T> kVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f11642p = kVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new i(this.f11642p, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f11641o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L4e
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                g5.k<T> r5 = r4.f11642p
                g5.k$b r5 = p003g5.k.e(r5)
                r4.f11641o = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L30
                goto L4d
            L30:
                g5.k<T> r5 = r4.f11642p
                g5.t r5 = p003g5.k.c(r5)
                po0.i r5 = r5.b()
                po0.i r5 = po0.k.q(r5)
                g5.k$i$a r1 = new g5.k$i$a
                g5.k<T> r3 = r4.f11642p
                r1.<init>(r3)
                r4.f11641o = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: g5.k.i.invokeSuspend(java.lang.Object):java.lang.Object");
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
        Object f11644o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11645p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11646q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11647r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11648s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(k<T> kVar, Continuation<? super j> continuation) {
            super(continuation);
            this.f11647r = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11646q = obj;
            this.f11648s |= androidx.customview.widget.a.INVALID_ID;
            return this.f11647r.v(this);
        }
    }

    /* JADX INFO: renamed from: g5.k$k, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 2}, l = {287, 296, 304}, m = "readDataAndUpdateCache", n = {"this", "currentState", "requireLock", "this", "this"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$0"})
    static final class C0165k extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11649o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11650p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f11651q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f11652r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<T> f11653s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11654t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0165k(k<T> kVar, Continuation<? super C0165k> continuation) {
            super(continuation);
            this.f11653s = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11652r = obj;
            this.f11654t |= androidx.customview.widget.a.INVALID_ID;
            return this.f11653s.w(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/Pair;", "Lg5/d0;", "", "<anonymous>", "()Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", i = {}, l = {298, 300}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function1<Continuation<? super Pair<? extends d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11655o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11656p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11657q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(k<T> kVar, Continuation<? super l> continuation) {
            super(1, continuation);
            this.f11657q = kVar;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new l(this.f11657q, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th;
            d0 xVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11656p;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    k<T> kVar = this.f11657q;
                    this.f11656p = 1;
                    obj = kVar.y(true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f11655o;
                        ResultKt.throwOnFailure(obj);
                        xVar = new p003g5.x(th, ((Number) obj).intValue());
                        return TuplesKt.to(xVar, Boxing.boxBoolean(true));
                    }
                    ResultKt.throwOnFailure(obj);
                }
                xVar = (d0) obj;
            } catch (Throwable th2) {
                p003g5.t tVarR = this.f11657q.r();
                this.f11655o = th2;
                this.f11656p = 2;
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
        Object f11658o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11659p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ boolean f11660q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11661r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f11662s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(k<T> kVar, int i6, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f11661r = kVar;
            this.f11662s = i6;
        }

        @Nullable
        public final Object a(boolean z5, @Nullable Continuation<? super Pair<? extends d0<T>, Boolean>> continuation) {
            return create(Boolean.valueOf(z5), continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            m mVar = new m(this.f11661r, this.f11662s, continuation);
            mVar.f11660q = ((Boolean) obj).booleanValue();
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
            ?? r8 = this.f11659p;
            try {
                if (r8 == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z6 = this.f11660q;
                    k<T> kVar = this.f11661r;
                    this.f11660q = z6;
                    this.f11659p = 1;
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
                        z5 = this.f11660q;
                        th = (Throwable) this.f11658o;
                        ResultKt.throwOnFailure(obj);
                        iIntValue = ((Number) obj).intValue();
                        r7 = z5;
                        xVar = new p003g5.x(th, iIntValue);
                        r6 = r7;
                        return TuplesKt.to(xVar, Boxing.boxBoolean((boolean) r6));
                    }
                    boolean z7 = this.f11660q;
                    ResultKt.throwOnFailure(obj);
                    r8 = z7;
                }
                xVar = (d0) obj;
                r6 = r8;
            } catch (Throwable th2) {
                if (r8 != 0) {
                    p003g5.t tVarR = this.f11661r.r();
                    this.f11658o = th2;
                    this.f11660q = r8;
                    this.f11659p = 2;
                    Object objD = tVarR.d(this);
                    if (objD != coroutine_suspended) {
                        obj = objD;
                        th = th2;
                        z5 = r8 == true ? 1 : 0;
                    }
                    return coroutine_suspended;
                }
                iIntValue = this.f11662s;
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
        Object f11663o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11664p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f11665q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f11666r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f11667s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11668t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f11669u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ k<T> f11670v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f11671w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(k<T> kVar, Continuation<? super n> continuation) {
            super(continuation);
            this.f11670v = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11669u = obj;
            this.f11671w |= androidx.customview.widget.a.INVALID_ID;
            return this.f11670v.y(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "locked", "Lg5/f;", "<anonymous>", "(Z)Lg5/f;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", i = {0, 1}, l = {370, 371}, m = "invokeSuspend", n = {"locked", "data"}, s = {"Z$0", "L$0"})
    static final class o extends SuspendLambda implements Function2<Boolean, Continuation<? super p003g5.f<T>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11672o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11673p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ boolean f11674q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11675r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f11676s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(k<T> kVar, int i6, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f11675r = kVar;
            this.f11676s = i6;
        }

        @Nullable
        public final Object a(boolean z5, @Nullable Continuation<? super p003g5.f<T>> continuation) {
            return create(Boolean.valueOf(z5), continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            o oVar = new o(this.f11675r, this.f11676s, continuation);
            oVar.f11674q = ((Boolean) obj).booleanValue();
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
            int i6 = this.f11673p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z5 = this.f11674q;
                k<T> kVar = this.f11675r;
                this.f11674q = z5;
                this.f11673p = 1;
                obj = kVar.x(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                z5 = this.f11674q;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f11672o;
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
                p003g5.t tVarR = this.f11675r.r();
                this.f11672o = obj;
                this.f11673p = 2;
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
            iIntValue = this.f11676s;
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
        Object f11677o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11678p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<T> f11679q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<T> f11680r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f11681s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Ref.ObjectRef<T> objectRef, k<T> kVar, Ref.IntRef intRef, Continuation<? super p> continuation) {
            super(1, continuation);
            this.f11679q = objectRef;
            this.f11680r = kVar;
            this.f11681s = intRef;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new p(this.f11679q, this.f11680r, this.f11681s, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Ref.IntRef intRef;
            Ref.ObjectRef<T> objectRef;
            Ref.IntRef intRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11678p;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    objectRef = this.f11679q;
                    k<T> kVar = this.f11680r;
                    this.f11677o = objectRef;
                    this.f11678p = 1;
                    obj = kVar.x(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    objectRef = (Ref.ObjectRef) this.f11677o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        intRef = (Ref.IntRef) this.f11677o;
                        ResultKt.throwOnFailure(obj);
                        intRef.element = ((Number) obj).intValue();
                        return Unit.INSTANCE;
                    }
                    intRef2 = (Ref.IntRef) this.f11677o;
                    ResultKt.throwOnFailure(obj);
                }
                intRef2.element = ((Number) obj).intValue();
                return Unit.INSTANCE;
                objectRef.element = obj;
                intRef2 = this.f11681s;
                p003g5.t tVarR = this.f11680r.r();
                this.f11677o = intRef2;
                this.f11678p = 2;
                obj = tVarR.d(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef2.element = ((Number) obj).intValue();
            } catch (p003g5.d unused) {
                Ref.IntRef intRef3 = this.f11681s;
                k<T> kVar2 = this.f11680r;
                Object obj2 = this.f11679q.element;
                this.f11677o = intRef3;
                this.f11678p = 3;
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
        int f11682o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k<T> f11683p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f11684q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(k<T> kVar, boolean z5, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f11683p = kVar;
            this.f11684q = z5;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new q(this.f11683p, this.f11684q, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r5 == r0) goto L20;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) throws kotlin.NoWhenBranchMatchedException {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f11682o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L52
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L55
                goto L45
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                g5.k<T> r5 = r4.f11683p
                g5.l r5 = p003g5.k.d(r5)
                g5.d0 r5 = r5.a()
                boolean r5 = r5 instanceof p003g5.r
                if (r5 == 0) goto L3a
                g5.k<T> r4 = r4.f11683p
                g5.l r4 = p003g5.k.d(r4)
                g5.d0 r4 = r4.a()
                return r4
            L3a:
                g5.k<T> r5 = r4.f11683p     // Catch: java.lang.Throwable -> L55
                r4.f11682o = r3     // Catch: java.lang.Throwable -> L55
                java.lang.Object r5 = p003g5.k.k(r5, r4)     // Catch: java.lang.Throwable -> L55
                if (r5 != r0) goto L45
                goto L51
            L45:
                g5.k<T> r5 = r4.f11683p
                boolean r1 = r4.f11684q
                r4.f11682o = r2
                java.lang.Object r5 = p003g5.k.l(r5, r1, r4)
                if (r5 != r0) goto L52
            L51:
                return r0
            L52:
                g5.d0 r5 = (p003g5.d0) r5
                return r5
            L55:
                r4 = move-exception
                g5.x r5 = new g5.x
                r0 = -1
                r5.<init>(r4, r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: g5.k.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super d0<T>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lg5/f0;", "f", "()Lg5/f0;"}, k = 3, mv = {1, 8, 0})
    static final class r extends Lambda implements Function0<f0<T>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<T> f11685l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(k<T> kVar) {
            super(0);
            this.f11685l = kVar;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final f0<T> invoke() {
            return ((k) this.f11685l).storage.a();
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", i = {1, 2}, l = {330, 331, 337}, m = "invokeSuspend", n = {"curData", "newData"}, s = {"L$0", "L$0"})
    static final class s extends SuspendLambda implements Function1<Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11686o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11687p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11688q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f11689r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f11690s;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", i = {}, l = {331}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f11691o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ Function2<T, Continuation<? super T>, Object> f11692p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p003g5.f<T> f11693q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, p003g5.f<T> fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11692p = function2;
                this.f11693q = fVar;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f11692p, this.f11693q, continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f11691o;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Function2<T, Continuation<? super T>, Object> function2 = this.f11692p;
                T tC = this.f11693q.c();
                this.f11691o = 1;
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
            this.f11688q = kVar;
            this.f11689r = coroutineContext;
            this.f11690s = function2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new s(this.f11688q, this.f11689r, this.f11690s, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws p003g5.d {
            p003g5.f fVar;
            k<T> kVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11687p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                k<T> kVar2 = this.f11688q;
                this.f11687p = 1;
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
                    Object obj2 = this.f11686o;
                    ResultKt.throwOnFailure(obj);
                    return obj2;
                }
                fVar = (p003g5.f) this.f11686o;
                ResultKt.throwOnFailure(obj);
            }
            fVar.b();
            if (!Intrinsics.areEqual(fVar.c(), obj)) {
                kVar = this.f11688q;
                this.f11686o = obj;
                this.f11687p = 3;
                if (kVar.B((T) obj, true, (Continuation<? super Integer>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
            fVar = (p003g5.f) obj;
            CoroutineContext coroutineContext = this.f11689r;
            a aVar = new a(this.f11690s, fVar, null);
            this.f11686o = fVar;
            this.f11687p = 2;
            obj = kotlinx.coroutines.i.g(coroutineContext, aVar, this);
            if (obj != coroutine_suspended) {
                fVar.b();
                if (!Intrinsics.areEqual(fVar.c(), obj)) {
                    kVar = this.f11688q;
                    this.f11686o = obj;
                    this.f11687p = 3;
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
        int f11694o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f11695p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11696q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f11697r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        t(k<T> kVar, Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f11696q = kVar;
            this.f11697r = function2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            t tVar = new t(this.f11696q, this.f11697r, continuation);
            tVar.f11695p = obj;
            return tVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11694o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            p0 p0Var = (p0) this.f11695p;
            kotlinx.coroutines.x xVarC = z.c((f2) null, 1, (Object) null);
            ((k) this.f11696q).writeActor.e(new g5.w.a(this.f11697r, xVarC, ((k) this.f11696q).inMemoryCache.a(), p0Var.getCoroutineContext()));
            this.f11694o = 1;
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
        final /* synthetic */ k<T> f11698l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(k<T> kVar) {
            super(1);
            this.f11698l = kVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(@Nullable Throwable th) throws NoWhenBranchMatchedException {
            if (th != null) {
                ((k) this.f11698l).inMemoryCache.c(new p003g5.r(th));
            }
            if (((k) this.f11698l).storageConnectionDelegate.isInitialized()) {
                this.f11698l.s().close();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lg5/w$a;", NotificationCompat.CATEGORY_MESSAGE, "", "ex", "", "a", "(Lg5/w$a;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class v extends Lambda implements Function2<g5.w.a<T>, Throwable, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final v f11699l = new v();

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
        int f11700o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f11701p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11702q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(k<T> kVar, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f11702q = kVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull g5.w.a<T> aVar, @Nullable Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            w wVar = new w(this.f11702q, continuation);
            wVar.f11701p = obj;
            return wVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11700o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                g5.w.a aVar = (g5.w.a) this.f11701p;
                k<T> kVar = this.f11702q;
                this.f11700o = 1;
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
        Object f11703o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f11704p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f11705q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f11706r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(k<T> kVar, Continuation<? super x> continuation) {
            super(continuation);
            this.f11705q = kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11704p = obj;
            this.f11706r |= androidx.customview.widget.a.INVALID_ID;
            return this.f11705q.B(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lg5/k0;", "", "<anonymous>", "(Lg5/k0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", i = {0}, l = {352, 353}, m = "invokeSuspend", n = {"$this$writeScope"}, s = {"L$0"})
    static final class y extends SuspendLambda implements Function2<k0<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11707o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11708p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f11709q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f11710r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<T> f11711s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ T f11712t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f11713u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(Ref.IntRef intRef, k<T> kVar, T t5, boolean z5, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f11710r = intRef;
            this.f11711s = kVar;
            this.f11712t = t5;
            this.f11713u = z5;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull k0<T> k0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(k0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            y yVar = new y(this.f11710r, this.f11711s, this.f11712t, this.f11713u, continuation);
            yVar.f11709q = obj;
            return yVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.a(r7, r6) == r0) goto L16;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) throws kotlin.NoWhenBranchMatchedException {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.f11708p
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.f11707o
                kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
                java.lang.Object r3 = r6.f11709q
                g5.k0 r3 = (p003g5.k0) r3
                kotlin.ResultKt.throwOnFailure(r7)
                goto L45
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.f11709q
                g5.k0 r7 = (p003g5.k0) r7
                kotlin.jvm.internal.Ref$IntRef r1 = r6.f11710r
                g5.k<T> r4 = r6.f11711s
                g5.t r4 = p003g5.k.c(r4)
                r6.f11709q = r7
                r6.f11707o = r1
                r6.f11708p = r3
                java.lang.Object r3 = r4.e(r6)
                if (r3 != r0) goto L42
                goto L5c
            L42:
                r5 = r3
                r3 = r7
                r7 = r5
            L45:
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r1.element = r7
                T r7 = r6.f11712t
                r1 = 0
                r6.f11709q = r1
                r6.f11707o = r1
                r6.f11708p = r2
                java.lang.Object r7 = r3.a(r7, r6)
                if (r7 != r0) goto L5d
            L5c:
                return r0
            L5d:
                boolean r7 = r6.f11713u
                if (r7 == 0) goto L7d
                g5.k<T> r7 = r6.f11711s
                g5.l r7 = p003g5.k.d(r7)
                g5.f r0 = new g5.f
                T r1 = r6.f11712t
                if (r1 == 0) goto L72
                int r2 = r1.hashCode()
                goto L73
            L72:
                r2 = 0
            L73:
                kotlin.jvm.internal.Ref$IntRef r6 = r6.f11710r
                int r6 = r6.element
                r0.<init>(r1, r2, r6)
                r7.c(r0)
            L7d:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: g5.k.y.invokeSuspend(java.lang.Object):java.lang.Object");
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
        this.data = po0.k.K(new d(this, null));
        this.collectorMutex = wo0.g.b(false, 1, (Object) null);
        this.inMemoryCache = new p003g5.l<>();
        this.readAndInit = new b(this, list);
        this.storageConnectionDelegate = LazyKt.lazy(new r(this));
        this.coordinator = LazyKt.lazy(new c(this));
        this.writeActor = new b0<>(p0Var, new u(this), v.f11699l, new w(this, null));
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
            int i6 = eVar.f11627s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f11627s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object obj = eVar.f11625q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f11627s;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.collectorMutex;
            eVar.f11623o = this;
            eVar.f11624p = aVar;
            eVar.f11627s = 1;
            if (aVar.q((Object) null, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) eVar.f11624p;
            k<T> kVar = (k) eVar.f11623o;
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
            aVar.E((Object) null);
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(g5.w.a<T> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p003g5.k.t(g5.w$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(Continuation<? super Unit> continuation) {
        h hVar;
        a aVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i6 = hVar.f11640s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f11640s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(this, continuation);
            }
        } else {
            hVar = new h(this, continuation);
        }
        Object obj = hVar.f11638q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = hVar.f11640s;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.collectorMutex;
            hVar.f11636o = this;
            hVar.f11637p = aVar;
            hVar.f11640s = 1;
            if (aVar.q((Object) null, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) hVar.f11637p;
            k<T> kVar = (k) hVar.f11636o;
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
            aVar.E((Object) null);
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof g5.k.j
            if (r0 == 0) goto L13
            r0 = r7
            g5.k$j r0 = (g5.k.j) r0
            int r1 = r0.f11648s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11648s = r1
            goto L18
        L13:
            g5.k$j r0 = new g5.k$j
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f11646q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f11648s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            int r6 = r0.f11645p
            java.lang.Object r0 = r0.f11644o
            g5.k r0 = (p003g5.k) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L32
            goto L6b
        L32:
            r7 = move-exception
            goto L73
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r0.f11644o
            g5.k r6 = (p003g5.k) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L44:
            kotlin.ResultKt.throwOnFailure(r7)
            g5.t r7 = r6.r()
            r0.f11644o = r6
            r0.f11648s = r4
            java.lang.Object r7 = r7.d(r0)
            if (r7 != r1) goto L56
            goto L6a
        L56:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            g5.k<T>$b r2 = r6.readAndInit     // Catch: java.lang.Throwable -> L6e
            r0.f11644o = r6     // Catch: java.lang.Throwable -> L6e
            r0.f11645p = r7     // Catch: java.lang.Throwable -> L6e
            r0.f11648s = r3     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r6 = r2.c(r0)     // Catch: java.lang.Throwable -> L6e
            if (r6 != r1) goto L6b
        L6a:
            return r1
        L6b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6e:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L73:
            g5.l<T> r0 = r0.inMemoryCache
            g5.x r1 = new g5.x
            r1.<init>(r7, r6)
            r0.c(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p003g5.k.v(kotlin.coroutines.Continuation):java.lang.Object");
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
            int i6 = c0165k.f11654t;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0165k.f11654t = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0165k = new C0165k(this, continuation);
            }
        } else {
            c0165k = new C0165k(this, continuation);
        }
        Object objC = c0165k.f11652r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0165k.f11654t;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objC);
            d0<T> d0VarA = this.inMemoryCache.a();
            if (d0VarA instanceof h0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            p003g5.t tVarR = r();
            c0165k.f11649o = this;
            c0165k.f11650p = d0VarA;
            c0165k.f11651q = z5;
            c0165k.f11654t = 1;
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
                kVar2 = (k) c0165k.f11649o;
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
            kVar2 = (k) c0165k.f11649o;
            ResultKt.throwOnFailure(objC);
            pair = (Pair) objC;
            d0Var2 = (d0) pair.component1();
            if (((Boolean) pair.component2()).booleanValue()) {
                kVar2.inMemoryCache.c(d0Var2);
            }
            return d0Var2;
        }
        z5 = c0165k.f11651q;
        d0Var = (d0) c0165k.f11650p;
        kVar = (k) c0165k.f11649o;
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
            c0165k.f11649o = kVar;
            c0165k.f11650p = null;
            c0165k.f11654t = 2;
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
            c0165k.f11649o = kVar;
            c0165k.f11650p = null;
            c0165k.f11654t = 3;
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
            int i7 = nVar.f11671w;
            if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
                nVar.f11671w = i7 - androidx.customview.widget.a.INVALID_ID;
            } else {
                nVar = new n(this, continuation);
            }
        } else {
            nVar = new n(this, continuation);
        }
        Object objD2 = nVar.f11669u;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (nVar.f11671w) {
                case 0:
                    ResultKt.throwOnFailure(objD2);
                    if (z5) {
                        nVar.f11663o = this;
                        nVar.f11667s = z5;
                        nVar.f11671w = 1;
                        objD2 = x(nVar);
                        if (objD2 != coroutine_suspended) {
                            if (objD2 != null) {
                                iHashCode = objD2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            p003g5.t tVarR = this.r();
                            nVar.f11663o = this;
                            nVar.f11664p = objD2;
                            nVar.f11667s = z5;
                            nVar.f11668t = iHashCode;
                            nVar.f11671w = 2;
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
                        nVar.f11663o = this;
                        nVar.f11667s = z5;
                        nVar.f11671w = 3;
                        objD2 = tVarR2.d(nVar);
                        if (objD2 != coroutine_suspended) {
                            int iIntValue = ((Number) objD2).intValue();
                            p003g5.t tVarR3 = this.r();
                            o oVar = new o(this, iIntValue, null);
                            nVar.f11663o = this;
                            nVar.f11667s = z5;
                            nVar.f11671w = 4;
                            objD2 = tVarR3.c(oVar, nVar);
                            if (objD2 == coroutine_suspended) {
                            }
                            return (p003g5.f) objD2;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    z5 = nVar.f11667s;
                    this = (k) nVar.f11663o;
                    ResultKt.throwOnFailure(objD2);
                    if (objD2 != null) {
                        iHashCode = objD2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    p003g5.t tVarR4 = this.r();
                    nVar.f11663o = this;
                    nVar.f11664p = objD2;
                    nVar.f11667s = z5;
                    nVar.f11668t = iHashCode;
                    nVar.f11671w = 2;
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
                    i6 = nVar.f11668t;
                    z5 = nVar.f11667s;
                    obj = nVar.f11664p;
                    kVar2 = (k) nVar.f11663o;
                    try {
                        ResultKt.throwOnFailure(objD2);
                        return new p003g5.f(obj, i6, ((Number) objD2).intValue());
                    } catch (p003g5.d e6) {
                        e = e6;
                        this = kVar2;
                        objectRef = new Ref.ObjectRef();
                        p003g5.e<T> eVar = this.corruptionHandler;
                        nVar.f11663o = this;
                        nVar.f11664p = e;
                        nVar.f11665q = objectRef;
                        nVar.f11666r = objectRef;
                        nVar.f11667s = z5;
                        nVar.f11671w = 5;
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
                                nVar.f11663o = dVar;
                                nVar.f11664p = objectRef;
                                nVar.f11665q = intRef;
                                nVar.f11666r = null;
                                nVar.f11671w = 6;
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
                    z5 = nVar.f11667s;
                    this = (k) nVar.f11663o;
                    ResultKt.throwOnFailure(objD2);
                    int iIntValue2 = ((Number) objD2).intValue();
                    p003g5.t tVarR5 = this.r();
                    o oVar2 = new o(this, iIntValue2, null);
                    nVar.f11663o = this;
                    nVar.f11667s = z5;
                    nVar.f11671w = 4;
                    objD2 = tVarR5.c(oVar2, nVar);
                    if (objD2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (p003g5.f) objD2;
                case 4:
                    boolean z7 = nVar.f11667s;
                    ResultKt.throwOnFailure(objD2);
                    return (p003g5.f) objD2;
                case 5:
                    z6 = nVar.f11667s;
                    objectRef2 = (Ref.ObjectRef) nVar.f11666r;
                    objectRef = (Ref.ObjectRef) nVar.f11665q;
                    dVar = (p003g5.d) nVar.f11664p;
                    kVar = (k) nVar.f11663o;
                    ResultKt.throwOnFailure(objD2);
                    objectRef2.element = objD2;
                    intRef = new Ref.IntRef();
                    pVar = new p(objectRef, kVar, intRef, null);
                    nVar.f11663o = dVar;
                    nVar.f11664p = objectRef;
                    nVar.f11665q = intRef;
                    nVar.f11666r = null;
                    nVar.f11671w = 6;
                    if (kVar.q(z6, pVar, nVar) != coroutine_suspended) {
                        intRef2 = intRef;
                        objectRef3 = objectRef;
                        Object obj3 = objectRef3.element;
                        return new p003g5.f(obj3, obj3 != null ? obj3.hashCode() : 0, intRef2.element);
                    }
                    return coroutine_suspended;
                case 6:
                    intRef2 = (Ref.IntRef) nVar.f11665q;
                    objectRef3 = (Ref.ObjectRef) nVar.f11664p;
                    dVar2 = (p003g5.d) nVar.f11663o;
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
            int i6 = xVar.f11706r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                xVar.f11706r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                xVar = new x(this, continuation);
            }
        } else {
            xVar = new x(this, continuation);
        }
        Object obj = xVar.f11704p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = xVar.f11706r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            f0<T> f0VarS = s();
            y yVar = new y(intRef2, this, t5, z5, null);
            xVar.f11703o = intRef2;
            xVar.f11706r = 1;
            if (f0VarS.b(yVar, xVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) xVar.f11703o;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxInt(intRef.element);
    }

    @Override // p003g5.i
    @Nullable
    public Object a(@NotNull Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        j0 j0Var = (j0) continuation.getContext().get(j0.Companion.C0160a.f11563a);
        if (j0Var != null) {
            j0Var.d(this);
        }
        return kotlinx.coroutines.i.g(new j0(j0Var, this), new t(this, function2, null), continuation);
    }

    @Override // p003g5.i
    @NotNull
    public po0.i<T> getData() {
        return this.data;
    }

    @NotNull
    public final f0<T> s() {
        return (f0) this.storageConnectionDelegate.getValue();
    }
}
