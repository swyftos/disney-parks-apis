package com.disney.dpep_plans;

import android.app.Application;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.di.p;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.ItineraryComponentsProvider;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/dpep_plans/DpepPlansPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", C4Constants.LogDomain.DEFAULT, "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "binding", "onDetachedFromEngine", C4Constants.LogDomain.DEFAULT, "TAG", "Ljava/lang/String;", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/plugin/common/MethodChannel;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "dpep_plans_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepPlansPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {

    @NotNull
    private final String TAG = "DpepPlansPlugin";
    private MethodChannel channel;
    private x time;

    /* JADX INFO: renamed from: com.disney.dpep_plans.DpepPlansPlugin$onMethodCall$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_plans.DpepPlansPlugin$onMethodCall$1", f = "DpepPlansPlugin.kt", i = {0}, l = {58}, m = "invokeSuspend", n = {"exception"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, Object> $data;
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        int label;
        final /* synthetic */ DpepPlansPlugin this$0;

        /* JADX INFO: renamed from: com.disney.dpep_plans.DpepPlansPlugin$onMethodCall$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_plans.DpepPlansPlugin$onMethodCall$1$1", f = "DpepPlansPlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Throwable $exception;
            final /* synthetic */ MethodChannel.Result $result;
            int label;
            final /* synthetic */ DpepPlansPlugin this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00131(DpepPlansPlugin dpepPlansPlugin, Throwable th, MethodChannel.Result result, Continuation<? super C00131> continuation) {
                super(2, continuation);
                this.this$0 = dpepPlansPlugin;
                this.$exception = th;
                this.$result = result;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00131(this.this$0, this.$exception, this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$result.error(C4Constants.LogDomain.DEFAULT, this.this$0.TAG + ": " + ExceptionsKt.stackTraceToString(this.$exception), this.$exception);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MethodChannel.Result result, Map<String, ? extends Object> map, DpepPlansPlugin dpepPlansPlugin, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = result;
            this.$data = map;
            this.this$0 = dpepPlansPlugin;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.$data, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    this.$result.success(DpepPlansUtils.INSTANCE.getItineraryPlansFlutterResponse(this.$data));
                } catch (Throwable th) {
                    p2 p2VarC = g1.c();
                    C00131 c00131 = new C00131(this.this$0, th, this.$result, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                    this.label = 1;
                    if (i.g(p2VarC, c00131, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dpep_plans");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        try {
            p applicationContext = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            x time = ((Application) applicationContext).getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            this.time = time;
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            ItineraryComponentsProvider applicationContext2 = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            try {
                ItineraryCacheApiClient itineraryCacheApiClient = ((Application) applicationContext2).getItineraryCacheApiClient();
                DpepPlansUtils dpepPlansUtils = DpepPlansUtils.INSTANCE;
                x xVar = this.time;
                if (xVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("time");
                    xVar = null;
                }
                dpepPlansUtils.init(itineraryCacheApiClient, xVar);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder();
                sb.append("TAG - Error: ");
                sb.append(message);
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        if (!Intrinsics.areEqual(call.method, "getPlans")) {
            result.notImplemented();
            return;
        }
        try {
            Object obj = call.arguments;
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                return;
            }
            i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new AnonymousClass1(result, map, this, null), 3, (Object) null);
        } catch (Exception e) {
            ExceptionsKt.stackTraceToString(e);
        }
    }
}
