package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.disney.ix.asset.domain.repository.GameAssetsRepository;
import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: GetAllMissingAssetVersionsUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086B¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase;", "", "gameAssetsRepository", "Lcom/disney/ix/asset/domain/repository/GameAssetsRepository;", "resolveActiveAssetPathUseCase", "Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;", "isValidAssetUseCase", "Lcom/disney/ix/asset/domain/usecase/IsValidAssetUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/repository/GameAssetsRepository;Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;Lcom/disney/ix/asset/domain/usecase/IsValidAssetUseCase;)V", "invoke", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetAllMissingAssetVersionsUseCase {
    private final GameAssetsRepository gameAssetsRepository;
    private final IsValidAssetUseCase isValidAssetUseCase;
    private final ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase;

    @Inject
    public GetAllMissingAssetVersionsUseCase(GameAssetsRepository gameAssetsRepository, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase, IsValidAssetUseCase isValidAssetUseCase) {
        Intrinsics.checkNotNullParameter(gameAssetsRepository, "gameAssetsRepository");
        Intrinsics.checkNotNullParameter(resolveActiveAssetPathUseCase, "resolveActiveAssetPathUseCase");
        Intrinsics.checkNotNullParameter(isValidAssetUseCase, "isValidAssetUseCase");
        this.gameAssetsRepository = gameAssetsRepository;
        this.resolveActiveAssetPathUseCase = resolveActiveAssetPathUseCase;
        this.isValidAssetUseCase = isValidAssetUseCase;
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.fetch.GetAllMissingAssetVersionsUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: GetAllMissingAssetVersionsUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.GetAllMissingAssetVersionsUseCase$invoke$2", f = "GetAllMissingAssetVersionsUseCase.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGetAllMissingAssetVersionsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAllMissingAssetVersionsUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1611#2,9:63\n1863#2:72\n774#2:73\n865#2,2:74\n1864#2:77\n1620#2:78\n1#3:76\n*S KotlinDebug\n*F\n+ 1 GetAllMissingAssetVersionsUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase$invoke$2\n*L\n38#1:63,9\n38#1:72\n40#1:73\n40#1:74,2\n38#1:77\n38#1:78\n38#1:76\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends GameAssetsVersion>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = GetAllMissingAssetVersionsUseCase.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends GameAssetsVersion>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<GameAssetsVersion>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<GameAssetsVersion>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                List listListOf = CollectionsKt.listOf((Object[]) new Deferred[]{BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new GetAllMissingAssetVersionsUseCase$invoke$2$defAssets$1(GetAllMissingAssetVersionsUseCase.this, null), 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1(GetAllMissingAssetVersionsUseCase.this, null), 3, null)});
                this.label = 1;
                obj = AwaitKt.awaitAll(listListOf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<GameAssetsVersion> listFlatten = CollectionsKt.flatten((Iterable) obj);
            GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase = GetAllMissingAssetVersionsUseCase.this;
            ArrayList arrayList = new ArrayList();
            for (GameAssetsVersion gameAssetsVersion : listFlatten) {
                List<AssetFile> assets = gameAssetsVersion.getAssets();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : assets) {
                    AssetFile assetFile = (AssetFile) obj2;
                    if (!getAllMissingAssetVersionsUseCase.isValidAssetUseCase.invoke(FilesKt.resolve(getAllMissingAssetVersionsUseCase.resolveActiveAssetPathUseCase.invoke(gameAssetsVersion.getGameId()), assetFile.getFileName()), assetFile.getFileSha256())) {
                        arrayList2.add(obj2);
                    }
                }
                GameAssetsVersion gameAssetsVersion2 = arrayList2.isEmpty() ? null : new GameAssetsVersion(gameAssetsVersion.getGameId(), gameAssetsVersion.getAssetsVersion(), arrayList2);
                if (gameAssetsVersion2 != null) {
                    arrayList.add(gameAssetsVersion2);
                }
            }
            return arrayList;
        }
    }

    public final Object invoke(Continuation<? super List<GameAssetsVersion>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }
}
