package ln0;

import com.baidu.location.LocationConst;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JZ\u0010\u001d\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00122B\u0010\u001c\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0013¢\u0006\u0002\b\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010!\u001a\u00020\n2-\u0010\u001c\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001f¢\u0006\u0002\b\u001bH\u0096@¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00100¨\u00062"}, d2 = {"Lc5/p;", "T", "Lc5/f0;", "Ljava/io/File;", "file", "Lc5/a0;", "serializer", "Lc5/t;", "coordinator", "Lkotlin/Function0;", "", "onClose", "<init>", "(Ljava/io/File;Lc5/a0;Lc5/t;Lkotlin/jvm/functions/Function0;)V", "f", "()V", "g", "(Ljava/io/File;)V", "R", "Lkotlin/Function3;", "Lc5/y;", "", "Lkotlin/ParameterName;", "name", "locked", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lc5/k0;", "b", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "a", "Ljava/io/File;", "Lc5/a0;", "c", "Lc5/t;", "()Lc5/t;", "d", "Lkotlin/jvm/functions/Function0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Lrn0/a;", "Lrn0/a;", "transactionMutex", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileStorage.kt\nandroidx/datastore/core/FileStorageConnection\n+ 2 Closeable.kt\nandroidx/datastore/core/CloseableKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n38#2,23:209\n38#2,23:240\n120#3,8:232\n129#3:263\n1#4:264\n*S KotlinDebug\n*F\n+ 1 FileStorage.kt\nandroidx/datastore/core/FileStorageConnection\n*L\n100#1:209,23\n117#1:240,23\n114#1:232,8\n114#1:263\n*E\n"})
public final class p<T> implements f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final File file;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a0<T> serializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t coordinator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function0<Unit> onClose;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean closed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final rn0.a transactionMutex;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", i = {0, 0, 0}, l = {LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH}, m = "readScope", n = {"this", "$this$use$iv", "lock"}, s = {"L$0", "L$1", "Z$0"})
    static final class a<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10816j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10817k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f10818l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f10819m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ p<T> f10820n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10821o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p<T> pVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f10820n = pVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10819m = obj;
            this.f10821o |= Integer.MIN_VALUE;
            return this.f10820n.e(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {214, 118}, m = "writeScope", n = {"this", "block", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "scratchFile", "$this$use$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10822j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10823k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f10824l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f10825m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f10826n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ p<T> f10827o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10828p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p<T> pVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f10827o = pVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10826n = obj;
            this.f10828p |= Integer.MIN_VALUE;
            return this.f10827o.b(null, this);
        }
    }

    public p(File file, a0<T> a0Var, t tVar, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(a0Var, "serializer");
        Intrinsics.checkNotNullParameter(tVar, "coordinator");
        Intrinsics.checkNotNullParameter(function0, "onClose");
        this.file = file;
        this.serializer = a0Var;
        this.coordinator = tVar;
        this.onClose = function0;
        this.closed = new AtomicBoolean(false);
        this.transactionMutex = g.b(false, 1, (Object) null);
    }

    private final void f() {
        if (this.closed.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    private final void g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b9 A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // ln0.f0
    public Object b(Function2<? super k0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        Function2<? super k0<T>, ? super Continuation<? super Unit>, ? extends Object> file;
        rn0.a aVar;
        q qVar;
        Throwable th;
        c cVar;
        p<T> pVar;
        rn0.a aVar2;
        Function2<? super k0<T>, ? super Continuation<? super Unit>, ? extends Object> function3;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f10828p;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f10828p = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        rn0.a aVar3 = bVar.f10826n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f10828p;
        try {
            try {
                try {
                    try {
                        try {
                            if (i7 == 0) {
                                ResultKt.throwOnFailure((Object) aVar3);
                                f();
                                g(this.file);
                                aVar = this.transactionMutex;
                                bVar.f10822j = this;
                                bVar.f10823k = function2;
                                bVar.f10824l = aVar;
                                bVar.f10828p = 1;
                                if (aVar.i((Object) null, bVar) != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                cVar = (c) bVar.f10825m;
                                function3 = (File) bVar.f10824l;
                                aVar2 = (rn0.a) bVar.f10823k;
                                pVar = (p) bVar.f10822j;
                                try {
                                    ResultKt.throwOnFailure((Object) aVar3);
                                    Unit unit = Unit.INSTANCE;
                                    try {
                                        cVar.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (function3.exists() && !m.a(function3, pVar.file)) {
                                        throw new IOException("Unable to rename " + function3 + " to " + pVar.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                    aVar2.k((Object) null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        cVar.close();
                                    } catch (Throwable th4) {
                                        ExceptionsKt.addSuppressed(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            rn0.a aVar4 = (rn0.a) bVar.f10824l;
                            function2 = (Function2) bVar.f10823k;
                            p<T> pVar2 = (p) bVar.f10822j;
                            ResultKt.throwOnFailure((Object) aVar3);
                            aVar = aVar4;
                            this = pVar2;
                            bVar.f10822j = this;
                            bVar.f10823k = aVar;
                            bVar.f10824l = file;
                            bVar.f10825m = qVar;
                            bVar.f10828p = 2;
                            if (function2.invoke(qVar, bVar) != coroutine_suspended) {
                                pVar = this;
                                aVar2 = aVar;
                                function3 = file;
                                cVar = qVar;
                                Unit unit3 = Unit.INSTANCE;
                                cVar.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (function3.exists()) {
                                    throw new IOException("Unable to rename " + function3 + " to " + pVar.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                Unit unit4 = Unit.INSTANCE;
                                aVar2.k((Object) null);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th5) {
                            th = th5;
                            cVar = qVar;
                            cVar.close();
                            throw th;
                        }
                        qVar = new q(file, this.serializer);
                    } catch (IOException e7) {
                        e = e7;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File<>(this.file.getAbsolutePath() + ".tmp");
                } catch (IOException e8) {
                    e = e8;
                    file = function2;
                }
            } catch (Throwable th6) {
                th = th6;
                aVar3.k((Object) null);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            aVar3 = coroutine_suspended;
            aVar3.k((Object) null);
            throw th;
        }
    }

    @Override // ln0.f0
    /* JADX INFO: renamed from: c, reason: from getter */
    public t getCoordinator() {
        return this.coordinator;
    }

    @Override // ln0.c
    public void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008f */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:55:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ln0.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R> Object e(Function3<? super y<T>, ? super Boolean, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super R> continuation) throws Throwable {
        a aVar;
        boolean zB;
        Throwable th;
        c cVar;
        p<T> pVar;
        boolean z6;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10821o;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f10821o = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f10819m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10821o;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            f();
            zB = rn0.a.a.b(this.transactionMutex, (Object) null, 1, (Object) null);
            n nVar = new n(this.file, this.serializer);
            try {
                Boolean boolBoxBoolean = Boxing.boxBoolean(zB);
                aVar.f10816j = this;
                aVar.f10817k = nVar;
                aVar.f10818l = zB;
                aVar.f10821o = 1;
                Object objInvoke = function3.invoke(nVar, boolBoxBoolean, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pVar = this;
                z6 = zB;
                obj = objInvoke;
                cVar = nVar;
                cVar.close();
                th = null;
                if (th != null) {
                    throw th;
                }
                if (z6) {
                    rn0.a.a.c(pVar.transactionMutex, (Object) null, 1, (Object) null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                cVar = nVar;
                cVar.close();
                throw th;
            }
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z6 = aVar.f10818l;
        cVar = (c) aVar.f10817k;
        pVar = (p) aVar.f10816j;
        try {
            ResultKt.throwOnFailure(obj);
            try {
                cVar.close();
                th = null;
            } catch (Throwable th3) {
                th = th3;
            }
            if (th != null) {
                if (z6) {
                    rn0.a.a.c(pVar.transactionMutex, (Object) null, 1, (Object) null);
                }
                return obj;
            }
            try {
                throw th;
            } catch (Throwable th4) {
                th = th4;
                zB = z6;
                this = pVar;
            }
        } catch (Throwable th5) {
            zB = z6;
            this = pVar;
            th = th5;
            try {
                cVar.close();
                throw th;
            } catch (Throwable th6) {
                ExceptionsKt.addSuppressed(th, th6);
                throw th;
            }
        }
        if (zB) {
            rn0.a.a.c(this.transactionMutex, (Object) null, 1, (Object) null);
        }
        throw th;
    }
}
