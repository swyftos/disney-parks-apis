package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote;

import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsScope;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OnBoardGameAssetsRemoteService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0002\u0010\tJ \u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/remote/OnBoardGameAssetsRemoteService;", "Lcom/disney/ix/asset/domain/service/GameAssetsRemoteService;", "playRemoteConfigManager", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;", "<init>", "(Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;)V", "getGameAssets", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataAssets", "getAssetFile", "Lcom/disney/ix/asset/domain/model/AssetFile;", "gameId", "", "fileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@DclOnBoardCommonsScope
@SourceDebugExtension({"SMAP\nOnBoardGameAssetsRemoteService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBoardGameAssetsRemoteService.kt\ncom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/remote/OnBoardGameAssetsRemoteService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n295#2,2:37\n295#2,2:39\n*S KotlinDebug\n*F\n+ 1 OnBoardGameAssetsRemoteService.kt\ncom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/remote/OnBoardGameAssetsRemoteService\n*L\n27#1:37,2\n30#1:39,2\n*E\n"})
public final class OnBoardGameAssetsRemoteService implements GameAssetsRemoteService {
    public static final String NAME = "OnBoardGameAssetsRemoteService";
    private final PlayRemoteConfigManager playRemoteConfigManager;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.OnBoardGameAssetsRemoteService$getAssetFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnBoardGameAssetsRemoteService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.OnBoardGameAssetsRemoteService", f = "OnBoardGameAssetsRemoteService.kt", i = {0, 0}, l = {26}, m = "getAssetFile", n = {"gameId", "fileName"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnBoardGameAssetsRemoteService.this.getAssetFile(null, null, this);
        }
    }

    @Inject
    public OnBoardGameAssetsRemoteService(@Named(OnboardPlayRemoteConfigManager.NAME) PlayRemoteConfigManager playRemoteConfigManager) {
        Intrinsics.checkNotNullParameter(playRemoteConfigManager, "playRemoteConfigManager");
        this.playRemoteConfigManager = playRemoteConfigManager;
    }

    @Override // com.disney.ix.asset.domain.service.GameAssetsRemoteService
    public Object getGameAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        return this.playRemoteConfigManager.getGameAssets(continuation);
    }

    @Override // com.disney.ix.asset.domain.service.GameAssetsRemoteService
    public Object getDataAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        return this.playRemoteConfigManager.getGameDataAssets(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.ix.asset.domain.service.GameAssetsRemoteService
    public Object getAssetFile(String str, String str2, Continuation<? super AssetFile> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        Object next;
        List<AssetFile> assets;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object gameAssets = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(gameAssets);
            PlayRemoteConfigManager playRemoteConfigManager = this.playRemoteConfigManager;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = str2;
            anonymousClass1.label = 1;
            gameAssets = playRemoteConfigManager.getGameAssets(anonymousClass1);
            if (gameAssets == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$1;
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(gameAssets);
        }
        Iterator it = ((Iterable) gameAssets).iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((GameAssetsVersion) next).getGameId(), str));
        GameAssetsVersion gameAssetsVersion = (GameAssetsVersion) next;
        if (gameAssetsVersion == null || (assets = gameAssetsVersion.getAssets()) == null) {
            return null;
        }
        for (Object obj2 : assets) {
            if (Intrinsics.areEqual(((AssetFile) obj2).getFileName(), str2)) {
                obj = obj2;
                break;
            }
        }
        return (AssetFile) obj;
    }
}
