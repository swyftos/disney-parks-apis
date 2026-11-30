package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.login.views.SignInActivity;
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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.LoginComposeKt$LaunchSignInActivity$2$1", f = "LoginCompose.kt", i = {0}, l = {29}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
final class LoginComposeKt$LaunchSignInActivity$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ d.x<Intent, ActivityResult> $launcher;
    final /* synthetic */ ln0.i<Unit> $routeToLoginEvent;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginComposeKt$LaunchSignInActivity$2$1(ln0.i<Unit> iVar, Activity activity, d.x<Intent, ActivityResult> xVar, Continuation<? super LoginComposeKt$LaunchSignInActivity$2$1> continuation) {
        super(2, continuation);
        this.$routeToLoginEvent = iVar;
        this.$activity = activity;
        this.$launcher = xVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginComposeKt$LaunchSignInActivity$2$1 loginComposeKt$LaunchSignInActivity$2$1 = new LoginComposeKt$LaunchSignInActivity$2$1(this.$routeToLoginEvent, this.$activity, this.$launcher, continuation);
        loginComposeKt$LaunchSignInActivity$2$1.L$0 = obj;
        return loginComposeKt$LaunchSignInActivity$2$1;
    }

    public final Object invokeSuspend(Object obj) {
        final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ln0.i<Unit> iVar = this.$routeToLoginEvent;
            final Activity activity = this.$activity;
            final d.x<Intent, ActivityResult> xVar = this.$launcher;
            ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.LoginComposeKt$LaunchSignInActivity$2$1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                    Object obj2;
                    Activity activity2 = activity;
                    d.x<Intent, ActivityResult> xVar2 = xVar;
                    try {
                        Result.Companion companion = Result.Companion;
                        Intent intent = (Intent) SignInActivity.Companion.createNavigationEntry(activity2.getBaseContext(), (LightBoxNavigationEntry) null).getTarget();
                        intent.putExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.COMMERCE);
                        Intrinsics.checkNotNull(intent);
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
