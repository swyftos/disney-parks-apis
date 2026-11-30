package com.disney.hkdlprofile;

import android.content.Context;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.models.responses.FeatureConfig;
import com.disney.hkdlprofile.apiHelper.HKDLCollectableAPIInterface;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.constants.ProfileConstants;
import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.model.HKDLAvatar;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.hkdlprofile.utils.HKDLFeatureFlagDataHandler;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.weblogin.WebLoginActivity;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0016\u0018\u0000 02\u00020\u0001:\u00010B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001dH\u0016J\u001c\u0010&\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\tH\u0016J8\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010,2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010-\u001a\u0004\u0018\u00010\t2\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010/H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u00061"}, d2 = {"Lcom/disney/hkdlprofile/HKDLProfileServiceProviderImpl;", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "profileUseCase", "Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "commonResourceManager", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "<init>", "(Lcom/disney/hkdlprofile/domain/ProfileUseCase;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "lightBoxSessionManager", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "getLightBoxSessionManager", "()Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "setLightBoxSessionManager", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;)V", "hkdlProfileEnvironment", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "getHkdlProfileEnvironment", "()Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "setHkdlProfileEnvironment", "(Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;)V", "sendSignOut", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "apiInterface", "Lcom/disney/hkdlprofile/apiHelper/HKDLDAPICallInterface;", "isLoggedIn", "", "getHKDLAvatar", "Lcom/disney/hkdlprofile/model/HKDLAvatar;", "getHKDLUserProfile", "Lcom/disney/hkdlprofile/model/HKDLUserProfile;", "autoLogin", "callback", "signOut", "getCollectables", "Lcom/disney/hkdlprofile/apiHelper/HKDLCollectableAPIInterface;", "isFeatureEnabled", "featureId", "getProfileDeeplinkNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "subFeature", "parameters", "", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HKDLProfileServiceProviderImpl implements HKDLProfileServiceProvider {
    private final String TAG;
    private final HKDLCommonResourceManager commonResourceManager;

    @Inject
    public HKDLProfileEnvironment hkdlProfileEnvironment;

    @Inject
    public LightBoxSessionManager lightBoxSessionManager;
    private final ProfileUseCase profileUseCase;

    @JvmField
    public static final p70.d ANIMATIONS = new p70.d();

    /* JADX INFO: renamed from: com.disney.hkdlprofile.HKDLProfileServiceProviderImpl$getCollectables$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.HKDLProfileServiceProviderImpl$getCollectables$1", f = "HKDLProfileServiceProviderImpl.kt", i = {0, 0, 0}, l = {110}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-HKDLProfileServiceProviderImpl$getCollectables$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HKDLCollectableAPIInterface $callback;
        final /* synthetic */ Context $context;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ HKDLProfileServiceProviderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HKDLCollectableAPIInterface hKDLCollectableAPIInterface, HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = hKDLCollectableAPIInterface;
            this.this$0 = hKDLProfileServiceProviderImpl;
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callback, this.this$0, this.$context, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            HKDLCollectableAPIInterface hKDLCollectableAPIInterface;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HKDLCollectableAPIInterface hKDLCollectableAPIInterface2 = this.$callback;
                    HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl = this.this$0;
                    Result.Companion companion = Result.Companion;
                    ProfileUseCase profileUseCase = hKDLProfileServiceProviderImpl.profileUseCase;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$2 = hKDLCollectableAPIInterface2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objCollectable = profileUseCase.collectable(this);
                    if (objCollectable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hKDLCollectableAPIInterface = hKDLCollectableAPIInterface2;
                    obj = objCollectable;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hKDLCollectableAPIInterface = (HKDLCollectableAPIInterface) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                hKDLCollectableAPIInterface.onSuccess((List) obj);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl2 = this.this$0;
            Context context = this.$context;
            HKDLCollectableAPIInterface hKDLCollectableAPIInterface3 = this.$callback;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                if (th2 instanceof SessionExpiredError) {
                    HKDLProfileServiceProviderImpl.signOut$default(hKDLProfileServiceProviderImpl2, context, null, 2, null);
                }
                hKDLCollectableAPIInterface3.onFailure(th2.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.HKDLProfileServiceProviderImpl$getHKDLUserProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.HKDLProfileServiceProviderImpl$getHKDLUserProfile$1", f = "HKDLProfileServiceProviderImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {94, 96}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "config", "$i$a$-runCatching-HKDLProfileServiceProviderImpl$getHKDLUserProfile$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "config", "$i$a$-runCatching-HKDLProfileServiceProviderImpl$getHKDLUserProfile$1$1"}, s = {"L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0"}, v = 1)
    static final class C01591 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HKDLDAPICallInterface $apiInterface;
        final /* synthetic */ Context $context;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01591(HKDLDAPICallInterface hKDLDAPICallInterface, Context context, Continuation<? super C01591> continuation) {
            super(2, continuation);
            this.$apiInterface = hKDLDAPICallInterface;
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01591 c01591 = HKDLProfileServiceProviderImpl.this.new C01591(this.$apiInterface, this.$context, continuation);
            c01591.L$0 = obj;
            return c01591;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            HKDLDAPICallInterface hKDLDAPICallInterface;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl = HKDLProfileServiceProviderImpl.this;
                    HKDLDAPICallInterface hKDLDAPICallInterface2 = this.$apiInterface;
                    Result.Companion companion = Result.Companion;
                    FeatureConfig featureConfig = hKDLProfileServiceProviderImpl.commonResourceManager.getFeatureConfig();
                    if (Intrinsics.areEqual(featureConfig.getProfileSvcVersion(), ProfileConstants.PROFILE_SVC_VERSION_V3)) {
                        ProfileUseCase profileUseCase = hKDLProfileServiceProviderImpl.profileUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = hKDLDAPICallInterface2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(featureConfig);
                        this.I$0 = 0;
                        this.label = 1;
                        if (profileUseCase.getHKDLUserProfile(this) != coroutine_suspended) {
                            hKDLDAPICallInterface = hKDLDAPICallInterface2;
                            Unit unit = Unit.INSTANCE;
                        }
                    } else {
                        ProfileUseCase profileUseCase2 = hKDLProfileServiceProviderImpl.profileUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = hKDLDAPICallInterface2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(featureConfig);
                        this.I$0 = 0;
                        this.label = 2;
                        if (profileUseCase2.dashboard(this) != coroutine_suspended) {
                            hKDLDAPICallInterface = hKDLDAPICallInterface2;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    hKDLDAPICallInterface = (HKDLDAPICallInterface) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hKDLDAPICallInterface = (HKDLDAPICallInterface) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                hKDLDAPICallInterface.onSuccess("success");
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl2 = HKDLProfileServiceProviderImpl.this;
            Context context = this.$context;
            HKDLDAPICallInterface hKDLDAPICallInterface3 = this.$apiInterface;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                if (th2 instanceof SessionExpiredError) {
                    HKDLProfileServiceProviderImpl.signOut$default(hKDLProfileServiceProviderImpl2, context, null, 2, null);
                }
                hKDLDAPICallInterface3.onFailure(th2.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public HKDLProfileServiceProviderImpl(ProfileUseCase profileUseCase, HKDLCommonResourceManager hKDLCommonResourceManager) {
        Intrinsics.checkNotNullParameter(profileUseCase, "profileUseCase");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        this.profileUseCase = profileUseCase;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.TAG = Reflection.getOrCreateKotlinClass(HKDLProfileServiceProviderImpl.class).getSimpleName();
    }

    private final void signOut(Context context, HKDLDAPICallInterface apiInterface) {
        HKDLProfileUtils.signOut(context, apiInterface);
        LightBoxSessionManager.triggerLogoutDataEvent$default(getLightBoxSessionManager(), null, 1, null);
    }

    static /* synthetic */ void signOut$default(HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl, Context context, HKDLDAPICallInterface hKDLDAPICallInterface, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: signOut");
        }
        if ((i & 2) != 0) {
            hKDLDAPICallInterface = null;
        }
        hKDLProfileServiceProviderImpl.signOut(context, hKDLDAPICallInterface);
    }

    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public void autoLogin(Context context, HKDLDAPICallInterface callback) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (HKDLProfileUtils.isLoggedIn(context).booleanValue()) {
            getHKDLUserProfile(context, callback);
        } else {
            signOut$default(this, context, null, 2, null);
            callback.onFailure("logged out");
        }
    }

    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public void getCollectables(Context context, HKDLCollectableAPIInterface callback) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new AnonymousClass1(callback, this, context, null), 3, (Object) null);
    }

    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public HKDLAvatar getHKDLAvatar(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        HKDLAvatar hKDLAvatarObj = HKDLProfileUtils.getHKDLAvatarObj(context);
        Intrinsics.checkNotNullExpressionValue(hKDLAvatarObj, "getHKDLAvatarObj(...)");
        return hKDLAvatarObj;
    }

    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public HKDLUserProfile getHKDLUserProfile(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        HKDLUserProfile hKDLUserProfileObj = HKDLProfileUtils.getHKDLUserProfileObj(context);
        Intrinsics.checkNotNullExpressionValue(hKDLUserProfileObj, "getHKDLUserProfileObj(...)");
        return hKDLUserProfileObj;
    }

    public final HKDLProfileEnvironment getHkdlProfileEnvironment() {
        HKDLProfileEnvironment hKDLProfileEnvironment = this.hkdlProfileEnvironment;
        if (hKDLProfileEnvironment != null) {
            return hKDLProfileEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hkdlProfileEnvironment");
        return null;
    }

    public final LightBoxSessionManager getLightBoxSessionManager() {
        LightBoxSessionManager lightBoxSessionManager = this.lightBoxSessionManager;
        if (lightBoxSessionManager != null) {
            return lightBoxSessionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightBoxSessionManager");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.disney.hkdlprofile.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public NavigationEntry<?> getProfileDeeplinkNavigationEntry(Context context, String subFeature, Map<String, String> parameters) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        if (subFeature != null) {
            switch (subFeature.hashCode()) {
                case -1993720961:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_TICKET_UPGRADE)) {
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, new ProfileWebViewEntryPoint.MagicAccessTicketUpgrade(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl()))).sticky().build();
                    }
                    break;
                case -1967516067:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_20A_DIGITAL_DOWNLOAD)) {
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, new ProfileWebViewEntryPoint.A20DigitalDownload(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl()))).sticky().build();
                    }
                    break;
                case -1742562913:
                    if (subFeature.equals("login-success")) {
                        return WebLoginActivity.INSTANCE.createNavigationEntry(context, LightBoxNavigationEntry.INSTANCE.getBuilderForWebSignIn().build2(), parameters != null ? parameters.get(HKDLProfileConstants.A2S_AUTH_CODE_JWT) : null, parameters != null ? parameters.get("signature") : null);
                    }
                    break;
                case -1059810111:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_CERT_TO_PASS)) {
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, new ProfileWebViewEntryPoint.MagicAccessCertToPass(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl()))).sticky().build();
                    }
                    break;
                case -788565032:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_MY_TICKET)) {
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, new ProfileWebViewEntryPoint.MyTicketView(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl()))).sticky().build();
                    }
                    break;
                case -595454543:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_CREATE_ACCOUNT)) {
                        return LightBoxNavigationEntry.INSTANCE.getBuilderForCreateAccount().build2();
                    }
                    break;
                case -309425751:
                    if (subFeature.equals("profile")) {
                        return LightBoxNavigationEntry.INSTANCE.getBuilderForUpdateProfile().sticky().build2();
                    }
                    break;
                case -306084350:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_DPA_MY_PURCHASE)) {
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, new ProfileWebViewEntryPoint.DpaMyPurchase(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl()))).sticky().build();
                    }
                    break;
                case 103149417:
                    if (subFeature.equals("login")) {
                        return LightBoxNavigationEntry.INSTANCE.getBuilderForSignIn().build2();
                    }
                    break;
                case 565024113:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_VIEW_CARDS)) {
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, new ProfileWebViewEntryPoint.MagicAccessViewCards(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl()))).sticky().build();
                    }
                    break;
                case 1243295946:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_MAGIC_ACCESS_REGISTRATION)) {
                        String str4 = "";
                        if (parameters == null || (str = parameters.get(HKDLProfileConstants.DEEPLINK_PARAM_KEY_PASS_ACCT)) == null) {
                            str = "";
                        }
                        if (parameters == null || (str2 = parameters.get(HKDLProfileConstants.DEEPLINK_PARAM_KEY_SKIP_DEMOGRAPHICS)) == null) {
                            str2 = "";
                        }
                        if (parameters != null && (str3 = parameters.get(HKDLProfileConstants.DEEPLINK_PARAM_KEY_TRANSACTION_ID)) != null) {
                            str4 = str3;
                        }
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, (m.b(str) && m.b(str2)) ? new ProfileWebViewEntryPoint.MagicAccessRenewRegistration(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl(), str, str2) : new ProfileWebViewEntryPoint.MagicAccessRegistration(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl(), str4))).sticky().build();
                    }
                    break;
                case 1528498621:
                    if (subFeature.equals(HKDLProfileConstants.DEEPLINK_SUB_FEATURE_ADMISSION_TICKET_UPGRADE)) {
                        return new IntentNavigationEntry.b(HKDLProfileWebServices.INSTANCE.createIntent(context, new ProfileWebViewEntryPoint.AdmissionTicketUpgrade(getHkdlProfileEnvironment().getHKDLProfileWebViewBaseUrl()))).sticky().build();
                    }
                    break;
            }
        }
        return null;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public boolean isFeatureEnabled(String featureId) {
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        return new HKDLFeatureFlagDataHandler().isFeatureEnabled(featureId);
    }

    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public boolean isLoggedIn(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(context);
        Intrinsics.checkNotNullExpressionValue(boolIsLoggedIn, "isLoggedIn(...)");
        return boolIsLoggedIn.booleanValue();
    }

    @Override // com.disney.hkdlprofile.HKDLProfileServiceProvider
    public void sendSignOut(Context context, HKDLDAPICallInterface apiInterface) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(apiInterface, "apiInterface");
        signOut$default(this, context, null, 2, null);
    }

    public final void setHkdlProfileEnvironment(HKDLProfileEnvironment hKDLProfileEnvironment) {
        Intrinsics.checkNotNullParameter(hKDLProfileEnvironment, "<set-?>");
        this.hkdlProfileEnvironment = hKDLProfileEnvironment;
    }

    public final void setLightBoxSessionManager(LightBoxSessionManager lightBoxSessionManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "<set-?>");
        this.lightBoxSessionManager = lightBoxSessionManager;
    }

    private final void getHKDLUserProfile(Context context, HKDLDAPICallInterface apiInterface) {
        kotlinx.coroutines.i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new C01591(apiInterface, context, null), 3, (Object) null);
    }
}
