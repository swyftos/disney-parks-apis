package com.disney.wdpro.hawkeye.domain.mbp.update;

import android.util.Base64;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.d;
import com.disney.wdpro.hawkeye.headless.api.c;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import dt.HawkeyeAGTAsset;
import dt.HawkeyeAGTAssetUpdateConfig;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import mt.HawkeyePersonalizedColor;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;
import zm0.j;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010JN\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086B¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "<init>", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/hawkeye/headless/api/c;)V", "Llt/a;", "mbpHub", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "personalizedColor", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "c", "(Llt/a;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "assetVersion", StringUtils.EMPTY, StringUtils.EMPTY, "newTheme", "d", "(Llt/a;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final c headless;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.mbp.update.HawkeyeUploadNewMbpThemeToBandUseCase", f = "HawkeyeUploadNewMbpThemeToBandUseCase.kt", i = {0, 0}, l = {81}, m = "callPersonalizedColor", n = {"mbpHub", "personalizedColor"}, s = {"L$0", "L$1"}, v = 1)
    static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.mbp.update.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.mbp.update.HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2", f = "HawkeyeUploadNewMbpThemeToBandUseCase.kt", i = {0, 1, 1}, l = {39, 76}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "startResult"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeUploadNewMbpThemeToBandUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUploadNewMbpThemeToBandUseCase.kt\ncom/disney/wdpro/hawkeye/domain/mbp/update/HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,105:1\n126#2:106\n153#2,3:107\n*S KotlinDebug\n*F\n+ 1 HawkeyeUploadNewMbpThemeToBandUseCase.kt\ncom/disney/wdpro/hawkeye/domain/mbp/update/HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2\n*L\n45#1:106\n45#1:107,3\n*E\n"})
    static final class C0019b extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ String $assetVersion;
        final /* synthetic */ lt.a $mbpHub;
        final /* synthetic */ Map<Integer, String> $newTheme;
        final /* synthetic */ HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor $personalizedColor;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.mbp.update.b$b$a */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzm0/j;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.mbp.update.HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2$1", f = "HawkeyeUploadNewMbpThemeToBandUseCase.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<j<? super Result<? extends Unit>>, Continuation<? super Unit>, Object> {
            final /* synthetic */ lt.a $mbpHub;
            final /* synthetic */ HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor $personalizedColor;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ b this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.mbp.update.b$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            static final class C0020a<T> implements j {
                final /* synthetic */ j<Result<Unit>> $$this$flow;
                final /* synthetic */ lt.a $mbpHub;
                final /* synthetic */ HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor $personalizedColor;
                final /* synthetic */ b this$0;

                /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.mbp.update.b$b$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.mbp.update.HawkeyeUploadNewMbpThemeToBandUseCase$invoke$2$1$1", f = "HawkeyeUploadNewMbpThemeToBandUseCase.kt", i = {0, 1, 1, 2}, l = {63, 65, 69}, m = "emit", n = {"otaState", "otaState", "personalizedColorResult", "otaState"}, s = {"L$0", "L$0", "L$1", "L$0"}, v = 1)
                static final class C0021a extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;
                    final /* synthetic */ C0020a<T> this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0021a(C0020a<? super T> c0020a, Continuation<? super C0021a> continuation) {
                        super(continuation);
                        this.this$0 = c0020a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, this);
                    }
                }

                C0020a(b bVar, lt.a aVar, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor, j<? super Result<Unit>> jVar) {
                    this.this$0 = bVar;
                    this.$mbpHub = aVar;
                    this.$personalizedColor = hawkeyeMbpPersonalizedColor;
                    this.$$this$flow = jVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
                
                    if (r7.emit(r9, r0) == r1) goto L32;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
                
                    if (r7.emit(r9, r0) == r1) goto L32;
                 */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(d dVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    C0021a c0021a;
                    if (continuation instanceof C0021a) {
                        c0021a = (C0021a) continuation;
                        int i = c0021a.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0021a.label = i - Integer.MIN_VALUE;
                        } else {
                            c0021a = new C0021a(this, continuation);
                        }
                    } else {
                        c0021a = new C0021a(this, continuation);
                    }
                    Object objC = c0021a.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0021a.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            dVar = (d) c0021a.L$0;
                            ResultKt.throwOnFailure(objC);
                            Result result = (Result) objC;
                            Objects.toString(result);
                            j<Result<Unit>> jVar = this.$$this$flow;
                            c0021a.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                            c0021a.L$1 = SpillingKt.nullOutSpilledVariable(result);
                            c0021a.label = 2;
                        } else {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(objC);
                                return Unit.INSTANCE;
                            }
                            ResultKt.throwOnFailure(objC);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(objC);
                    Objects.toString(dVar);
                    if (dVar instanceof d.Finished) {
                        b bVar = this.this$0;
                        lt.a aVar = this.$mbpHub;
                        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor = this.$personalizedColor;
                        c0021a.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                        c0021a.label = 1;
                        objC = bVar.c(aVar, hawkeyeMbpPersonalizedColor, c0021a);
                        if (objC != coroutine_suspended) {
                            Result result2 = (Result) objC;
                            Objects.toString(result2);
                            j<Result<Unit>> jVar2 = this.$$this$flow;
                            c0021a.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                            c0021a.L$1 = SpillingKt.nullOutSpilledVariable(result2);
                            c0021a.label = 2;
                        }
                    } else {
                        if (!(dVar instanceof d.a)) {
                            return Unit.INSTANCE;
                        }
                        j<Result<Unit>> jVar3 = this.$$this$flow;
                        Result.Failure failure = new Result.Failure(((d.a) dVar).getException());
                        c0021a.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                        c0021a.label = 3;
                    }
                    return coroutine_suspended;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(lt.a aVar, b bVar, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$mbpHub = aVar;
                this.this$0 = bVar;
                this.$personalizedColor = hawkeyeMbpPersonalizedColor;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.$mbpHub, this.this$0, this.$personalizedColor, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                j jVar = (j) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<d> stateFlowD = this.$mbpHub.d();
                    C0020a c0020a = new C0020a(this.this$0, this.$mbpHub, this.$personalizedColor, jVar);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                    this.label = 1;
                    if (stateFlowD.collect(c0020a, this) == coroutine_suspended) {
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

            public final Object invoke(j<? super Result<Unit>> jVar, Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0019b(lt.a aVar, String str, Map<Integer, String> map, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor, Continuation<? super C0019b> continuation) {
            super(2, continuation);
            this.$mbpHub = aVar;
            this.$assetVersion = str;
            this.$newTheme = map;
            this.$personalizedColor = hawkeyeMbpPersonalizedColor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0019b c0019b = b.this.new C0019b(this.$mbpHub, this.$assetVersion, this.$newTheme, this.$personalizedColor, continuation);
            c0019b.L$0 = obj;
            return c0019b;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = b.this.headless;
                lt.a aVar = this.$mbpHub;
                String str = this.$assetVersion;
                dt.b bVar = dt.b.LED;
                Map<Integer, String> map = this.$newTheme;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    byte[] bArrDecode = Base64.decode(entry.getValue(), 0);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    arrayList.add(new HawkeyeAGTAsset(iIntValue, bArrDecode));
                }
                HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig = new HawkeyeAGTAssetUpdateConfig(str, bVar, arrayList);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                obj = cVar.n(aVar, p0Var, hawkeyeAGTAssetUpdateConfig, this);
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
            Result resultA = ps.a.a((wt.a) obj);
            if (resultA instanceof Result.Failure) {
                return resultA;
            }
            i iVarK = k.K(new a(this.$mbpHub, b.this, this.$personalizedColor, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(resultA);
            this.label = 2;
            Object objB = k.B(iVarK, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(@NotNull MADispatchers mADispatchers, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(cVar, "headless");
        this.dispatchers = mADispatchers;
        this.headless = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(lt.a aVar, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor, Continuation<? super Result<Unit>> continuation) throws NoWhenBranchMatchedException {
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
        Object objP = aVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objP);
            if (hawkeyeMbpPersonalizedColor == null) {
                return new Result.Success(Unit.INSTANCE);
            }
            c cVar = this.headless;
            HawkeyePersonalizedColor hawkeyePersonalizedColor = new HawkeyePersonalizedColor(hawkeyeMbpPersonalizedColor.getRed0(), hawkeyeMbpPersonalizedColor.getGreen0(), hawkeyeMbpPersonalizedColor.getBlue0(), hawkeyeMbpPersonalizedColor.getRed1(), hawkeyeMbpPersonalizedColor.getGreen1(), hawkeyeMbpPersonalizedColor.getBlue1(), hawkeyeMbpPersonalizedColor.getRed2(), hawkeyeMbpPersonalizedColor.getGreen2(), hawkeyeMbpPersonalizedColor.getBlue2());
            aVar2.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            aVar2.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpPersonalizedColor);
            aVar2.label = 1;
            objP = cVar.p(aVar, hawkeyePersonalizedColor, aVar2);
            if (objP == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objP);
        }
        wt.a aVar3 = (wt.a) objP;
        if (aVar3 instanceof wt.a.Success) {
            return new Result.Success(Unit.INSTANCE);
        }
        if (aVar3 instanceof wt.a.Failure) {
            return new Result.Failure(((wt.a.Failure) aVar3).getException());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final Object d(@NotNull lt.a aVar, @NotNull String str, @NotNull Map<Integer, String> map, @Nullable HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor, @NotNull Continuation<? super Result<Unit>> continuation) {
        return kotlinx.coroutines.i.g(this.dispatchers.getIoDispatcher(), new C0019b(aVar, str, map, hawkeyeMbpPersonalizedColor, null), continuation);
    }
}
