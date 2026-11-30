package com.braze.communication.dust;

import com.braze.support.BrazeLogger;
import java.io.BufferedReader;
import kn0.v;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d extends SuspendLambda implements Function2 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ BufferedReader c;
    public final /* synthetic */ v d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BufferedReader bufferedReader, v vVar, Continuation continuation) {
        super(2, continuation);
        this.c = bufferedReader;
        this.d = vVar;
    }

    public static final String a() {
        return "Caught unexpected exception in stream producer";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.c, this.d, continuation);
        dVar.b = obj;
        return dVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        final Exception exc;
        p0 p0Var;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            p0 p0Var2 = (p0) this.b;
            try {
                String line = this.c.readLine();
                if (line == null) {
                    return Unit.INSTANCE;
                }
                v vVar = this.d;
                this.b = p0Var2;
                this.a = 1;
                if (vVar.o(line, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                exc = e;
                p0Var = p0Var2;
                if (q0.i(p0Var)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, BrazeLogger.Priority.E, (Throwable) exc, false, new Function0() { // from class: ye.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.b
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a(exc);
                        }
                    }, 14, (Object) null);
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p0Var = (p0) this.b;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                exc = e2;
                if (q0.i(p0Var)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, BrazeLogger.Priority.E, (Throwable) exc, false, new Function0() { // from class: ye.a
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.b
                        public final Object invoke() {
                            return com.braze.communication.dust.d.a(exc);
                        }
                    }, 14, (Object) null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final String a(Exception exc) {
        return "Stream producer job cancelled " + exc;
    }
}
