package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings;

import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsScope;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.mapper.PlayRemoteConfigMapperKt;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.PlayRemoteConfigDto;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.domain.model.PlayRemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0096@¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ \u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/OnboardPlayRemoteConfigManager;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;", "playRemoteConfigRepository", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/PlayRemoteConfigRepository;", "settings", "Lcom/go/disney/disneycruise/onboard/settings/DisneyUnchartedAdventuresSettings;", "playReportingEvents", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/PlayRemoteConfigRepository;Lcom/go/disney/disneycruise/onboard/settings/DisneyUnchartedAdventuresSettings;Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "cachedPlayRemoteConfig", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/PlayRemoteConfig;", "fetchPlayRemoteConfig", "", "awaitFetchPlayRemoteConfig", "Lkotlin/Result;", "awaitFetchPlayRemoteConfig-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGameAssets", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "getGameDataAssets", "getAvatarDataUrl", "", AnalyticsConstants.CASTAWAY_ID, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvatarDataElementUrl", "dataType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAvatarDataElementUrl", "updateAvatarItemSeenUrl", "getProcessedUrl", "url", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DclOnBoardCommonsScope
@SourceDebugExtension({"SMAP\nOnboardPlayRemoteConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardPlayRemoteConfigManager.kt\ncom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/OnboardPlayRemoteConfigManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
public final class OnboardPlayRemoteConfigManager implements PlayRemoteConfigManager {
    private static final String KEY_QUERY_PARAM = "{data-type}";
    public static final String NAME = "PlayRemoteConfigManagerImpl";
    private PlayRemoteConfig cachedPlayRemoteConfig;
    private final PlayRemoteConfigRepository playRemoteConfigRepository;
    private final PlayReportingEvents playReportingEvents;
    private final CoroutineScope scope;
    private final DisneyUnchartedAdventuresSettings settings;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$getAvatarDataElementUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0, 0, 0}, l = {88}, m = "getAvatarDataElementUrl", n = {"this", AnalyticsConstants.CASTAWAY_ID, "dataType"}, s = {"L$0", "L$1", "L$2"})
    static final class C06021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C06021(Continuation<? super C06021> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getAvatarDataElementUrl(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$getAvatarDataUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0}, l = {74}, m = "getAvatarDataUrl", n = {AnalyticsConstants.CASTAWAY_ID}, s = {"L$0"})
    static final class C06031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06031(Continuation<? super C06031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getAvatarDataUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$getGameAssets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {}, l = {68}, m = "getGameAssets", n = {}, s = {})
    static final class C06041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C06041(Continuation<? super C06041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getGameAssets(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$getGameDataAssets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {}, l = {70}, m = "getGameDataAssets", n = {}, s = {})
    static final class C06051 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C06051(Continuation<? super C06051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getGameDataAssets(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$updateAvatarDataElementUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0, 0, 0}, l = {96}, m = "updateAvatarDataElementUrl", n = {"this", AnalyticsConstants.CASTAWAY_ID, "dataType"}, s = {"L$0", "L$1", "L$2"})
    static final class C06061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C06061(Continuation<? super C06061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.updateAvatarDataElementUrl(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$updateAvatarItemSeenUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0}, l = {101}, m = "updateAvatarItemSeenUrl", n = {AnalyticsConstants.CASTAWAY_ID}, s = {"L$0"})
    static final class C06071 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06071(Continuation<? super C06071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.updateAvatarItemSeenUrl(null, this);
        }
    }

    @Inject
    public OnboardPlayRemoteConfigManager(PlayRemoteConfigRepository playRemoteConfigRepository, DisneyUnchartedAdventuresSettings disneyUnchartedAdventuresSettings, PlayReportingEvents playReportingEvents) {
        Intrinsics.checkNotNullParameter(playRemoteConfigRepository, "playRemoteConfigRepository");
        Intrinsics.checkNotNullParameter(disneyUnchartedAdventuresSettings, "settings");
        Intrinsics.checkNotNullParameter(playReportingEvents, "playReportingEvents");
        this.playRemoteConfigRepository = playRemoteConfigRepository;
        this.settings = disneyUnchartedAdventuresSettings;
        this.playReportingEvents = playReportingEvents;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$fetchPlayRemoteConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$fetchPlayRemoteConfig$1", f = "OnboardPlayRemoteConfigManager.kt", i = {}, l = {DelegateType.RESERVATION_IMAGE_FOOTER}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnboardPlayRemoteConfigManager.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnboardPlayRemoteConfigManager onboardPlayRemoteConfigManager = OnboardPlayRemoteConfigManager.this;
                this.label = 1;
                if (onboardPlayRemoteConfigManager.m1450awaitFetchPlayRemoteConfigIoAF18A(this) == coroutine_suspended) {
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

    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public void fetchPlayRemoteConfig() {
        if (this.settings.isDisneyUnchartedAdventuresEnabled()) {
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: awaitFetchPlayRemoteConfig-IoAF18A, reason: not valid java name */
    public final Object m1450awaitFetchPlayRemoteConfigIoAF18A(Continuation<? super Result<PlayRemoteConfig>> continuation) {
        OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1 onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1;
        Object obj;
        if (continuation instanceof OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1) {
            onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1 = (OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1) continuation;
            int i = onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1.label = i - Integer.MIN_VALUE;
            } else {
                onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1 = new OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1(this, continuation);
            }
        } else {
            onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1 = new OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1(this, continuation);
        }
        Object playAssemblyConfigurations = onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(playAssemblyConfigurations);
            PlayRemoteConfig playRemoteConfig = this.cachedPlayRemoteConfig;
            if (playRemoteConfig == null) {
                PlayRemoteConfigRepository playRemoteConfigRepository = this.playRemoteConfigRepository;
                onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1.L$0 = this;
                onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1.label = 1;
                playAssemblyConfigurations = playRemoteConfigRepository.getPlayAssemblyConfigurations(onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1);
                if (playAssemblyConfigurations == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Result.constructor-impl(playRemoteConfig);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (OnboardPlayRemoteConfigManager) onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1.L$0;
            ResultKt.throwOnFailure(playAssemblyConfigurations);
        }
        PlayRemoteConfigDto playRemoteConfigDto = (PlayRemoteConfigDto) ((Resource) playAssemblyConfigurations).getData();
        if (playRemoteConfigDto == null) {
            this.playReportingEvents.gameAssetsApiError("No data was returned from the service");
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new Exception("No data was returned from the service")));
        }
        try {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(PlayRemoteConfigMapperKt.toDomain(playRemoteConfigDto));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.playReportingEvents.gameAssetsApiError("Data returned from service is missing required fields. " + th2.getMessage());
            return Result.constructor-impl(ResultKt.createFailure(th2));
        }
        PlayRemoteConfig playRemoteConfig2 = (PlayRemoteConfig) obj;
        this.cachedPlayRemoteConfig = playRemoteConfig2;
        return Result.constructor-impl(playRemoteConfig2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object getGameAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        C06041 c06041;
        Object objM1450awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C06041) {
            c06041 = (C06041) continuation;
            int i = c06041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c06041.label = i - Integer.MIN_VALUE;
            } else {
                c06041 = new C06041(continuation);
            }
        } else {
            c06041 = new C06041(continuation);
        }
        Object obj = c06041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06041.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c06041.label = 1;
            objM1450awaitFetchPlayRemoteConfigIoAF18A = m1450awaitFetchPlayRemoteConfigIoAF18A(c06041);
            if (objM1450awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM1450awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(objM1450awaitFetchPlayRemoteConfigIoAF18A);
        return ((PlayRemoteConfig) objM1450awaitFetchPlayRemoteConfigIoAF18A).getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object getGameDataAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        C06051 c06051;
        Object objM1450awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C06051) {
            c06051 = (C06051) continuation;
            int i = c06051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c06051.label = i - Integer.MIN_VALUE;
            } else {
                c06051 = new C06051(continuation);
            }
        } else {
            c06051 = new C06051(continuation);
        }
        Object obj = c06051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06051.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c06051.label = 1;
            objM1450awaitFetchPlayRemoteConfigIoAF18A = m1450awaitFetchPlayRemoteConfigIoAF18A(c06051);
            if (objM1450awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM1450awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(objM1450awaitFetchPlayRemoteConfigIoAF18A);
        return ((PlayRemoteConfig) objM1450awaitFetchPlayRemoteConfigIoAF18A).getData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object getAvatarDataUrl(String str, Continuation<? super String> continuation) {
        C06031 c06031;
        Object objM1450awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C06031) {
            c06031 = (C06031) continuation;
            int i = c06031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c06031.label = i - Integer.MIN_VALUE;
            } else {
                c06031 = new C06031(continuation);
            }
        } else {
            c06031 = new C06031(continuation);
        }
        Object obj = c06031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06031.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c06031.L$0 = str;
            c06031.label = 1;
            objM1450awaitFetchPlayRemoteConfigIoAF18A = m1450awaitFetchPlayRemoteConfigIoAF18A(c06031);
            if (objM1450awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c06031.L$0;
            ResultKt.throwOnFailure(obj);
            objM1450awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(objM1450awaitFetchPlayRemoteConfigIoAF18A);
        return String.valueOf(RestUtils.replaceGuestIdPlaceholderWithActualId(StringUtils.removeStartSlashUrlIfNeeded(((PlayRemoteConfig) objM1450awaitFetchPlayRemoteConfigIoAF18A).getApis().getGetAvatarData()), str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object getAvatarDataElementUrl(String str, String str2, Continuation<? super String> continuation) {
        C06021 c06021;
        Object objM1450awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C06021) {
            c06021 = (C06021) continuation;
            int i = c06021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c06021.label = i - Integer.MIN_VALUE;
            } else {
                c06021 = new C06021(continuation);
            }
        } else {
            c06021 = new C06021(continuation);
        }
        Object obj = c06021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06021.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c06021.L$0 = this;
            c06021.L$1 = str;
            c06021.L$2 = str2;
            c06021.label = 1;
            objM1450awaitFetchPlayRemoteConfigIoAF18A = m1450awaitFetchPlayRemoteConfigIoAF18A(c06021);
            if (objM1450awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c06021.L$2;
            str = (String) c06021.L$1;
            this = (OnboardPlayRemoteConfigManager) c06021.L$0;
            ResultKt.throwOnFailure(obj);
            objM1450awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(objM1450awaitFetchPlayRemoteConfigIoAF18A);
        return this.getProcessedUrl(((PlayRemoteConfig) objM1450awaitFetchPlayRemoteConfigIoAF18A).getApis().getGetAvatarDataElement(), str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object updateAvatarDataElementUrl(String str, String str2, Continuation<? super String> continuation) {
        C06061 c06061;
        Object objM1450awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C06061) {
            c06061 = (C06061) continuation;
            int i = c06061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c06061.label = i - Integer.MIN_VALUE;
            } else {
                c06061 = new C06061(continuation);
            }
        } else {
            c06061 = new C06061(continuation);
        }
        Object obj = c06061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c06061.L$0 = this;
            c06061.L$1 = str;
            c06061.L$2 = str2;
            c06061.label = 1;
            objM1450awaitFetchPlayRemoteConfigIoAF18A = m1450awaitFetchPlayRemoteConfigIoAF18A(c06061);
            if (objM1450awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c06061.L$2;
            str = (String) c06061.L$1;
            this = (OnboardPlayRemoteConfigManager) c06061.L$0;
            ResultKt.throwOnFailure(obj);
            objM1450awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(objM1450awaitFetchPlayRemoteConfigIoAF18A);
        return this.getProcessedUrl(((PlayRemoteConfig) objM1450awaitFetchPlayRemoteConfigIoAF18A).getApis().getUpdateAvatarDataElement(), str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object updateAvatarItemSeenUrl(String str, Continuation<? super String> continuation) {
        C06071 c06071;
        Object objM1450awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C06071) {
            c06071 = (C06071) continuation;
            int i = c06071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c06071.label = i - Integer.MIN_VALUE;
            } else {
                c06071 = new C06071(continuation);
            }
        } else {
            c06071 = new C06071(continuation);
        }
        Object obj = c06071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06071.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c06071.L$0 = str;
            c06071.label = 1;
            objM1450awaitFetchPlayRemoteConfigIoAF18A = m1450awaitFetchPlayRemoteConfigIoAF18A(c06071);
            if (objM1450awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c06071.L$0;
            ResultKt.throwOnFailure(obj);
            objM1450awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(objM1450awaitFetchPlayRemoteConfigIoAF18A);
        return String.valueOf(RestUtils.replaceGuestIdPlaceholderWithActualId(StringUtils.removeStartSlashUrlIfNeeded(((PlayRemoteConfig) objM1450awaitFetchPlayRemoteConfigIoAF18A).getApis().getUpdateAvatarItemSeen()), str));
    }

    private final String getProcessedUrl(String url, String castawayId, String dataType) {
        return String.valueOf(RestUtils.replaceGuestIdPlaceholderWithActualId(RestUtils.replaceUrlPlaceholderWithActualValue(StringUtils.removeStartSlashUrlIfNeeded(url), KEY_QUERY_PARAM, dataType), castawayId));
    }
}
