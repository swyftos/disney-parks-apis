package com.disney.hkdlprofile.login.viewmodels;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.q;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.StandardRegexKey;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.data.model.AuthorizeData;
import com.disney.hkdlprofile.di.HKDLProfileComponent;
import com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider;
import com.disney.hkdlprofile.domain.HKDLUseCaseManager;
import com.disney.hkdlprofile.domain.TranslationUseCase;
import com.disney.hkdlprofile.domain.WebLoginUseCase;
import com.disney.hkdlprofile.login.viewmodels.entity.LoginAPIError;
import com.disney.hkdlprofile.login.viewmodels.entity.LoginInfo;
import com.disney.hkdlprofile.login.viewmodels.entity.LoginResult;
import com.disney.hkdlprofile.login.viewmodels.entity.TokenMigrationError;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse;
import com.disney.hkdlprofile.weblogin.EmptyStatus;
import com.disney.hkdlprofile.weblogin.WebLoginActivity;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import javax.inject.Inject;
import kn0.g;
import kn0.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.i;
import ln0.k;
import ln0.s0;
import qm.n;
import t5.c;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 I2\u00020\u0001:\u0001IB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020,0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010.R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190/8\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00102R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010.R\u001f\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060/8\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u00102R%\u0010<\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00100\u00100:8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00190?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020D0?8\u0006¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010CR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020D0?8\u0006¢\u0006\f\n\u0004\bG\u0010A\u001a\u0004\bH\u0010C¨\u0006J"}, d2 = {"Lcom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "webLoginUseCase", "Lcom/disney/hkdlprofile/domain/TranslationUseCase;", "translationUseCase", "", "signOutIfNeeded", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/hkdlprofile/domain/WebLoginUseCase;Lcom/disney/hkdlprofile/domain/TranslationUseCase;ZLqm/n;)V", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", UXProxyConstants.SemanticAction.STATUS_KEY, "", "onResourceStateChanged", "(Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;)V", "Lkotlinx/coroutines/l0;", "dispatcher", "configure", "(Lkotlinx/coroutines/l0;)V", "", "userName", "password", "login", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/l0;)V", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "Lcom/disney/hkdlprofile/domain/TranslationUseCase;", "Z", "Lqm/n;", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlProfileConfiguration", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "getHkdlProfileConfiguration", "()Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "setHkdlProfileConfiguration", "(Lcom/disney/hkdlprofile/HKDLProfileConfiguration;)V", "Lln0/d0;", "", "_isLoading", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "isLoading", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_returnUrl", "returnUrl", "getReturnUrl", "Lcom/disney/hkdlprofile/weblogin/EmptyStatus;", "_emptyViewStatus", "emptyViewStatus", "getEmptyViewStatus", "Lln0/i;", "kotlin.jvm.PlatformType", "isResourceUpdated", "Lln0/i;", "()Lln0/i;", "Lkn0/g;", "errorBannerChannel", "Lkn0/g;", "getErrorBannerChannel", "()Lkn0/g;", "Lcom/disney/hkdlprofile/login/viewmodels/entity/LoginResult;", "loginResultChannel", "getLoginResultChannel", "onConfigurationFailed", "getOnConfigurationFailed", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthLoginViewModel extends r1 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String GENERAL_EXCEPTION = "RUNTIME_EXCEPTION";
    private final d0<EmptyStatus> _emptyViewStatus;
    private final d0<Integer> _isLoading;
    private final d0<String> _returnUrl;
    private final Context applicationContext;
    private final HKDLCommonResourceManager commonResourceManager;
    private final n crashHelper;
    private final StateFlow<EmptyStatus> emptyViewStatus;
    private final g<String> errorBannerChannel;

    @Inject
    public HKDLProfileConfiguration hkdlProfileConfiguration;
    private final StateFlow<Integer> isLoading;
    private final i<CommonResourceStatus> isResourceUpdated;
    private final g<LoginResult> loginResultChannel;
    private final g<LoginResult> onConfigurationFailed;
    private final StateFlow<String> returnUrl;
    private final boolean signOutIfNeeded;
    private final TranslationUseCase translationUseCase;
    private final WebLoginUseCase webLoginUseCase;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel$Companion;", "", "<init>", "()V", "", "signOutIfNeeded", "Landroidx/lifecycle/u1$c;", "provideFactory", "(Z)Landroidx/lifecycle/u1$c;", "", "GENERAL_EXCEPTION", "Ljava/lang/String;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAuthLoginViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthLoginViewModel.kt\ncom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel$Companion\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,246:1\n32#2:247\n69#2,2:248\n*S KotlinDebug\n*F\n+ 1 AuthLoginViewModel.kt\ncom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel$Companion\n*L\n50#1:247\n51#1:248,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ u1.c provideFactory$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.provideFactory(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AuthLoginViewModel provideFactory$lambda$0$0(boolean z, t5.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
            Object objA = aVar.a(u1.a.e);
            if (objA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            HKDLCoreComponentProvider hKDLCoreComponentProvider = (Application) objA;
            Intrinsics.checkNotNull(hKDLCoreComponentProvider, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
            HKDLCoreComponent hKDLCoreComponent = hKDLCoreComponentProvider.getHKDLCoreComponent();
            HKDLProfileComponent hKDLProfileUiComponent = ((HKDLProfileUIComponentProvider) hKDLCoreComponentProvider).getHKDLProfileUiComponent();
            HKDLUseCaseManager hkdlUseCaseManager = hKDLProfileUiComponent.hkdlUseCaseManager();
            n nVarHkdlCrashHelper = hKDLProfileUiComponent.hkdlCrashHelper();
            Context applicationContext = hKDLCoreComponentProvider.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new AuthLoginViewModel(applicationContext, hKDLCoreComponent.manager().getCommonResource(), hkdlUseCaseManager.getWebLoginUseCase(), hkdlUseCaseManager.getTranslationUseCase(), z, nVarHkdlCrashHelper);
        }

        public final u1.c provideFactory(final boolean signOutIfNeeded) {
            c cVar = new c();
            cVar.a(Reflection.getOrCreateKotlinClass(AuthLoginViewModel.class), new Function1() { // from class: com.disney.hkdlprofile.login.viewmodels.a
                public final Object invoke(Object obj) {
                    return AuthLoginViewModel.Companion.provideFactory$lambda$0$0(signOutIfNeeded, (t5.a) obj);
                }
            });
            return cVar.b();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel$configure$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel$configure$1", f = "AuthLoginViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6}, l = {Barcode.ITF, 133, 135, 136, 144, 145, 149}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "$i$a$-runCatching-AuthLoginViewModel$configure$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "$i$a$-runCatching-AuthLoginViewModel$configure$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "$i$a$-runCatching-AuthLoginViewModel$configure$1$1", "isMigrationSuccess", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "$i$a$-runCatching-AuthLoginViewModel$configure$1$1", "isMigrationSuccess", "$this$launch", "it", "$i$a$-onFailure-AuthLoginViewModel$configure$1$2", "$this$launch", "it", "$i$a$-onFailure-AuthLoginViewModel$configure$1$2", "$this$launch", "it", "$i$a$-onFailure-AuthLoginViewModel$configure$1$2"}, s = {"L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "L$4", "I$0", "L$0", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$3", "I$0", "L$0", "L$3", "I$0", "L$0", "L$3", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nAuthLoginViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthLoginViewModel.kt\ncom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel$configure$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
    static final class C01651 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;

        C01651(Continuation<? super C01651> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01651 c01651 = AuthLoginViewModel.this.new C01651(continuation);
            c01651.L$0 = obj;
            return c01651;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0113  */
        /* JADX WARN: Code duplicated, block: B:33:0x0115  */
        /* JADX WARN: Code duplicated, block: B:36:0x0125 A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:9:0x0043, B:42:0x0184, B:14:0x005f, B:39:0x0152, B:17:0x0076, B:34:0x011d, B:36:0x0125, B:21:0x008e, B:30:0x00e1, B:24:0x0097, B:26:0x00bb, B:44:0x018c, B:45:0x0193), top: B:67:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:38:0x0150  */
        /* JADX WARN: Code duplicated, block: B:39:0x0152 A[Catch: all -> 0x0048, PHI: r2 r6 r7 r8 r9 r10
  0x0152: PHI (r2v16 boolean) = (r2v14 boolean), (r2v18 boolean) binds: [B:37:0x014e, B:14:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r6v16 int) = (r6v13 int), (r6v17 int) binds: [B:37:0x014e, B:14:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r7v11 java.lang.String) = (r7v7 java.lang.String), (r7v14 java.lang.String) binds: [B:37:0x014e, B:14:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r8v14 java.lang.String) = (r8v10 java.lang.String), (r8v17 java.lang.String) binds: [B:37:0x014e, B:14:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r9v8 kotlinx.coroutines.p0) = (r9v4 kotlinx.coroutines.p0), (r9v11 kotlinx.coroutines.p0) binds: [B:37:0x014e, B:14:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r10v9 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel) = 
  (r10v7 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
  (r10v12 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
 binds: [B:37:0x014e, B:14:0x005f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0048, blocks: (B:9:0x0043, B:42:0x0184, B:14:0x005f, B:39:0x0152, B:17:0x0076, B:34:0x011d, B:36:0x0125, B:21:0x008e, B:30:0x00e1, B:24:0x0097, B:26:0x00bb, B:44:0x018c, B:45:0x0193), top: B:67:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0182  */
        /* JADX WARN: Code duplicated, block: B:42:0x0184 A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:9:0x0043, B:42:0x0184, B:14:0x005f, B:39:0x0152, B:17:0x0076, B:34:0x011d, B:36:0x0125, B:21:0x008e, B:30:0x00e1, B:24:0x0097, B:26:0x00bb, B:44:0x018c, B:45:0x0193), top: B:67:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01a7  */
        /* JADX WARN: Code duplicated, block: B:51:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:53:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:57:0x01e5 A[PHI: r2 r4 r7 r13
  0x01e5: PHI (r2v3 java.lang.Throwable) = (r2v2 java.lang.Throwable), (r2v26 java.lang.Throwable) binds: [B:55:0x01e2, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:55:0x01e2, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r7v1 java.lang.Object) = (r7v0 java.lang.Object), (r7v15 java.lang.Object) binds: [B:55:0x01e2, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r13v7 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel) = 
  (r13v5 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
  (r13v31 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
 binds: [B:55:0x01e2, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:61:0x020c  */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0207, code lost:
        
            if (r6.o(r8, r12) == r1) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x020a, code lost:
        
            r0 = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0230, code lost:
        
            if (r3.o(r6, r12) == r1) goto L63;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            AuthLoginViewModel authLoginViewModel;
            Throwable th;
            Throwable cause;
            WebLoginUseCase webLoginUseCase;
            AuthLoginViewModel authLoginViewModel2;
            String standardRegex;
            p0 p0Var;
            int i;
            String str;
            Object obj4;
            String str2;
            p0 p0Var2;
            AuthLoginViewModel authLoginViewModel3;
            String str3;
            int i2;
            boolean zBooleanValue;
            WebLoginUseCase webLoginUseCase2;
            g<LoginResult> loginResultChannel;
            LoginResult loginResult;
            p0 p0Var3 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = 0;
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        authLoginViewModel2 = AuthLoginViewModel.this;
                        Result.Companion companion = Result.Companion;
                        authLoginViewModel2._isLoading.setValue(Boxing.boxInt(0));
                        authLoginViewModel2._emptyViewStatus.setValue((Object) null);
                        standardRegex = authLoginViewModel2.commonResourceManager.getStandardRegex(StandardRegexKey.MobileGetA2sReturnUrl.INSTANCE);
                        if (StringsKt.isBlank(standardRegex)) {
                            throw new IllegalArgumentException("Blank regex");
                        }
                        WebLoginUseCase webLoginUseCase3 = authLoginViewModel2.webLoginUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.L$1 = authLoginViewModel2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(standardRegex);
                        this.I$0 = 0;
                        this.label = 1;
                        obj = webLoginUseCase3.fetchReturnUrl(standardRegex, this);
                        if (obj != coroutine_suspended) {
                            p0Var = p0Var3;
                            i = 0;
                            str = (String) obj;
                            authLoginViewModel2._returnUrl.setValue(str);
                            WebLoginUseCase webLoginUseCase4 = authLoginViewModel2.webLoginUseCase;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.L$1 = authLoginViewModel2;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(standardRegex);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(str);
                            this.I$0 = i;
                            this.label = 2;
                            obj4 = webLoginUseCase4.tokenMigration(str, this);
                            if (obj4 == coroutine_suspended) {
                                p0 p0Var4 = p0Var;
                                str2 = str;
                                obj = obj4;
                                p0Var2 = p0Var4;
                                authLoginViewModel3 = authLoginViewModel2;
                                str3 = standardRegex;
                                i2 = i;
                                zBooleanValue = ((Boolean) obj).booleanValue();
                                if (!zBooleanValue) {
                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                    obj3 = obj2;
                                    authLoginViewModel = AuthLoginViewModel.this;
                                    th = Result.exceptionOrNull-impl(obj3);
                                    if (th != null) {
                                        authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                                        if (!(th instanceof TokenMigrationError)) {
                                            th.getMessage();
                                            g<LoginResult> onConfigurationFailed = authLoginViewModel.getOnConfigurationFailed();
                                            LoginResult loginResult2 = LoginResult.FAILED;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$1 = obj3;
                                            this.L$2 = authLoginViewModel;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                            this.L$4 = null;
                                            this.I$0 = 0;
                                            this.label = 7;
                                        } else {
                                            cause = ((TokenMigrationError) th).getCause();
                                            if (cause != null) {
                                                cause.getMessage();
                                            }
                                            webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$1 = obj3;
                                            this.L$2 = authLoginViewModel;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                            this.L$4 = null;
                                            this.I$0 = 0;
                                            this.label = 5;
                                            if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                                g<LoginResult> onConfigurationFailed2 = authLoginViewModel.getOnConfigurationFailed();
                                                LoginResult loginResult3 = LoginResult.FAILED;
                                                loginResult3.setNeedCleanUpOldToken(true);
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.L$1 = obj3;
                                                this.L$2 = authLoginViewModel;
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                this.I$0 = i3;
                                                this.label = 6;
                                            }
                                        }
                                        break;
                                    }
                                    AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                    return Unit.INSTANCE;
                                }
                                webLoginUseCase2 = authLoginViewModel3.webLoginUseCase;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.L$1 = authLoginViewModel3;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                                this.I$0 = i2;
                                this.Z$0 = zBooleanValue;
                                this.label = 3;
                                if (webLoginUseCase2.getHKDLUserProfile(this) != coroutine_suspended) {
                                    loginResultChannel = authLoginViewModel3.getLoginResultChannel();
                                    loginResult = LoginResult.SUCCESS;
                                    loginResult.setNeedCleanUpOldToken(true);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                    this.L$4 = null;
                                    this.I$0 = i2;
                                    this.Z$0 = zBooleanValue;
                                    this.label = 4;
                                    if (loginResultChannel.o(loginResult, this) == coroutine_suspended) {
                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                        obj3 = obj2;
                                        authLoginViewModel = AuthLoginViewModel.this;
                                        th = Result.exceptionOrNull-impl(obj3);
                                        if (th != null) {
                                            authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                                            if (!(th instanceof TokenMigrationError)) {
                                                th.getMessage();
                                                g<LoginResult> onConfigurationFailed3 = authLoginViewModel.getOnConfigurationFailed();
                                                LoginResult loginResult4 = LoginResult.FAILED;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.L$1 = obj3;
                                                this.L$2 = authLoginViewModel;
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                this.L$4 = null;
                                                this.I$0 = 0;
                                                this.label = 7;
                                            } else {
                                                cause = ((TokenMigrationError) th).getCause();
                                                if (cause != null) {
                                                    cause.getMessage();
                                                }
                                                webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.L$1 = obj3;
                                                this.L$2 = authLoginViewModel;
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                this.L$4 = null;
                                                this.I$0 = 0;
                                                this.label = 5;
                                                if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                                    g<LoginResult> onConfigurationFailed4 = authLoginViewModel.getOnConfigurationFailed();
                                                    LoginResult loginResult5 = LoginResult.FAILED;
                                                    loginResult5.setNeedCleanUpOldToken(true);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.L$1 = obj3;
                                                    this.L$2 = authLoginViewModel;
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                    this.I$0 = i3;
                                                    this.label = 6;
                                                }
                                            }
                                            break;
                                        }
                                        AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        i = this.I$0;
                        standardRegex = (String) this.L$3;
                        p0Var = (p0) this.L$2;
                        authLoginViewModel2 = (AuthLoginViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str = (String) obj;
                        authLoginViewModel2._returnUrl.setValue(str);
                        WebLoginUseCase webLoginUseCase5 = authLoginViewModel2.webLoginUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.L$1 = authLoginViewModel2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(standardRegex);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(str);
                        this.I$0 = i;
                        this.label = 2;
                        obj4 = webLoginUseCase5.tokenMigration(str, this);
                        if (obj4 == coroutine_suspended) {
                            p0 p0Var5 = p0Var;
                            str2 = str;
                            obj = obj4;
                            p0Var2 = p0Var5;
                            authLoginViewModel3 = authLoginViewModel2;
                            str3 = standardRegex;
                            i2 = i;
                            zBooleanValue = ((Boolean) obj).booleanValue();
                            if (!zBooleanValue) {
                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                obj3 = obj2;
                                authLoginViewModel = AuthLoginViewModel.this;
                                th = Result.exceptionOrNull-impl(obj3);
                                if (th != null) {
                                    authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                                    if (!(th instanceof TokenMigrationError)) {
                                        th.getMessage();
                                        g<LoginResult> onConfigurationFailed5 = authLoginViewModel.getOnConfigurationFailed();
                                        LoginResult loginResult6 = LoginResult.FAILED;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$1 = obj3;
                                        this.L$2 = authLoginViewModel;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                        this.L$4 = null;
                                        this.I$0 = 0;
                                        this.label = 7;
                                    } else {
                                        cause = ((TokenMigrationError) th).getCause();
                                        if (cause != null) {
                                            cause.getMessage();
                                        }
                                        webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$1 = obj3;
                                        this.L$2 = authLoginViewModel;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                        this.L$4 = null;
                                        this.I$0 = 0;
                                        this.label = 5;
                                        if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                            g<LoginResult> onConfigurationFailed6 = authLoginViewModel.getOnConfigurationFailed();
                                            LoginResult loginResult7 = LoginResult.FAILED;
                                            loginResult7.setNeedCleanUpOldToken(true);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$1 = obj3;
                                            this.L$2 = authLoginViewModel;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                            this.I$0 = i3;
                                            this.label = 6;
                                        }
                                    }
                                    break;
                                }
                                AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                return Unit.INSTANCE;
                            }
                            webLoginUseCase2 = authLoginViewModel3.webLoginUseCase;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.L$1 = authLoginViewModel3;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            this.I$0 = i2;
                            this.Z$0 = zBooleanValue;
                            this.label = 3;
                            if (webLoginUseCase2.getHKDLUserProfile(this) != coroutine_suspended) {
                                loginResultChannel = authLoginViewModel3.getLoginResultChannel();
                                loginResult = LoginResult.SUCCESS;
                                loginResult.setNeedCleanUpOldToken(true);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                this.L$4 = null;
                                this.I$0 = i2;
                                this.Z$0 = zBooleanValue;
                                this.label = 4;
                                if (loginResultChannel.o(loginResult, this) == coroutine_suspended) {
                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                    obj3 = obj2;
                                    authLoginViewModel = AuthLoginViewModel.this;
                                    th = Result.exceptionOrNull-impl(obj3);
                                    if (th != null) {
                                        authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                                        if (!(th instanceof TokenMigrationError)) {
                                            th.getMessage();
                                            g<LoginResult> onConfigurationFailed7 = authLoginViewModel.getOnConfigurationFailed();
                                            LoginResult loginResult8 = LoginResult.FAILED;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$1 = obj3;
                                            this.L$2 = authLoginViewModel;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                            this.L$4 = null;
                                            this.I$0 = 0;
                                            this.label = 7;
                                        } else {
                                            cause = ((TokenMigrationError) th).getCause();
                                            if (cause != null) {
                                                cause.getMessage();
                                            }
                                            webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$1 = obj3;
                                            this.L$2 = authLoginViewModel;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                            this.L$4 = null;
                                            this.I$0 = 0;
                                            this.label = 5;
                                            if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                                g<LoginResult> onConfigurationFailed8 = authLoginViewModel.getOnConfigurationFailed();
                                                LoginResult loginResult9 = LoginResult.FAILED;
                                                loginResult9.setNeedCleanUpOldToken(true);
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.L$1 = obj3;
                                                this.L$2 = authLoginViewModel;
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                this.I$0 = i3;
                                                this.label = 6;
                                            }
                                        }
                                        break;
                                    }
                                    AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        i = this.I$0;
                        String str4 = (String) this.L$4;
                        String str5 = (String) this.L$3;
                        p0 p0Var6 = (p0) this.L$2;
                        AuthLoginViewModel authLoginViewModel4 = (AuthLoginViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        authLoginViewModel3 = authLoginViewModel4;
                        p0Var2 = p0Var6;
                        str3 = str5;
                        str2 = str4;
                        i2 = i;
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        if (!zBooleanValue) {
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            obj3 = obj2;
                            authLoginViewModel = AuthLoginViewModel.this;
                            th = Result.exceptionOrNull-impl(obj3);
                            if (th != null) {
                                authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                                if (!(th instanceof TokenMigrationError)) {
                                    th.getMessage();
                                    g<LoginResult> onConfigurationFailed9 = authLoginViewModel.getOnConfigurationFailed();
                                    LoginResult loginResult10 = LoginResult.FAILED;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = obj3;
                                    this.L$2 = authLoginViewModel;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                    this.L$4 = null;
                                    this.I$0 = 0;
                                    this.label = 7;
                                } else {
                                    cause = ((TokenMigrationError) th).getCause();
                                    if (cause != null) {
                                        cause.getMessage();
                                    }
                                    webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = obj3;
                                    this.L$2 = authLoginViewModel;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                    this.L$4 = null;
                                    this.I$0 = 0;
                                    this.label = 5;
                                    if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                        g<LoginResult> onConfigurationFailed10 = authLoginViewModel.getOnConfigurationFailed();
                                        LoginResult loginResult11 = LoginResult.FAILED;
                                        loginResult11.setNeedCleanUpOldToken(true);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$1 = obj3;
                                        this.L$2 = authLoginViewModel;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                        this.I$0 = i3;
                                        this.label = 6;
                                    }
                                }
                                break;
                            }
                            AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                            return Unit.INSTANCE;
                        }
                        webLoginUseCase2 = authLoginViewModel3.webLoginUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.L$1 = authLoginViewModel3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                        this.I$0 = i2;
                        this.Z$0 = zBooleanValue;
                        this.label = 3;
                        if (webLoginUseCase2.getHKDLUserProfile(this) != coroutine_suspended) {
                            loginResultChannel = authLoginViewModel3.getLoginResultChannel();
                            loginResult = LoginResult.SUCCESS;
                            loginResult.setNeedCleanUpOldToken(true);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$4 = null;
                            this.I$0 = i2;
                            this.Z$0 = zBooleanValue;
                            this.label = 4;
                            if (loginResultChannel.o(loginResult, this) == coroutine_suspended) {
                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                obj3 = obj2;
                                authLoginViewModel = AuthLoginViewModel.this;
                                th = Result.exceptionOrNull-impl(obj3);
                                if (th != null) {
                                    authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                                    if (!(th instanceof TokenMigrationError)) {
                                        th.getMessage();
                                        g<LoginResult> onConfigurationFailed11 = authLoginViewModel.getOnConfigurationFailed();
                                        LoginResult loginResult12 = LoginResult.FAILED;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$1 = obj3;
                                        this.L$2 = authLoginViewModel;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                        this.L$4 = null;
                                        this.I$0 = 0;
                                        this.label = 7;
                                    } else {
                                        cause = ((TokenMigrationError) th).getCause();
                                        if (cause != null) {
                                            cause.getMessage();
                                        }
                                        webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$1 = obj3;
                                        this.L$2 = authLoginViewModel;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                        this.L$4 = null;
                                        this.I$0 = 0;
                                        this.label = 5;
                                        if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                            g<LoginResult> onConfigurationFailed12 = authLoginViewModel.getOnConfigurationFailed();
                                            LoginResult loginResult13 = LoginResult.FAILED;
                                            loginResult13.setNeedCleanUpOldToken(true);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$1 = obj3;
                                            this.L$2 = authLoginViewModel;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                            this.I$0 = i3;
                                            this.label = 6;
                                        }
                                    }
                                    break;
                                }
                                AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        zBooleanValue = this.Z$0;
                        i2 = this.I$0;
                        str2 = (String) this.L$4;
                        str3 = (String) this.L$3;
                        p0Var2 = (p0) this.L$2;
                        authLoginViewModel3 = (AuthLoginViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        loginResultChannel = authLoginViewModel3.getLoginResultChannel();
                        loginResult = LoginResult.SUCCESS;
                        loginResult.setNeedCleanUpOldToken(true);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$4 = null;
                        this.I$0 = i2;
                        this.Z$0 = zBooleanValue;
                        this.label = 4;
                        if (loginResultChannel.o(loginResult, this) == coroutine_suspended) {
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            obj3 = obj2;
                            authLoginViewModel = AuthLoginViewModel.this;
                            th = Result.exceptionOrNull-impl(obj3);
                            if (th != null) {
                                authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                                if (!(th instanceof TokenMigrationError)) {
                                    th.getMessage();
                                    g<LoginResult> onConfigurationFailed13 = authLoginViewModel.getOnConfigurationFailed();
                                    LoginResult loginResult14 = LoginResult.FAILED;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = obj3;
                                    this.L$2 = authLoginViewModel;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                    this.L$4 = null;
                                    this.I$0 = 0;
                                    this.label = 7;
                                } else {
                                    cause = ((TokenMigrationError) th).getCause();
                                    if (cause != null) {
                                        cause.getMessage();
                                    }
                                    webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = obj3;
                                    this.L$2 = authLoginViewModel;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                    this.L$4 = null;
                                    this.I$0 = 0;
                                    this.label = 5;
                                    if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                        g<LoginResult> onConfigurationFailed14 = authLoginViewModel.getOnConfigurationFailed();
                                        LoginResult loginResult15 = LoginResult.FAILED;
                                        loginResult15.setNeedCleanUpOldToken(true);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$1 = obj3;
                                        this.L$2 = authLoginViewModel;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                        this.I$0 = i3;
                                        this.label = 6;
                                    }
                                }
                                break;
                            }
                            AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 4:
                        ResultKt.throwOnFailure(obj);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        obj3 = obj2;
                        authLoginViewModel = AuthLoginViewModel.this;
                        th = Result.exceptionOrNull-impl(obj3);
                        if (th != null) {
                            authLoginViewModel.crashHelper.recordHandledException(new Exception(th));
                            if (!(th instanceof TokenMigrationError)) {
                                cause = ((TokenMigrationError) th).getCause();
                                if (cause != null) {
                                    cause.getMessage();
                                }
                                webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.L$1 = obj3;
                                this.L$2 = authLoginViewModel;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                this.L$4 = null;
                                this.I$0 = 0;
                                this.label = 5;
                                if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                    g<LoginResult> onConfigurationFailed15 = authLoginViewModel.getOnConfigurationFailed();
                                    LoginResult loginResult16 = LoginResult.FAILED;
                                    loginResult16.setNeedCleanUpOldToken(true);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = obj3;
                                    this.L$2 = authLoginViewModel;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                    this.I$0 = i3;
                                    this.label = 6;
                                }
                                break;
                            } else {
                                th.getMessage();
                                g<LoginResult> onConfigurationFailed16 = authLoginViewModel.getOnConfigurationFailed();
                                LoginResult loginResult17 = LoginResult.FAILED;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.L$1 = obj3;
                                this.L$2 = authLoginViewModel;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                this.L$4 = null;
                                this.I$0 = 0;
                                this.label = 7;
                                break;
                            }
                            return coroutine_suspended;
                        }
                        AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                        return Unit.INSTANCE;
                    case 5:
                        i3 = this.I$0;
                        th = (Throwable) this.L$3;
                        AuthLoginViewModel authLoginViewModel5 = (AuthLoginViewModel) this.L$2;
                        obj3 = this.L$1;
                        ResultKt.throwOnFailure(obj);
                        authLoginViewModel = authLoginViewModel5;
                        g<LoginResult> onConfigurationFailed17 = authLoginViewModel.getOnConfigurationFailed();
                        LoginResult loginResult18 = LoginResult.FAILED;
                        loginResult18.setNeedCleanUpOldToken(true);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.L$1 = obj3;
                        this.L$2 = authLoginViewModel;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                        this.I$0 = i3;
                        this.label = 6;
                        break;
                    case 6:
                    case 7:
                        AuthLoginViewModel authLoginViewModel6 = (AuthLoginViewModel) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        authLoginViewModel6._returnUrl.setValue((Object) null);
                        authLoginViewModel6._emptyViewStatus.setValue(EmptyStatus.SystemError);
                        AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel$login$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel$login$1", f = "AuthLoginViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9}, l = {181, 189, 199, 205, 207, 211, 213, 227, 233, 237}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "loginFailedMessage", "$this$invokeSuspend_u24lambda_u240_u240", "$i$a$-runCatching-AuthLoginViewModel$login$1$1", "$i$a$-runCatching-AuthLoginViewModel$login$1$1$assertionResponse$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "loginFailedMessage", "$this$invokeSuspend_u24lambda_u240_u242", "assertionResponse", "$i$a$-runCatching-AuthLoginViewModel$login$1$1", "$i$a$-runCatching-AuthLoginViewModel$login$1$1$response$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "loginFailedMessage", "response", "assertionResponse", "$i$a$-runCatching-AuthLoginViewModel$login$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "loginFailedMessage", "response", WebLoginActivity.KEY_JWT, "assertionResponse", "$i$a$-runCatching-AuthLoginViewModel$login$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "loginFailedMessage", "response", WebLoginActivity.KEY_JWT, "assertionResponse", "$i$a$-runCatching-AuthLoginViewModel$login$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "loginFailedMessage", "response", WebLoginActivity.KEY_JWT, "data", "assertionResponse", "$i$a$-runCatching-AuthLoginViewModel$login$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "loginFailedMessage", "response", WebLoginActivity.KEY_JWT, "data", "assertionResponse", "$i$a$-runCatching-AuthLoginViewModel$login$1$1", "$this$launch", "exception", "message", "$i$a$-onFailure-AuthLoginViewModel$login$1$2", "$this$launch", "exception", "message", "$i$a$-onFailure-AuthLoginViewModel$login$1$2", "$this$launch", "exception", "message", "$i$a$-onFailure-AuthLoginViewModel$login$1$2"}, s = {"L$0", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "L$0", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$3", "L$4", "I$0", "L$0", "L$2", "L$3", "I$0", "L$0", "L$3", "L$4", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nAuthLoginViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthLoginViewModel.kt\ncom/disney/hkdlprofile/login/viewmodels/AuthLoginViewModel$login$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
    static final class C01661 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $password;
        final /* synthetic */ String $userName;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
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
        C01661(String str, String str2, Continuation<? super C01661> continuation) {
            super(2, continuation);
            this.$userName = str;
            this.$password = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01661 c01661 = AuthLoginViewModel.this.new C01661(this.$userName, this.$password, continuation);
            c01661.L$0 = obj;
            return c01661;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x046a A[Catch: all -> 0x044a, TryCatch #4 {all -> 0x044a, blocks: (B:90:0x0442, B:87:0x03ea, B:84:0x03a1, B:94:0x044c, B:95:0x0455, B:96:0x0456, B:97:0x045f, B:98:0x0460, B:99:0x0469, B:100:0x046a, B:101:0x0473, B:102:0x0474, B:103:0x047d, B:104:0x047e, B:105:0x0487), top: B:131:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:109:0x049b  */
        /* JADX WARN: Code duplicated, block: B:111:0x04c3  */
        /* JADX WARN: Code duplicated, block: B:119:0x050b  */
        /* JADX WARN: Code duplicated, block: B:122:0x0510  */
        /* JADX WARN: Code duplicated, block: B:125:0x053a  */
        /* JADX WARN: Code duplicated, block: B:20:0x00e5 A[PHI: r0 r4 r5 r6 r7 r8 r9 r10 r11 r12 r13 r14
  0x00e5: PHI (r0v19 int) = (r0v18 int), (r0v87 int) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r4v7 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse) = 
  (r4v6 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
  (r4v54 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
 binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r5v9 java.lang.String) = (r5v8 java.lang.String), (r5v28 java.lang.String) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r6v5 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse) = 
  (r6v4 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse)
  (r6v34 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse)
 binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r7v13 java.lang.Object) = (r7v12 java.lang.Object), (r7v25 java.lang.Object) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v27 java.lang.String) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r9v4 java.lang.String) = (r9v3 java.lang.String), (r9v26 java.lang.String) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v25 java.lang.String) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r11v4 kotlinx.coroutines.p0) = (r11v3 kotlinx.coroutines.p0), (r11v24 kotlinx.coroutines.p0) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v24 java.lang.String) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r13v4 java.lang.String) = (r13v3 java.lang.String), (r13v24 java.lang.String) binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r14v4 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel) = 
  (r14v3 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
  (r14v16 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
 binds: [B:80:0x0394, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:54:0x0257 A[Catch: all -> 0x0078, TryCatch #3 {all -> 0x0078, blocks: (B:10:0x0071, B:15:0x00ad, B:18:0x00e0, B:82:0x0398, B:22:0x011d, B:79:0x0351, B:25:0x014a, B:76:0x030c, B:65:0x02b0, B:67:0x02b6, B:70:0x02bd, B:72:0x02c1, B:64:0x02a6, B:52:0x0251, B:54:0x0257, B:57:0x025e, B:51:0x0246, B:38:0x01d2, B:40:0x01e1, B:42:0x01f1, B:28:0x0189, B:62:0x029f, B:59:0x0263), top: B:131:0x000f, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x025d  */
        /* JADX WARN: Code duplicated, block: B:59:0x0263 A[Catch: all -> 0x0190, TRY_ENTER, TryCatch #0 {all -> 0x0190, blocks: (B:28:0x0189, B:62:0x029f, B:59:0x0263), top: B:131:0x000f, outer: #3 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x029d  */
        /* JADX WARN: Code duplicated, block: B:62:0x029f A[Catch: all -> 0x0190, PHI: r0 r4 r6 r8 r9 r10 r11 r12 r13 r14
  0x029f: PHI (r0v71 java.lang.Object) = (r0v56 java.lang.Object), (r0v84 java.lang.Object) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r4v47 int) = (r4v42 int), (r4v48 int) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r6v25 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse) = 
  (r6v21 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
  (r6v27 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
 binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r8v18 java.lang.String) = (r8v14 java.lang.String), (r8v20 java.lang.String) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r9v17 java.lang.String) = (r9v13 java.lang.String), (r9v19 java.lang.String) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r10v16 java.lang.String) = (r10v12 java.lang.String), (r10v18 java.lang.String) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r11v15 kotlinx.coroutines.p0) = (r11v11 kotlinx.coroutines.p0), (r11v17 kotlinx.coroutines.p0) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r12v15 java.lang.String) = (r12v11 java.lang.String), (r12v17 java.lang.String) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r13v15 java.lang.String) = (r13v11 java.lang.String), (r13v17 java.lang.String) binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x029f: PHI (r14v9 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel) = 
  (r14v8 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
  (r14v11 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
 binds: [B:60:0x029b, B:29:0x018c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0190, blocks: (B:28:0x0189, B:62:0x029f, B:59:0x0263), top: B:131:0x000f, outer: #3 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x02b6 A[Catch: all -> 0x0078, TryCatch #3 {all -> 0x0078, blocks: (B:10:0x0071, B:15:0x00ad, B:18:0x00e0, B:82:0x0398, B:22:0x011d, B:79:0x0351, B:25:0x014a, B:76:0x030c, B:65:0x02b0, B:67:0x02b6, B:70:0x02bd, B:72:0x02c1, B:64:0x02a6, B:52:0x0251, B:54:0x0257, B:57:0x025e, B:51:0x0246, B:38:0x01d2, B:40:0x01e1, B:42:0x01f1, B:28:0x0189, B:62:0x029f, B:59:0x0263), top: B:131:0x000f, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x02bc  */
        /* JADX WARN: Code duplicated, block: B:72:0x02c1 A[Catch: all -> 0x0078, TryCatch #3 {all -> 0x0078, blocks: (B:10:0x0071, B:15:0x00ad, B:18:0x00e0, B:82:0x0398, B:22:0x011d, B:79:0x0351, B:25:0x014a, B:76:0x030c, B:65:0x02b0, B:67:0x02b6, B:70:0x02bd, B:72:0x02c1, B:64:0x02a6, B:52:0x0251, B:54:0x0257, B:57:0x025e, B:51:0x0246, B:38:0x01d2, B:40:0x01e1, B:42:0x01f1, B:28:0x0189, B:62:0x029f, B:59:0x0263), top: B:131:0x000f, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:74:0x0304  */
        /* JADX WARN: Code duplicated, block: B:75:0x0306  */
        /* JADX WARN: Code duplicated, block: B:78:0x034f  */
        /* JADX WARN: Code duplicated, block: B:79:0x0351 A[Catch: all -> 0x0078, PHI: r0 r4 r5 r6 r8 r9 r10 r11 r12 r13 r14
  0x0351: PHI (r0v18 int) = (r0v17 int), (r0v86 int) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r4v6 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse) = 
  (r4v5 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
  (r4v52 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
 binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r5v8 java.lang.String) = (r5v7 java.lang.String), (r5v26 java.lang.String) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r6v4 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse) = 
  (r6v3 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse)
  (r6v32 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse)
 binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v25 java.lang.String) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v24 java.lang.String) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r10v3 java.lang.String) = (r10v2 java.lang.String), (r10v23 java.lang.String) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r11v3 kotlinx.coroutines.p0) = (r11v2 kotlinx.coroutines.p0), (r11v22 kotlinx.coroutines.p0) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v22 java.lang.String) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v22 java.lang.String) binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE]
  0x0351: PHI (r14v3 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel) = 
  (r14v2 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
  (r14v14 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
 binds: [B:77:0x034d, B:22:0x011d] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0078, blocks: (B:10:0x0071, B:15:0x00ad, B:18:0x00e0, B:82:0x0398, B:22:0x011d, B:79:0x0351, B:25:0x014a, B:76:0x030c, B:65:0x02b0, B:67:0x02b6, B:70:0x02bd, B:72:0x02c1, B:64:0x02a6, B:52:0x0251, B:54:0x0257, B:57:0x025e, B:51:0x0246, B:38:0x01d2, B:40:0x01e1, B:42:0x01f1, B:28:0x0189, B:62:0x029f, B:59:0x0263), top: B:131:0x000f, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x0396  */
        /* JADX WARN: Code duplicated, block: B:86:0x03e8  */
        /* JADX WARN: Code duplicated, block: B:87:0x03ea A[Catch: all -> 0x044a, PHI: r0 r4 r5 r6 r8 r9 r10 r11 r12 r13 r14 r15 r18
  0x03ea: PHI (r0v20 int) = (r0v19 int), (r0v88 int) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r4v9 java.lang.String) = (r4v8 java.lang.String), (r4v56 java.lang.String) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r5v11 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse) = 
  (r5v10 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
  (r5v30 com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse)
 binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r6v7 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel) = 
  (r6v6 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
  (r6v36 com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel)
 binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r8v7 com.disney.hkdlprofile.data.model.AuthorizeData) = (r8v6 com.disney.hkdlprofile.data.model.AuthorizeData), (r8v29 com.disney.hkdlprofile.data.model.AuthorizeData) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r9v6 java.lang.String) = (r9v5 java.lang.String), (r9v28 java.lang.String) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r10v6 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse) = 
  (r10v5 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse)
  (r10v27 com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse)
 binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r11v6 java.lang.String) = (r11v5 java.lang.String), (r11v26 java.lang.String) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r12v6 java.lang.String) = (r12v5 java.lang.String), (r12v26 java.lang.String) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r13v6 java.lang.String) = (r13v5 java.lang.String), (r13v26 java.lang.String) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r14v6 kotlinx.coroutines.p0) = (r14v5 kotlinx.coroutines.p0), (r14v18 kotlinx.coroutines.p0) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r15v19 java.lang.String) = (r15v18 java.lang.String), (r15v22 java.lang.String) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x03ea: PHI (r18v5 kotlinx.coroutines.p0) = (r18v4 kotlinx.coroutines.p0), (r18v13 kotlinx.coroutines.p0) binds: [B:85:0x03e6, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x044a, blocks: (B:90:0x0442, B:87:0x03ea, B:84:0x03a1, B:94:0x044c, B:95:0x0455, B:96:0x0456, B:97:0x045f, B:98:0x0460, B:99:0x0469, B:100:0x046a, B:101:0x0473, B:102:0x0474, B:103:0x047d, B:104:0x047e, B:105:0x0487), top: B:131:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:89:0x0440  */
        /* JADX WARN: Code duplicated, block: B:90:0x0442 A[Catch: all -> 0x044a, PHI: r18
  0x0442: PHI (r18v7 kotlinx.coroutines.p0) = (r18v5 kotlinx.coroutines.p0), (r18v14 kotlinx.coroutines.p0) binds: [B:88:0x043e, B:11:0x0074] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x044a, blocks: (B:90:0x0442, B:87:0x03ea, B:84:0x03a1, B:94:0x044c, B:95:0x0455, B:96:0x0456, B:97:0x045f, B:98:0x0460, B:99:0x0469, B:100:0x046a, B:101:0x0473, B:102:0x0474, B:103:0x047d, B:104:0x047e, B:105:0x0487), top: B:131:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:94:0x044c A[Catch: all -> 0x044a, TryCatch #4 {all -> 0x044a, blocks: (B:90:0x0442, B:87:0x03ea, B:84:0x03a1, B:94:0x044c, B:95:0x0455, B:96:0x0456, B:97:0x045f, B:98:0x0460, B:99:0x0469, B:100:0x046a, B:101:0x0473, B:102:0x0474, B:103:0x047d, B:104:0x047e, B:105:0x0487), top: B:131:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0456 A[Catch: all -> 0x044a, TryCatch #4 {all -> 0x044a, blocks: (B:90:0x0442, B:87:0x03ea, B:84:0x03a1, B:94:0x044c, B:95:0x0455, B:96:0x0456, B:97:0x045f, B:98:0x0460, B:99:0x0469, B:100:0x046a, B:101:0x0473, B:102:0x0474, B:103:0x047d, B:104:0x047e, B:105:0x0487), top: B:131:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:98:0x0460 A[Catch: all -> 0x044a, TryCatch #4 {all -> 0x044a, blocks: (B:90:0x0442, B:87:0x03ea, B:84:0x03a1, B:94:0x044c, B:95:0x0455, B:96:0x0456, B:97:0x045f, B:98:0x0460, B:99:0x0469, B:100:0x046a, B:101:0x0473, B:102:0x0474, B:103:0x047d, B:104:0x047e, B:105:0x0487), top: B:131:0x000f }] */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x0537, code lost:
        
            if (r0.o(r4, r20) == r3) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x0566, code lost:
        
            if (r4.cleanOldToken(r20) == r3) goto L127;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            p0 p0Var;
            Object obj3;
            ProfileLoginResponse profileLoginResponse;
            Object objFetchJWT;
            ProfileLoginResponse profileLoginResponse2;
            int i;
            ProfileLoginAssertionResponse profileLoginAssertionResponse;
            AuthLoginViewModel authLoginViewModel;
            String str;
            String str2;
            p0 p0Var2;
            String str3;
            String str4;
            String str5;
            String str6;
            WebLoginUseCase webLoginUseCase;
            Object objHandleA2SAuthCodeJwt;
            String str7;
            String str8;
            String str9;
            ProfileLoginAssertionResponse profileLoginAssertionResponse2;
            String str10;
            String str11;
            ProfileLoginResponse profileLoginResponse3;
            AuthLoginViewModel authLoginViewModel2;
            p0 p0Var3;
            String str12;
            AuthorizeData authorizeData;
            WebLoginUseCase webLoginUseCase2;
            g<LoginResult> loginResultChannel;
            LoginResult loginResult;
            Object obj4;
            AuthLoginViewModel authLoginViewModel3;
            Throwable th;
            Ref.ObjectRef objectRef;
            GenericError cause;
            g<LoginResult> loginResultChannel2;
            LoginResult loginResult2;
            int i2;
            Throwable error;
            String message;
            AuthLoginViewModel authLoginViewModel4;
            String str13;
            String str14;
            String str15;
            String standardRegex;
            String str16;
            p0 p0Var4;
            int i3;
            Object objLoginAssertion;
            Object obj5;
            ProfileLoginAssertionResponse profileLoginAssertionResponse3;
            Object objLogin;
            p0 p0Var5 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure(obj);
                                authLoginViewModel4 = AuthLoginViewModel.this;
                                str13 = this.$userName;
                                str14 = this.$password;
                                Result.Companion companion = Result.Companion;
                                str15 = (String) authLoginViewModel4._returnUrl.getValue();
                                if (str15 == null) {
                                    throw new IllegalArgumentException("returnUrl is null");
                                }
                                standardRegex = authLoginViewModel4.commonResourceManager.getStandardRegex(StandardRegexKey.MobileGetA2sAuthCodeJwt.INSTANCE);
                                if (StringsKt.isBlank(standardRegex)) {
                                    throw new IllegalArgumentException("Blank regex");
                                }
                                authLoginViewModel4._isLoading.setValue(Boxing.boxInt(0));
                                authLoginViewModel4._emptyViewStatus.setValue((Object) null);
                                str16 = "Error while login";
                                try {
                                    WebLoginUseCase webLoginUseCase3 = authLoginViewModel4.webLoginUseCase;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.L$1 = authLoginViewModel4;
                                    this.L$2 = str13;
                                    this.L$3 = str14;
                                    this.L$4 = p0Var5;
                                    this.L$5 = standardRegex;
                                    this.L$6 = str15;
                                    this.L$7 = "Error while login";
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.I$0 = 0;
                                    this.I$1 = 0;
                                    this.label = 1;
                                    objLoginAssertion = webLoginUseCase3.loginAssertion(str13, this);
                                    if (objLoginAssertion != coroutine_suspended) {
                                        p0Var4 = p0Var5;
                                        i3 = 0;
                                        obj5 = Result.constructor-impl((ProfileLoginAssertionResponse) objLoginAssertion);
                                        authLoginViewModel = authLoginViewModel4;
                                        str = str13;
                                        str2 = str14;
                                        p0Var2 = p0Var4;
                                        str3 = standardRegex;
                                        str4 = str15;
                                        str5 = str16;
                                        if (Result.exceptionOrNull-impl(obj5) == null) {
                                            throw new LoginAPIError(null, str5, 1, null);
                                        }
                                        if (Result.isFailure-impl(obj5)) {
                                            obj5 = null;
                                        }
                                        profileLoginAssertionResponse3 = (ProfileLoginAssertionResponse) obj5;
                                        if (profileLoginAssertionResponse3 != null) {
                                            throw new LoginAPIError(null, str5, 1, null);
                                        }
                                        WebLoginUseCase webLoginUseCase4 = authLoginViewModel.webLoginUseCase;
                                        String loginToken = profileLoginAssertionResponse3.getLoginToken();
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.L$1 = authLoginViewModel;
                                        this.L$2 = str;
                                        this.L$3 = str2;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.L$5 = str3;
                                        this.L$6 = str4;
                                        this.L$7 = str5;
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.L$9 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse3);
                                        this.I$0 = i3;
                                        this.I$1 = 0;
                                        this.label = 2;
                                        objLogin = webLoginUseCase4.login(loginToken, str, str2, this);
                                        if (objLogin == coroutine_suspended) {
                                            obj3 = Result.constructor-impl((ProfileLoginResponse) objLogin);
                                            if (Result.exceptionOrNull-impl(obj3) != null) {
                                                throw new LoginAPIError(null, str5, 1, null);
                                            }
                                            if (Result.isFailure-impl(obj3)) {
                                                obj3 = null;
                                            }
                                            profileLoginResponse = (ProfileLoginResponse) obj3;
                                            if (profileLoginResponse == null) {
                                                throw new LoginAPIError(null, str5, 1, null);
                                            }
                                            WebLoginUseCase webLoginUseCase5 = authLoginViewModel.webLoginUseCase;
                                            String accessToken = profileLoginResponse.getAccessToken();
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.L$1 = authLoginViewModel;
                                            this.L$2 = str;
                                            this.L$3 = str2;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse3);
                                            this.I$0 = i3;
                                            this.label = 3;
                                            objFetchJWT = webLoginUseCase5.fetchJWT(str4, accessToken, str3, this);
                                            if (objFetchJWT != coroutine_suspended) {
                                                ProfileLoginAssertionResponse profileLoginAssertionResponse4 = profileLoginAssertionResponse3;
                                                profileLoginResponse2 = profileLoginResponse;
                                                i = i3;
                                                profileLoginAssertionResponse = profileLoginAssertionResponse4;
                                                str6 = (String) objFetchJWT;
                                                webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.L$1 = authLoginViewModel;
                                                this.L$2 = str;
                                                this.L$3 = str2;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                                this.L$9 = str6;
                                                this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                                this.I$0 = i;
                                                this.label = 4;
                                                if (webLoginUseCase.cleanOldToken(this) == coroutine_suspended) {
                                                    WebLoginUseCase webLoginUseCase6 = authLoginViewModel.webLoginUseCase;
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.L$1 = authLoginViewModel;
                                                    this.L$2 = str;
                                                    this.L$3 = str2;
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                                    this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                                    this.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                                    this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                                    this.I$0 = i;
                                                    this.label = 5;
                                                    objHandleA2SAuthCodeJwt = webLoginUseCase6.handleA2SAuthCodeJwt(str6, this);
                                                    if (objHandleA2SAuthCodeJwt != coroutine_suspended) {
                                                        str7 = str2;
                                                        str8 = str4;
                                                        str9 = str6;
                                                        profileLoginAssertionResponse2 = profileLoginAssertionResponse;
                                                        str10 = str;
                                                        str11 = str3;
                                                        profileLoginResponse3 = profileLoginResponse2;
                                                        authLoginViewModel2 = authLoginViewModel;
                                                        p0Var3 = p0Var2;
                                                        str12 = str5;
                                                        authorizeData = (AuthorizeData) objHandleA2SAuthCodeJwt;
                                                        webLoginUseCase2 = authLoginViewModel2.webLoginUseCase;
                                                        p0Var = p0Var5;
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                        this.L$1 = authLoginViewModel2;
                                                        this.L$2 = str10;
                                                        this.L$3 = str7;
                                                        this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                        this.L$5 = SpillingKt.nullOutSpilledVariable(str11);
                                                        this.L$6 = SpillingKt.nullOutSpilledVariable(str8);
                                                        this.L$7 = SpillingKt.nullOutSpilledVariable(str12);
                                                        this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                                        this.L$9 = SpillingKt.nullOutSpilledVariable(str9);
                                                        this.L$10 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                                        this.L$11 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                                        this.I$0 = i;
                                                        this.label = 6;
                                                        if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                                                            loginResultChannel = authLoginViewModel2.getLoginResultChannel();
                                                            loginResult = LoginResult.SUCCESS;
                                                            loginResult.setLoginInfo(new LoginInfo(str10, str7));
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                                            this.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                                            this.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                                            this.L$5 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                                            this.L$6 = SpillingKt.nullOutSpilledVariable(str9);
                                                            this.L$7 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                                            this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                                            this.L$9 = null;
                                                            this.L$10 = null;
                                                            this.L$11 = null;
                                                            this.I$0 = i;
                                                            this.label = 7;
                                                            if (loginResultChannel.o(loginResult, this) != coroutine_suspended) {
                                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                obj4 = obj2;
                                                                authLoginViewModel3 = AuthLoginViewModel.this;
                                                                th = Result.exceptionOrNull-impl(obj4);
                                                                if (th != null) {
                                                                    authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                                                    th.getLocalizedMessage();
                                                                    objectRef = new Ref.ObjectRef();
                                                                    objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                                                    cause = th.getCause();
                                                                    if ((cause instanceof GenericError) && (error = cause.getError()) != null && (message = error.getMessage()) != null) {
                                                                        objectRef.element = message;
                                                                    }
                                                                    loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                                                    loginResult2 = LoginResult.FAILED;
                                                                    loginResult2.setErrorMessage((String) objectRef.element);
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                                    this.L$1 = obj4;
                                                                    this.L$2 = authLoginViewModel3;
                                                                    this.L$3 = th;
                                                                    this.L$4 = objectRef;
                                                                    this.L$5 = null;
                                                                    this.L$6 = null;
                                                                    this.L$7 = null;
                                                                    this.L$8 = null;
                                                                    this.L$9 = null;
                                                                    this.L$10 = null;
                                                                    this.L$11 = null;
                                                                    this.I$0 = 0;
                                                                    this.label = 8;
                                                                    if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                                                        i2 = 0;
                                                                        if (th instanceof LoginAPIError) {
                                                                            authLoginViewModel3._returnUrl.setValue((Object) null);
                                                                            WebLoginUseCase webLoginUseCase7 = authLoginViewModel3.webLoginUseCase;
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                                            this.L$1 = obj4;
                                                                            this.L$2 = authLoginViewModel3;
                                                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                                            this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                                            this.I$0 = i2;
                                                                            this.label = 10;
                                                                        } else {
                                                                            g<String> errorBannerChannel = authLoginViewModel3.getErrorBannerChannel();
                                                                            Object obj6 = objectRef.element;
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                                            this.L$1 = obj4;
                                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                                                            this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                                            this.L$4 = null;
                                                                            this.I$0 = i2;
                                                                            this.label = 9;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                                                return Unit.INSTANCE;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    p0Var4 = p0Var5;
                                    i3 = 0;
                                    Result.Companion companion2 = Result.Companion;
                                    obj5 = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                return coroutine_suspended;
                            case 1:
                                i3 = this.I$0;
                                str16 = (String) this.L$7;
                                str15 = (String) this.L$6;
                                standardRegex = (String) this.L$5;
                                p0Var4 = (p0) this.L$4;
                                str14 = (String) this.L$3;
                                str13 = (String) this.L$2;
                                authLoginViewModel4 = (AuthLoginViewModel) this.L$1;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    objLoginAssertion = obj;
                                    obj5 = Result.constructor-impl((ProfileLoginAssertionResponse) objLoginAssertion);
                                    break;
                                } catch (Throwable th3) {
                                    th = th3;
                                    Result.Companion companion3 = Result.Companion;
                                    obj5 = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                authLoginViewModel = authLoginViewModel4;
                                str = str13;
                                str2 = str14;
                                p0Var2 = p0Var4;
                                str3 = standardRegex;
                                str4 = str15;
                                str5 = str16;
                                if (Result.exceptionOrNull-impl(obj5) == null) {
                                    throw new LoginAPIError(null, str5, 1, null);
                                }
                                if (Result.isFailure-impl(obj5)) {
                                    obj5 = null;
                                }
                                profileLoginAssertionResponse3 = (ProfileLoginAssertionResponse) obj5;
                                if (profileLoginAssertionResponse3 != null) {
                                    throw new LoginAPIError(null, str5, 1, null);
                                }
                                WebLoginUseCase webLoginUseCase8 = authLoginViewModel.webLoginUseCase;
                                String loginToken2 = profileLoginAssertionResponse3.getLoginToken();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.L$1 = authLoginViewModel;
                                this.L$2 = str;
                                this.L$3 = str2;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$5 = str3;
                                this.L$6 = str4;
                                this.L$7 = str5;
                                this.L$8 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse3);
                                this.I$0 = i3;
                                this.I$1 = 0;
                                this.label = 2;
                                objLogin = webLoginUseCase8.login(loginToken2, str, str2, this);
                                if (objLogin == coroutine_suspended) {
                                    obj3 = Result.constructor-impl((ProfileLoginResponse) objLogin);
                                    if (Result.exceptionOrNull-impl(obj3) != null) {
                                        throw new LoginAPIError(null, str5, 1, null);
                                    }
                                    if (Result.isFailure-impl(obj3)) {
                                        obj3 = null;
                                    }
                                    profileLoginResponse = (ProfileLoginResponse) obj3;
                                    if (profileLoginResponse == null) {
                                        throw new LoginAPIError(null, str5, 1, null);
                                    }
                                    WebLoginUseCase webLoginUseCase9 = authLoginViewModel.webLoginUseCase;
                                    String accessToken2 = profileLoginResponse.getAccessToken();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.L$1 = authLoginViewModel;
                                    this.L$2 = str;
                                    this.L$3 = str2;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse3);
                                    this.I$0 = i3;
                                    this.label = 3;
                                    objFetchJWT = webLoginUseCase9.fetchJWT(str4, accessToken2, str3, this);
                                    if (objFetchJWT != coroutine_suspended) {
                                        ProfileLoginAssertionResponse profileLoginAssertionResponse5 = profileLoginAssertionResponse3;
                                        profileLoginResponse2 = profileLoginResponse;
                                        i = i3;
                                        profileLoginAssertionResponse = profileLoginAssertionResponse5;
                                        str6 = (String) objFetchJWT;
                                        webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.L$1 = authLoginViewModel;
                                        this.L$2 = str;
                                        this.L$3 = str2;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                        this.L$9 = str6;
                                        this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                        this.I$0 = i;
                                        this.label = 4;
                                        if (webLoginUseCase.cleanOldToken(this) == coroutine_suspended) {
                                            WebLoginUseCase webLoginUseCase10 = authLoginViewModel.webLoginUseCase;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.L$1 = authLoginViewModel;
                                            this.L$2 = str;
                                            this.L$3 = str2;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                            this.I$0 = i;
                                            this.label = 5;
                                            objHandleA2SAuthCodeJwt = webLoginUseCase10.handleA2SAuthCodeJwt(str6, this);
                                            if (objHandleA2SAuthCodeJwt != coroutine_suspended) {
                                                str7 = str2;
                                                str8 = str4;
                                                str9 = str6;
                                                profileLoginAssertionResponse2 = profileLoginAssertionResponse;
                                                str10 = str;
                                                str11 = str3;
                                                profileLoginResponse3 = profileLoginResponse2;
                                                authLoginViewModel2 = authLoginViewModel;
                                                p0Var3 = p0Var2;
                                                str12 = str5;
                                                authorizeData = (AuthorizeData) objHandleA2SAuthCodeJwt;
                                                webLoginUseCase2 = authLoginViewModel2.webLoginUseCase;
                                                p0Var = p0Var5;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                this.L$1 = authLoginViewModel2;
                                                this.L$2 = str10;
                                                this.L$3 = str7;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(str11);
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(str8);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(str12);
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                                this.L$9 = SpillingKt.nullOutSpilledVariable(str9);
                                                this.L$10 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                                this.L$11 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                                this.I$0 = i;
                                                this.label = 6;
                                                if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                                                    loginResultChannel = authLoginViewModel2.getLoginResultChannel();
                                                    loginResult = LoginResult.SUCCESS;
                                                    loginResult.setLoginInfo(new LoginInfo(str10, str7));
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(str9);
                                                    this.L$7 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                                    this.L$9 = null;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.I$0 = i;
                                                    this.label = 7;
                                                    if (loginResultChannel.o(loginResult, this) != coroutine_suspended) {
                                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                        obj4 = obj2;
                                                        authLoginViewModel3 = AuthLoginViewModel.this;
                                                        th = Result.exceptionOrNull-impl(obj4);
                                                        if (th != null) {
                                                            authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                                            th.getLocalizedMessage();
                                                            objectRef = new Ref.ObjectRef();
                                                            objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                                            cause = th.getCause();
                                                            if (cause instanceof GenericError) {
                                                                objectRef.element = message;
                                                            }
                                                            loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                                            loginResult2 = LoginResult.FAILED;
                                                            loginResult2.setErrorMessage((String) objectRef.element);
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                            this.L$1 = obj4;
                                                            this.L$2 = authLoginViewModel3;
                                                            this.L$3 = th;
                                                            this.L$4 = objectRef;
                                                            this.L$5 = null;
                                                            this.L$6 = null;
                                                            this.L$7 = null;
                                                            this.L$8 = null;
                                                            this.L$9 = null;
                                                            this.L$10 = null;
                                                            this.L$11 = null;
                                                            this.I$0 = 0;
                                                            this.label = 8;
                                                            if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                                                i2 = 0;
                                                                if (th instanceof LoginAPIError) {
                                                                    authLoginViewModel3._returnUrl.setValue((Object) null);
                                                                    WebLoginUseCase webLoginUseCase11 = authLoginViewModel3.webLoginUseCase;
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                                    this.L$1 = obj4;
                                                                    this.L$2 = authLoginViewModel3;
                                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                                    this.I$0 = i2;
                                                                    this.label = 10;
                                                                } else {
                                                                    g<String> errorBannerChannel2 = authLoginViewModel3.getErrorBannerChannel();
                                                                    Object obj7 = objectRef.element;
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                                    this.L$1 = obj4;
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                                    this.L$4 = null;
                                                                    this.I$0 = i2;
                                                                    this.label = 9;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            case 2:
                                i3 = this.I$0;
                                profileLoginAssertionResponse3 = (ProfileLoginAssertionResponse) this.L$9;
                                str5 = (String) this.L$7;
                                str4 = (String) this.L$6;
                                str3 = (String) this.L$5;
                                p0Var2 = (p0) this.L$4;
                                str2 = (String) this.L$3;
                                str = (String) this.L$2;
                                authLoginViewModel = (AuthLoginViewModel) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                objLogin = obj;
                                obj3 = Result.constructor-impl((ProfileLoginResponse) objLogin);
                                if (Result.exceptionOrNull-impl(obj3) != null) {
                                    throw new LoginAPIError(null, str5, 1, null);
                                }
                                if (Result.isFailure-impl(obj3)) {
                                    obj3 = null;
                                }
                                profileLoginResponse = (ProfileLoginResponse) obj3;
                                if (profileLoginResponse == null) {
                                    throw new LoginAPIError(null, str5, 1, null);
                                }
                                WebLoginUseCase webLoginUseCase12 = authLoginViewModel.webLoginUseCase;
                                String accessToken3 = profileLoginResponse.getAccessToken();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.L$1 = authLoginViewModel;
                                this.L$2 = str;
                                this.L$3 = str2;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse3);
                                this.I$0 = i3;
                                this.label = 3;
                                objFetchJWT = webLoginUseCase12.fetchJWT(str4, accessToken3, str3, this);
                                if (objFetchJWT != coroutine_suspended) {
                                    ProfileLoginAssertionResponse profileLoginAssertionResponse6 = profileLoginAssertionResponse3;
                                    profileLoginResponse2 = profileLoginResponse;
                                    i = i3;
                                    profileLoginAssertionResponse = profileLoginAssertionResponse6;
                                    str6 = (String) objFetchJWT;
                                    webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.L$1 = authLoginViewModel;
                                    this.L$2 = str;
                                    this.L$3 = str2;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                    this.L$9 = str6;
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                    this.I$0 = i;
                                    this.label = 4;
                                    if (webLoginUseCase.cleanOldToken(this) == coroutine_suspended) {
                                        WebLoginUseCase webLoginUseCase13 = authLoginViewModel.webLoginUseCase;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.L$1 = authLoginViewModel;
                                        this.L$2 = str;
                                        this.L$3 = str2;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                        this.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                        this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                        this.I$0 = i;
                                        this.label = 5;
                                        objHandleA2SAuthCodeJwt = webLoginUseCase13.handleA2SAuthCodeJwt(str6, this);
                                        if (objHandleA2SAuthCodeJwt != coroutine_suspended) {
                                            str7 = str2;
                                            str8 = str4;
                                            str9 = str6;
                                            profileLoginAssertionResponse2 = profileLoginAssertionResponse;
                                            str10 = str;
                                            str11 = str3;
                                            profileLoginResponse3 = profileLoginResponse2;
                                            authLoginViewModel2 = authLoginViewModel;
                                            p0Var3 = p0Var2;
                                            str12 = str5;
                                            authorizeData = (AuthorizeData) objHandleA2SAuthCodeJwt;
                                            webLoginUseCase2 = authLoginViewModel2.webLoginUseCase;
                                            p0Var = p0Var5;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.L$1 = authLoginViewModel2;
                                            this.L$2 = str10;
                                            this.L$3 = str7;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(str11);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(str8);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(str12);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(str9);
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                            this.I$0 = i;
                                            this.label = 6;
                                            if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                                                loginResultChannel = authLoginViewModel2.getLoginResultChannel();
                                                loginResult = LoginResult.SUCCESS;
                                                loginResult.setLoginInfo(new LoginInfo(str10, str7));
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(str9);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                                this.L$9 = null;
                                                this.L$10 = null;
                                                this.L$11 = null;
                                                this.I$0 = i;
                                                this.label = 7;
                                                if (loginResultChannel.o(loginResult, this) != coroutine_suspended) {
                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                    obj4 = obj2;
                                                    authLoginViewModel3 = AuthLoginViewModel.this;
                                                    th = Result.exceptionOrNull-impl(obj4);
                                                    if (th != null) {
                                                        authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                                        th.getLocalizedMessage();
                                                        objectRef = new Ref.ObjectRef();
                                                        objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                                        cause = th.getCause();
                                                        if (cause instanceof GenericError) {
                                                            objectRef.element = message;
                                                        }
                                                        loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                                        loginResult2 = LoginResult.FAILED;
                                                        loginResult2.setErrorMessage((String) objectRef.element);
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                        this.L$1 = obj4;
                                                        this.L$2 = authLoginViewModel3;
                                                        this.L$3 = th;
                                                        this.L$4 = objectRef;
                                                        this.L$5 = null;
                                                        this.L$6 = null;
                                                        this.L$7 = null;
                                                        this.L$8 = null;
                                                        this.L$9 = null;
                                                        this.L$10 = null;
                                                        this.L$11 = null;
                                                        this.I$0 = 0;
                                                        this.label = 8;
                                                        if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                                            i2 = 0;
                                                            if (th instanceof LoginAPIError) {
                                                                authLoginViewModel3._returnUrl.setValue((Object) null);
                                                                WebLoginUseCase webLoginUseCase14 = authLoginViewModel3.webLoginUseCase;
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                                this.L$1 = obj4;
                                                                this.L$2 = authLoginViewModel3;
                                                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                                this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                                this.I$0 = i2;
                                                                this.label = 10;
                                                            } else {
                                                                g<String> errorBannerChannel3 = authLoginViewModel3.getErrorBannerChannel();
                                                                Object obj8 = objectRef.element;
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                                this.L$1 = obj4;
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                                                this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                                this.L$4 = null;
                                                                this.I$0 = i2;
                                                                this.label = 9;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            case 3:
                                i = this.I$0;
                                profileLoginAssertionResponse = (ProfileLoginAssertionResponse) this.L$9;
                                ProfileLoginResponse profileLoginResponse4 = (ProfileLoginResponse) this.L$8;
                                String str17 = (String) this.L$7;
                                String str18 = (String) this.L$6;
                                String str19 = (String) this.L$5;
                                p0 p0Var6 = (p0) this.L$4;
                                String str20 = (String) this.L$3;
                                String str21 = (String) this.L$2;
                                AuthLoginViewModel authLoginViewModel5 = (AuthLoginViewModel) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                authLoginViewModel = authLoginViewModel5;
                                str = str21;
                                str2 = str20;
                                p0Var2 = p0Var6;
                                str3 = str19;
                                str4 = str18;
                                str5 = str17;
                                profileLoginResponse2 = profileLoginResponse4;
                                objFetchJWT = obj;
                                str6 = (String) objFetchJWT;
                                webLoginUseCase = authLoginViewModel.webLoginUseCase;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.L$1 = authLoginViewModel;
                                this.L$2 = str;
                                this.L$3 = str2;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                this.L$9 = str6;
                                this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                this.I$0 = i;
                                this.label = 4;
                                if (webLoginUseCase.cleanOldToken(this) == coroutine_suspended) {
                                    WebLoginUseCase webLoginUseCase15 = authLoginViewModel.webLoginUseCase;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.L$1 = authLoginViewModel;
                                    this.L$2 = str;
                                    this.L$3 = str2;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                    this.I$0 = i;
                                    this.label = 5;
                                    objHandleA2SAuthCodeJwt = webLoginUseCase15.handleA2SAuthCodeJwt(str6, this);
                                    if (objHandleA2SAuthCodeJwt != coroutine_suspended) {
                                        str7 = str2;
                                        str8 = str4;
                                        str9 = str6;
                                        profileLoginAssertionResponse2 = profileLoginAssertionResponse;
                                        str10 = str;
                                        str11 = str3;
                                        profileLoginResponse3 = profileLoginResponse2;
                                        authLoginViewModel2 = authLoginViewModel;
                                        p0Var3 = p0Var2;
                                        str12 = str5;
                                        authorizeData = (AuthorizeData) objHandleA2SAuthCodeJwt;
                                        webLoginUseCase2 = authLoginViewModel2.webLoginUseCase;
                                        p0Var = p0Var5;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        this.L$1 = authLoginViewModel2;
                                        this.L$2 = str10;
                                        this.L$3 = str7;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(str11);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(str8);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(str12);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                        this.L$9 = SpillingKt.nullOutSpilledVariable(str9);
                                        this.L$10 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                        this.I$0 = i;
                                        this.label = 6;
                                        if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                                            loginResultChannel = authLoginViewModel2.getLoginResultChannel();
                                            loginResult = LoginResult.SUCCESS;
                                            loginResult.setLoginInfo(new LoginInfo(str10, str7));
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(str9);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.I$0 = i;
                                            this.label = 7;
                                            if (loginResultChannel.o(loginResult, this) != coroutine_suspended) {
                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                obj4 = obj2;
                                                authLoginViewModel3 = AuthLoginViewModel.this;
                                                th = Result.exceptionOrNull-impl(obj4);
                                                if (th != null) {
                                                    authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                                    th.getLocalizedMessage();
                                                    objectRef = new Ref.ObjectRef();
                                                    objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                                    cause = th.getCause();
                                                    if (cause instanceof GenericError) {
                                                        objectRef.element = message;
                                                    }
                                                    loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                                    loginResult2 = LoginResult.FAILED;
                                                    loginResult2.setErrorMessage((String) objectRef.element);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                    this.L$1 = obj4;
                                                    this.L$2 = authLoginViewModel3;
                                                    this.L$3 = th;
                                                    this.L$4 = objectRef;
                                                    this.L$5 = null;
                                                    this.L$6 = null;
                                                    this.L$7 = null;
                                                    this.L$8 = null;
                                                    this.L$9 = null;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.I$0 = 0;
                                                    this.label = 8;
                                                    if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                                        i2 = 0;
                                                        if (th instanceof LoginAPIError) {
                                                            authLoginViewModel3._returnUrl.setValue((Object) null);
                                                            WebLoginUseCase webLoginUseCase16 = authLoginViewModel3.webLoginUseCase;
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                            this.L$1 = obj4;
                                                            this.L$2 = authLoginViewModel3;
                                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                            this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                            this.I$0 = i2;
                                                            this.label = 10;
                                                        } else {
                                                            g<String> errorBannerChannel4 = authLoginViewModel3.getErrorBannerChannel();
                                                            Object obj9 = objectRef.element;
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                            this.L$1 = obj4;
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                                            this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                            this.L$4 = null;
                                                            this.I$0 = i2;
                                                            this.label = 9;
                                                        }
                                                    }
                                                    break;
                                                }
                                                AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            case 4:
                                i = this.I$0;
                                profileLoginAssertionResponse = (ProfileLoginAssertionResponse) this.L$10;
                                str6 = (String) this.L$9;
                                profileLoginResponse2 = (ProfileLoginResponse) this.L$8;
                                str5 = (String) this.L$7;
                                str4 = (String) this.L$6;
                                str3 = (String) this.L$5;
                                p0Var2 = (p0) this.L$4;
                                str2 = (String) this.L$3;
                                str = (String) this.L$2;
                                authLoginViewModel = (AuthLoginViewModel) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                WebLoginUseCase webLoginUseCase17 = authLoginViewModel.webLoginUseCase;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.L$1 = authLoginViewModel;
                                this.L$2 = str;
                                this.L$3 = str2;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse2);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                this.L$10 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse);
                                this.I$0 = i;
                                this.label = 5;
                                objHandleA2SAuthCodeJwt = webLoginUseCase17.handleA2SAuthCodeJwt(str6, this);
                                if (objHandleA2SAuthCodeJwt != coroutine_suspended) {
                                    str7 = str2;
                                    str8 = str4;
                                    str9 = str6;
                                    profileLoginAssertionResponse2 = profileLoginAssertionResponse;
                                    str10 = str;
                                    str11 = str3;
                                    profileLoginResponse3 = profileLoginResponse2;
                                    authLoginViewModel2 = authLoginViewModel;
                                    p0Var3 = p0Var2;
                                    str12 = str5;
                                    authorizeData = (AuthorizeData) objHandleA2SAuthCodeJwt;
                                    webLoginUseCase2 = authLoginViewModel2.webLoginUseCase;
                                    p0Var = p0Var5;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = authLoginViewModel2;
                                    this.L$2 = str10;
                                    this.L$3 = str7;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(str11);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(str8);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(str12);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(str9);
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                    this.I$0 = i;
                                    this.label = 6;
                                    if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                                        loginResultChannel = authLoginViewModel2.getLoginResultChannel();
                                        loginResult = LoginResult.SUCCESS;
                                        loginResult.setLoginInfo(new LoginInfo(str10, str7));
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(str9);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.I$0 = i;
                                        this.label = 7;
                                        if (loginResultChannel.o(loginResult, this) != coroutine_suspended) {
                                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                                            obj4 = obj2;
                                            authLoginViewModel3 = AuthLoginViewModel.this;
                                            th = Result.exceptionOrNull-impl(obj4);
                                            if (th != null) {
                                                authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                                th.getLocalizedMessage();
                                                objectRef = new Ref.ObjectRef();
                                                objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                                cause = th.getCause();
                                                if (cause instanceof GenericError) {
                                                    objectRef.element = message;
                                                }
                                                loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                                loginResult2 = LoginResult.FAILED;
                                                loginResult2.setErrorMessage((String) objectRef.element);
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                this.L$1 = obj4;
                                                this.L$2 = authLoginViewModel3;
                                                this.L$3 = th;
                                                this.L$4 = objectRef;
                                                this.L$5 = null;
                                                this.L$6 = null;
                                                this.L$7 = null;
                                                this.L$8 = null;
                                                this.L$9 = null;
                                                this.L$10 = null;
                                                this.L$11 = null;
                                                this.I$0 = 0;
                                                this.label = 8;
                                                if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                                    i2 = 0;
                                                    if (th instanceof LoginAPIError) {
                                                        authLoginViewModel3._returnUrl.setValue((Object) null);
                                                        WebLoginUseCase webLoginUseCase18 = authLoginViewModel3.webLoginUseCase;
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                        this.L$1 = obj4;
                                                        this.L$2 = authLoginViewModel3;
                                                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                        this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                        this.I$0 = i2;
                                                        this.label = 10;
                                                    } else {
                                                        g<String> errorBannerChannel5 = authLoginViewModel3.getErrorBannerChannel();
                                                        Object obj10 = objectRef.element;
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                        this.L$1 = obj4;
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                                        this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                        this.L$4 = null;
                                                        this.I$0 = i2;
                                                        this.label = 9;
                                                    }
                                                }
                                                break;
                                            }
                                            AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            case 5:
                                i = this.I$0;
                                profileLoginAssertionResponse = (ProfileLoginAssertionResponse) this.L$10;
                                str6 = (String) this.L$9;
                                profileLoginResponse2 = (ProfileLoginResponse) this.L$8;
                                str5 = (String) this.L$7;
                                str4 = (String) this.L$6;
                                str3 = (String) this.L$5;
                                p0Var2 = (p0) this.L$4;
                                str2 = (String) this.L$3;
                                str = (String) this.L$2;
                                authLoginViewModel = (AuthLoginViewModel) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                objHandleA2SAuthCodeJwt = obj;
                                str7 = str2;
                                str8 = str4;
                                str9 = str6;
                                profileLoginAssertionResponse2 = profileLoginAssertionResponse;
                                str10 = str;
                                str11 = str3;
                                profileLoginResponse3 = profileLoginResponse2;
                                authLoginViewModel2 = authLoginViewModel;
                                p0Var3 = p0Var2;
                                str12 = str5;
                                authorizeData = (AuthorizeData) objHandleA2SAuthCodeJwt;
                                webLoginUseCase2 = authLoginViewModel2.webLoginUseCase;
                                p0Var = p0Var5;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = authLoginViewModel2;
                                this.L$2 = str10;
                                this.L$3 = str7;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(str11);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str8);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(str12);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(str9);
                                this.L$10 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                this.L$11 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                this.I$0 = i;
                                this.label = 6;
                                if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                                    loginResultChannel = authLoginViewModel2.getLoginResultChannel();
                                    loginResult = LoginResult.SUCCESS;
                                    loginResult.setLoginInfo(new LoginInfo(str10, str7));
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(str9);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.I$0 = i;
                                    this.label = 7;
                                    if (loginResultChannel.o(loginResult, this) != coroutine_suspended) {
                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                        obj4 = obj2;
                                        authLoginViewModel3 = AuthLoginViewModel.this;
                                        th = Result.exceptionOrNull-impl(obj4);
                                        if (th != null) {
                                            authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                            th.getLocalizedMessage();
                                            objectRef = new Ref.ObjectRef();
                                            objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                            cause = th.getCause();
                                            if (cause instanceof GenericError) {
                                                objectRef.element = message;
                                            }
                                            loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                            loginResult2 = LoginResult.FAILED;
                                            loginResult2.setErrorMessage((String) objectRef.element);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.L$1 = obj4;
                                            this.L$2 = authLoginViewModel3;
                                            this.L$3 = th;
                                            this.L$4 = objectRef;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.I$0 = 0;
                                            this.label = 8;
                                            if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                                i2 = 0;
                                                if (th instanceof LoginAPIError) {
                                                    authLoginViewModel3._returnUrl.setValue((Object) null);
                                                    WebLoginUseCase webLoginUseCase19 = authLoginViewModel3.webLoginUseCase;
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                    this.L$1 = obj4;
                                                    this.L$2 = authLoginViewModel3;
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                    this.I$0 = i2;
                                                    this.label = 10;
                                                } else {
                                                    g<String> errorBannerChannel6 = authLoginViewModel3.getErrorBannerChannel();
                                                    Object obj11 = objectRef.element;
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                    this.L$1 = obj4;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                    this.L$4 = null;
                                                    this.I$0 = i2;
                                                    this.label = 9;
                                                }
                                            }
                                            break;
                                        }
                                        AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                        return Unit.INSTANCE;
                                    }
                                }
                                return coroutine_suspended;
                            case 6:
                                i = this.I$0;
                                profileLoginAssertionResponse2 = (ProfileLoginAssertionResponse) this.L$11;
                                authorizeData = (AuthorizeData) this.L$10;
                                str9 = (String) this.L$9;
                                profileLoginResponse3 = (ProfileLoginResponse) this.L$8;
                                str12 = (String) this.L$7;
                                str8 = (String) this.L$6;
                                str11 = (String) this.L$5;
                                p0Var3 = (p0) this.L$4;
                                str7 = (String) this.L$3;
                                str10 = (String) this.L$2;
                                authLoginViewModel2 = (AuthLoginViewModel) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                p0Var = p0Var5;
                                loginResultChannel = authLoginViewModel2.getLoginResultChannel();
                                loginResult = LoginResult.SUCCESS;
                                loginResult.setLoginInfo(new LoginInfo(str10, str7));
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(profileLoginResponse3);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str9);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(authorizeData);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(profileLoginAssertionResponse2);
                                this.L$9 = null;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.I$0 = i;
                                this.label = 7;
                                if (loginResultChannel.o(loginResult, this) != coroutine_suspended) {
                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                    obj4 = obj2;
                                    authLoginViewModel3 = AuthLoginViewModel.this;
                                    th = Result.exceptionOrNull-impl(obj4);
                                    if (th != null) {
                                        authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                        th.getLocalizedMessage();
                                        objectRef = new Ref.ObjectRef();
                                        objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                        cause = th.getCause();
                                        if (cause instanceof GenericError) {
                                            objectRef.element = message;
                                        }
                                        loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                        loginResult2 = LoginResult.FAILED;
                                        loginResult2.setErrorMessage((String) objectRef.element);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        this.L$1 = obj4;
                                        this.L$2 = authLoginViewModel3;
                                        this.L$3 = th;
                                        this.L$4 = objectRef;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.I$0 = 0;
                                        this.label = 8;
                                        if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                            i2 = 0;
                                            if (th instanceof LoginAPIError) {
                                                authLoginViewModel3._returnUrl.setValue((Object) null);
                                                WebLoginUseCase webLoginUseCase110 = authLoginViewModel3.webLoginUseCase;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                this.L$1 = obj4;
                                                this.L$2 = authLoginViewModel3;
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                this.I$0 = i2;
                                                this.label = 10;
                                            } else {
                                                g<String> errorBannerChannel7 = authLoginViewModel3.getErrorBannerChannel();
                                                Object obj12 = objectRef.element;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                this.L$1 = obj4;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                this.L$4 = null;
                                                this.I$0 = i2;
                                                this.label = 9;
                                            }
                                        }
                                        break;
                                    }
                                    AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 7:
                                ResultKt.throwOnFailure(obj);
                                p0Var = p0Var5;
                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                obj4 = obj2;
                                authLoginViewModel3 = AuthLoginViewModel.this;
                                th = Result.exceptionOrNull-impl(obj4);
                                if (th != null) {
                                    authLoginViewModel3.crashHelper.recordHandledException(new Exception(th));
                                    th.getLocalizedMessage();
                                    objectRef = new Ref.ObjectRef();
                                    objectRef.element = authLoginViewModel3.translationUseCase.localize(AuthLoginViewModel.GENERAL_EXCEPTION);
                                    cause = th.getCause();
                                    if (cause instanceof GenericError) {
                                        objectRef.element = message;
                                    }
                                    loginResultChannel2 = authLoginViewModel3.getLoginResultChannel();
                                    loginResult2 = LoginResult.FAILED;
                                    loginResult2.setErrorMessage((String) objectRef.element);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = obj4;
                                    this.L$2 = authLoginViewModel3;
                                    this.L$3 = th;
                                    this.L$4 = objectRef;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.I$0 = 0;
                                    this.label = 8;
                                    if (loginResultChannel2.o(loginResult2, this) != coroutine_suspended) {
                                        i2 = 0;
                                        if (th instanceof LoginAPIError) {
                                            authLoginViewModel3._returnUrl.setValue((Object) null);
                                            WebLoginUseCase webLoginUseCase111 = authLoginViewModel3.webLoginUseCase;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.L$1 = obj4;
                                            this.L$2 = authLoginViewModel3;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                            this.I$0 = i2;
                                            this.label = 10;
                                        } else {
                                            g<String> errorBannerChannel8 = authLoginViewModel3.getErrorBannerChannel();
                                            Object obj13 = objectRef.element;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.L$1 = obj4;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                            this.L$4 = null;
                                            this.I$0 = i2;
                                            this.label = 9;
                                        }
                                        break;
                                    }
                                    return coroutine_suspended;
                                }
                                AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                return Unit.INSTANCE;
                            case 8:
                                i2 = this.I$0;
                                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.L$4;
                                th = (Throwable) this.L$3;
                                AuthLoginViewModel authLoginViewModel6 = (AuthLoginViewModel) this.L$2;
                                obj4 = this.L$1;
                                ResultKt.throwOnFailure(obj);
                                p0Var = p0Var5;
                                objectRef = objectRef2;
                                authLoginViewModel3 = authLoginViewModel6;
                                if (th instanceof LoginAPIError) {
                                    g<String> errorBannerChannel9 = authLoginViewModel3.getErrorBannerChannel();
                                    Object obj14 = objectRef.element;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = obj4;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef);
                                    this.L$4 = null;
                                    this.I$0 = i2;
                                    this.label = 9;
                                    break;
                                } else {
                                    authLoginViewModel3._returnUrl.setValue((Object) null);
                                    WebLoginUseCase webLoginUseCase112 = authLoginViewModel3.webLoginUseCase;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.L$1 = obj4;
                                    this.L$2 = authLoginViewModel3;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(objectRef);
                                    this.I$0 = i2;
                                    this.label = 10;
                                    break;
                                }
                                return coroutine_suspended;
                            case 9:
                                ResultKt.throwOnFailure(obj);
                                AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                return Unit.INSTANCE;
                            case 10:
                                authLoginViewModel3 = (AuthLoginViewModel) this.L$2;
                                ResultKt.throwOnFailure(obj);
                                authLoginViewModel3._emptyViewStatus.setValue(EmptyStatus.SystemError);
                                AuthLoginViewModel.this._isLoading.setValue(Boxing.boxInt(8));
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th4) {
                        Result.Companion companion4 = Result.Companion;
                        obj3 = Result.constructor-impl(ResultKt.createFailure(th4));
                    }
                } catch (Throwable th5) {
                    th = th5;
                    p0Var = p0Var5;
                    Result.Companion companion5 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th6) {
                th = th6;
                Result.Companion companion6 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel$onResourceStateChanged$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel$onResourceStateChanged$1", f = "AuthLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01671 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommonResourceStatus $status;
        int label;
        final /* synthetic */ AuthLoginViewModel this$0;

        /* JADX INFO: renamed from: com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel$onResourceStateChanged$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CommonResourceStatus.values().length];
                try {
                    iArr[CommonResourceStatus.loading.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CommonResourceStatus.success.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CommonResourceStatus.failure.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01671(CommonResourceStatus commonResourceStatus, AuthLoginViewModel authLoginViewModel, Continuation<? super C01671> continuation) {
            super(2, continuation);
            this.$status = commonResourceStatus;
            this.this$0 = authLoginViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01671(this.$status, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = WhenMappings.$EnumSwitchMapping$0[this.$status.ordinal()];
            if (i == 1) {
                this.this$0._isLoading.setValue(Boxing.boxInt(0));
            } else {
                if (i != 2 && i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                AuthLoginViewModel.configure$default(this.this$0, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AuthLoginViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, WebLoginUseCase webLoginUseCase, TranslationUseCase translationUseCase, boolean z, n nVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(webLoginUseCase, "webLoginUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.webLoginUseCase = webLoginUseCase;
        this.translationUseCase = translationUseCase;
        this.signOutIfNeeded = z;
        this.crashHelper = nVar;
        d0<Integer> d0VarA = s0.a(8);
        this._isLoading = d0VarA;
        this.isLoading = k.c(d0VarA);
        d0<String> d0VarA2 = s0.a((Object) null);
        this._returnUrl = d0VarA2;
        this.returnUrl = k.c(d0VarA2);
        d0<EmptyStatus> d0VarA3 = s0.a((Object) null);
        this._emptyViewStatus = d0VarA3;
        this.emptyViewStatus = d0VarA3;
        this.isResourceUpdated = q.a(q1.e(hKDLCommonResourceManager.isResourceUpdated()));
        this.errorBannerChannel = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this.loginResultChannel = j.b(0, (kn0.a) null, (Function1) null, 7, (Object) null);
        this.onConfigurationFailed = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        if (z) {
            getHkdlProfileConfiguration().getHkdllProfileServiceProvider().sendSignOut(context, new HKDLDAPICallInterface() { // from class: com.disney.hkdlprofile.login.viewmodels.AuthLoginViewModel.1
                @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
                public void onFailure(String string) {
                }

                @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
                public void onSuccess(String string) {
                }
            });
        }
    }

    public static /* synthetic */ void configure$default(AuthLoginViewModel authLoginViewModel, l0 l0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            l0Var = g1.b();
        }
        authLoginViewModel.configure(l0Var);
    }

    public static /* synthetic */ void login$default(AuthLoginViewModel authLoginViewModel, String str, String str2, l0 l0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            l0Var = g1.b();
        }
        authLoginViewModel.login(str, str2, l0Var);
    }

    public final void configure(l0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        kotlinx.coroutines.i.d(s1.a(this), dispatcher, (r0) null, new C01651(null), 2, (Object) null);
    }

    public final StateFlow<EmptyStatus> getEmptyViewStatus() {
        return this.emptyViewStatus;
    }

    public final g<String> getErrorBannerChannel() {
        return this.errorBannerChannel;
    }

    public final HKDLProfileConfiguration getHkdlProfileConfiguration() {
        HKDLProfileConfiguration hKDLProfileConfiguration = this.hkdlProfileConfiguration;
        if (hKDLProfileConfiguration != null) {
            return hKDLProfileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hkdlProfileConfiguration");
        return null;
    }

    public final g<LoginResult> getLoginResultChannel() {
        return this.loginResultChannel;
    }

    public final g<LoginResult> getOnConfigurationFailed() {
        return this.onConfigurationFailed;
    }

    public final StateFlow<String> getReturnUrl() {
        return this.returnUrl;
    }

    public final StateFlow<Integer> isLoading() {
        return this.isLoading;
    }

    public final i<CommonResourceStatus> isResourceUpdated() {
        return this.isResourceUpdated;
    }

    public final void login(String userName, String password, l0 dispatcher) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        kotlinx.coroutines.i.d(s1.a(this), dispatcher, (r0) null, new C01661(userName, password, null), 2, (Object) null);
    }

    public final void onResourceStateChanged(CommonResourceStatus status) {
        Intrinsics.checkNotNullParameter(status, UXProxyConstants.SemanticAction.STATUS_KEY);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01671(status, this, null), 3, (Object) null);
    }

    public final void setHkdlProfileConfiguration(HKDLProfileConfiguration hKDLProfileConfiguration) {
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "<set-?>");
        this.hkdlProfileConfiguration = hKDLProfileConfiguration;
    }

    public /* synthetic */ AuthLoginViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, WebLoginUseCase webLoginUseCase, TranslationUseCase translationUseCase, boolean z, n nVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, hKDLCommonResourceManager, webLoginUseCase, translationUseCase, (i & 16) != 0 ? false : z, nVar);
    }
}
