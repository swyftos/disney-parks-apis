package com.disney.wdpro.flutter.park.channels;

import com.disney.wdpro.flutter.commons.channels.MethodChannelHandler;
import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/flutter/park/channels/DpepFdsMethodChannel;", "Lcom/disney/wdpro/flutter/commons/channels/MethodChannelHandler;", "Lcom/disney/wdpro/flutter/park/das/DasEligibilityProvider;", "eligibilityProvider", "<init>", "(Lcom/disney/wdpro/flutter/park/das/DasEligibilityProvider;)V", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "", "checkEligibility", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "dispose", "()V", "Lcom/disney/wdpro/flutter/park/das/DasEligibilityProvider;", "", "channelName", "Ljava/lang/String;", "getChannelName", "()Ljava/lang/String;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "Companion", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DpepFdsMethodChannel implements MethodChannelHandler {

    @NotNull
    public static final String CHANNEL_NAME = "dpep_fds";

    @NotNull
    private static final String METHOD_IS_ELIGIBLE = "isEligible";

    @NotNull
    private static final String TAG = "DasEligibility";

    @NotNull
    private final String channelName;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final DasEligibilityProvider eligibilityProvider;

    /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel$checkEligibility$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel$checkEligibility$1", f = "DpepFdsMethodChannel.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel$checkEligibility$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel$checkEligibility$1$1", f = "DpepFdsMethodChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00241 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isEligible;
            final /* synthetic */ MethodChannel.Result $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00241(boolean z, MethodChannel.Result result, Continuation<? super C00241> continuation) {
                super(2, continuation);
                this.$isEligible = z;
                this.$result = result;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00241(this.$isEligible, this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                boolean z = this.$isEligible;
                StringBuilder sb = new StringBuilder();
                sb.append("checkEligibility: Returning success result to Flutter: ");
                sb.append(z);
                this.$result.success(Boxing.boxBoolean(this.$isEligible));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel$checkEligibility$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel$checkEligibility$1$2", f = "DpepFdsMethodChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ MethodChannel.Result $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(MethodChannel.Result result, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$result = result;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$result.success(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MethodChannel.Result result, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DpepFdsMethodChannel.this.new AnonymousClass1(this.$result, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DasEligibilityProvider dasEligibilityProvider = DpepFdsMethodChannel.this.eligibilityProvider;
                    this.L$0 = p0Var;
                    this.label = 1;
                    obj = dasEligibilityProvider.isEligible(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                StringBuilder sb = new StringBuilder();
                sb.append("checkEligibility: Eligibility check completed - isEligible=");
                sb.append(zBooleanValue);
                i.d(p0Var, g1.c(), (r0) null, new C00241(zBooleanValue, this.$result, null), 2, (Object) null);
            } catch (Exception unused) {
                i.d(p0Var, g1.c(), (r0) null, new AnonymousClass2(this.$result, null), 2, (Object) null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DpepFdsMethodChannel(@NotNull DasEligibilityProvider dasEligibilityProvider) {
        Intrinsics.checkNotNullParameter(dasEligibilityProvider, "eligibilityProvider");
        this.eligibilityProvider = dasEligibilityProvider;
        this.channelName = CHANNEL_NAME;
        this.coroutineScope = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.c()));
    }

    private final void checkEligibility(MethodChannel.Result result) {
        i.d(this.coroutineScope, g1.b(), (r0) null, new AnonymousClass1(result, null), 2, (Object) null);
    }

    @Override // com.disney.wdpro.flutter.commons.channels.MethodChannelHandler
    public void dispose() {
        q0.f(this.coroutineScope, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.disney.wdpro.flutter.commons.channels.MethodChannelHandler
    @NotNull
    public String getChannelName() {
        return this.channelName;
    }

    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        StringBuilder sb = new StringBuilder();
        sb.append("onMethodCall: method=");
        sb.append(str);
        if (Intrinsics.areEqual(call.method, METHOD_IS_ELIGIBLE)) {
            checkEligibility(result);
            return;
        }
        String str2 = call.method;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Method not implemented: ");
        sb2.append(str2);
        result.notImplemented();
    }
}
