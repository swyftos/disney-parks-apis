package com.disney.cruise.disneycruise.utils;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DatabaseFlowHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fH$J\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/DatabaseFlowHandler;", "T", "", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "event", "Lkotlinx/coroutines/flow/Flow;", "execute", "", "response", "Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDatabaseFlowHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseFlowHandler.kt\ncom/disney/cruise/disneycruise/utils/DatabaseFlowHandler\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,39:1\n47#2,4:40\n*S KotlinDebug\n*F\n+ 1 DatabaseFlowHandler.kt\ncom/disney/cruise/disneycruise/utils/DatabaseFlowHandler\n*L\n19#1:40,4\n*E\n"})
public abstract class DatabaseFlowHandler<T> {
    private final CoroutineExceptionHandler exceptionHandler;
    private final CoroutineScope scope;

    /* JADX WARN: Illegal instructions before constructor call */
    public DatabaseFlowHandler() {
        CoroutineDispatcher coroutineDispatcher = null;
        this(coroutineDispatcher, 1, coroutineDispatcher);
    }

    protected abstract Flow<T> event();

    public DatabaseFlowHandler(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        DatabaseFlowHandler$special$$inlined$CoroutineExceptionHandler$1 databaseFlowHandler$special$$inlined$CoroutineExceptionHandler$1 = new DatabaseFlowHandler$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
        this.exceptionHandler = databaseFlowHandler$special$$inlined$CoroutineExceptionHandler$1;
        this.scope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(databaseFlowHandler$special$$inlined$CoroutineExceptionHandler$1));
    }

    public /* synthetic */ DatabaseFlowHandler(CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.utils.DatabaseFlowHandler$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: DatabaseFlowHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.utils.DatabaseFlowHandler$execute$1", f = "DatabaseFlowHandler.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DatabaseCallback<T> $response;
        int label;
        final /* synthetic */ DatabaseFlowHandler<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DatabaseFlowHandler<T> databaseFlowHandler, DatabaseCallback<T> databaseCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = databaseFlowHandler;
            this.$response = databaseCallback;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$response, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<T> flowEvent = this.this$0.event();
                    this.label = 1;
                    obj = FlowKt.first(flowEvent, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$response.onSuccess((T) obj);
            } catch (Exception e) {
                DLog.e(e.getMessage(), new Object[0]);
                this.$response.onFailure(e);
            }
            return Unit.INSTANCE;
        }
    }

    public final void execute(DatabaseCallback<T> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this, response, null), 3, (Object) null);
    }
}
