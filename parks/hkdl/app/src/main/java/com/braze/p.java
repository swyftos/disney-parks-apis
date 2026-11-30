package com.braze;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Braze e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z, boolean z2, boolean z3, Braze braze, Function0 function0, Function0 function1, Continuation continuation) {
        super(2, continuation);
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = braze;
        this.f = function0;
        this.g = function1;
    }

    public static final String a(Function0 function0) {
        return "Early returning because the Braze instance isn't fully initialized. Always use Braze.getInstance(context) to get the latest Braze instance. Please report to Braze if the issue continues. > " + function0.invoke();
    }

    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.b, this.c, this.d, this.e, this.f, this.g, continuation);
        pVar.a = obj;
        return pVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        p0 p0Var = (p0) this.a;
        if (this.b && Braze.INSTANCE.isDisabled()) {
            return Unit.INSTANCE;
        }
        if (this.c && Braze.INSTANCE.isDelayedInitializationEnabled()) {
            return Unit.INSTANCE;
        }
        if (!this.d || this.e.udm != null) {
            this.f.invoke();
            return Unit.INSTANCE;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        final Function0 function0 = this.g;
        BrazeLogger.brazelog$default(brazeLogger, (Object) p0Var, priority, (Throwable) null, false, new Function0() { // from class: we.b8
            public final Object invoke() {
                return com.braze.p.a(function0);
            }
        }, 6, (Object) null);
        return Unit.INSTANCE;
    }
}
