package p001yi0;

import ai0.u4;
import android.content.Context;
import com.salesforce.android.smi.database.room.AuthorizationDatabase;
import com.salesforce.android.smi.database.room.CoreDatabase;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import ii0.DatabaseAuthorizationToken;
import java.util.logging.Level;
import java.util.logging.Logger;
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
import rn0.g;
import ui0.AuthorizationLastEventIdUpdate;
import xh0.a;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001\u0016B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u001c\u0010\u001d\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lyi0/b;", "Lxh0/a;", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/l0;)V", "Lai0/c;", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "result", "", "b", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "c", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "lastEventId", "", "a", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "Lrn0/a;", "d", "Lrn0/a;", "mutex", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "j", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "i", "()Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "authorizationDatabase", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalAuthorizationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalAuthorizationStore.kt\ncom/salesforce/android/smi/database/storage/InternalAuthorizationStore\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,69:1\n116#2,11:70\n*S KotlinDebug\n*F\n+ 1 InternalAuthorizationStore.kt\ncom/salesforce/android/smi/database/storage/InternalAuthorizationStore\n*L\n31#1:70,11\n*E\n"})
public final class b implements a {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final rn0.a mutex;

    /* JADX INFO: renamed from: yi0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lyi0/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lyi0/b;", "a", "(Landroid/content/Context;)Lyi0/b;", "", "TAG", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            l0 l0Var = null;
            return new b(context, l0Var, 2, l0Var);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: yi0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0, 1}, l = {75, 32}, m = "authDao", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"}, v = 1)
    static final class C0051b extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        C0051b(Continuation<? super C0051b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return b.this.h(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lai0/c;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lai0/c;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore$authDao$2$1", f = "InternalAuthorizationStore.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super ai0.c>, Object> {
        int j;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    u4 u4VarV = b.this.j().v();
                    this.j = 1;
                    if (u4VarV.j(this) == coroutine_suspended) {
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
            return b.this.i().e();
        }

        public final Object invoke(p0 p0Var, Continuation<? super ai0.c> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0}, l = {50, 50}, m = "read", n = {"id"}, s = {"Z$0"}, v = 1)
    static final class d extends ContinuationImpl {
        boolean j;
        /* synthetic */ Object k;
        int m;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return b.this.c(false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0, 1}, l = {45, 45}, m = "save", n = {"result", "result"}, s = {"L$0", "L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return b.this.b(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalAuthorizationStore", f = "InternalAuthorizationStore.kt", i = {0}, l = {58, 58}, m = "updateLastEventId", n = {"authorizationLastEventIdUpdate"}, s = {"L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return b.this.a(false, null, this);
        }
    }

    private b(Context context, l0 l0Var) {
        this.context = context;
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger("InternalAuthorizationStore");
        this.mutex = g.b(false, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Continuation<? super ai0.c> continuation) throws Throwable {
        C0051b c0051b;
        rn0.a aVar;
        Throwable th;
        rn0.a aVar2;
        if (continuation instanceof C0051b) {
            c0051b = (C0051b) continuation;
            int i = c0051b.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0051b.m = i - Integer.MIN_VALUE;
            } else {
                c0051b = new C0051b(continuation);
            }
        } else {
            c0051b = new C0051b(continuation);
        }
        Object obj = c0051b.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0051b.m;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar = this.mutex;
                c0051b.j = aVar;
                c0051b.m = 1;
                if (aVar.i((Object) null, c0051b) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (rn0.a) c0051b.j;
                try {
                    ResultKt.throwOnFailure(obj);
                    ai0.c cVar = (ai0.c) obj;
                    aVar2.k((Object) null);
                    return cVar;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.k((Object) null);
                    throw th;
                }
            }
            rn0.a aVar3 = (rn0.a) c0051b.j;
            ResultKt.throwOnFailure(obj);
            aVar = aVar3;
            l0 l0Var = this.ioDispatcher;
            c cVar2 = new c(null);
            c0051b.j = aVar;
            c0051b.m = 2;
            Object objG = i.g(l0Var, cVar2, c0051b);
            if (objG != coroutine_suspended) {
                rn0.a aVar4 = aVar;
                obj = objG;
                aVar2 = aVar4;
                ai0.c cVar3 = (ai0.c) obj;
                aVar2.k((Object) null);
                return cVar3;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            rn0.a aVar5 = aVar;
            th = th3;
            aVar2 = aVar5;
            aVar2.k((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final AuthorizationDatabase i() {
        return (AuthorizationDatabase) AuthorizationDatabase.INSTANCE.h(this.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final CoreDatabase j() {
        return (CoreDatabase) CoreDatabase.INSTANCE.h(this.context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xh0.a
    public Object a(boolean z, String str, Continuation<? super Integer> continuation) throws Throwable {
        f fVar;
        AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.m = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate2 = new AuthorizationLastEventIdUpdate(z, str);
            fVar.j = authorizationLastEventIdUpdate2;
            fVar.m = 1;
            Object objH = h(fVar);
            if (objH != coroutine_suspended) {
                obj = objH;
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
        authorizationLastEventIdUpdate = (AuthorizationLastEventIdUpdate) fVar.j;
        ResultKt.throwOnFailure(obj);
        fVar.j = null;
        fVar.m = 2;
        Object objK = ((ai0.c) obj).k(authorizationLastEventIdUpdate, fVar);
        return objK == coroutine_suspended ? coroutine_suspended : objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xh0.a
    public Object b(Auth auth, Continuation<? super Boolean> continuation) throws Throwable {
        e eVar;
        Auth auth2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.m = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objH = eVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            eVar.j = auth;
            eVar.m = 1;
            objH = h(eVar);
            if (objH != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            auth = (Auth) eVar.j;
            ResultKt.throwOnFailure(objH);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            auth2 = (Auth) eVar.j;
            ResultKt.throwOnFailure(objH);
        }
        return Boxing.boxBoolean(auth2.isAuthenticated());
        DatabaseAuthorizationToken databaseAuthorizationTokenA = ii0.b.a(auth);
        eVar.j = auth;
        eVar.m = 2;
        if (((ai0.c) objH).e(databaseAuthorizationTokenA, eVar) != coroutine_suspended) {
            auth2 = auth;
            return Boxing.boxBoolean(auth2.isAuthenticated());
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r7 == r1) goto L21;
     */
    @Override // xh0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(boolean z, Continuation<? super Auth> continuation) throws Throwable {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.m = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objH = dVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            dVar.j = z;
            dVar.m = 1;
            objH = h(dVar);
            if (objH != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            z = dVar.j;
            ResultKt.throwOnFailure(objH);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objH);
        }
        DatabaseAuthorizationToken databaseAuthorizationToken = (DatabaseAuthorizationToken) objH;
        if (databaseAuthorizationToken != null) {
            return ii0.b.b(databaseAuthorizationToken);
        }
        return null;
        dVar.m = 2;
        objH = ((ai0.c) objH).j(z, dVar);
    }

    /* synthetic */ b(Context context, l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? g1.b() : l0Var);
    }
}
