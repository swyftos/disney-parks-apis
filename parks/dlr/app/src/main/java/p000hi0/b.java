package p000hi0;

import android.content.Context;
import com.salesforce.android.smi.database.room.AuthorizationDatabase;
import com.salesforce.android.smi.database.room.CoreDatabase;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import di0.AuthorizationLastEventIdUpdate;
import gh0.a;
import java.util.logging.Level;
import java.util.logging.Logger;
import jh0.v4;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseAuthorizationToken;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001\u0019B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u001c\u0010\u001f\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0014\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lhi0/b;", "Lgh0/a;", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/l0;)V", "Ljh0/c;", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "result", "", "c", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "d", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "lastEventId", "", "b", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "Landroid/content/Context;", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "Lgn0/a;", "Lgn0/a;", "mutex", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "k", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "j", "()Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "authorizationDatabase", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalAuthorizationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalAuthorizationStore.kt\ncom/salesforce/android/smi/database/storage/InternalAuthorizationStore\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,69:1\n116#2,11:70\n*S KotlinDebug\n*F\n+ 1 InternalAuthorizationStore.kt\ncom/salesforce/android/smi/database/storage/InternalAuthorizationStore\n*L\n31#1:70,11\n*E\n"})
public final class b implements a {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final gn0.a mutex;

    /* JADX INFO: renamed from: hi0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lhi0/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lhi0/b;", "a", "(Landroid/content/Context;)Lhi0/b;", "", "TAG", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            l0 l0Var = null;
            return new b(context, l0Var, 2, l0Var);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: hi0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0, 1}, l = {75, 32}, m = "authDao", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"}, v = 1)
    static final class C0044b extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        C0044b(Continuation<? super C0044b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b.this.i(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljh0/c;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljh0/c;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore$authDao$2$1", f = "InternalAuthorizationStore.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super jh0.c>, Object> {
        int o;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    v4 v4VarW = b.this.k().w();
                    this.o = 1;
                    if (v4VarW.j(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                b.this.logger.log(Level.WARNING, "CoreDatabase failure", (Throwable) e);
            }
            return b.this.j().e();
        }

        public final Object invoke(p0 p0Var, Continuation<? super jh0.c> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {}, l = {61, 61}, m = "deleteUserVerificationToken", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.a(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0}, l = {50, 50}, m = "read", n = {"id"}, s = {"Z$0"}, v = 1)
    static final class e extends ContinuationImpl {
        boolean o;
        /* synthetic */ Object p;
        int r;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b.this.d(false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0, 1}, l = {45, 45}, m = "save", n = {"result", "result"}, s = {"L$0", "L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b.this.c(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0}, l = {58, 58}, m = "updateLastEventId", n = {"authorizationLastEventIdUpdate"}, s = {"L$0"}, v = 1)
    static final class g extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b.this.b(false, null, this);
        }
    }

    private b(Context context, l0 l0Var) {
        this.context = context;
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger("InternalAuthorizationStore");
        this.mutex = gn0.g.b(false, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Continuation<? super jh0.c> continuation) throws Throwable {
        C0044b c0044b;
        gn0.a aVar;
        Throwable th;
        gn0.a aVar2;
        if (continuation instanceof C0044b) {
            c0044b = (C0044b) continuation;
            int i = c0044b.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0044b.r = i - Integer.MIN_VALUE;
            } else {
                c0044b = new C0044b(continuation);
            }
        } else {
            c0044b = new C0044b(continuation);
        }
        Object obj = c0044b.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0044b.r;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar = this.mutex;
                c0044b.o = aVar;
                c0044b.r = 1;
                if (aVar.q((Object) null, c0044b) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (gn0.a) c0044b.o;
                try {
                    ResultKt.throwOnFailure(obj);
                    jh0.c cVar = (jh0.c) obj;
                    aVar2.u((Object) null);
                    return cVar;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.u((Object) null);
                    throw th;
                }
            }
            gn0.a aVar3 = (gn0.a) c0044b.o;
            ResultKt.throwOnFailure(obj);
            aVar = aVar3;
            l0 l0Var = this.ioDispatcher;
            c cVar2 = new c(null);
            c0044b.o = aVar;
            c0044b.r = 2;
            Object objG = i.g(l0Var, cVar2, c0044b);
            if (objG != coroutine_suspended) {
                gn0.a aVar4 = aVar;
                obj = objG;
                aVar2 = aVar4;
                jh0.c cVar3 = (jh0.c) obj;
                aVar2.u((Object) null);
                return cVar3;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            gn0.a aVar5 = aVar;
            th = th3;
            aVar2 = aVar5;
            aVar2.u((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final AuthorizationDatabase j() {
        return (AuthorizationDatabase) AuthorizationDatabase.INSTANCE.j(this.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final CoreDatabase k() {
        return (CoreDatabase) CoreDatabase.INSTANCE.j(this.context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (((jh0.c) r6).j(r0) == r1) goto L21;
     */
    @Override // gh0.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.q = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objI = dVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            dVar.q = 1;
            objI = i(dVar);
            if (objI != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objI);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
        }
        return Unit.INSTANCE;
        dVar.q = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.a
    @Nullable
    public Object b(boolean z, @NotNull String str, @NotNull Continuation<? super Integer> continuation) throws Throwable {
        g gVar;
        AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.r = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj = gVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate2 = new AuthorizationLastEventIdUpdate(z, str);
            gVar.o = authorizationLastEventIdUpdate2;
            gVar.r = 1;
            Object objI = i(gVar);
            if (objI != coroutine_suspended) {
                obj = objI;
                authorizationLastEventIdUpdate = authorizationLastEventIdUpdate2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        authorizationLastEventIdUpdate = (AuthorizationLastEventIdUpdate) gVar.o;
        ResultKt.throwOnFailure(obj);
        gVar.o = null;
        gVar.r = 2;
        Object objL = ((jh0.c) obj).l(authorizationLastEventIdUpdate, gVar);
        return objL == coroutine_suspended ? coroutine_suspended : objL;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.a
    @Nullable
    public Object c(@NotNull Auth auth, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        f fVar;
        Auth auth2;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.r = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objI = fVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            fVar.o = auth;
            fVar.r = 1;
            objI = i(fVar);
            if (objI != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            auth = (Auth) fVar.o;
            ResultKt.throwOnFailure(objI);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            auth2 = (Auth) fVar.o;
            ResultKt.throwOnFailure(objI);
        }
        return Boxing.boxBoolean(auth2.isAuthenticated());
        DatabaseAuthorizationToken databaseAuthorizationTokenA = rh0.b.a(auth);
        fVar.o = auth;
        fVar.r = 2;
        if (((jh0.c) objI).e(databaseAuthorizationTokenA, fVar) != coroutine_suspended) {
            auth2 = auth;
            return Boxing.boxBoolean(auth2.isAuthenticated());
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r7 == r1) goto L21;
     */
    @Override // gh0.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(boolean z, @NotNull Continuation<? super Auth> continuation) throws Throwable {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.r = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objI = eVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            eVar.o = z;
            eVar.r = 1;
            objI = i(eVar);
            if (objI != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            z = eVar.o;
            ResultKt.throwOnFailure(objI);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
        }
        DatabaseAuthorizationToken databaseAuthorizationToken = (DatabaseAuthorizationToken) objI;
        if (databaseAuthorizationToken != null) {
            return rh0.b.b(databaseAuthorizationToken);
        }
        return null;
        eVar.r = 2;
        objI = ((jh0.c) objI).k(z, eVar);
    }

    /* synthetic */ b(Context context, l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? g1.b() : l0Var);
    }
}
