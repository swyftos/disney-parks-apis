package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings;

import com.disney.ix.asset.domain.model.GameAssetsVersion;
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
import com.twilio.voice.EventGroupType;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0096@¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ \u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/OnboardPlayRemoteConfigManager;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;", "playRemoteConfigRepository", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/PlayRemoteConfigRepository;", EventGroupType.SETTINGS_GROUP, "Lcom/go/disney/disneycruise/onboard/settings/DisneyUnchartedAdventuresSettings;", "playReportingEvents", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/PlayRemoteConfigRepository;Lcom/go/disney/disneycruise/onboard/settings/DisneyUnchartedAdventuresSettings;Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayReportingEvents;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "cachedPlayRemoteConfig", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/PlayRemoteConfig;", "fetchPlayRemoteConfig", "", "awaitFetchPlayRemoteConfig", "Lkotlin/Result;", "awaitFetchPlayRemoteConfig-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGameAssets", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "getGameDataAssets", "getAvatarDataUrl", "", AnalyticsConstants.CASTAWAY_ID, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvatarDataElementUrl", "dataType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAvatarDataElementUrl", "updateAvatarItemSeenUrl", "getProcessedUrl", "url", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0, 0, 0}, l = {88}, m = "getAvatarDataElementUrl", n = {"this", AnalyticsConstants.CASTAWAY_ID, "dataType"}, s = {"L$0", "L$1", "L$2"})
    static final class C14021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14021(Continuation<? super C14021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getAvatarDataElementUrl(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$getAvatarDataUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0}, l = {EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY}, m = "getAvatarDataUrl", n = {AnalyticsConstants.CASTAWAY_ID}, s = {"L$0"})
    static final class C14031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14031(Continuation<? super C14031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getAvatarDataUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$getGameAssets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {}, l = {EACTags.APPLICATION_IMAGE}, m = "getGameAssets", n = {}, s = {})
    static final class C14041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14041(Continuation<? super C14041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getGameAssets(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$getGameDataAssets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {}, l = {70}, m = "getGameDataAssets", n = {}, s = {})
    static final class C14051 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14051(Continuation<? super C14051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.getGameDataAssets(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$updateAvatarDataElementUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0, 0, 0}, l = {96}, m = "updateAvatarDataElementUrl", n = {"this", AnalyticsConstants.CASTAWAY_ID, "dataType"}, s = {"L$0", "L$1", "L$2"})
    static final class C14061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14061(Continuation<? super C14061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.updateAvatarDataElementUrl(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$updateAvatarItemSeenUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0}, l = {101}, m = "updateAvatarItemSeenUrl", n = {AnalyticsConstants.CASTAWAY_ID}, s = {"L$0"})
    static final class C14071 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14071(Continuation<? super C14071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardPlayRemoteConfigManager.this.updateAvatarItemSeenUrl(null, this);
        }
    }

    @Inject
    public OnboardPlayRemoteConfigManager(PlayRemoteConfigRepository playRemoteConfigRepository, DisneyUnchartedAdventuresSettings settings, PlayReportingEvents playReportingEvents) {
        Intrinsics.checkNotNullParameter(playRemoteConfigRepository, "playRemoteConfigRepository");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(playReportingEvents, "playReportingEvents");
        this.playRemoteConfigRepository = playRemoteConfigRepository;
        this.settings = settings;
        this.playReportingEvents = playReportingEvents;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$fetchPlayRemoteConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager$fetchPlayRemoteConfig$1", f = "OnboardPlayRemoteConfigManager.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnboardPlayRemoteConfigManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnboardPlayRemoteConfigManager onboardPlayRemoteConfigManager = OnboardPlayRemoteConfigManager.this;
                this.label = 1;
                if (onboardPlayRemoteConfigManager.m4630awaitFetchPlayRemoteConfigIoAF18A(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public void fetchPlayRemoteConfig() {
        if (this.settings.isDisneyUnchartedAdventuresEnabled()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: awaitFetchPlayRemoteConfig-IoAF18A, reason: not valid java name */
    public final Object m4630awaitFetchPlayRemoteConfigIoAF18A(Continuation<? super Result<PlayRemoteConfig>> continuation) {
        OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1 onboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1;
        Object objM7411constructorimpl;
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
                return Result.m7411constructorimpl(playRemoteConfig);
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
            Result.Companion companion = Result.INSTANCE;
            return Result.m7411constructorimpl(ResultKt.createFailure(new Exception("No data was returned from the service")));
        }
        try {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(PlayRemoteConfigMapperKt.toDomain(playRemoteConfigDto));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl != null) {
            this.playReportingEvents.gameAssetsApiError("Data returned from service is missing required fields. " + thM7414exceptionOrNullimpl.getMessage());
            return Result.m7411constructorimpl(ResultKt.createFailure(thM7414exceptionOrNullimpl));
        }
        PlayRemoteConfig playRemoteConfig2 = (PlayRemoteConfig) objM7411constructorimpl;
        this.cachedPlayRemoteConfig = playRemoteConfig2;
        return Result.m7411constructorimpl(playRemoteConfig2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object getGameAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        C14041 c14041;
        Object objM4630awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C14041) {
            c14041 = (C14041) continuation;
            int i = c14041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14041.label = i - Integer.MIN_VALUE;
            } else {
                c14041 = new C14041(continuation);
            }
        } else {
            c14041 = new C14041(continuation);
        }
        Object obj = c14041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14041.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c14041.label = 1;
            objM4630awaitFetchPlayRemoteConfigIoAF18A = m4630awaitFetchPlayRemoteConfigIoAF18A(c14041);
            if (objM4630awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM4630awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(objM4630awaitFetchPlayRemoteConfigIoAF18A);
        return ((PlayRemoteConfig) objM4630awaitFetchPlayRemoteConfigIoAF18A).getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object getGameDataAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        C14051 c14051;
        Object objM4630awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C14051) {
            c14051 = (C14051) continuation;
            int i = c14051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14051.label = i - Integer.MIN_VALUE;
            } else {
                c14051 = new C14051(continuation);
            }
        } else {
            c14051 = new C14051(continuation);
        }
        Object obj = c14051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14051.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c14051.label = 1;
            objM4630awaitFetchPlayRemoteConfigIoAF18A = m4630awaitFetchPlayRemoteConfigIoAF18A(c14051);
            if (objM4630awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM4630awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(objM4630awaitFetchPlayRemoteConfigIoAF18A);
        return ((PlayRemoteConfig) objM4630awaitFetchPlayRemoteConfigIoAF18A).getData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object getAvatarDataUrl(String str, Continuation<? super String> continuation) {
        C14031 c14031;
        Object objM4630awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C14031) {
            c14031 = (C14031) continuation;
            int i = c14031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14031.label = i - Integer.MIN_VALUE;
            } else {
                c14031 = new C14031(continuation);
            }
        } else {
            c14031 = new C14031(continuation);
        }
        Object obj = c14031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14031.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c14031.L$0 = str;
            c14031.label = 1;
            objM4630awaitFetchPlayRemoteConfigIoAF18A = m4630awaitFetchPlayRemoteConfigIoAF18A(c14031);
            if (objM4630awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c14031.L$0;
            ResultKt.throwOnFailure(obj);
            objM4630awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(objM4630awaitFetchPlayRemoteConfigIoAF18A);
        return String.valueOf(RestUtils.replaceGuestIdPlaceholderWithActualId(StringUtils.removeStartSlashUrlIfNeeded(((PlayRemoteConfig) objM4630awaitFetchPlayRemoteConfigIoAF18A).getApis().getGetAvatarData()), str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object getAvatarDataElementUrl(String str, String str2, Continuation<? super String> continuation) {
        C14021 c14021;
        Object objM4630awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C14021) {
            c14021 = (C14021) continuation;
            int i = c14021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14021.label = i - Integer.MIN_VALUE;
            } else {
                c14021 = new C14021(continuation);
            }
        } else {
            c14021 = new C14021(continuation);
        }
        Object obj = c14021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14021.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c14021.L$0 = this;
            c14021.L$1 = str;
            c14021.L$2 = str2;
            c14021.label = 1;
            objM4630awaitFetchPlayRemoteConfigIoAF18A = m4630awaitFetchPlayRemoteConfigIoAF18A(c14021);
            if (objM4630awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c14021.L$2;
            str = (String) c14021.L$1;
            this = (OnboardPlayRemoteConfigManager) c14021.L$0;
            ResultKt.throwOnFailure(obj);
            objM4630awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(objM4630awaitFetchPlayRemoteConfigIoAF18A);
        return this.getProcessedUrl(((PlayRemoteConfig) objM4630awaitFetchPlayRemoteConfigIoAF18A).getApis().getGetAvatarDataElement(), str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object updateAvatarDataElementUrl(String str, String str2, Continuation<? super String> continuation) {
        C14061 c14061;
        Object objM4630awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C14061) {
            c14061 = (C14061) continuation;
            int i = c14061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14061.label = i - Integer.MIN_VALUE;
            } else {
                c14061 = new C14061(continuation);
            }
        } else {
            c14061 = new C14061(continuation);
        }
        Object obj = c14061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c14061.L$0 = this;
            c14061.L$1 = str;
            c14061.L$2 = str2;
            c14061.label = 1;
            objM4630awaitFetchPlayRemoteConfigIoAF18A = m4630awaitFetchPlayRemoteConfigIoAF18A(c14061);
            if (objM4630awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c14061.L$2;
            str = (String) c14061.L$1;
            this = (OnboardPlayRemoteConfigManager) c14061.L$0;
            ResultKt.throwOnFailure(obj);
            objM4630awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(objM4630awaitFetchPlayRemoteConfigIoAF18A);
        return this.getProcessedUrl(((PlayRemoteConfig) objM4630awaitFetchPlayRemoteConfigIoAF18A).getApis().getUpdateAvatarDataElement(), str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager
    public Object updateAvatarItemSeenUrl(String str, Continuation<? super String> continuation) {
        C14071 c14071;
        Object objM4630awaitFetchPlayRemoteConfigIoAF18A;
        if (continuation instanceof C14071) {
            c14071 = (C14071) continuation;
            int i = c14071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14071.label = i - Integer.MIN_VALUE;
            } else {
                c14071 = new C14071(continuation);
            }
        } else {
            c14071 = new C14071(continuation);
        }
        Object obj = c14071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14071.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c14071.L$0 = str;
            c14071.label = 1;
            objM4630awaitFetchPlayRemoteConfigIoAF18A = m4630awaitFetchPlayRemoteConfigIoAF18A(c14071);
            if (objM4630awaitFetchPlayRemoteConfigIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c14071.L$0;
            ResultKt.throwOnFailure(obj);
            objM4630awaitFetchPlayRemoteConfigIoAF18A = ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(objM4630awaitFetchPlayRemoteConfigIoAF18A);
        return String.valueOf(RestUtils.replaceGuestIdPlaceholderWithActualId(StringUtils.removeStartSlashUrlIfNeeded(((PlayRemoteConfig) objM4630awaitFetchPlayRemoteConfigIoAF18A).getApis().getUpdateAvatarItemSeen()), str));
    }

    private final String getProcessedUrl(String url, String castawayId, String dataType) {
        return String.valueOf(RestUtils.replaceGuestIdPlaceholderWithActualId(RestUtils.replaceUrlPlaceholderWithActualValue(StringUtils.removeStartSlashUrlIfNeeded(url), KEY_QUERY_PARAM, dataType), castawayId));
    }
}
