package com.disney.ix.asset.domain.usecase.fetch;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.disney.ix.asset.domain.model.Progress;
import com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: FetchAllRequiredAssetsWithProgressUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086B¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsWithProgressUseCase;", "", "fetchAllRequiredAssetsUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsUseCase;", "getAllMissingAssetVersionsUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase;", "getAllAssetProgressUseCase", "Lcom/disney/ix/asset/domain/usecase/GetAllAssetsProgressUseCase;", "resolveActiveAssetPathUseCase", "Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsUseCase;Lcom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase;Lcom/disney/ix/asset/domain/usecase/GetAllAssetsProgressUseCase;Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/Progress;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFetchAllRequiredAssetsWithProgressUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FetchAllRequiredAssetsWithProgressUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsWithProgressUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1#2:39\n1863#3,2:40\n1368#3:42\n1454#3,5:43\n*S KotlinDebug\n*F\n+ 1 FetchAllRequiredAssetsWithProgressUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsWithProgressUseCase\n*L\n22#1:40,2\n29#1:42\n29#1:43,5\n*E\n"})
public final class FetchAllRequiredAssetsWithProgressUseCase {
    private final FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase;
    private final GetAllAssetsProgressUseCase getAllAssetProgressUseCase;
    private final GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase;
    private final ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase;

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsWithProgressUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: FetchAllRequiredAssetsWithProgressUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsWithProgressUseCase", f = "FetchAllRequiredAssetsWithProgressUseCase.kt", i = {0, 1, 1}, l = {20, 23}, m = "invoke", n = {"this", "this", "assetVersions"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchAllRequiredAssetsWithProgressUseCase.this.invoke(this);
        }
    }

    @Inject
    public FetchAllRequiredAssetsWithProgressUseCase(FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase, GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase, GetAllAssetsProgressUseCase getAllAssetsProgressUseCase, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase) {
        Intrinsics.checkNotNullParameter(fetchAllRequiredAssetsUseCase, "fetchAllRequiredAssetsUseCase");
        Intrinsics.checkNotNullParameter(getAllMissingAssetVersionsUseCase, "getAllMissingAssetVersionsUseCase");
        Intrinsics.checkNotNullParameter(getAllAssetsProgressUseCase, "getAllAssetProgressUseCase");
        Intrinsics.checkNotNullParameter(resolveActiveAssetPathUseCase, "resolveActiveAssetPathUseCase");
        this.fetchAllRequiredAssetsUseCase = fetchAllRequiredAssetsUseCase;
        this.getAllMissingAssetVersionsUseCase = getAllMissingAssetVersionsUseCase;
        this.getAllAssetProgressUseCase = getAllAssetsProgressUseCase;
        this.resolveActiveAssetPathUseCase = resolveActiveAssetPathUseCase;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb A[LOOP:1: B:36:0x00b5->B:38:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:30:0x007f->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object invoke(Continuation<? super Flow<? extends Progress>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objM1381constructorimpl;
        FetchAllRequiredAssetsWithProgressUseCase fetchAllRequiredAssetsWithProgressUseCase;
        Iterator it;
        List list;
        ArrayList arrayList;
        Iterator it2;
        FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase;
        List<AssetFile> assets;
        File fileInvoke;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Result.Companion companion = Result.INSTANCE;
                GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase = this.getAllMissingAssetVersionsUseCase;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objInvoke = getAllMissingAssetVersionsUseCase.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                this = (FetchAllRequiredAssetsWithProgressUseCase) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) anonymousClass1.L$2;
                list = (List) anonymousClass1.L$1;
                fetchAllRequiredAssetsWithProgressUseCase = (FetchAllRequiredAssetsWithProgressUseCase) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            while (it.hasNext()) {
                GameAssetsVersion gameAssetsVersion = (GameAssetsVersion) it.next();
                fetchAllRequiredAssetsUseCase = fetchAllRequiredAssetsWithProgressUseCase.fetchAllRequiredAssetsUseCase;
                assets = gameAssetsVersion.getAssets();
                fileInvoke = fetchAllRequiredAssetsWithProgressUseCase.resolveActiveAssetPathUseCase.invoke(gameAssetsVersion.getGameId());
                anonymousClass1.L$0 = fetchAllRequiredAssetsWithProgressUseCase;
                anonymousClass1.L$1 = list;
                anonymousClass1.L$2 = it;
                anonymousClass1.label = 2;
                if (fetchAllRequiredAssetsUseCase.invoke(assets, fileInvoke, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            arrayList = new ArrayList();
            it2 = list.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList, ((GameAssetsVersion) it2.next()).getAssets());
            }
            if (arrayList.isEmpty()) {
                return FlowKt.flowOf(Progress.Completed.INSTANCE);
            }
            return fetchAllRequiredAssetsWithProgressUseCase.getAllAssetProgressUseCase.invoke(arrayList);
            objM1381constructorimpl = Result.m1381constructorimpl((List) objInvoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1384exceptionOrNullimpl(objM1381constructorimpl) != null) {
            return FlowKt.flowOf(new Progress.InProgress(0));
        }
        List list2 = (List) objM1381constructorimpl;
        fetchAllRequiredAssetsWithProgressUseCase = this;
        it = list2.iterator();
        list = list2;
        while (it.hasNext()) {
            GameAssetsVersion gameAssetsVersion2 = (GameAssetsVersion) it.next();
            fetchAllRequiredAssetsUseCase = fetchAllRequiredAssetsWithProgressUseCase.fetchAllRequiredAssetsUseCase;
            assets = gameAssetsVersion2.getAssets();
            fileInvoke = fetchAllRequiredAssetsWithProgressUseCase.resolveActiveAssetPathUseCase.invoke(gameAssetsVersion2.getGameId());
            anonymousClass1.L$0 = fetchAllRequiredAssetsWithProgressUseCase;
            anonymousClass1.L$1 = list;
            anonymousClass1.L$2 = it;
            anonymousClass1.label = 2;
            if (fetchAllRequiredAssetsUseCase.invoke(assets, fileInvoke, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        arrayList = new ArrayList();
        it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((GameAssetsVersion) it2.next()).getAssets());
        }
        if (arrayList.isEmpty()) {
            return FlowKt.flowOf(Progress.Completed.INSTANCE);
        }
        return fetchAllRequiredAssetsWithProgressUseCase.getAllAssetProgressUseCase.invoke(arrayList);
    }
}
