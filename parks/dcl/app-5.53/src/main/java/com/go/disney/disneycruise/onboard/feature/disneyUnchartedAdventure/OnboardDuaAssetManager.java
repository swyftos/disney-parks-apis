package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure;

import com.disney.ix.asset.AssetManager;
import com.disney.ix.asset.domain.model.Progress;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsScope;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: OnboardDuaAssetManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardCommonsScope
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/OnboardDuaAssetManager;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "assetManager", "Lcom/disney/ix/asset/AssetManager;", "settings", "Lcom/go/disney/disneycruise/onboard/settings/DisneyUnchartedAdventuresSettings;", "playReportingEvents", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;", "<init>", "(Lcom/disney/ix/asset/AssetManager;Lcom/go/disney/disneycruise/onboard/settings/DisneyUnchartedAdventuresSettings;Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;)V", "downloadScope", "Lkotlinx/coroutines/CoroutineScope;", "removeAssetScope", "requestAssets", "", "skipFeatureCheck", "", "requestAssetsWithProgress", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/Progress;", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAssets", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnboardDuaAssetManager implements DuaAssetManager {
    public static final String NAME = "OnboardDuaAssetManager";
    private final AssetManager assetManager;
    private final CoroutineScope downloadScope;
    private final PlayReportingEvents playReportingEvents;
    private final CoroutineScope removeAssetScope;
    private final DisneyUnchartedAdventuresSettings settings;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$requestAssetsWithProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardDuaAssetManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager", f = "OnboardDuaAssetManager.kt", i = {0}, l = {55}, m = "requestAssetsWithProgress", n = {"this"}, s = {"L$0"})
    static final class C06011 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06011(Continuation<? super C06011> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardDuaAssetManager.this.requestAssetsWithProgress(false, this);
        }
    }

    @Inject
    public OnboardDuaAssetManager(AssetManager assetManager, DisneyUnchartedAdventuresSettings disneyUnchartedAdventuresSettings, PlayReportingEvents playReportingEvents) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(disneyUnchartedAdventuresSettings, "settings");
        Intrinsics.checkNotNullParameter(playReportingEvents, "playReportingEvents");
        this.assetManager = assetManager;
        this.settings = disneyUnchartedAdventuresSettings;
        this.playReportingEvents = playReportingEvents;
        this.downloadScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.removeAssetScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager
    public void requestAssets(boolean skipFeatureCheck) {
        if (this.settings.isDisneyUnchartedAdventuresEnabled() || skipFeatureCheck) {
            BuildersKt.launch$default(this.downloadScope, (CoroutineContext) null, (CoroutineStart) null, new C06001(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$requestAssets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardDuaAssetManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$requestAssets$1", f = "OnboardDuaAssetManager.kt", i = {}, l = {DelegateType.UP_COMING_CRUISES_ADD_RESERVATION}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nOnboardDuaAssetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardDuaAssetManager.kt\ncom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/OnboardDuaAssetManager$requestAssets$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
    static final class C06001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C06001(Continuation<? super C06001> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C06001 c06001 = OnboardDuaAssetManager.this.new C06001(continuation);
            c06001.L$0 = obj;
            return c06001;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            OnboardDuaAssetManager onboardDuaAssetManager;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OnboardDuaAssetManager onboardDuaAssetManager2 = OnboardDuaAssetManager.this;
                    Result.Companion companion = Result.Companion;
                    AssetManager assetManager = onboardDuaAssetManager2.assetManager;
                    this.L$0 = onboardDuaAssetManager2;
                    this.label = 1;
                    if (assetManager.fetchRequiredAssets(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    onboardDuaAssetManager = onboardDuaAssetManager2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    onboardDuaAssetManager = (OnboardDuaAssetManager) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                onboardDuaAssetManager.playReportingEvents.playAssetsEventSuccess();
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            OnboardDuaAssetManager onboardDuaAssetManager3 = OnboardDuaAssetManager.this;
            if (Result.exceptionOrNull-impl(obj2) != null) {
                onboardDuaAssetManager3.playReportingEvents.playInterstitialEvent();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager
    public Object requestAssetsWithProgress(boolean z, Continuation<? super Flow<? extends Progress>> continuation) {
        C06011 c06011;
        if (continuation instanceof C06011) {
            c06011 = (C06011) continuation;
            int i = c06011.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c06011.label = i - Integer.MIN_VALUE;
            } else {
                c06011 = new C06011(continuation);
            }
        } else {
            c06011 = new C06011(continuation);
        }
        Object objFetchRequiredAssetsWithProgress = c06011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06011.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchRequiredAssetsWithProgress);
            if (!this.settings.isDisneyUnchartedAdventuresEnabled() && !z) {
                return FlowKt.flowOf(Progress.Completed.INSTANCE);
            }
            AssetManager assetManager = this.assetManager;
            c06011.L$0 = this;
            c06011.label = 1;
            objFetchRequiredAssetsWithProgress = assetManager.fetchRequiredAssetsWithProgress(c06011);
            if (objFetchRequiredAssetsWithProgress == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (OnboardDuaAssetManager) c06011.L$0;
            ResultKt.throwOnFailure(objFetchRequiredAssetsWithProgress);
        }
        return FlowKt.onCompletion(FlowKt.catch((Flow) objFetchRequiredAssetsWithProgress, this.new AnonymousClass2(null)), this.new AnonymousClass3(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$requestAssetsWithProgress$2, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardDuaAssetManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/ix/asset/domain/model/Progress;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$requestAssetsWithProgress$2", f = "OnboardDuaAssetManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Progress>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        public final Object invoke(FlowCollector<? super Progress> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return OnboardDuaAssetManager.this.new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OnboardDuaAssetManager.this.playReportingEvents.playInterstitialEvent();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$requestAssetsWithProgress$3, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardDuaAssetManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/ix/asset/domain/model/Progress;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$requestAssetsWithProgress$3", f = "OnboardDuaAssetManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Progress>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        public final Object invoke(FlowCollector<? super Progress> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return OnboardDuaAssetManager.this.new AnonymousClass3(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OnboardDuaAssetManager.this.playReportingEvents.playAssetsEventSuccess();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$removeAssets$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardDuaAssetManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager$removeAssets$1", f = "OnboardDuaAssetManager.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnboardDuaAssetManager.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AssetManager assetManager = OnboardDuaAssetManager.this.assetManager;
                this.label = 1;
                if (assetManager.removeAssets-IoAF18A(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).unbox-impl();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager
    public void removeAssets() {
        BuildersKt.launch$default(this.removeAssetScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
