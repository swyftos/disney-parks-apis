package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase;
import java.io.File;
import java.util.Iterator;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FetchAllRequiredAssetsUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0086B¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsUseCase;", "", "fetchAssetUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/AsyncFetchAssetUseCase;", "isValidAssetUseCase", "Lcom/disney/ix/asset/domain/usecase/IsValidAssetUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/usecase/fetch/AsyncFetchAssetUseCase;Lcom/disney/ix/asset/domain/usecase/IsValidAssetUseCase;)V", "invoke", "", "assets", "", "Lcom/disney/ix/asset/domain/model/AssetFile;", "destination", "Ljava/io/File;", "(Ljava/util/List;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FetchAllRequiredAssetsUseCase {
    private final AsyncFetchAssetUseCase fetchAssetUseCase;
    private final IsValidAssetUseCase isValidAssetUseCase;

    @Inject
    public FetchAllRequiredAssetsUseCase(AsyncFetchAssetUseCase fetchAssetUseCase, IsValidAssetUseCase isValidAssetUseCase) {
        Intrinsics.checkNotNullParameter(fetchAssetUseCase, "fetchAssetUseCase");
        Intrinsics.checkNotNullParameter(isValidAssetUseCase, "isValidAssetUseCase");
        this.fetchAssetUseCase = fetchAssetUseCase;
        this.isValidAssetUseCase = isValidAssetUseCase;
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: FetchAllRequiredAssetsUseCase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsUseCase$invoke$2", f = "FetchAllRequiredAssetsUseCase.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nFetchAllRequiredAssetsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FetchAllRequiredAssetsUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsUseCase$invoke$2\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,33:1\n1317#2,2:34\n*S KotlinDebug\n*F\n+ 1 FetchAllRequiredAssetsUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsUseCase$invoke$2\n*L\n28#1:34,2\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AssetFile> $assets;
        final /* synthetic */ File $destination;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ FetchAllRequiredAssetsUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<AssetFile> list, FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase, File file, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$assets = list;
            this.this$0 = fetchAllRequiredAssetsUseCase;
            this.$destination = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$assets, this.this$0, this.$destination, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File file;
            FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase;
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Sequence sequenceAsSequence = CollectionsKt.asSequence(this.$assets);
                final FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase2 = this.this$0;
                final File file2 = this.$destination;
                Sequence sequenceFilter = SequencesKt.filter(sequenceAsSequence, new Function1() { // from class: com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsUseCase$invoke$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(FetchAllRequiredAssetsUseCase.AnonymousClass2.invokeSuspend$lambda$0(fetchAllRequiredAssetsUseCase2, file2, (AssetFile) obj2));
                    }
                });
                FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase3 = this.this$0;
                file = this.$destination;
                fetchAllRequiredAssetsUseCase = fetchAllRequiredAssetsUseCase3;
                it = sequenceFilter.iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                file = (File) this.L$1;
                fetchAllRequiredAssetsUseCase = (FetchAllRequiredAssetsUseCase) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                AssetFile assetFile = (AssetFile) it.next();
                AsyncFetchAssetUseCase asyncFetchAssetUseCase = fetchAllRequiredAssetsUseCase.fetchAssetUseCase;
                this.L$0 = fetchAllRequiredAssetsUseCase;
                this.L$1 = file;
                this.L$2 = it;
                this.label = 1;
                if (asyncFetchAssetUseCase.invoke(assetFile, file, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase, File file, AssetFile assetFile) {
            return ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new FetchAllRequiredAssetsUseCase$invoke$2$1$1(fetchAllRequiredAssetsUseCase, file, assetFile, null), 1, null)).booleanValue();
        }
    }

    public final Object invoke(List<AssetFile> list, File file, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, this, file, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
