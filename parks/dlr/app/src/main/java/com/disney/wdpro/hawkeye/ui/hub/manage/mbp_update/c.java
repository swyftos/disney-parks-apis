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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/b;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "uploadNewMbpThemeAssets", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;Lcom/disney/wdpro/analytics/o;)V", "Llt/a;", "mbpHub", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMbpAssetUpdateConfig;", "assetUpdateConfig", "", "a", "(Llt/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMbpAssetUpdateConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "Lcom/disney/wdpro/analytics/o;", "Lzm0/d0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/a;", "_currentState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentState", "()Lkotlinx/coroutines/flow/StateFlow;", "currentState", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements b {
    public static final int $stable = 8;

    @NotNull
    private final d0<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a> _currentState;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.mbp.update.b uploadNewMbpThemeAssets;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeAssetUpdateStateMachineImpl$start$2", f = "HawkeyeAssetUpdateStateMachine.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {42, 43, 51, 52, 55}, m = "invokeSuspend", n = {"crashHelper$iv", "slotMap", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeAssetUpdateStateMachineImpl$start$2$1", "crashHelper$iv", "slotMap", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeAssetUpdateStateMachineImpl$start$2$1", "crashHelper$iv", "updateResult", "slotMap", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeAssetUpdateStateMachineImpl$start$2$1", "crashHelper$iv", "updateResult", "slotMap", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeAssetUpdateStateMachineImpl$start$2$1", "$this$onFailure$iv", "it", "$i$f$onFailure", "$i$a$-onFailure-HawkeyeAssetUpdateStateMachineImpl$start$2$2"}, s = {"L$0", "L$4", "I$0", "I$1", "L$0", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAssetUpdateStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssetUpdateStateMachine.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeAssetUpdateStateMachineImpl$start$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,59:1\n27#2,2:60\n29#2,3:68\n1193#3,2:62\n1267#3,4:64\n71#4,2:71\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssetUpdateStateMachine.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeAssetUpdateStateMachineImpl$start$2\n*L\n38#1:60,2\n38#1:68,3\n39#1:62,2\n39#1:64,4\n54#1:71,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMbpAssetUpdateConfig $assetUpdateConfig;
        final /* synthetic */ lt.a $mbpHub;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig, lt.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$assetUpdateConfig = hawkeyeMbpAssetUpdateConfig;
            this.$mbpHub = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(this.$assetUpdateConfig, this.$mbpHub, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:41:0x0138  */
        /* JADX WARN: Code duplicated, block: B:44:0x0141 A[Catch: Exception -> 0x0042, TryCatch #3 {Exception -> 0x0042, blocks: (B:13:0x003d, B:52:0x0187, B:42:0x013b, B:44:0x0141, B:47:0x0162, B:49:0x0166, B:53:0x018f, B:54:0x0194), top: B:69:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0161  */
        /* JADX WARN: Code duplicated, block: B:47:0x0162 A[Catch: Exception -> 0x0042, TryCatch #3 {Exception -> 0x0042, blocks: (B:13:0x003d, B:52:0x0187, B:42:0x013b, B:44:0x0141, B:47:0x0162, B:49:0x0166, B:53:0x018f, B:54:0x0194), top: B:69:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0166 A[Catch: Exception -> 0x0042, TryCatch #3 {Exception -> 0x0042, blocks: (B:13:0x003d, B:52:0x0187, B:42:0x013b, B:44:0x0141, B:47:0x0162, B:49:0x0166, B:53:0x018f, B:54:0x0194), top: B:69:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:51:0x0186  */
        /* JADX WARN: Code duplicated, block: B:52:0x0187 A[Catch: Exception -> 0x0042, TryCatch #3 {Exception -> 0x0042, blocks: (B:13:0x003d, B:52:0x0187, B:42:0x013b, B:44:0x0141, B:47:0x0162, B:49:0x0166, B:53:0x018f, B:54:0x0194), top: B:69:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:53:0x018f A[Catch: Exception -> 0x0042, TryCatch #3 {Exception -> 0x0042, blocks: (B:13:0x003d, B:52:0x0187, B:42:0x013b, B:44:0x0141, B:47:0x0162, B:49:0x0166, B:53:0x018f, B:54:0x0194), top: B:69:0x000f }] */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x01ca, code lost:
        
            if (r0.emit(r3, r17) == r6) goto L60;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result.Success failure;
            lt.a aVar;
            c cVar;
            HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig;
            com.disney.wdpro.analytics.o oVar;
            int i;
            int i2;
            Map map;
            Object objD;
            Map map2;
            c cVar2;
            com.disney.wdpro.analytics.o oVar2;
            Result result;
            d0 d0Var;
            com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a aVar2;
            d0 d0Var2;
            com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a aVar3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            com.disney.wdpro.analytics.o oVar3 = 2;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.disney.wdpro.analytics.o oVar4 = c.this.crashHelper;
                    HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig2 = this.$assetUpdateConfig;
                    c cVar3 = c.this;
                    aVar = this.$mbpHub;
                    try {
                        List<HawkeyeMbpAsset> listA = hawkeyeMbpAssetUpdateConfig2.a();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listA, 10)), 16));
                        for (HawkeyeMbpAsset hawkeyeMbpAsset : listA) {
                            Pair pair = TuplesKt.to(Boxing.boxInt(Integer.parseInt(hawkeyeMbpAsset.getSlotId())), hawkeyeMbpAsset.getPayload());
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                        d0 d0Var3 = cVar3._currentState;
                        com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a aVar4 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.UPLOADING;
                        this.L$0 = oVar4;
                        this.L$1 = hawkeyeMbpAssetUpdateConfig2;
                        this.L$2 = cVar3;
                        this.L$3 = aVar;
                        this.L$4 = linkedHashMap;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 1;
                        if (d0Var3.emit(aVar4, this) != coroutine_suspended) {
                            cVar = cVar3;
                            hawkeyeMbpAssetUpdateConfig = hawkeyeMbpAssetUpdateConfig2;
                            oVar = oVar4;
                            i = 0;
                            i2 = 0;
                            map = linkedHashMap;
                            com.disney.wdpro.hawkeye.domain.mbp.update.b bVar = cVar.uploadNewMbpThemeAssets;
                            HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig3 = hawkeyeMbpAssetUpdateConfig;
                            String newAssetVersion = hawkeyeMbpAssetUpdateConfig3.getNewAssetVersion();
                            HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor personalizedColor = hawkeyeMbpAssetUpdateConfig3.getPersonalizedColor();
                            this.L$0 = oVar;
                            this.L$1 = cVar;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(map);
                            this.L$3 = null;
                            this.L$4 = null;
                            this.I$0 = i2;
                            this.I$1 = i;
                            this.label = 2;
                            objD = bVar.d(aVar, newAssetVersion, map, personalizedColor, this);
                            if (objD != coroutine_suspended) {
                                map2 = map;
                                cVar2 = cVar;
                                oVar2 = oVar;
                                result = (Result) objD;
                                if (result instanceof Result.Success) {
                                    d0Var2 = cVar2._currentState;
                                    aVar3 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.SUCCESS;
                                    this.L$0 = oVar2;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(map2);
                                    this.I$0 = i2;
                                    this.I$1 = i;
                                    this.label = 3;
                                    if (d0Var2.emit(aVar3, this) != coroutine_suspended) {
                                        failure = new Result.Success(Unit.INSTANCE);
                                    }
                                } else {
                                    if (!(result instanceof Result.Failure)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    d0Var = cVar2._currentState;
                                    aVar2 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.FAILURE;
                                    this.L$0 = oVar2;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(map2);
                                    this.I$0 = i2;
                                    this.I$1 = i;
                                    this.label = 4;
                                    if (d0Var.emit(aVar2, this) != coroutine_suspended) {
                                        failure = new Result.Success(Unit.INSTANCE);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        oVar3 = oVar4;
                        oVar3.recordHandledException(e);
                        failure = new Result.Failure(e);
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    int i4 = this.I$1;
                    int i5 = this.I$0;
                    map = (Map) this.L$4;
                    aVar = (lt.a) this.L$3;
                    c cVar4 = (c) this.L$2;
                    HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig4 = (HawkeyeMbpAssetUpdateConfig) this.L$1;
                    oVar = (com.disney.wdpro.analytics.o) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i = i4;
                        hawkeyeMbpAssetUpdateConfig = hawkeyeMbpAssetUpdateConfig4;
                        cVar = cVar4;
                        i2 = i5;
                        com.disney.wdpro.hawkeye.domain.mbp.update.b bVar2 = cVar.uploadNewMbpThemeAssets;
                        HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig5 = hawkeyeMbpAssetUpdateConfig;
                        String newAssetVersion2 = hawkeyeMbpAssetUpdateConfig5.getNewAssetVersion();
                        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor personalizedColor2 = hawkeyeMbpAssetUpdateConfig5.getPersonalizedColor();
                        this.L$0 = oVar;
                        this.L$1 = cVar;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(map);
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = i2;
                        this.I$1 = i;
                        this.label = 2;
                        objD = bVar2.d(aVar, newAssetVersion2, map, personalizedColor2, this);
                        if (objD != coroutine_suspended) {
                            map2 = map;
                            cVar2 = cVar;
                            oVar2 = oVar;
                            result = (Result) objD;
                            if (result instanceof Result.Success) {
                                d0Var2 = cVar2._currentState;
                                aVar3 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.SUCCESS;
                                this.L$0 = oVar2;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(map2);
                                this.I$0 = i2;
                                this.I$1 = i;
                                this.label = 3;
                                if (d0Var2.emit(aVar3, this) != coroutine_suspended) {
                                    failure = new Result.Success(Unit.INSTANCE);
                                }
                            } else {
                                if (!(result instanceof Result.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                d0Var = cVar2._currentState;
                                aVar2 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.FAILURE;
                                this.L$0 = oVar2;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(map2);
                                this.I$0 = i2;
                                this.I$1 = i;
                                this.label = 4;
                                if (d0Var.emit(aVar2, this) != coroutine_suspended) {
                                    failure = new Result.Success(Unit.INSTANCE);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        oVar3 = oVar;
                        oVar3.recordHandledException(e);
                        failure = new Result.Failure(e);
                    }
                    return coroutine_suspended;
                }
                if (i3 == 2) {
                    int i6 = this.I$1;
                    int i7 = this.I$0;
                    map2 = (Map) this.L$2;
                    cVar2 = (c) this.L$1;
                    com.disney.wdpro.analytics.o oVar5 = (com.disney.wdpro.analytics.o) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i = i6;
                        i2 = i7;
                        oVar2 = oVar5;
                        objD = obj;
                        result = (Result) objD;
                        if (result instanceof Result.Success) {
                            d0Var2 = cVar2._currentState;
                            aVar3 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.SUCCESS;
                            this.L$0 = oVar2;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(map2);
                            this.I$0 = i2;
                            this.I$1 = i;
                            this.label = 3;
                            if (d0Var2.emit(aVar3, this) != coroutine_suspended) {
                                failure = new Result.Success(Unit.INSTANCE);
                            }
                        } else {
                            if (!(result instanceof Result.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            d0Var = cVar2._currentState;
                            aVar2 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.FAILURE;
                            this.L$0 = oVar2;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(map2);
                            this.I$0 = i2;
                            this.I$1 = i;
                            this.label = 4;
                            if (d0Var.emit(aVar2, this) != coroutine_suspended) {
                                failure = new Result.Success(Unit.INSTANCE);
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        oVar3 = oVar5;
                        oVar3.recordHandledException(e);
                        failure = new Result.Failure(e);
                    }
                    return coroutine_suspended;
                }
                if (i3 == 3 || i3 == 4) {
                    ResultKt.throwOnFailure(obj);
                    failure = new Result.Success(Unit.INSTANCE);
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            } catch (Exception e4) {
                e = e4;
            }
            c cVar5 = c.this;
            if (failure instanceof Result.Failure) {
                Exception exception = ((Result.Failure) failure).getException();
                d0 d0Var4 = cVar5._currentState;
                com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a aVar5 = com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.FAILURE;
                this.L$0 = failure;
                this.L$1 = SpillingKt.nullOutSpilledVariable(exception);
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 5;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(@NotNull com.disney.wdpro.hawkeye.domain.mbp.update.b bVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "uploadNewMbpThemeAssets");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.uploadNewMbpThemeAssets = bVar;
        this.crashHelper = oVar;
        this._currentState = s0.a(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a.NOT_STARTED);
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b
    @Nullable
    public Object a(@NotNull lt.a aVar, @NotNull HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new a(hawkeyeMbpAssetUpdateConfig, aVar, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b
    @NotNull
    public StateFlow<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.a> getCurrentState() {
        return this._currentState;
    }
}
