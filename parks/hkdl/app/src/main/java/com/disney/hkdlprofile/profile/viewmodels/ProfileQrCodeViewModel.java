package com.disney.hkdlprofile.profile.viewmodels;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s1;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.common.HKDLProfileBaseViewModel;
import com.disney.hkdlprofile.data.datasource.RemoteQrCodeDataSource;
import com.disney.hkdlprofile.di.HKDLProfileComponent;
import com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider;
import com.disney.hkdlprofile.domain.HKDLUseCaseManager;
import com.disney.hkdlprofile.domain.ProfileResourceUseCase;
import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.disney.hkdlprofile.network.ApiStatus;
import com.disney.hkdlprofile.profile.apimodels.GetQrCodeResponse;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import javax.inject.Inject;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import to.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R#\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001c8\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001f¨\u0006'"}, d2 = {"Lcom/disney/hkdlprofile/profile/viewmodels/ProfileQrCodeViewModel;", "Lcom/disney/hkdlprofile/common/HKDLProfileBaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "disneyId", "", "setDisneyId", "(Ljava/lang/String;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "getQrCode", "(Landroid/content/Context;)V", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlProfileConfiguration", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "getHkdlProfileConfiguration", "()Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "setHkdlProfileConfiguration", "(Lcom/disney/hkdlprofile/HKDLProfileConfiguration;)V", "Lcom/disney/hkdlprofile/domain/ProfileResourceUseCase;", "profileResourceUseCase", "Lcom/disney/hkdlprofile/domain/ProfileResourceUseCase;", "Landroidx/lifecycle/r0;", "_disneyId", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/m0;", "getDisneyId", "()Landroidx/lifecycle/m0;", "Lto/b;", "Lcom/disney/hkdlprofile/network/ApiStatus;", "Lcom/disney/hkdlprofile/profile/apimodels/GetQrCodeResponse;", "_apiStatus", "Lto/b;", "apiStatus", "getApiStatus", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileQrCodeViewModel extends HKDLProfileBaseViewModel {
    private final b<ApiStatus<GetQrCodeResponse>> _apiStatus;
    private final r0<String> _disneyId;
    private final m0<ApiStatus<GetQrCodeResponse>> apiStatus;
    private final m0<String> disneyId;

    @Inject
    public HKDLProfileConfiguration hkdlProfileConfiguration;
    private final ProfileResourceUseCase profileResourceUseCase;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.profile.viewmodels.ProfileQrCodeViewModel$getQrCode$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.profile.viewmodels.ProfileQrCodeViewModel$getQrCode$1", f = "ProfileQrCodeViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {55, 58}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "localApplication", "profileComponent", "manager", "$i$a$-runCatching-ProfileQrCodeViewModel$getQrCode$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "localApplication", "profileComponent", "manager", "profileA2sAccessToken", "$i$a$-runCatching-ProfileQrCodeViewModel$getQrCode$1$1"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ProfileQrCodeViewModel.this.new AnonymousClass1(this.$context, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0121  */
        /* JADX WARN: Code duplicated, block: B:35:0x0128  */
        /* JADX WARN: Code duplicated, block: B:36:0x0139  */
        /* JADX WARN: Code duplicated, block: B:38:0x013f  */
        /* JADX WARN: Code duplicated, block: B:39:0x015f  */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            final ProfileQrCodeViewModel profileQrCodeViewModel;
            final Context context;
            final Throwable th;
            Object application;
            HKDLProfileComponent hKDLProfileUiComponent;
            ProfileQrCodeViewModel profileQrCodeViewModel2;
            HKDLUseCaseManager hKDLUseCaseManager;
            int i;
            p0 p0Var;
            ProfileQrCodeViewModel profileQrCodeViewModel3;
            p0 p0Var2 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProfileQrCodeViewModel profileQrCodeViewModel4 = ProfileQrCodeViewModel.this;
                    Result.Companion companion = Result.Companion;
                    application = profileQrCodeViewModel4.getApplication();
                    Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider");
                    hKDLProfileUiComponent = ((HKDLProfileUIComponentProvider) application).getHKDLProfileUiComponent();
                    HKDLUseCaseManager hkdlUseCaseManager = hKDLProfileUiComponent.hkdlUseCaseManager();
                    ProfileUseCase profileUseCase = hkdlUseCaseManager.getProfileUseCase();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$1 = profileQrCodeViewModel4;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(application);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(hKDLProfileUiComponent);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(hkdlUseCaseManager);
                    this.I$0 = 0;
                    this.label = 1;
                    Object profileA2sAccessToken = profileUseCase.getProfileA2sAccessToken(this);
                    if (profileA2sAccessToken != coroutine_suspended) {
                        profileQrCodeViewModel2 = profileQrCodeViewModel4;
                        obj = profileA2sAccessToken;
                        hKDLUseCaseManager = hkdlUseCaseManager;
                        i = 0;
                        p0Var = p0Var2;
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    i = this.I$0;
                    hKDLUseCaseManager = (HKDLUseCaseManager) this.L$5;
                    hKDLProfileUiComponent = (HKDLProfileComponent) this.L$4;
                    application = (Application) this.L$3;
                    p0Var = (p0) this.L$2;
                    profileQrCodeViewModel2 = (ProfileQrCodeViewModel) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    profileQrCodeViewModel3 = (ProfileQrCodeViewModel) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                profileQrCodeViewModel3._apiStatus.postValue(new ApiStatus.Success((GetQrCodeResponse) obj));
                obj2 = Result.constructor-impl(Unit.INSTANCE);
                profileQrCodeViewModel = ProfileQrCodeViewModel.this;
                context = this.$context;
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    th.printStackTrace();
                    if (th instanceof SessionExpiredError) {
                        profileQrCodeViewModel.getHkdlProfileConfiguration().getHkdllProfileServiceProvider().sendSignOut(context, new HKDLDAPICallInterface() { // from class: com.disney.hkdlprofile.profile.viewmodels.ProfileQrCodeViewModel$getQrCode$1$2$1
                            @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
                            public void onFailure(String string) {
                                profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), th));
                            }

                            @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
                            public void onSuccess(String string) {
                                profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), th));
                            }
                        });
                    } else if (th instanceof A2SAccessTokenNotFoundError) {
                        profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), new SessionExpiredError((Throwable) null, (AkamaiUDSErrorResponse) null, ViewKt.localize(context, "RUNTIME_EXCEPTION"), (String) null, 11, (DefaultConstructorMarker) null)));
                    } else {
                        profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), null, 2, null));
                    }
                }
                return Unit.INSTANCE;
                String str = (String) obj;
                if (str == null) {
                    throw new A2SAccessTokenNotFoundError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
                }
                profileQrCodeViewModel2._apiStatus.postValue(ApiStatus.Loading.INSTANCE);
                ProfileResourceUseCase profileResourceUseCase = profileQrCodeViewModel2.profileResourceUseCase;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.L$1 = profileQrCodeViewModel2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$3 = SpillingKt.nullOutSpilledVariable(application);
                this.L$4 = SpillingKt.nullOutSpilledVariable(hKDLProfileUiComponent);
                this.L$5 = SpillingKt.nullOutSpilledVariable(hKDLUseCaseManager);
                this.L$6 = SpillingKt.nullOutSpilledVariable(str);
                this.I$0 = i;
                this.label = 2;
                obj = profileResourceUseCase.qrCode(str, 261, 261, this);
                if (obj != coroutine_suspended) {
                    profileQrCodeViewModel3 = profileQrCodeViewModel2;
                    profileQrCodeViewModel3._apiStatus.postValue(new ApiStatus.Success((GetQrCodeResponse) obj));
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                    profileQrCodeViewModel = ProfileQrCodeViewModel.this;
                    context = this.$context;
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        th.printStackTrace();
                        if (th instanceof SessionExpiredError) {
                            profileQrCodeViewModel.getHkdlProfileConfiguration().getHkdllProfileServiceProvider().sendSignOut(context, new HKDLDAPICallInterface() { // from class: com.disney.hkdlprofile.profile.viewmodels.ProfileQrCodeViewModel$getQrCode$1$2$1
                                @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
                                public void onFailure(String string) {
                                    profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), th));
                                }

                                @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
                                public void onSuccess(String string) {
                                    profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), th));
                                }
                            });
                        } else if (th instanceof A2SAccessTokenNotFoundError) {
                            profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), new SessionExpiredError((Throwable) null, (AkamaiUDSErrorResponse) null, ViewKt.localize(context, "RUNTIME_EXCEPTION"), (String) null, 11, (DefaultConstructorMarker) null)));
                        } else {
                            profileQrCodeViewModel._apiStatus.postValue(new ApiStatus.Error(ViewKt.localize(context, "RUNTIME_EXCEPTION"), null, 2, null));
                        }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileQrCodeViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.profileResourceUseCase = new ProfileResourceUseCase(new RemoteQrCodeDataSource(getNetworkManager()));
        r0<String> r0Var = new r0<>();
        this._disneyId = r0Var;
        this.disneyId = r0Var;
        b<ApiStatus<GetQrCodeResponse>> bVar = new b<>();
        this._apiStatus = bVar;
        this.apiStatus = bVar;
        Context applicationContext = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        getQrCode(applicationContext);
    }

    public final m0<ApiStatus<GetQrCodeResponse>> getApiStatus() {
        return this.apiStatus;
    }

    public final m0<String> getDisneyId() {
        return this.disneyId;
    }

    public final HKDLProfileConfiguration getHkdlProfileConfiguration() {
        HKDLProfileConfiguration hKDLProfileConfiguration = this.hkdlProfileConfiguration;
        if (hKDLProfileConfiguration != null) {
            return hKDLProfileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hkdlProfileConfiguration");
        return null;
    }

    public final void getQrCode(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        i.d(s1.a(this), g1.b(), (kotlinx.coroutines.r0) null, new AnonymousClass1(context, null), 2, (Object) null);
    }

    public final void setDisneyId(String disneyId) {
        Intrinsics.checkNotNullParameter(disneyId, "disneyId");
        this._disneyId.postValue(disneyId);
    }

    public final void setHkdlProfileConfiguration(HKDLProfileConfiguration hKDLProfileConfiguration) {
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "<set-?>");
        this.hkdlProfileConfiguration = hKDLProfileConfiguration;
    }
}
