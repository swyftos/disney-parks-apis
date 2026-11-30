package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ws.a0;
import ws.b0;
import ws.c0;
import ws.d0;
import ws.e0;
import ws.l;
import ws.m;
import ws.n;
import ws.o;
import ws.p;
import ws.q;
import ws.r;
import ws.s;
import ws.t;
import ws.u;
import ws.v;
import ws.w;
import ws.x;
import ws.y;
import ws.z;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011\"\b\b\u0000\u0010\u000e*\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/h;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/h$a;", "config", "Lbt/c;", "agtLogger", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/h$a;Lbt/c;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "directive", StringUtils.EMPTY, "c", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;)[B", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "T", "Lkotlin/reflect/KClass;", "responseClass", "Lwt/a;", "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbt/c;", "Lym0/g;", "responseChannel", "Lym0/g;", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "peripheral", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", StringUtils.EMPTY, "ttl", "J", "Ljt/g;", "buffer", "Ljt/g;", "Ljt/e;", "payloadPackager", "Ljt/e;", "Lws/f;", "discoverComposer", "Lws/f;", "Lws/c;", "batteryStatusComposer", "Lws/c;", "Lws/r;", "playAnimationComposer", "Lws/r;", "Lws/s;", "playCustomAnimationComposer", "Lws/s;", "Lws/m;", "getHapticsStatusComposer", "Lws/m;", "Lws/x;", "setHapticStatusComposer", "Lws/x;", "Lws/d;", "beginAssetOTAComposer", "Lws/d;", "Lws/c0;", "updateAssetComposer", "Lws/c0;", "Lws/b;", "applyAssetUpdateComposer", "Lws/b;", "Lws/h;", "getAssetsVersionComposer", "Lws/h;", "Lws/a;", "abortAssetUpdate", "Lws/a;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTDirectiveExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTDirectiveExecutor.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutorImpl\n+ 2 HawkeyeAgtResponseBuffer.kt\ncom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,203:1\n78#2,3:204\n84#2,2:209\n81#2,6:211\n1869#3,2:207\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTDirectiveExecutor.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutorImpl\n*L\n130#1:204,3\n130#1:209,2\n130#1:211,6\n145#1:207,2\n*E\n"})
public final class h implements g {

    @NotNull
    private final ws.a abortAssetUpdate;

    @NotNull
    private final bt.c agtLogger;

    @NotNull
    private final ws.b applyAssetUpdateComposer;

    @NotNull
    private final ws.c batteryStatusComposer;

    @NotNull
    private final ws.d beginAssetOTAComposer;

    @NotNull
    private final jt.g buffer;

    @NotNull
    private final ws.f discoverComposer;

    @NotNull
    private final ws.h getAssetsVersionComposer;

    @NotNull
    private final m getHapticsStatusComposer;

    @NotNull
    private final jt.e payloadPackager;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.ble.h peripheral;

    @NotNull
    private final r playAnimationComposer;

    @NotNull
    private final s playCustomAnimationComposer;

    @NotNull
    private final ym0.g<i> responseChannel;

    @NotNull
    private final x setHapticStatusComposer;
    private final long ttl;

