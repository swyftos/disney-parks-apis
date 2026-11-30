package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1", f = "LaunchMaintenanceActivityCompose.kt", i = {0}, l = {28}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
final class LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ d.x<Intent, ActivityResult> $launcher;
    final /* synthetic */ ln0.i<String> $routeToMaintenanceEvent;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1(ln0.i<String> iVar, Context context, d.x<Intent, ActivityResult> xVar, Continuation<? super LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1> continuation) {
        super(2, continuation);
        this.$routeToMaintenanceEvent = iVar;
        this.$context = context;
        this.$launcher = xVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1 launchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1 = new LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1(this.$routeToMaintenanceEvent, this.$context, this.$launcher, continuation);
        launchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1.L$0 = obj;
        return launchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1;
    }

    public final Object invokeSuspend(Object obj) {
        final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ln0.i<String> iVar = this.$routeToMaintenanceEvent;
            final Context context = this.$context;
            final d.x<Intent, ActivityResult> xVar = this.$launcher;
            ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(String str, Continuation<? super Unit> continuation) {
                    Object obj2;
                    Context context2 = context;
                    d.x<Intent, ActivityResult> xVar2 = xVar;
                    try {
                        Result.Companion companion = Result.Companion;
                        Intent intent = new Intent(context2, (Class<?>) MaintenanceActivity.class);
                        intent.putExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.FULFILLMENT);
                        intent.putExtra(MaintenanceActivity.KEY_TITLE, str);
                        xVar2.a(intent);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj2);
                    if (th2 != null) {
                        th2.toString();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.label = 1;
            if (iVar.collect(jVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
