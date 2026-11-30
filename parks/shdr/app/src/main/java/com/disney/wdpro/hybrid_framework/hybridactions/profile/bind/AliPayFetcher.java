package com.disney.wdpro.hybrid_framework.hybridactions.profile.bind;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.alipay.sdk.app.AuthTask;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.hybrid_framework.model.AliAuthInfoModel;
import com.disney.wdpro.hybrid_framework.model.response.AliAuthInfoData;
import com.disney.wdpro.hybrid_framework.model.response.AliAuthInfoResponse;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient;
import com.disney.wdpro.hybrid_framework.utils.AuthResult;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/AliPayFetcher;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/AuthCodeFetcher;", "Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridWebViewApiClient;", "hybridWebViewApiClient", "<init>", "(Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridWebViewApiClient;)V", "", JThirdPlatFormInterface.KEY_PLATFORM, "()Ljava/lang/String;", "Landroidx/fragment/app/FragmentActivity;", ActionFloatingViewItem.a, "Lkotlin/Function2;", "", "", "onResult", "fetchCode", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridWebViewApiClient;", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AliPayFetcher implements AuthCodeFetcher {
    public static final String RESULT_CODE_SUCCESS = "200";
    public static final String RESULT_STATUS_CANCEL = "6001";
    public static final String RESULT_STATUS_SUCCESS = "9000";
    private HybridWebViewApiClient hybridWebViewApiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AliPayFetcher$fetchCode$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AliPayFetcher$fetchCode$1", f = "AliPayFetcher.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ Ref$ObjectRef $authInfo;
        final /* synthetic */ Function2 $onResult;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AliPayFetcher this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AliPayFetcher$fetchCode$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AliPayFetcher$fetchCode$1$4", f = "AliPayFetcher.kt", l = {}, m = "invokeSuspend")
        static final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $onResult;
            final /* synthetic */ Map<String, String> $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(Map<String, String> map, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.$result = map;
                this.$onResult = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$result, this.$onResult, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AuthResult authResult = new AuthResult(this.$result, true);
                if (Intrinsics.areEqual(authResult.getResultCode(), AliPayFetcher.RESULT_CODE_SUCCESS) && Intrinsics.areEqual(authResult.getResultStatus(), "9000")) {
                    this.$onResult.invoke(Boxing.boxInt(0), authResult.getAuthCode());
                } else if (Intrinsics.areEqual(authResult.getResultStatus(), AliPayFetcher.RESULT_STATUS_CANCEL)) {
                    this.$onResult.invoke(Boxing.boxInt(1010), "");
                } else {
                    this.$onResult.invoke(Boxing.boxInt(1001), "");
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FragmentActivity fragmentActivity, AliPayFetcher aliPayFetcher, Ref$ObjectRef ref$ObjectRef, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$activity = fragmentActivity;
            this.this$0 = aliPayFetcher;
            this.$authInfo = ref$ObjectRef;
            this.$onResult = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activity, this.this$0, this.$authInfo, this.$onResult, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x006c A[Catch: Exception -> 0x006a, TryCatch #0 {Exception -> 0x006a, blocks: (B:5:0x003e, B:7:0x004b, B:9:0x0051, B:11:0x0057, B:16:0x0061, B:20:0x0075, B:19:0x006c), top: B:27:0x003e }] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            AliAuthInfoData data;
            String sign;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AliAuthInfoModel aliAuthInfoModel = new AliAuthInfoModel(null, null, null, null, null, null, null, null, this.$activity.getString(R.string.ALI_AUTH_PID), this.$activity.getString(R.string.ALI_AUTH_APP_ID), UUID.randomUUID().toString(), 255, null);
            try {
                AliAuthInfoResponse aliAuthInfoResponseFetchAliAuthInfo = this.this$0.hybridWebViewApiClient.fetchAliAuthInfo(aliAuthInfoModel);
                if (aliAuthInfoResponseFetchAliAuthInfo == null || (data = aliAuthInfoResponseFetchAliAuthInfo.getData()) == null || (sign = data.getSign()) == null) {
                    this.$onResult.invoke(Boxing.boxInt(1001), "");
                } else {
                    if (StringsKt.isBlank(sign)) {
                        sign = null;
                    }
                    if (sign != null) {
                        this.$authInfo.element = aliAuthInfoModel.toQueryString(sign);
                    } else {
                        this.$onResult.invoke(Boxing.boxInt(1001), "");
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.$activity), Dispatchers.getMain(), null, new AnonymousClass4(new AuthTask(this.$activity).authV2((String) this.$authInfo.element, true), this.$onResult, null), 2, null);
            } catch (Exception e) {
                this.$onResult.invoke(Boxing.boxInt(1001), "");
                ExceptionHandler.normal(e);
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public AliPayFetcher(HybridWebViewApiClient hybridWebViewApiClient) {
        Intrinsics.checkNotNullParameter(hybridWebViewApiClient, "hybridWebViewApiClient");
        this.hybridWebViewApiClient = hybridWebViewApiClient;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher
    public void fetchCode(FragmentActivity activity, Function2 onResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "";
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), Dispatchers.getIO(), null, new AnonymousClass1(activity, this, ref$ObjectRef, onResult, null), 2, null);
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher
    public String platform() {
        return "ALIPAY";
    }
}
