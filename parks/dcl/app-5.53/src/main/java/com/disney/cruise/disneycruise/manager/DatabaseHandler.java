package com.disney.cruise.disneycruise.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: DatabaseHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00018\u0000H¤@¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\t\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "T", "", "", "mock", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "<init>", "(ZLkotlinx/coroutines/CoroutineDispatcher;)V", "executeTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRealTransaction", "executeMockTransaction", "()Ljava/lang/Object;", "Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "callback", "", "(Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;)V", "cancel", "()V", "Z", "Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "getCallback", "()Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "setCallback", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDatabaseHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseHandler.kt\ncom/disney/cruise/disneycruise/manager/DatabaseHandler\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,87:1\n47#2,4:88\n*S KotlinDebug\n*F\n+ 1 DatabaseHandler.kt\ncom/disney/cruise/disneycruise/manager/DatabaseHandler\n*L\n31#1:88,4\n*E\n"})
public abstract class DatabaseHandler<T> {
    private DatabaseCallback<T> callback;
    private final CoroutineExceptionHandler exceptionHandler;
    private final boolean mock;
    private final CoroutineScope scope;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public DatabaseHandler() {
        CoroutineDispatcher coroutineDispatcher = null;
        this(false, coroutineDispatcher, 3, coroutineDispatcher);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public DatabaseHandler(boolean z) {
        CoroutineDispatcher coroutineDispatcher = null;
        this(z, coroutineDispatcher, 2, coroutineDispatcher);
    }

    protected T executeMockTransaction() throws Exception {
        return null;
    }

    protected abstract Object executeRealTransaction(Continuation<? super T> continuation) throws Exception;

    @JvmOverloads
    public DatabaseHandler(boolean z, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.mock = z;
        DatabaseHandler$special$$inlined$CoroutineExceptionHandler$1 databaseHandler$special$$inlined$CoroutineExceptionHandler$1 = new DatabaseHandler$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
        this.exceptionHandler = databaseHandler$special$$inlined$CoroutineExceptionHandler$1;
        this.scope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(databaseHandler$special$$inlined$CoroutineExceptionHandler$1));
    }

    public /* synthetic */ DatabaseHandler(boolean z, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeTransaction(Continuation<? super T> continuation) throws Exception {
        return this.mock ? executeMockTransaction() : executeRealTransaction(continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.DatabaseHandler$executeTransaction$2, reason: invalid class name */
    /* JADX INFO: compiled from: DatabaseHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.DatabaseHandler$executeTransaction$2", f = "DatabaseHandler.kt", i = {}, l = {63, 64, 71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DatabaseCallback<T> $callback;
        int label;
        final /* synthetic */ DatabaseHandler<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DatabaseHandler<T> databaseHandler, DatabaseCallback<T> databaseCallback, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = databaseHandler;
            this.$callback = databaseCallback;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$callback, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
        
            if (r8 == r0) goto L27;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                DatabaseHandler<T> databaseHandler = this.this$0;
                this.label = 1;
                obj = databaseHandler.executeTransaction((Continuation) this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
                if (obj != null) {
                    DatabaseCallback<T> databaseCallback = this.$callback;
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    DatabaseHandler$executeTransaction$2$1$1 databaseHandler$executeTransaction$2$1$1 = new DatabaseHandler$executeTransaction$2$1$1(databaseCallback, obj, null);
                    this.label = 2;
                    obj = BuildersKt.withContext(main, databaseHandler$executeTransaction$2$1$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper().recordHandledException(e);
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                C00312 c00312 = new C00312(this.$callback, e, null);
                this.label = 3;
                obj = BuildersKt.withContext(main2, c00312, this);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.DatabaseHandler$executeTransaction$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DatabaseHandler.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.DatabaseHandler$executeTransaction$2$2", f = "DatabaseHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ DatabaseCallback<T> $callback;
            final /* synthetic */ Exception $e;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00312(DatabaseCallback<T> databaseCallback, Exception exc, Continuation<? super C00312> continuation) {
                super(2, continuation);
                this.$callback = databaseCallback;
                this.$e = exc;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00312(this.$callback, this.$e, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                DatabaseCallback<T> databaseCallback = this.$callback;
                if (databaseCallback == null) {
                    return null;
                }
                databaseCallback.onFailure(this.$e);
                return Unit.INSTANCE;
            }
        }
    }

    public final void executeTransaction(DatabaseCallback<T> callback) {
        this.callback = callback;
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this, callback, null), 3, (Object) null);
    }

    public final void cancel() {
        JobKt.cancelChildren$default(this.scope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        this.callback = null;
    }
}