    @NotNull
    private final c0 updateAssetComposer;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.h$a, reason: from toString */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/h$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "peripheral", StringUtils.EMPTY, "timeoutTTL", "Ljt/g;", "directiveResponseBuffer", "Lym0/g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "directiveChannel", "Ljt/e;", "payloadPackager", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;JLjt/g;Lym0/g;Ljt/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "d", "()Lcom/disney/wdpro/hawkeye/headless/ble/h;", "J", "e", "()J", "Ljt/g;", "b", "()Ljt/g;", "Lym0/g;", "a", "()Lym0/g;", "Ljt/e;", "c", "()Ljt/e;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DirectiveExecutorConfig {

        @NotNull
        private final ym0.g<i> directiveChannel;

        @NotNull
        private final jt.g directiveResponseBuffer;

        @NotNull
        private final jt.e payloadPackager;

        @NotNull
        private final com.disney.wdpro.hawkeye.headless.ble.h peripheral;
        private final long timeoutTTL;

        public DirectiveExecutorConfig(@NotNull com.disney.wdpro.hawkeye.headless.ble.h hVar, long j, @NotNull jt.g gVar, @NotNull ym0.g<i> gVar2, @NotNull jt.e eVar) {
            Intrinsics.checkNotNullParameter(hVar, "peripheral");
            Intrinsics.checkNotNullParameter(gVar, "directiveResponseBuffer");
            Intrinsics.checkNotNullParameter(gVar2, "directiveChannel");
            Intrinsics.checkNotNullParameter(eVar, "payloadPackager");
            this.peripheral = hVar;
            this.timeoutTTL = j;
            this.directiveResponseBuffer = gVar;
            this.directiveChannel = gVar2;
            this.payloadPackager = eVar;
        }

        @NotNull
        public final ym0.g<i> a() {
            return this.directiveChannel;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final jt.g getDirectiveResponseBuffer() {
            return this.directiveResponseBuffer;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final jt.e getPayloadPackager() {
            return this.payloadPackager;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final com.disney.wdpro.hawkeye.headless.ble.h getPeripheral() {
            return this.peripheral;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getTimeoutTTL() {
            return this.timeoutTTL;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectiveExecutorConfig)) {
                return false;
            }
            DirectiveExecutorConfig directiveExecutorConfig = (DirectiveExecutorConfig) other;
            return Intrinsics.areEqual(this.peripheral, directiveExecutorConfig.peripheral) && this.timeoutTTL == directiveExecutorConfig.timeoutTTL && Intrinsics.areEqual(this.directiveResponseBuffer, directiveExecutorConfig.directiveResponseBuffer) && Intrinsics.areEqual(this.directiveChannel, directiveExecutorConfig.directiveChannel) && Intrinsics.areEqual(this.payloadPackager, directiveExecutorConfig.payloadPackager);
        }

        public int hashCode() {
            return (((((((this.peripheral.hashCode() * 31) + Long.hashCode(this.timeoutTTL)) * 31) + this.directiveResponseBuffer.hashCode()) * 31) + this.directiveChannel.hashCode()) * 31) + this.payloadPackager.hashCode();
        }

        @NotNull
        public String toString() {
            return "DirectiveExecutorConfig(peripheral=" + this.peripheral + ", timeoutTTL=" + this.timeoutTTL + ", directiveResponseBuffer=" + this.directiveResponseBuffer + ", directiveChannel=" + this.directiveChannel + ", payloadPackager=" + this.payloadPackager + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl", f = "HawkeyeAGTDirectiveExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {145, 150}, m = "execute", n = {"directive", "responseClass", "directiveRequest", "this_$iv", "packetCreationResult", "it", "$this$forEach$iv", "element$iv", "packet", "$i$f$executeSingleTransaction", "nextId$iv", "transactionId", "appId", "$i$a$-executeSingleTransaction-HawkeyeAGTDirectiveExecutorImpl$execute$2", "$i$a$-let-HawkeyeAGTDirectiveExecutorImpl$execute$2$1", "$i$f$forEach", "$i$a$-forEach-HawkeyeAGTDirectiveExecutorImpl$execute$2$1$1", "directive", "responseClass", "directiveRequest", "this_$iv", "packetCreationResult", "it", "$i$f$executeSingleTransaction", "nextId$iv", "transactionId", "appId", "$i$a$-executeSingleTransaction-HawkeyeAGTDirectiveExecutorImpl$execute$2", "$i$a$-let-HawkeyeAGTDirectiveExecutorImpl$execute$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "B$0", "B$1", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "B$0", "B$1", "I$1", "I$2", "I$3"}, v = 1)
    static final class b<T extends i> extends ContinuationImpl {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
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
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return h.this.a(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1", f = "HawkeyeAGTDirectiveExecutor.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super i>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new c(continuation);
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
            ym0.g gVar = h.this.responseChannel;
            this.label = 1;
            Object objL = gVar.l(this);
            return objL == coroutine_suspended ? coroutine_suspended : objL;
        }

        public final Object invoke(p0 p0Var, Continuation<? super i> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public h(@NotNull DirectiveExecutorConfig directiveExecutorConfig, @NotNull bt.c cVar) {
        Intrinsics.checkNotNullParameter(directiveExecutorConfig, "config");
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        this.agtLogger = cVar;
        this.responseChannel = directiveExecutorConfig.a();
        this.peripheral = directiveExecutorConfig.getPeripheral();
        this.ttl = directiveExecutorConfig.getTimeoutTTL();
        this.buffer = directiveExecutorConfig.getDirectiveResponseBuffer();
        this.payloadPackager = directiveExecutorConfig.getPayloadPackager();
        this.discoverComposer = new ws.f();
        this.batteryStatusComposer = new ws.c();
        this.playAnimationComposer = new r();
        this.playCustomAnimationComposer = new s();
        this.getHapticsStatusComposer = new m();
        this.setHapticStatusComposer = new x();
        this.beginAssetOTAComposer = new ws.d();
        this.updateAssetComposer = new c0();
        this.applyAssetUpdateComposer = new ws.b();
        this.getAssetsVersionComposer = new ws.h();
        this.abortAssetUpdate = new ws.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final byte[] c(f directive) throws NoWhenBranchMatchedException {
        if (directive instanceof f.c) {
            return this.discoverComposer.a((f.c) directive);
        }
        if (directive instanceof f.GetBatteryStatus) {
            return this.batteryStatusComposer.a((f.GetBatteryStatus) directive);
        }
        if (directive instanceof f.PlayAnimation) {
            return this.playAnimationComposer.a((f.PlayAnimation) directive);
        }
        if (directive instanceof f.PlayCustomAnimation) {
            return this.playCustomAnimationComposer.a((f.PlayCustomAnimation) directive);
        }
        if (directive instanceof f.GetHapticStatus) {
            return this.getHapticsStatusComposer.a((f.GetHapticStatus) directive);
        }
        if (directive instanceof f.SetHapticsStatus) {
            return this.setHapticStatusComposer.a((f.SetHapticsStatus) directive);
        }
        if (directive instanceof f.StartAssetUpdate) {
            return this.beginAssetOTAComposer.d((f.StartAssetUpdate) directive);
        }
        if (directive instanceof f.UpdateAsset) {
            return this.updateAssetComposer.d((f.UpdateAsset) directive);
        }
        if (directive instanceof f.ApplyAssetUpdate) {
            return this.applyAssetUpdateComposer.d((f.ApplyAssetUpdate) directive);
        }
        if (directive instanceof f.GetAssetVersion) {
            return this.getAssetsVersionComposer.d((f.GetAssetVersion) directive);
        }
        if (directive instanceof f.AbortAssetUpdate) {
            return this.abortAssetUpdate.d((f.AbortAssetUpdate) directive);
        }
        if (directive instanceof f.GetInParkExperiences) {
            return new n().a((f.GetInParkExperiences) directive);
        }
        if (directive instanceof f.SetInParkExperiences) {
            return new y().a((f.SetInParkExperiences) directive);
        }
        if (directive instanceof f.GetDeviceStatus) {
            return new ws.j().a((f.GetDeviceStatus) directive);
        }
        if (directive instanceof f.ListenForGestures) {
            return new ws.g().a((f.ListenForGestures) directive);
        }
        if (directive instanceof f.GetPartyId) {
            return new o().a((f.GetPartyId) directive);
        }
        if (directive instanceof f.SetPartyId) {
            return new z().a((f.SetPartyId) directive);
        }
        if (directive instanceof f.SendDBeacon) {
            return new t().a((f.SendDBeacon) directive);
        }
        if (directive instanceof f.SetBLETokens) {
            return new u().a((f.SetBLETokens) directive);
        }
        if (directive instanceof f.GetBLETokenStatus) {
            return new ws.i().a((f.GetBLETokenStatus) directive);
        }
        if (directive instanceof f.SetPersonalizedColor) {
            return new a0().a((f.SetPersonalizedColor) directive);
        }
        if (directive instanceof f.GetPersonalizedColor) {
            return new p().a((f.GetPersonalizedColor) directive);
        }
        if (directive instanceof f.GetReducedBrightnessStatus) {
            return new q().a((f.GetReducedBrightnessStatus) directive);
        }
        if (directive instanceof f.SetReducedBrightnessEnabled) {
            return new b0().a((f.SetReducedBrightnessEnabled) directive);
        }
        if (directive instanceof f.GetGestureAccessibilityStatus) {
            return new l().a((f.GetGestureAccessibilityStatus) directive);
        }
        if (directive instanceof f.SetGestureAccessibility) {
            return new w().a((f.SetGestureAccessibility) directive);
        }
        if (directive instanceof f.GetDisableLEDsStatus) {
            return new ws.k().a((f.GetDisableLEDsStatus) directive);
        }
        if (directive instanceof f.SetDisableLEDs) {
            return new v().a((f.SetDisableLEDs) directive);
        }
        if (directive instanceof f.WasCompletedInteractive) {
            return new d0().a((f.WasCompletedInteractive) directive);
        }
        if (directive instanceof f.WasPromptedInteractive) {
            return new e0().a((f.WasPromptedInteractive) directive);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0152 A[Catch: all -> 0x01b9, Exception -> 0x01be, TryCatch #9 {Exception -> 0x01be, all -> 0x01b9, blocks: (B:43:0x014c, B:45:0x0152, B:56:0x01c9, B:58:0x01d3), top: B:84:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:48:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [jt.g] */
    /* JADX WARN: Type inference failed for: r4v10, types: [jt.g] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [jt.g] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x01aa -> B:49:0x01b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.g
    @org.jetbrains.annotations.Nullable
    public <T extends com.disney.wdpro.hawkeye.headless.agt.directive.i> java.lang.Object a(@org.jetbrains.annotations.NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f r23, @org.jetbrains.annotations.Nullable kotlin.reflect.KClass<T> r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super wt.a<? extends T>> r25) {
        /*
            Method dump skipped, instruction units count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.directive.h.a(com.disney.wdpro.hawkeye.headless.agt.directive.f, kotlin.reflect.KClass, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
