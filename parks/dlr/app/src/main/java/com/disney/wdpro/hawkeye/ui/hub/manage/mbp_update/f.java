package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.h0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001d\u0010\u001cJ\u001c\u0010!\u001a\u00020\u00162\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0082@¢\u0006\u0004\b!\u0010\"J(\u0010%\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020-018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/e;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "uploadNewMbpThemeAssets", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", "getFirmwareImageUseCase", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;", "connectWithRetry", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;)V", "Llt/a;", "mbpHub", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;", "updateConfig", "", "firmwareVersion", "", "firmwareImage", "", "l", "(Llt/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "(Llt/a;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Llt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "Lcom/disney/wdpro/ma/support/core/result/MAFailure;", "failure", "j", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxq/a$b$a;", "mbpConfiguration", "b", "(Llt/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;Lxq/a$b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;", "Lzm0/d0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/d;", "_currentStateFlow", "Lzm0/d0;", "Lxq/a$b$a;", "Lkotlinx/coroutines/flow/StateFlow;", "a", "()Lkotlinx/coroutines/flow/StateFlow;", "currentStateFlow", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeFirmwareAndAssetUpdateStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFirmwareAndAssetUpdateStateMachine.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachineImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,147:1\n1193#2,2:148\n1267#2,4:150\n62#3,2:154\n80#3,2:156\n*S KotlinDebug\n*F\n+ 1 HawkeyeFirmwareAndAssetUpdateStateMachine.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachineImpl\n*L\n84#1:148,2\n84#1:150,4\n132#1:154,2\n134#1:156,2\n*E\n"})
public final class f implements com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e {
    public static final int $stable = 8;

    @NotNull
    private final d0<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d> _currentStateFlow;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c connectWithRetry;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.mbp.update.a getFirmwareImageUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headless;
    private xq.a.b.a mbpConfiguration;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.mbp.update.b uploadNewMbpThemeAssets;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0}, l = {131}, m = "connectedWhenAvailable", n = {"mbpHub"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.i(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0, 1}, l = {116, 123}, m = "listenToConnection", n = {"mbpHub", "mbpHub"}, s = {"L$0", "L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.k(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lot/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lot/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$listenToConnection$2", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super ot.a>, Object> {
        final /* synthetic */ lt.a $mbpHub;
        int label;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lot/a;", "it", "", "<anonymous>", "(Lot/a;)Z"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$listenToConnection$2$1", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<ot.a, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ot.a aVar, Continuation<? super Boolean> continuation) {
                return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                ot.a.b bVar = (ot.a) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((bVar instanceof ot.a.b) && bVar.a() == null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(lt.a aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$mbpHub = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$mbpHub, continuation);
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
            h0 h0VarB = this.$mbpHub.b();
            a aVar = new a(null);
            this.label = 1;
            Object objC = zm0.k.C(h0VarB, aVar, this);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ot.a> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {83, 85, 92, 93}, m = "moveToAssetInstall", n = {"mbpHub", "updateConfig", "firmwareVersion", "firmwareImage", "mbpHub", "updateConfig", "firmwareVersion", "firmwareImage", "slotsToUpdate", "mbpHub", "updateConfig", "firmwareVersion", "firmwareImage", "slotsToUpdate", "assetUpdateResult", "mbpHub", "updateConfig", "firmwareVersion", "firmwareImage", "slotsToUpdate", "assetUpdateResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class d extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.l(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl$moveToFirmwareUpdate$2", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0, 1, 2, 2, 3, 3}, l = {102, 103, 104, 107}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope", "$this$coroutineScope", "firmwareUpdateResult", "$this$coroutineScope", "firmwareUpdateResult"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $firmwareImage;
        final /* synthetic */ String $firmwareVersion;
        final /* synthetic */ lt.a $mbpHub;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(lt.a aVar, String str, byte[] bArr, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$mbpHub = aVar;
            this.$firmwareVersion = str;
            this.$firmwareImage = bArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = f.this.new e(this.$mbpHub, this.$firmwareVersion, this.$firmwareImage, continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:22:0x0071  */
        /* JADX WARN: Code duplicated, block: B:25:0x008b  */
        /* JADX WARN: Code duplicated, block: B:27:0x008f  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
        
            if (r10.j(r1, r6) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b0, code lost:
        
            if (r10.k(r1, r6) == r0) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            e eVar;
            Result.Failure failureA;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = f.this._currentStateFlow;
                com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.UPLOADING_FIRMWARE;
                this.L$0 = p0Var;
                this.label = 1;
                if (d0Var.emit(dVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                eVar = this;
                failureA = ps.a.a((wt.a) obj);
                if (failureA instanceof Result.Failure) {
                    f fVar = f.this;
                    Result.Failure failure = failureA;
                    eVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    eVar.L$1 = SpillingKt.nullOutSpilledVariable(failureA);
                    eVar.label = 3;
                } else {
                    if (failureA instanceof Result.Success) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f.this._currentStateFlow.setValue(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.APPLYING_FIRMWARE);
                    f fVar2 = f.this;
                    lt.a aVar = eVar.$mbpHub;
                    eVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    eVar.L$1 = SpillingKt.nullOutSpilledVariable(failureA);
                    eVar.label = 4;
                }
            } else {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            com.disney.wdpro.hawkeye.headless.api.c cVar = f.this.headless;
            lt.a aVar2 = this.$mbpHub;
            String str = this.$firmwareVersion;
            byte[] bArr = this.$firmwareImage;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.label = 2;
            eVar = this;
            obj = cVar.s(aVar2, p0Var, str, bArr, eVar);
            if (obj != coroutine_suspended) {
                failureA = ps.a.a((wt.a) obj);
                if (failureA instanceof Result.Failure) {
                    f fVar3 = f.this;
                    Result.Failure failure2 = failureA;
                    eVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    eVar.L$1 = SpillingKt.nullOutSpilledVariable(failureA);
                    eVar.label = 3;
                } else {
                    if (failureA instanceof Result.Success) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f.this._currentStateFlow.setValue(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.APPLYING_FIRMWARE);
                    f fVar4 = f.this;
                    lt.a aVar3 = eVar.$mbpHub;
                    eVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    eVar.L$1 = SpillingKt.nullOutSpilledVariable(failureA);
                    eVar.label = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.f$f, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareAndAssetUpdateStateMachineImpl", f = "HawkeyeFirmwareAndAssetUpdateStateMachine.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {66, 67, 71, 73}, m = "start", n = {"mbpHub", "updateConfig", "mbpConfiguration", "mbpHub", "updateConfig", "mbpConfiguration", "mbpHub", "updateConfig", "mbpConfiguration", "firmwareImageResult", "mbpHub", "updateConfig", "mbpConfiguration", "firmwareImageResult"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C0057f extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C0057f(Continuation<? super C0057f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.b(null, null, null, this);
        }
    }

    public f(@NotNull com.disney.wdpro.hawkeye.domain.mbp.update.b bVar, @NotNull com.disney.wdpro.hawkeye.domain.mbp.update.a aVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c cVar2) {
        Intrinsics.checkNotNullParameter(bVar, "uploadNewMbpThemeAssets");
        Intrinsics.checkNotNullParameter(aVar, "getFirmwareImageUseCase");
        Intrinsics.checkNotNullParameter(cVar, "headless");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(cVar2, "connectWithRetry");
        this.uploadNewMbpThemeAssets = bVar;
        this.getFirmwareImageUseCase = aVar;
        this.headless = cVar;
        this.crashHelper = oVar;
        this.connectWithRetry = cVar2;
        this._currentStateFlow = s0.a(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.NOT_STARTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(lt.a aVar, Continuation<? super Unit> continuation) {
        a aVar2;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i = aVar2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar2.label = i - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        } else {
            aVar2 = new a(continuation);
        }
        Object objA = aVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            this._currentStateFlow.h(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.RECONNECTING);
            com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c cVar = this.connectWithRetry;
            xq.a.b.a aVar3 = this.mbpConfiguration;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpConfiguration");
                aVar3 = null;
            }
            int iD = aVar3.d();
            aVar2.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            aVar2.label = 1;
            objA = cVar.a(aVar, iD, aVar2);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Result.Success success = (Result) objA;
        if (success instanceof Result.Success) {
            this._currentStateFlow.h(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.SUCCESS);
        }
        if (success instanceof Result.Failure) {
            this.crashHelper.recordHandledException(((Result.Failure) success).getException());
            this._currentStateFlow.h(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.FAILURE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j(Result.Failure failure, Continuation<? super Unit> continuation) {
        this.crashHelper.recordHandledException(failure.getException());
        Object objEmit = this._currentStateFlow.emit(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.FAILURE, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (i(r7, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(lt.a aVar, Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = new c(aVar, null);
                bVar.L$0 = aVar;
                bVar.label = 1;
                if (m3.c(40000L, cVar, bVar) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                aVar = (lt.a) bVar.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            bVar.label = 2;
        } catch (Exception unused) {
            this._currentStateFlow.h(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.FAILURE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x0144  */
    /* JADX WARN: Code duplicated, block: B:39:0x0177  */
    /* JADX WARN: Code duplicated, block: B:41:0x017b  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0171, code lost:
    
        if (j((com.disney.wdpro.ma.support.core.result.Result.Failure) r14, r6) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01a5, code lost:
    
        if (m(r1, r12, r11, r6) == r0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(lt.a aVar, HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate, String str, byte[] bArr, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        d dVar;
        HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate2;
        byte[] bArr2;
        lt.a aVar2;
        Map map;
        Result result;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objD = dVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            d0<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d> d0Var = this._currentStateFlow;
            com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar3 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.INSTALLING_ASSETS;
            dVar2.L$0 = aVar;
            dVar2.L$1 = assetAndFirmwareUpdate;
            dVar2.L$2 = str;
            dVar2.L$3 = bArr;
            dVar2.label = 1;
            if (d0Var.emit(dVar3, dVar2) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objD);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objD);
                return Unit.INSTANCE;
            }
            map = (Map) dVar2.L$4;
            bArr2 = (byte[]) dVar2.L$3;
            str = (String) dVar2.L$2;
            assetAndFirmwareUpdate2 = (HawkeyeUpdateType.AssetAndFirmwareUpdate) dVar2.L$1;
            aVar2 = (lt.a) dVar2.L$0;
            ResultKt.throwOnFailure(objD);
            result = (Result) objD;
            if (result instanceof Result.Failure) {
                dVar2.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                dVar2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate2);
                dVar2.L$2 = SpillingKt.nullOutSpilledVariable(str);
                dVar2.L$3 = SpillingKt.nullOutSpilledVariable(bArr2);
                dVar2.L$4 = SpillingKt.nullOutSpilledVariable(map);
                dVar2.L$5 = SpillingKt.nullOutSpilledVariable(result);
                dVar2.label = 3;
            } else {
                if (result instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar2.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                dVar2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate2);
                dVar2.L$2 = SpillingKt.nullOutSpilledVariable(str);
                dVar2.L$3 = SpillingKt.nullOutSpilledVariable(bArr2);
                dVar2.L$4 = SpillingKt.nullOutSpilledVariable(map);
                dVar2.L$5 = SpillingKt.nullOutSpilledVariable(result);
                dVar2.label = 4;
            }
            return coroutine_suspended;
        }
        bArr = (byte[]) dVar2.L$3;
        str = (String) dVar2.L$2;
        assetAndFirmwareUpdate = (HawkeyeUpdateType.AssetAndFirmwareUpdate) dVar2.L$1;
        aVar = (lt.a) dVar2.L$0;
        ResultKt.throwOnFailure(objD);
        List<HawkeyeMbpAsset> listA = assetAndFirmwareUpdate.getAssetConfig().a();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listA, 10)), 16));
        for (HawkeyeMbpAsset hawkeyeMbpAsset : listA) {
            Pair pair = TuplesKt.to(Boxing.boxInt(Integer.parseInt(hawkeyeMbpAsset.getSlotId())), hawkeyeMbpAsset.getPayload());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        com.disney.wdpro.hawkeye.domain.mbp.update.b bVar = this.uploadNewMbpThemeAssets;
        String newAssetVersion = assetAndFirmwareUpdate.getAssetConfig().getNewAssetVersion();
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor personalizedColor = assetAndFirmwareUpdate.getAssetConfig().getPersonalizedColor();
        dVar2.L$0 = aVar;
        dVar2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate);
        dVar2.L$2 = str;
        dVar2.L$3 = bArr;
        dVar2.L$4 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
        dVar2.label = 2;
        lt.a aVar3 = aVar;
        objD = bVar.d(aVar3, newAssetVersion, linkedHashMap, personalizedColor, dVar2);
        if (objD != coroutine_suspended) {
            byte[] bArr3 = bArr;
            assetAndFirmwareUpdate2 = assetAndFirmwareUpdate;
            bArr2 = bArr3;
            aVar2 = aVar3;
            map = linkedHashMap;
            result = (Result) objD;
            if (result instanceof Result.Failure) {
                dVar2.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                dVar2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate2);
                dVar2.L$2 = SpillingKt.nullOutSpilledVariable(str);
                dVar2.L$3 = SpillingKt.nullOutSpilledVariable(bArr2);
                dVar2.L$4 = SpillingKt.nullOutSpilledVariable(map);
                dVar2.L$5 = SpillingKt.nullOutSpilledVariable(result);
                dVar2.label = 3;
            } else {
                if (result instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar2.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                dVar2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate2);
                dVar2.L$2 = SpillingKt.nullOutSpilledVariable(str);
                dVar2.L$3 = SpillingKt.nullOutSpilledVariable(bArr2);
                dVar2.L$4 = SpillingKt.nullOutSpilledVariable(map);
                dVar2.L$5 = SpillingKt.nullOutSpilledVariable(result);
                dVar2.label = 4;
            }
        }
        return coroutine_suspended;
    }

    private final Object m(lt.a aVar, String str, byte[] bArr, Continuation<? super Unit> continuation) {
        Object objG = q0.g(new e(aVar, str, bArr, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e
    @NotNull
    public StateFlow<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d> a() {
        return this._currentStateFlow;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x0104  */
    /* JADX WARN: Code duplicated, block: B:37:0x0108  */
    /* JADX WARN: Code duplicated, block: B:42:0x0141  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00fe, code lost:
    
        if (r9.emit(r1, r6) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013b, code lost:
    
        if (l(r12, r11, r4, r5, r6) == r0) goto L39;
     */
    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@NotNull lt.a aVar, @NotNull HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate, @NotNull xq.a.b.a aVar2, @NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C0057f c0057f;
        lt.a aVar3;
        xq.a.b.a aVar4;
        Result.Failure failure;
        if (continuation instanceof C0057f) {
            c0057f = (C0057f) continuation;
            int i = c0057f.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0057f.label = i - Integer.MIN_VALUE;
            } else {
                c0057f = new C0057f(continuation);
            }
        } else {
            c0057f = new C0057f(continuation);
        }
        C0057f c0057f2 = c0057f;
        Object objA = c0057f2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0057f2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            this.mbpConfiguration = aVar2;
            d0<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d> d0Var = this._currentStateFlow;
            com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.DOWNLOADING_FIRMWARE;
            c0057f2.L$0 = aVar;
            c0057f2.L$1 = assetAndFirmwareUpdate;
            c0057f2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
            c0057f2.label = 1;
            if (d0Var.emit(dVar, c0057f2) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objA);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
                return Unit.INSTANCE;
            }
            aVar4 = (xq.a.b.a) c0057f2.L$2;
            assetAndFirmwareUpdate = (HawkeyeUpdateType.AssetAndFirmwareUpdate) c0057f2.L$1;
            aVar3 = (lt.a) c0057f2.L$0;
            ResultKt.throwOnFailure(objA);
            failure = (Result) objA;
            if (failure instanceof Result.Failure) {
                this.crashHelper.recordHandledException(failure.getException());
                d0<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d> d0Var2 = this._currentStateFlow;
                com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar2 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.DOWNLOAD_FAILURE;
                c0057f2.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                c0057f2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate);
                c0057f2.L$2 = SpillingKt.nullOutSpilledVariable(aVar4);
                c0057f2.L$3 = SpillingKt.nullOutSpilledVariable(failure);
                c0057f2.label = 3;
            } else {
                if (failure instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                String firmwareVersion = assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareVersion();
                byte[] bArr = (byte[]) ((Result.Success) failure).getData();
                c0057f2.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                c0057f2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate);
                c0057f2.L$2 = SpillingKt.nullOutSpilledVariable(aVar4);
                c0057f2.L$3 = SpillingKt.nullOutSpilledVariable(failure);
                c0057f2.label = 4;
            }
            return coroutine_suspended;
        }
        aVar2 = (xq.a.b.a) c0057f2.L$2;
        assetAndFirmwareUpdate = (HawkeyeUpdateType.AssetAndFirmwareUpdate) c0057f2.L$1;
        aVar = (lt.a) c0057f2.L$0;
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.domain.mbp.update.a aVar5 = this.getFirmwareImageUseCase;
        String firmwareVersion2 = assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareVersion();
        String firmwareFileUrl = assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareFileUrl();
        c0057f2.L$0 = aVar;
        c0057f2.L$1 = assetAndFirmwareUpdate;
        c0057f2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
        c0057f2.label = 2;
        objA = aVar5.a(firmwareVersion2, firmwareFileUrl, c0057f2);
        if (objA != coroutine_suspended) {
            xq.a.b.a aVar6 = aVar2;
            aVar3 = aVar;
            aVar4 = aVar6;
            failure = (Result) objA;
            if (failure instanceof Result.Failure) {
                this.crashHelper.recordHandledException(failure.getException());
                d0<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d> d0Var3 = this._currentStateFlow;
                com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar3 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.DOWNLOAD_FAILURE;
                c0057f2.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                c0057f2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate);
                c0057f2.L$2 = SpillingKt.nullOutSpilledVariable(aVar4);
                c0057f2.L$3 = SpillingKt.nullOutSpilledVariable(failure);
                c0057f2.label = 3;
            } else {
                if (failure instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                String firmwareVersion3 = assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareVersion();
                byte[] bArr2 = (byte[]) ((Result.Success) failure).getData();
                c0057f2.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                c0057f2.L$1 = SpillingKt.nullOutSpilledVariable(assetAndFirmwareUpdate);
                c0057f2.L$2 = SpillingKt.nullOutSpilledVariable(aVar4);
                c0057f2.L$3 = SpillingKt.nullOutSpilledVariable(failure);
                c0057f2.label = 4;
            }
        }
        return coroutine_suspended;
    }
}
