package com.disney.wdpro.hawkeye.headless.agt.handshake;

import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central;
import ct.Gadget;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.h0;
import zm0.j;
import zm0.k;
import zm0.n0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\"\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0086@¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b%\u0010\u001dJ\r\u0010&\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\"\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00101¨\u0006?"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/handshake/a;", StringUtils.EMPTY, "Lbt/c;", "logger", "Lkotlinx/coroutines/p0;", "scope", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "peripheral", "Ljt/a;", "payloadAssembler", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "handshakeRepository", "<init>", "(Lbt/c;Lkotlinx/coroutines/p0;Lcom/disney/wdpro/hawkeye/headless/ble/h;Ljt/a;Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "desiredStage", "Lcom/disney/wdpro/hawkeye/headless/agt/b;", "operation", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;", "command", StringUtils.EMPTY, "j", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;Lcom/disney/wdpro/hawkeye/headless/agt/b;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "directiveName", "i", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;Lcom/disney/wdpro/hawkeye/headless/agt/b;Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handshakeStage", "p", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "payload", "Ljt/g;", "buffer", "n", "([BLjt/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stage", "o", "m", "()V", "Lbt/c;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "Lzm0/d0;", "_state", "Lzm0/d0;", "Lzm0/h0;", "state", "Lzm0/h0;", "l", "()Lzm0/h0;", "Lcom/disney/wdpro/hawkeye/headless/agt/a;", "handshakeStateMachine", "Lcom/disney/wdpro/hawkeye/headless/agt/a;", "Lct/b;", "gadgetState", "k", "()Lzm0/d0;", StringUtils.EMPTY, "timeSinceLastCharacteristicChangeInMillis", "Ljava/lang/Long;", "handshakeFallbackFlow", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final d0<com.disney.wdpro.hawkeye.headless.agt.c> _state;

    @NotNull
    private final d0<Gadget> gadgetState;

    @NotNull
    private final h0<Gadget> handshakeFallbackFlow;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.handshake.c handshakeRepository;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.a handshakeStateMachine;

    @NotNull
    private final bt.c logger;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.ble.h peripheral;

    @NotNull
    private final p0 scope;

    @NotNull
    private final h0<com.disney.wdpro.hawkeye.headless.agt.c> state;

    @Nullable
    private volatile Long timeSinceLastCharacteristicChangeInMillis;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {232, 234}, m = "executeAlexaDirective", n = {"desiredStage", "operation", "directiveName", "desiredStage", "operation", "directiveName", "stage"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C0042a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C0042a(Continuation<? super C0042a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.i(null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {221, 223}, m = "executeControlCommand", n = {"desiredStage", "operation", "command", "desiredStage", "operation", "command", "stage"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.j(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzm0/j;", "Lct/b;", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {77, 82, 95, 97, 99}, m = "invokeSuspend", n = {"$this$flow", "lastTimeUpdated", "$this$flow", "lastTimeUpdated", "currentTime", "elapsedTime", "$this$flow", "lastTimeUpdated", "deviceInfo", "gadget", "currentTime", "elapsedTime", "$this$flow", "lastTimeUpdated", "currentTime", "elapsedTime", "$this$flow", "lastTimeUpdated", "currentTime", "elapsedTime"}, s = {"L$0", "L$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAGTHandshakeHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTHandshakeHandler.kt\ncom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,248:1\n375#2:249\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTHandshakeHandler.kt\ncom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1\n*L\n74#1:249\n*E\n"})
    static final class c extends SuspendLambda implements Function2<j<? super Gadget>, Continuation<? super Unit>, Object> {
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0043a extends SuspendLambda implements Function2<p0, Continuation<? super HawkeyeHandshakeInfo>, Object> {
            int label;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0043a(a aVar, Continuation<? super C0043a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0043a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.agt.handshake.c cVar = this.this$0.handshakeRepository;
                String deviceName = this.this$0.peripheral.getDeviceName();
                return cVar.a(deviceName != null ? StringsKt.takeLast(deviceName, 4) : null);
            }

            public final Object invoke(p0 p0Var, Continuation<? super HawkeyeHandshakeInfo> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = a.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0163 -> B:49:0x0166). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:18:0x006e
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 367
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.handshake.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(j<? super Gadget> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lct/b;", StringUtils.EMPTY, "it", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$2", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function3<j<? super Gadget>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        d(Continuation<? super d> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j<? super Gadget> jVar, Throwable th, Continuation<? super Unit> continuation) {
            return a.this.new d(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            a.this.logger.a(new bt.b.GadgetEvent("There was an issue when waiting for the handshake fallback"));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lct/b;", "it", StringUtils.EMPTY, "<anonymous>", "(Lct/b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<Gadget, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super Unit> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = a.this.new e(continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Gadget gadget = (Gadget) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (gadget != null && q0.i(a.this.scope)) {
                a.this._state.setValue(com.disney.wdpro.hawkeye.headless.agt.c.READY);
                a.this.k().setValue(gadget);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {123, 137, 151, 165, 188, 190}, m = "processNewPayload", n = {"payload", "buffer", "stageResult", "data", "payload", "buffer", "stageResult", "data", "payload", "buffer", "stageResult", "data", "payload", "buffer", "stageResult", "data", "payload", "buffer", "stageResult", "data", "operation", "payload", "buffer", "stageResult", "data", "operation", "stage"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class f extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.n(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 1}, l = {210, 211}, m = "resetHandshakeHandlerStage", n = {"stage", "stage"}, s = {"L$0", "L$0"}, v = 1)
    static final class g extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.o(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/headless/agt/c;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$suspendUntilStage$2", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super com.disney.wdpro.hawkeye.headless.agt.c>, Object> {
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.agt.c $handshakeStage;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.a$h$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/c;", "it", StringUtils.EMPTY, "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;)Z"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$suspendUntilStage$2$1", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0044a extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.c, Continuation<? super Boolean>, Object> {
            final /* synthetic */ com.disney.wdpro.hawkeye.headless.agt.c $handshakeStage;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0044a(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super C0044a> continuation) {
                super(2, continuation);
                this.$handshakeStage = cVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super Boolean> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0044a c0044a = new C0044a(this.$handshakeStage, continuation);
                c0044a.L$0 = obj;
                return c0044a;
            }

            public final Object invokeSuspend(Object obj) {
                com.disney.wdpro.hawkeye.headless.agt.c cVar = (com.disney.wdpro.hawkeye.headless.agt.c) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(cVar == this.$handshakeStage);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$handshakeStage = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new h(this.$handshakeStage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            h0<com.disney.wdpro.hawkeye.headless.agt.c> h0VarL = a.this.l();
            C0044a c0044a = new C0044a(this.$handshakeStage, null);
            this.label = 1;
            Object objC = k.C(h0VarL, c0044a, this);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        }

        public final Object invoke(p0 p0Var, Continuation<? super com.disney.wdpro.hawkeye.headless.agt.c> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull bt.c cVar, @NotNull p0 p0Var, @NotNull com.disney.wdpro.hawkeye.headless.ble.h hVar, @NotNull jt.a aVar, @NotNull com.disney.wdpro.hawkeye.headless.agt.handshake.c cVar2) {
        Intrinsics.checkNotNullParameter(cVar, "logger");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(hVar, "peripheral");
        Intrinsics.checkNotNullParameter(aVar, "payloadAssembler");
        Intrinsics.checkNotNullParameter(cVar2, "handshakeRepository");
        this.logger = cVar;
        this.scope = p0Var;
        this.peripheral = hVar;
        this.handshakeRepository = cVar2;
        d0<com.disney.wdpro.hawkeye.headless.agt.c> d0VarA = s0.a(com.disney.wdpro.hawkeye.headless.agt.c.EXPECTING_PV_PACKET);
        this._state = d0VarA;
        this.state = k.b(d0VarA);
        this.handshakeStateMachine = new com.disney.wdpro.hawkeye.headless.agt.a(d0VarA, aVar);
        this.gadgetState = s0.a((Object) null);
        this.handshakeFallbackFlow = k.d0(k.U(k.h(k.K(new c(null)), new d(null)), new e(null)), p0Var, n0.a.c(), 0, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008c, code lost:
    
        if (r7.c(r5, r8, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(com.disney.wdpro.hawkeye.headless.agt.c cVar, com.disney.wdpro.hawkeye.headless.agt.b bVar, com.disney.wdpro.hawkeye.headless.agt.directive.f fVar, Continuation<? super Unit> continuation) {
        C0042a c0042a;
        if (continuation instanceof C0042a) {
            c0042a = (C0042a) continuation;
            int i = c0042a.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0042a.label = i - Integer.MIN_VALUE;
            } else {
                c0042a = new C0042a(continuation);
            }
        } else {
            c0042a = new C0042a(continuation);
        }
        Object objP = c0042a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0042a.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objP);
            c0042a.L$0 = cVar;
            c0042a.L$1 = bVar;
            c0042a.L$2 = fVar;
            c0042a.label = 1;
            objP = p(cVar, c0042a);
            if (objP != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            fVar = (com.disney.wdpro.hawkeye.headless.agt.directive.f) c0042a.L$2;
            bVar = (com.disney.wdpro.hawkeye.headless.agt.b) c0042a.L$1;
            cVar = (com.disney.wdpro.hawkeye.headless.agt.c) c0042a.L$0;
            ResultKt.throwOnFailure(objP);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objP);
        }
        return Unit.INSTANCE;
        com.disney.wdpro.hawkeye.headless.agt.c cVar2 = (com.disney.wdpro.hawkeye.headless.agt.c) objP;
        if (cVar2 != cVar) {
            return Unit.INSTANCE;
        }
        com.disney.wdpro.hawkeye.headless.ble.h hVar = this.peripheral;
        c0042a.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
        c0042a.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
        c0042a.L$2 = SpillingKt.nullOutSpilledVariable(fVar);
        c0042a.L$3 = SpillingKt.nullOutSpilledVariable(cVar2);
        c0042a.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008c, code lost:
    
        if (r7.b(r5, r8, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(com.disney.wdpro.hawkeye.headless.agt.c cVar, com.disney.wdpro.hawkeye.headless.agt.b bVar, Accessories.Command command, Continuation<? super Unit> continuation) {
        b bVar2;
        if (continuation instanceof b) {
            bVar2 = (b) continuation;
            int i = bVar2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar2.label = i - Integer.MIN_VALUE;
            } else {
                bVar2 = new b(continuation);
            }
        } else {
            bVar2 = new b(continuation);
        }
        Object objP = bVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objP);
            bVar2.L$0 = cVar;
            bVar2.L$1 = bVar;
            bVar2.L$2 = command;
            bVar2.label = 1;
            objP = p(cVar, bVar2);
            if (objP != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            command = (Accessories.Command) bVar2.L$2;
            bVar = (com.disney.wdpro.hawkeye.headless.agt.b) bVar2.L$1;
            cVar = (com.disney.wdpro.hawkeye.headless.agt.c) bVar2.L$0;
            ResultKt.throwOnFailure(objP);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objP);
        }
        return Unit.INSTANCE;
        com.disney.wdpro.hawkeye.headless.agt.c cVar2 = (com.disney.wdpro.hawkeye.headless.agt.c) objP;
        if (cVar2 != cVar) {
            return Unit.INSTANCE;
        }
        com.disney.wdpro.hawkeye.headless.ble.h hVar = this.peripheral;
        bVar2.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
        bVar2.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
        bVar2.L$2 = SpillingKt.nullOutSpilledVariable(command);
        bVar2.L$3 = SpillingKt.nullOutSpilledVariable(cVar2);
        bVar2.label = 2;
    }

    private final Object p(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super com.disney.wdpro.hawkeye.headless.agt.c> continuation) {
        return m3.e(10000L, new h(cVar, null), continuation);
    }

    @NotNull
    public final d0<Gadget> k() {
        return this.gadgetState;
    }

    @NotNull
    public final h0<com.disney.wdpro.hawkeye.headless.agt.c> l() {
        return this.state;
    }

    public final void m() {
        this.timeSinceLastCharacteristicChangeInMillis = Long.valueOf(new Date().getTime());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x0275  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0106, code lost:
    
        if (j(r3, r4, r5, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0155, code lost:
    
        if (j(r3, r4, r5, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x01ac, code lost:
    
        if (j(r3, r4, r5, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x020b, code lost:
    
        if (i(r3, r4, r5, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x02a9, code lost:
    
        if (r11.a(r5, r6, r0) == r1) goto L50;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(@NotNull byte[] bArr, @NotNull jt.g gVar, @NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException, com.google.protobuf.n0 {
        f fVar;
        wt.a<com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a> aVarF;
        byte[] bArr2;
        com.disney.wdpro.hawkeye.headless.agt.b bVar;
        jt.g gVar2;
        com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a abstractC0028a;
        com.disney.wdpro.hawkeye.headless.agt.c cVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.label = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (fVar.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                aVarF = this.handshakeStateMachine.f(bArr, gVar);
                if (!(aVarF instanceof wt.a.Failure)) {
                    if (aVarF instanceof wt.a.Success) {
                        wt.a.Success success = (wt.a.Success) aVarF;
                        this.logger.a(new bt.b.HandshakeEvent("Changed Handshake state to " + success.a()));
                        com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a abstractC0028a2 = (com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a) success.a();
                        if (abstractC0028a2 instanceof com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.ProtocolVersion) {
                            com.disney.wdpro.hawkeye.headless.agt.c cVar2 = com.disney.wdpro.hawkeye.headless.agt.c.EXPECTING_DEVICE_INFO_QUERY;
                            com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.ProtocolVersion protocolVersion = (com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.ProtocolVersion) abstractC0028a2;
                            com.disney.wdpro.hawkeye.headless.agt.b bVar2 = new com.disney.wdpro.hawkeye.headless.agt.b(new jt.b(new jt.b.PackagerConfig(protocolVersion.getMaxTransactionalSize(), protocolVersion.getMtu())), this.logger);
                            Accessories.Command command = Accessories.Command.GET_DEVICE_INFORMATION;
                            fVar.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                            fVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                            fVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarF);
                            fVar.L$3 = SpillingKt.nullOutSpilledVariable(abstractC0028a2);
                            fVar.label = 1;
                        } else if (abstractC0028a2 instanceof com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfo) {
                            com.disney.wdpro.hawkeye.headless.agt.c cVar3 = com.disney.wdpro.hawkeye.headless.agt.c.EXPECTING_DEVICE_FEATURE_QUERY;
                            com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfo deviceInfo = (com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfo) abstractC0028a2;
                            com.disney.wdpro.hawkeye.headless.agt.b bVar3 = new com.disney.wdpro.hawkeye.headless.agt.b(new jt.b(new jt.b.PackagerConfig(deviceInfo.getProtocolVersion().getMaxTransactionalSize(), deviceInfo.getProtocolVersion().getMtu())), this.logger);
                            Accessories.Command command2 = Accessories.Command.GET_DEVICE_FEATURES;
                            fVar.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                            fVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                            fVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarF);
                            fVar.L$3 = SpillingKt.nullOutSpilledVariable(abstractC0028a2);
                            fVar.label = 2;
                        } else if (abstractC0028a2 instanceof com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfoWithFeatures) {
                            com.disney.wdpro.hawkeye.headless.agt.c cVar4 = com.disney.wdpro.hawkeye.headless.agt.c.EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY;
                            com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfoWithFeatures deviceInfoWithFeatures = (com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfoWithFeatures) abstractC0028a2;
                            com.disney.wdpro.hawkeye.headless.agt.b bVar4 = new com.disney.wdpro.hawkeye.headless.agt.b(new jt.b(new jt.b.PackagerConfig(deviceInfoWithFeatures.getDeviceInfo().getProtocolVersion().getMaxTransactionalSize(), deviceInfoWithFeatures.getDeviceInfo().getProtocolVersion().getMtu())), this.logger);
                            Accessories.Command command3 = Accessories.Command.GET_FIRMWARE_INFORMATION;
                            fVar.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                            fVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                            fVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarF);
                            fVar.L$3 = SpillingKt.nullOutSpilledVariable(abstractC0028a2);
                            fVar.label = 3;
                        } else if (abstractC0028a2 instanceof com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfoWithFeaturesAndFirmware) {
                            com.disney.wdpro.hawkeye.headless.agt.c cVar5 = com.disney.wdpro.hawkeye.headless.agt.c.EXPECT_CENTRAL_INFORMATION_QUERY;
                            com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfoWithFeaturesAndFirmware deviceInfoWithFeaturesAndFirmware = (com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.DeviceInfoWithFeaturesAndFirmware) abstractC0028a2;
                            com.disney.wdpro.hawkeye.headless.agt.b bVar5 = new com.disney.wdpro.hawkeye.headless.agt.b(new jt.b(new jt.b.PackagerConfig(deviceInfoWithFeaturesAndFirmware.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMaxTransactionalSize(), deviceInfoWithFeaturesAndFirmware.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMtu())), this.logger);
                            com.disney.wdpro.hawkeye.headless.agt.directive.f.c cVar6 = com.disney.wdpro.hawkeye.headless.agt.directive.f.c.INSTANCE;
                            fVar.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                            fVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                            fVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarF);
                            fVar.L$3 = SpillingKt.nullOutSpilledVariable(abstractC0028a2);
                            fVar.label = 4;
                        } else {
                            if (abstractC0028a2 instanceof com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.LinkInformation) {
                                com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.LinkInformation linkInformation = (com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.LinkInformation) abstractC0028a2;
                                com.disney.wdpro.hawkeye.headless.agt.b bVar6 = new com.disney.wdpro.hawkeye.headless.agt.b(new jt.b(new jt.b.PackagerConfig(linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMaxTransactionalSize(), linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMtu())), this.logger);
                                com.disney.wdpro.hawkeye.headless.agt.c cVar7 = com.disney.wdpro.hawkeye.headless.agt.c.READY;
                                fVar.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                                fVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                                fVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarF);
                                fVar.L$3 = abstractC0028a2;
                                fVar.L$4 = bVar6;
                                fVar.label = 5;
                                Object objP = p(cVar7, fVar);
                                if (objP != coroutine_suspended) {
                                    bArr2 = bArr;
                                    bVar = bVar6;
                                    gVar2 = gVar;
                                    abstractC0028a = abstractC0028a2;
                                    obj = objP;
                                    cVar = (com.disney.wdpro.hawkeye.headless.agt.c) obj;
                                    if (cVar == com.disney.wdpro.hawkeye.headless.agt.c.READY) {
                                        com.disney.wdpro.hawkeye.headless.ble.h hVar = this.peripheral;
                                        Central.CentralInformation information = ((com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.LinkInformation) abstractC0028a).getInformation();
                                        fVar.L$0 = SpillingKt.nullOutSpilledVariable(bArr2);
                                        fVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar2);
                                        fVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarF);
                                        fVar.L$3 = SpillingKt.nullOutSpilledVariable(abstractC0028a);
                                        fVar.L$4 = SpillingKt.nullOutSpilledVariable(bVar);
                                        fVar.L$5 = SpillingKt.nullOutSpilledVariable(cVar);
                                        fVar.label = 6;
                                    }
                                    break;
                                }
                                return coroutine_suspended;
                            }
                            if (!(abstractC0028a2 instanceof com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.Ready)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.gadgetState.setValue(((com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.Ready) abstractC0028a2).getGadget());
                            m();
                        }
                    } else if (aVarF != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    break;
                } else {
                    this.logger.a(new bt.b.HandshakeEvent("Handshake payload processing failed " + ((wt.a.Failure) aVarF).getException()));
                    this.peripheral.c();
                }
                return Unit.INSTANCE;
            case 1:
            case 2:
            case 3:
            case 4:
                ResultKt.throwOnFailure(obj);
                m();
                return Unit.INSTANCE;
            case 5:
                bVar = (com.disney.wdpro.hawkeye.headless.agt.b) fVar.L$4;
                abstractC0028a = (com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a) fVar.L$3;
                aVarF = (wt.a) fVar.L$2;
                gVar2 = (jt.g) fVar.L$1;
                bArr2 = (byte[]) fVar.L$0;
                ResultKt.throwOnFailure(obj);
                cVar = (com.disney.wdpro.hawkeye.headless.agt.c) obj;
                if (cVar == com.disney.wdpro.hawkeye.headless.agt.c.READY) {
                    com.disney.wdpro.hawkeye.headless.ble.h hVar2 = this.peripheral;
                    Central.CentralInformation information2 = ((com.disney.wdpro.hawkeye.headless.agt.a.AbstractC0028a.LinkInformation) abstractC0028a).getInformation();
                    fVar.L$0 = SpillingKt.nullOutSpilledVariable(bArr2);
                    fVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar2);
                    fVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarF);
                    fVar.L$3 = SpillingKt.nullOutSpilledVariable(abstractC0028a);
                    fVar.L$4 = SpillingKt.nullOutSpilledVariable(bVar);
                    fVar.L$5 = SpillingKt.nullOutSpilledVariable(cVar);
                    fVar.label = 6;
                    break;
                }
                m();
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                m();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        if (r8.emit((java.lang.Object) null, r0) == r1) goto L23;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(@NotNull com.disney.wdpro.hawkeye.headless.agt.c cVar, @NotNull Continuation<? super Unit> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.label = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj = gVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this._state.getValue() != cVar) {
                d0<com.disney.wdpro.hawkeye.headless.agt.c> d0Var = this._state;
                gVar.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                gVar.label = 1;
                if (d0Var.emit(cVar, gVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            cVar = (com.disney.wdpro.hawkeye.headless.agt.c) gVar.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.timeSinceLastCharacteristicChangeInMillis = null;
        return Unit.INSTANCE;
        d0<Gadget> d0Var2 = this.gadgetState;
        gVar.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
        gVar.label = 2;
    }
}
