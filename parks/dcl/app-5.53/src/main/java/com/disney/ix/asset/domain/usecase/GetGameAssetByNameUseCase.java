package com.disney.ix.asset.domain.usecase;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.exception.FetchException;
import com.disney.ix.asset.domain.model.AssetPathInfo;
import com.disney.ix.asset.domain.model.DownloadResult;
import com.disney.ix.asset.domain.usecase.fetch.AwaitFetchGameAssetByNameUseCase;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetGameAssetByNameUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086B¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/GetGameAssetByNameUseCase;", "", "awaitFetchGameAssetByNameUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/AwaitFetchGameAssetByNameUseCase;", "assetExistsUseCase", "Lcom/disney/ix/asset/domain/usecase/AssetExistsUseCase;", "resolveActivePathUseCase", "Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/usecase/fetch/AwaitFetchGameAssetByNameUseCase;Lcom/disney/ix/asset/domain/usecase/AssetExistsUseCase;Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;)V", "invoke", "Lcom/disney/ix/asset/domain/model/AssetPathInfo;", "gameId", "", "assetName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GetGameAssetByNameUseCase {
    private final AssetExistsUseCase assetExistsUseCase;
    private final AwaitFetchGameAssetByNameUseCase awaitFetchGameAssetByNameUseCase;
    private final ResolveActiveAssetPathUseCase resolveActivePathUseCase;

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.GetGameAssetByNameUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: GetGameAssetByNameUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.GetGameAssetByNameUseCase", f = "GetGameAssetByNameUseCase.kt", i = {0, 0}, l = {27}, m = "invoke", n = {"assetName", "activePath"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetGameAssetByNameUseCase.this.invoke(null, null, this);
        }
    }

    @Inject
    public GetGameAssetByNameUseCase(AwaitFetchGameAssetByNameUseCase awaitFetchGameAssetByNameUseCase, AssetExistsUseCase assetExistsUseCase, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase) {
        Intrinsics.checkNotNullParameter(awaitFetchGameAssetByNameUseCase, "awaitFetchGameAssetByNameUseCase");
        Intrinsics.checkNotNullParameter(assetExistsUseCase, "assetExistsUseCase");
        Intrinsics.checkNotNullParameter(resolveActiveAssetPathUseCase, "resolveActivePathUseCase");
        this.awaitFetchGameAssetByNameUseCase = awaitFetchGameAssetByNameUseCase;
        this.assetExistsUseCase = assetExistsUseCase;
        this.resolveActivePathUseCase = resolveActiveAssetPathUseCase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object invoke(String str, String str2, Continuation<? super AssetPathInfo> continuation) throws FetchException {
        AnonymousClass1 anonymousClass1;
        File fileInvoke;
        File file;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            fileInvoke = this.resolveActivePathUseCase.invoke(str);
            if (!this.assetExistsUseCase.invoke(FilesKt.resolve(fileInvoke, str2))) {
                AwaitFetchGameAssetByNameUseCase awaitFetchGameAssetByNameUseCase = this.awaitFetchGameAssetByNameUseCase;
                anonymousClass1.L$0 = str2;
                anonymousClass1.L$1 = fileInvoke;
                anonymousClass1.label = 1;
                Object objInvoke = awaitFetchGameAssetByNameUseCase.invoke(str, str2, anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                file = fileInvoke;
            }
            return new AssetPathInfo(FilesKt.resolve(fileInvoke, str2));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        file = (File) anonymousClass1.L$1;
        str2 = (String) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        if (((DownloadResult) obj) instanceof DownloadResult.Failure) {
            throw new FetchException("Failed to fetch asset: " + str2);
        }
        fileInvoke = file;
        return new AssetPathInfo(FilesKt.resolve(fileInvoke, str2));
    }
}
