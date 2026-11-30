package com.disney.hkdlprofile.utils;

import android.app.Activity;
import android.app.Application;
import android.widget.EditText;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource;
import com.disney.hkdlprofile.login.apimodels.LoginAssertionRequest;
import com.disney.hkdlprofile.login.apimodels.LoginRequest;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse;
import com.disney.wdpro.support.widget.Loader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlprofile.utils.BiometricUtils$toggleOn$dialog$1$1", f = "BiometricUtils.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {291, 294}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "networkManager", "coreComponent", "remoteLoginDataSource", "$i$a$-runCatching-BiometricUtils$toggleOn$dialog$1$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "networkManager", "coreComponent", "remoteLoginDataSource", "assertionResponse", "$i$a$-runCatching-BiometricUtils$toggleOn$dialog$1$1$1"}, s = {"L$0", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"}, v = 1)
final class BiometricUtils$toggleOn$dialog$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.appcompat.app.d $activity;
    final /* synthetic */ Function1<Boolean, Void> $callback;
    final /* synthetic */ EditText $editText;
    final /* synthetic */ String $username;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BiometricUtils$toggleOn$dialog$1$1(androidx.appcompat.app.d dVar, String str, EditText editText, Function1<? super Boolean, Void> function1, Continuation<? super BiometricUtils$toggleOn$dialog$1$1> continuation) {
        super(2, continuation);
        this.$activity = dVar;
        this.$username = str;
        this.$editText = editText;
        this.$callback = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0$0(androidx.appcompat.app.d dVar) {
        Loader loaderFindLoader = ExtensionsKt.findLoader(dVar);
        if (loaderFindLoader != null) {
            loaderFindLoader.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0$1(androidx.appcompat.app.d dVar) {
        Loader loaderFindLoader = ExtensionsKt.findLoader(dVar);
        if (loaderFindLoader != null) {
            loaderFindLoader.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$0(androidx.appcompat.app.d dVar, Throwable th) {
        Integer httpCode;
        BiometricUtils biometricUtils = BiometricUtils.INSTANCE;
        AkamaiUDSErrorResponse errorResponse = ((CustomError) th).getErrorResponse();
        biometricUtils.showMessageBanner(dVar, (errorResponse == null || (httpCode = errorResponse.getHttpCode()) == null) ? -1 : httpCode.intValue(), ViewKt.localize(dVar, "error_banner.unexpected_error.title.text"), ViewKt.localize(dVar, "error_banner.unexpected_error.message.text"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$1(androidx.appcompat.app.d dVar) {
        BiometricUtils.INSTANCE.showMessageBanner(dVar, -1, ViewKt.localize(dVar, "error_banner.unexpected_error.title.text"), ViewKt.localize(dVar, "error_banner.unexpected_error.message.text"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$2(androidx.appcompat.app.d dVar) {
        Loader loaderFindLoader = ExtensionsKt.findLoader(dVar);
        if (loaderFindLoader != null) {
            loaderFindLoader.setVisibility(8);
        }
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BiometricUtils$toggleOn$dialog$1$1 biometricUtils$toggleOn$dialog$1$1 = new BiometricUtils$toggleOn$dialog$1$1(this.$activity, this.$username, this.$editText, this.$callback, continuation);
        biometricUtils$toggleOn$dialog$1$1.L$0 = obj;
        return biometricUtils$toggleOn$dialog$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x017d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0184  */
    /* JADX WARN: Code duplicated, block: B:33:0x018d  */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        final androidx.appcompat.app.d dVar;
        Function1<Boolean, Void> function1;
        final Throwable th;
        EditText editText;
        Function1<Boolean, Void> function2;
        HKDLCoreComponent hKDLCoreComponent;
        NetworkManager networkManager;
        RemoteLoginDataSource remoteLoginDataSource;
        Object objLoginAssertion;
        p0 p0Var;
        Activity activity;
        String str;
        int i;
        Object objLogin;
        String str2;
        EditText editText2;
        Function1<Boolean, Void> function3;
        final Activity activity2;
        p0 p0Var2 = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                final Activity activity3 = this.$activity;
                String str3 = this.$username;
                editText = this.$editText;
                function2 = this.$callback;
                Result.Companion companion = Result.Companion;
                activity3.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$0$0(activity3);
                    }
                });
                Application application = activity3.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
                hKDLCoreComponent = ((HKDLCoreComponentProvider) application).getHKDLCoreComponent();
                networkManager = hKDLCoreComponent.manager().getCommonResource().getNetworkManager();
                remoteLoginDataSource = new RemoteLoginDataSource(networkManager);
                LoginAssertionRequest loginAssertionRequest = new LoginAssertionRequest(str3);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.L$1 = activity3;
                this.L$2 = str3;
                this.L$3 = editText;
                this.L$4 = function2;
                this.L$5 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.L$6 = SpillingKt.nullOutSpilledVariable(networkManager);
                this.L$7 = SpillingKt.nullOutSpilledVariable(hKDLCoreComponent);
                this.L$8 = remoteLoginDataSource;
                this.I$0 = 0;
                this.label = 1;
                objLoginAssertion = remoteLoginDataSource.loginAssertion(loginAssertionRequest, this);
                if (objLoginAssertion != coroutine_suspended) {
                    p0Var = p0Var2;
                    activity = activity3;
                    str = str3;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                int i3 = this.I$0;
                RemoteLoginDataSource remoteLoginDataSource2 = (RemoteLoginDataSource) this.L$8;
                HKDLCoreComponent hKDLCoreComponent2 = (HKDLCoreComponent) this.L$7;
                NetworkManager networkManager2 = (NetworkManager) this.L$6;
                p0 p0Var3 = (p0) this.L$5;
                Function1<Boolean, Void> function4 = (Function1) this.L$4;
                EditText editText3 = (EditText) this.L$3;
                String str4 = (String) this.L$2;
                activity = (androidx.appcompat.app.d) this.L$1;
                ResultKt.throwOnFailure(obj);
                networkManager = networkManager2;
                editText = editText3;
                p0Var = p0Var3;
                function2 = function4;
                hKDLCoreComponent = hKDLCoreComponent2;
                i = i3;
                str = str4;
                remoteLoginDataSource = remoteLoginDataSource2;
                objLoginAssertion = obj;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Function1<Boolean, Void> function5 = (Function1) this.L$4;
                EditText editText4 = (EditText) this.L$3;
                String str5 = (String) this.L$2;
                Activity activity4 = (androidx.appcompat.app.d) this.L$1;
                ResultKt.throwOnFailure(obj);
                str2 = str5;
                activity2 = activity4;
                function3 = function5;
                editText2 = editText4;
                objLogin = obj;
            }
            HKDLProfileUtils.storePortalToken(((ProfileLoginResponse) objLogin).getAccessToken(), activity2.getApplicationContext());
            activity2.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.h
                @Override // java.lang.Runnable
                public final void run() {
                    BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$0$1(activity2);
                }
            });
            obj2 = Result.constructor-impl(kotlinx.coroutines.i.d(BiometricUtils.mainScope, (CoroutineContext) null, (r0) null, new BiometricUtils$toggleOn$dialog$1$1$1$3(activity2, str2, editText2, function3, null), 3, (Object) null));
            dVar = this.$activity;
            function1 = this.$callback;
            th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                th.printStackTrace();
                if (th instanceof CustomError) {
                    dVar.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$1$0(dVar, th);
                        }
                    });
                } else {
                    dVar.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$1$1(dVar);
                        }
                    });
                }
                BiometricUtils.INSTANCE.setIsBiometricAuthenticated(dVar, false);
                dVar.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$1$2(dVar);
                    }
                });
                function1.invoke(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
            ProfileLoginAssertionResponse profileLoginAssertionResponse = (ProfileLoginAssertionResponse) objLoginAssertion;
            LoginRequest loginRequest = new LoginRequest(profileLoginAssertionResponse.getLoginToken(), str, editText.getText().toString());
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
            this.L$1 = activity;
            this.L$2 = str;
            this.L$3 = editText;
            this.L$4 = function2;
            this.L$5 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$6 = SpillingKt.nullOutSpilledVariable(networkManager);
            this.L$7 = SpillingKt.nullOutSpilledVariable(hKDLCoreComponent);
            this.L$8 = SpillingKt.nullOutSpilledVariable(remoteLoginDataSource);
            this.L$9 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
            this.I$0 = i;
            this.label = 2;
            objLogin = remoteLoginDataSource.login(loginRequest, this);
            if (objLogin != coroutine_suspended) {
                str2 = str;
                editText2 = editText;
                function3 = function2;
                activity2 = activity;
                HKDLProfileUtils.storePortalToken(((ProfileLoginResponse) objLogin).getAccessToken(), activity2.getApplicationContext());
                activity2.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$0$1(activity2);
                    }
                });
                obj2 = Result.constructor-impl(kotlinx.coroutines.i.d(BiometricUtils.mainScope, (CoroutineContext) null, (r0) null, new BiometricUtils$toggleOn$dialog$1$1$1$3(activity2, str2, editText2, function3, null), 3, (Object) null));
                dVar = this.$activity;
                function1 = this.$callback;
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    th.printStackTrace();
                    if (th instanceof CustomError) {
                        dVar.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.i
                            @Override // java.lang.Runnable
                            public final void run() {
                                BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$1$0(dVar, th);
                            }
                        });
                    } else {
                        dVar.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.j
                            @Override // java.lang.Runnable
                            public final void run() {
                                BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$1$1(dVar);
                            }
                        });
                    }
                    BiometricUtils.INSTANCE.setIsBiometricAuthenticated(dVar, false);
                    dVar.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            BiometricUtils$toggleOn$dialog$1$1.invokeSuspend$lambda$1$2(dVar);
                        }
                    });
                    function1.invoke(Boxing.boxBoolean(false));
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
