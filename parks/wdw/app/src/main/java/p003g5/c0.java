package p003g5;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.k;
import wo0.g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lg5/c0;", "Lg5/t;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Ljava/lang/String;", "Lwo0/a;", "b", "Lwo0/a;", "mutex", "Lg5/b;", "Lg5/b;", "version", "Lpo0/i;", "", "Lpo0/i;", "()Lpo0/i;", "updateNotifications", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleProcessCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 MutexUtils.kt\nandroidx/datastore/core/MutexUtilsKt\n*L\n1#1,60:1\n120#2,10:61\n32#3,10:71\n*S KotlinDebug\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n*L\n40#1:61,10\n49#1:71,10\n*E\n"})
public final class c0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String filePath;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final wo0.a mutex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p003g5.b version;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i<Unit> updateNotifications;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0, 1}, l = {66, 41}, m = "lock", n = {"block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11522o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11523p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11524q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11526s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11524q = obj;
            this.f11526s |= androidx.customview.widget.a.INVALID_ID;
            return c0.this.a(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0}, l = {50}, m = "tryLock", n = {"$this$withTryLock_u24default$iv", "locked$iv"}, s = {"L$0", "Z$0"})
    static final class b<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11527o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f11528p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11529q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11531s;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11529q = obj;
            this.f11531s |= androidx.customview.widget.a.INVALID_ID;
            return c0.this.c(null, this);
        }
    }

    /* JADX INFO: renamed from: g5.c0$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lpo0/j;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<po0.j<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11532o;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new j(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11532o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull po0.j<? super Unit> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c0(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.filePath = str;
        this.mutex = g.b(false, 1, (Object) null);
        this.version = new p003g5.b(0);
        this.updateNotifications = k.K(new j(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r8 == r1) goto L25;
     */
    @Override // p003g5.t
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof g5.c0.a
            if (r0 == 0) goto L13
            r0 = r8
            g5.c0$a r0 = (g5.c0.a) r0
            int r1 = r0.f11526s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11526s = r1
            goto L18
        L13:
            g5.c0$a r0 = new g5.c0$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f11524q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f11526s
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.f11522o
            wo0.a r6 = (wo0.a) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L31
            goto L66
        L31:
            r7 = move-exception
            goto L6a
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            java.lang.Object r6 = r0.f11523p
            wo0.a r6 = (wo0.a) r6
            java.lang.Object r7 = r0.f11522o
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            wo0.a r6 = r6.mutex
            r0.f11522o = r7
            r0.f11523p = r6
            r0.f11526s = r4
            java.lang.Object r8 = r6.q(r5, r0)
            if (r8 != r1) goto L59
            goto L65
        L59:
            r0.f11522o = r6     // Catch: java.lang.Throwable -> L31
            r0.f11523p = r5     // Catch: java.lang.Throwable -> L31
            r0.f11526s = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L31
            if (r8 != r1) goto L66
        L65:
            return r1
        L66:
            r6.E(r5)
            return r8
        L6a:
            r6.E(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p003g5.c0.a(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p003g5.t
    @NotNull
    public i<Unit> b() {
        return this.updateNotifications;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p003g5.t
    @Nullable
    public <T> Object c(@NotNull Function2<? super Boolean, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
        b bVar;
        wo0.a aVar;
        boolean z5;
        Throwable th;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f11531s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f11531s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f11529q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f11531s;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z5 = bVar.f11528p;
            aVar = (wo0.a) bVar.f11527o;
            try {
                ResultKt.throwOnFailure(obj);
                if (z5) {
                    aVar.E((Object) null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z5) {
                    aVar.E((Object) null);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        wo0.a aVar2 = this.mutex;
        boolean zB = aVar2.b((Object) null);
        try {
            Boolean boolBoxBoolean = Boxing.boxBoolean(zB);
            bVar.f11527o = aVar2;
            bVar.f11528p = zB;
            bVar.f11531s = 1;
            Object objInvoke = function2.invoke(boolBoxBoolean, bVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
            z5 = zB;
            obj = objInvoke;
            if (z5) {
                aVar.E((Object) null);
            }
            return obj;
        } catch (Throwable th3) {
            aVar = aVar2;
            z5 = zB;
            th = th3;
            if (z5) {
                aVar.E((Object) null);
            }
            throw th;
        }
    }

    @Override // p003g5.t
    @Nullable
    public Object d(@NotNull Continuation<? super Integer> continuation) {
        return Boxing.boxInt(this.version.b());
    }

    @Override // p003g5.t
    @Nullable
    public Object e(@NotNull Continuation<? super Integer> continuation) {
        return Boxing.boxInt(this.version.d());
    }
}
