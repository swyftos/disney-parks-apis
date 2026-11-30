package com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.z0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaWebPaymentActivityBinding;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.models.responses.WebPaymentMessage;
import com.disney.commerce.hkdlcommercelib.utilities.DialogUtils;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseActivity;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.i;
import ln0.j;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\f\u0010\u0010\u001a\u00020\r*\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0017J\b\u0010\u0012\u001a\u00020\rH\u0014J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\rH\u0002R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/webview/WebPaymentActivity;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseActivity;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceDpaWebPaymentActivityBinding;", "<init>", "()V", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "kotlin.jvm.PlatformType", "getCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator$delegate", "Lkotlin/Lazy;", "onCreate", C4Constants.LogDomain.DEFAULT, "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "onBackPressed", "onStart", "createViewBinding", "layoutInflater", "Landroid/view/LayoutInflater;", "showExitDialog", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class WebPaymentActivity extends HKDLBaseActivity<CommerceDpaWebPaymentActivityBinding> {
    public static final String ENTRY_POINT = "webPayment";
    public static final String INTENT_KEY_ORDER_ID = "orderId";
    public static final String INTENT_KEY_PAYMENT_METHOD = "paymentMethod";
    public static final String RESULT_INTENT = "webPaymentResult";

    /* JADX INFO: renamed from: coordinator$delegate, reason: from kotlin metadata */
    private final Lazy coordinator = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.a
        public final Object invoke() {
            return WebPaymentActivity.coordinator_delegate$lambda$0(this.a);
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2", f = "WebPaymentActivity.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MaintenanceUseCase $maintenanceUseCase;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1", f = "WebPaymentActivity.kt", i = {0}, l = {122}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, s = {"L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nWebPaymentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebPaymentActivity.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/webview/WebPaymentActivity$onViewCreated$2$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,249:1\n17#2:250\n19#2:254\n46#3:251\n51#3:253\n105#4:252\n*S KotlinDebug\n*F\n+ 1 WebPaymentActivity.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/webview/WebPaymentActivity$onViewCreated$2$1\n*L\n122#1:250\n122#1:254\n122#1:251\n122#1:253\n122#1:252\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ MaintenanceUseCase $maintenanceUseCase;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ WebPaymentActivity this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1$2, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1$2", f = "WebPaymentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00362 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                final /* synthetic */ p0 $$this$repeatOnLifecycle;
                int label;
                final /* synthetic */ WebPaymentActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00362(p0 p0Var, WebPaymentActivity webPaymentActivity, Continuation<? super C00362> continuation) {
                    super(2, continuation);
                    this.$$this$repeatOnLifecycle = p0Var;
                    this.this$0 = webPaymentActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00362(this.$$this$repeatOnLifecycle, this.this$0, continuation);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    com.disney.wdpro.commons.d dVar = this.this$0;
                    try {
                        Result.Companion companion = Result.Companion;
                        Intent intent = new Intent((Context) dVar, (Class<?>) MaintenanceActivity.class);
                        intent.putExtra(MaintenanceActivity.KEY_TITLE, ViewKt.localize((Context) dVar, "dpa_checkout_title"));
                        dVar.startActivity(intent);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MaintenanceUseCase maintenanceUseCase, WebPaymentActivity webPaymentActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$maintenanceUseCase = maintenanceUseCase;
                this.this$0 = webPaymentActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$maintenanceUseCase, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final StateFlow<Boolean> stateFlowIsCommerceMaintenance = this.$maintenanceUseCase.isCommerceMaintenance();
                    i<Boolean> iVar = new i<Boolean>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1$invokeSuspend$$inlined$filter$1

                        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 WebPaymentActivity.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/webview/WebPaymentActivity$onViewCreated$2$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n122#3:51\n*E\n"})
                        public static final class AnonymousClass2<T> implements j {
                            final /* synthetic */ j $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity$onViewCreated$2$1$invokeSuspend$$inlined$filter$1$2", f = "WebPaymentActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int I$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(j jVar) {
                                this.$this_unsafeFlow = jVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.label;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    j jVar = this.$this_unsafeFlow;
                                    if (((Boolean) obj).booleanValue()) {
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                                        anonymousClass1.I$0 = 0;
                                        anonymousClass1.label = 1;
                                        if (jVar.emit(obj, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                } else {
                                    if (i2 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        public Object collect(j jVar, Continuation continuation) {
                            Object objCollect = stateFlowIsCommerceMaintenance.collect(new AnonymousClass2(jVar), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                    C00362 c00362 = new C00362(p0Var, this.this$0, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.label = 1;
                    if (k.l(iVar, c00362, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MaintenanceUseCase maintenanceUseCase, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$maintenanceUseCase = maintenanceUseCase;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebPaymentActivity.this.new AnonymousClass2(this.$maintenanceUseCase, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WebPaymentActivity webPaymentActivity = WebPaymentActivity.this;
                u.b bVar = u.b.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$maintenanceUseCase, webPaymentActivity, null);
                this.label = 1;
                if (z0.b(webPaymentActivity, bVar, anonymousClass1, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final HybridCoordinator coordinator_delegate$lambda$0(WebPaymentActivity webPaymentActivity) {
        String str;
        String stringExtra = webPaymentActivity.getIntent().getStringExtra(INTENT_KEY_ORDER_ID);
        String str2 = C4Constants.LogDomain.DEFAULT;
        if (stringExtra == null) {
            stringExtra = C4Constants.LogDomain.DEFAULT;
        }
        String stringExtra2 = webPaymentActivity.getIntent().getStringExtra(INTENT_KEY_PAYMENT_METHOD);
        if (stringExtra2 != null) {
            str2 = stringExtra2;
        }
        Context applicationContext = webPaymentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String uDSBaseUrl = CommerceXKt.asCommerceComponent(applicationContext).getCommonResourceManager().getUDSBaseUrl();
        if (str2.length() > 0) {
            str = uDSBaseUrl + "uds/svc/payment/checkout-form/?orderId=" + stringExtra + "&paymentMethod=" + str2;
        } else {
            str = uDSBaseUrl + "uds/svc/payment/checkout-form/?orderId=" + stringExtra;
        }
        return HybridFactory.makeCoordinator(webPaymentActivity, (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), "\n        {\n            \"id\": \"quick-start\",\n            \"entryPoints\": [\n                {\n                    \"id\": \"webPayment\",\n                    \"startUrl\": \"" + str + "\",\n                    \"webViewFinishTimeoutInSec\": 20,\n                    \"readyMessageTimeoutInSec\": 25\n                }\n            ],\n            \"plugins\": [\n                {\n                    \"id\": HKDLCommercePlugin\n                }\n            ]\n        }\n        ", HybridWebConfig.class), CollectionsKt.listOf(NavigationActionPlugin.class), CollectionsKt.emptyList());
    }

    private final HybridCoordinator getCoordinator() {
        return (HybridCoordinator) this.coordinator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(WebPaymentActivity webPaymentActivity) {
        webPaymentActivity.showExitDialog();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showExitDialog() {
        DialogUtils.INSTANCE.showTwoOptionDialog(this, ViewKt.localize((Context) this, "pop_up_exit_session_title"), ViewKt.localize((Context) this, "pop_up_exit_session_content"), ViewKt.localize((Context) this, "pop_up_exit_session_quit_button"), new DialogInterface.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebPaymentActivity.showExitDialog$lambda$0(this.a, dialogInterface, i);
            }
        }, ViewKt.localize((Context) this, "generic_cancel"), new DialogInterface.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebPaymentActivity.showExitDialog$lambda$1(dialogInterface, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showExitDialog$lambda$0(WebPaymentActivity webPaymentActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        String stringExtra = webPaymentActivity.getIntent().getStringExtra(INTENT_KEY_ORDER_ID);
        if (stringExtra == null) {
            stringExtra = C4Constants.LogDomain.DEFAULT;
        }
        Intent intent = new Intent();
        intent.putExtra(RESULT_INTENT, new WebPaymentMessage(stringExtra, C4Constants.LogDomain.DEFAULT, CommerceConstants.WEB_PAYMENT_STATUS_PENDING));
        webPaymentActivity.setResult(-1, intent);
        webPaymentActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitDialog$lambda$1(DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        showExitDialog();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().setFlags(8192, 8192);
        super.onCreate(savedInstanceState);
    }

    protected void onStart() {
        super.onStart();
        if (getCoordinator().getCurrentEntryPointConfig().getId() == null) {
            getCoordinator().load(ENTRY_POINT, MapsKt.emptyMap());
        }
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceDpaWebPaymentActivityBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceDpaWebPaymentActivityBinding commerceDpaWebPaymentActivityBindingInflate = CommerceDpaWebPaymentActivityBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceDpaWebPaymentActivityBindingInflate, "inflate(...)");
        return commerceDpaWebPaymentActivityBindingInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseActivity
    public void onViewCreated(CommerceDpaWebPaymentActivityBinding commerceDpaWebPaymentActivityBinding) {
        Intrinsics.checkNotNullParameter(commerceDpaWebPaymentActivityBinding, "<this>");
        commerceDpaWebPaymentActivityBinding.toolbar.setNavbarType(new NavbarType.Close(ViewKt.localize((Context) this, "dpa_checkout_title"), new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.b
            public final Object invoke() {
                return WebPaymentActivity.onViewCreated$lambda$0(this.a);
            }
        }));
        Plugin plugin = getCoordinator().getPlugin(NavigationActionPlugin.ID);
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.NavigationActionPlugin");
        ((NavigationActionPlugin) plugin).setActivity(this);
        getSupportFragmentManager().r().v(R.id.webContainer, getCoordinator().getHybridFragment()).k();
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent().manager().getMaintenanceUseCase(), null), 3, (Object) null);
    }
}
