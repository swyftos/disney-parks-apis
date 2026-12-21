package expo.modules.kotlin.functions;

import expo.modules.core.errors.CodedException;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.exception.FunctionCallException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class SuspendFunctionComponent$attachToJSObject$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AppContext $appContext;
    final /* synthetic */ Object[] $args;
    final /* synthetic */ String $moduleName;
    final /* synthetic */ PromiseImpl $promiseImpl;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SuspendFunctionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SuspendFunctionComponent$attachToJSObject$2$1(PromiseImpl promiseImpl, SuspendFunctionComponent suspendFunctionComponent, String str, Object[] objArr, AppContext appContext, Continuation continuation) {
        super(2, continuation);
        this.$promiseImpl = promiseImpl;
        this.this$0 = suspendFunctionComponent;
        this.$moduleName = str;
        this.$args = objArr;
        this.$appContext = appContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SuspendFunctionComponent$attachToJSObject$2$1 suspendFunctionComponent$attachToJSObject$2$1 = new SuspendFunctionComponent$attachToJSObject$2$1(this.$promiseImpl, this.this$0, this.$moduleName, this.$args, this.$appContext, continuation);
        suspendFunctionComponent$attachToJSObject$2$1.L$0 = obj;
        return suspendFunctionComponent$attachToJSObject$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SuspendFunctionComponent$attachToJSObject$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:25:0x006a, B:27:0x006e, B:29:0x0072, B:34:0x009a, B:35:0x00a3, B:32:0x0091, B:33:0x0097, B:13:0x0033), top: B:54:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:25:0x006a, B:27:0x006e, B:29:0x0072, B:34:0x009a, B:35:0x00a3, B:32:0x0091, B:33:0x0097, B:13:0x0033), top: B:54:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091 A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:25:0x006a, B:27:0x006e, B:29:0x0072, B:34:0x009a, B:35:0x00a3, B:32:0x0091, B:33:0x0097, B:13:0x0033), top: B:54:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:25:0x006a, B:27:0x006e, B:29:0x0072, B:34:0x009a, B:35:0x00a3, B:32:0x0091, B:33:0x0097, B:13:0x0033), top: B:54:0x0033 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        String str;
        SuspendFunctionComponent suspendFunctionComponent;
        CodedException th;
        PromiseImpl promiseImpl;
        expo.modules.kotlin.exception.CodedException unexpectedException;
        expo.modules.kotlin.exception.CodedException codedException;
        expo.modules.kotlin.exception.CodedException unexpectedException2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            try {
                SuspendFunctionComponent suspendFunctionComponent2 = this.this$0;
                str = this.$moduleName;
                Object[] objArr = this.$args;
                AppContext appContext = this.$appContext;
                PromiseImpl promiseImpl2 = this.$promiseImpl;
                try {
                    Function3 function3 = suspendFunctionComponent2.body;
                    Object[] objArrConvertArgs = suspendFunctionComponent2.convertArgs(objArr, appContext);
                    this.L$0 = coroutineScope;
                    this.L$1 = suspendFunctionComponent2;
                    this.L$2 = str;
                    this.L$3 = promiseImpl2;
                    this.label = 1;
                    Object objInvoke = function3.invoke(coroutineScope, objArrConvertArgs, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    promiseImpl = promiseImpl2;
                    suspendFunctionComponent = suspendFunctionComponent2;
                    obj = objInvoke;
                } catch (Throwable th2) {
                    suspendFunctionComponent = suspendFunctionComponent2;
                    th = th2;
                    if (!(th instanceof expo.modules.kotlin.exception.CodedException)) {
                        unexpectedException2 = (expo.modules.kotlin.exception.CodedException) th;
                    } else if (th instanceof CodedException) {
                        String code = th.getCode();
                        Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
                        unexpectedException2 = new expo.modules.kotlin.exception.CodedException(code, th.getMessage(), th.getCause());
                    } else {
                        unexpectedException2 = new UnexpectedException(th);
                    }
                    throw new FunctionCallException(suspendFunctionComponent.getName(), str, unexpectedException2);
                }
            } catch (Throwable th3) {
                if (this.$promiseImpl.getWasSettled()) {
                    throw th3;
                }
                PromiseImpl promiseImpl3 = this.$promiseImpl;
                if (th3 instanceof expo.modules.kotlin.exception.CodedException) {
                    codedException = (expo.modules.kotlin.exception.CodedException) th3;
                } else {
                    if (th3 instanceof CodedException) {
                        CodedException codedException2 = (CodedException) th3;
                        String code2 = codedException2.getCode();
                        Intrinsics.checkNotNullExpressionValue(code2, "getCode(...)");
                        unexpectedException = new expo.modules.kotlin.exception.CodedException(code2, codedException2.getMessage(), codedException2.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th3);
                    }
                    codedException = unexpectedException;
                }
                promiseImpl3.reject(codedException);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            promiseImpl = (PromiseImpl) this.L$3;
            str = (String) this.L$2;
            suspendFunctionComponent = (SuspendFunctionComponent) this.L$1;
            coroutineScope = (CoroutineScope) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th4) {
                th = th4;
                if (!(th instanceof expo.modules.kotlin.exception.CodedException)) {
                    unexpectedException2 = (expo.modules.kotlin.exception.CodedException) th;
                } else if (th instanceof CodedException) {
                    String code3 = th.getCode();
                    Intrinsics.checkNotNullExpressionValue(code3, "getCode(...)");
                    unexpectedException2 = new expo.modules.kotlin.exception.CodedException(code3, th.getMessage(), th.getCause());
                } else {
                    unexpectedException2 = new UnexpectedException(th);
                }
                throw new FunctionCallException(suspendFunctionComponent.getName(), str, unexpectedException2);
            }
        }
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            promiseImpl.resolve(obj);
        }
        Unit unit = Unit.INSTANCE;
        return Unit.INSTANCE;
    }
}
