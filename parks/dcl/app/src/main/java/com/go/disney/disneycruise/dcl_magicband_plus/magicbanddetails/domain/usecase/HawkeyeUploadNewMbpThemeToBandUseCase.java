package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import android.util.Base64;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAsset;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetType;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetUpdateConfig;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAState;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result.ResultExtKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: HawkeyeUploadNewMbpThemeToBandUseCase.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JB\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u0011H\u0086B¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;", "", "dispatchers", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "headless", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "<init>", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "mbpHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "assetVersion", "", "newTheme", "", "", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HawkeyeUploadNewMbpThemeToBandUseCase {
    private final MADispatchers dispatchers;
    private final HawkeyeHeadless headless;

    public HawkeyeUploadNewMbpThemeToBandUseCase(MADispatchers dispatchers, HawkeyeHeadless headless) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(headless, "headless");
        this.dispatchers = dispatchers;
        this.headless = headless;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeUploadNewMbpThemeToBandUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2", f = "HawkeyeUploadNewMbpThemeToBandUseCase.kt", i = {}, l = {30, EACTags.ADDRESS}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nHawkeyeUploadNewMbpThemeToBandUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUploadNewMbpThemeToBandUseCase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,69:1\n126#2:70\n153#2,3:71\n*S KotlinDebug\n*F\n+ 1 HawkeyeUploadNewMbpThemeToBandUseCase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2\n*L\n36#1:70\n36#1:71,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ String $assetVersion;
        final /* synthetic */ MagicBandPlusHub $mbpHub;
        final /* synthetic */ Map<Integer, String> $newTheme;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MagicBandPlusHub magicBandPlusHub, String str, Map<Integer, String> map, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mbpHub = magicBandPlusHub;
            this.$assetVersion = str;
            this.$newTheme = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = HawkeyeUploadNewMbpThemeToBandUseCase.this.new AnonymousClass2(this.$mbpHub, this.$assetVersion, this.$newTheme, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                HawkeyeHeadless hawkeyeHeadless = HawkeyeUploadNewMbpThemeToBandUseCase.this.headless;
                MagicBandPlusHub magicBandPlusHub = this.$mbpHub;
                String str = this.$assetVersion;
                HawkeyeAGTAssetType hawkeyeAGTAssetType = HawkeyeAGTAssetType.LED;
                Map<Integer, String> map = this.$newTheme;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    byte[] bArrDecode = Base64.decode(entry.getValue(), 0);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    arrayList.add(new HawkeyeAGTAsset(iIntValue, bArrDecode));
                }
                HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig = new HawkeyeAGTAssetUpdateConfig(str, hawkeyeAGTAssetType, arrayList);
                this.label = 1;
                obj = hawkeyeHeadless.startAssetUpdate(magicBandPlusHub, coroutineScope, hawkeyeAGTAssetUpdateConfig, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Result mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
            if (mAResult instanceof Result.Failure) {
                return mAResult;
            }
            Flow flow = FlowKt.flow(new AnonymousClass1(this.$mbpHub, null));
            this.label = 2;
            Object objFirst = FlowKt.first(flow, this);
            return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeUploadNewMbpThemeToBandUseCase.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2$1", f = "HawkeyeUploadNewMbpThemeToBandUseCase.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends Unit>>, Continuation<? super Unit>, Object> {
            final /* synthetic */ MagicBandPlusHub $mbpHub;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MagicBandPlusHub magicBandPlusHub, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$mbpHub = magicBandPlusHub;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mbpHub, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends Unit>> flowCollector, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super Result<Unit>>) flowCollector, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super Result<Unit>> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final FlowCollector flowCollector = (FlowCollector) this.L$0;
                    StateFlow<HawkeyeAssetOTAState> assetOtaState = this.$mbpHub.getAssetOtaState();
                    FlowCollector<? super HawkeyeAssetOTAState> flowCollector2 = new FlowCollector() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase.invoke.2.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((HawkeyeAssetOTAState) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(HawkeyeAssetOTAState hawkeyeAssetOTAState, Continuation<? super Unit> continuation) {
                            DLog.d("AssetOTA: the ota state is: " + hawkeyeAssetOTAState, new Object[0]);
                            if (hawkeyeAssetOTAState instanceof HawkeyeAssetOTAState.Finished) {
                                DLog.d("AssetOTA: Success ", new Object[0]);
                                FlowCollector<Result<Unit>> flowCollector3 = flowCollector;
                                Unit unit = Unit.INSTANCE;
                                Object objEmit = flowCollector3.emit(new Result.Success(unit), continuation);
                                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : unit;
                            }
                            if (hawkeyeAssetOTAState instanceof HawkeyeAssetOTAState.Failed) {
                                DLog.d("AssetOTA: Failure", new Object[0]);
                                Object objEmit2 = flowCollector.emit(new Result.Failure(((HawkeyeAssetOTAState.Failed) hawkeyeAssetOTAState).getException()), continuation);
                                return objEmit2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit2 : Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (assetOtaState.collect(flowCollector2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }
    }

    public final Object invoke(MagicBandPlusHub magicBandPlusHub, String str, Map<Integer, String> map, Continuation<? super Result<Unit>> continuation) {
        return BuildersKt.withContext(this.dispatchers.getIoDispatcher(), new AnonymousClass2(magicBandPlusHub, str, map, null), continuation);
    }
}
