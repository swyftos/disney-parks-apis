package com.disney.ix.asset.domain.usecase.fetch;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.AssetFileKt;
import com.disney.ix.asset.domain.service.AssetDownloadService;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AsyncFetchAssetUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/fetch/AsyncFetchAssetUseCase;", "", "assetDownloadService", "Lcom/disney/ix/asset/domain/service/AssetDownloadService;", "<init>", "(Lcom/disney/ix/asset/domain/service/AssetDownloadService;)V", "invoke", "", "asset", "Lcom/disney/ix/asset/domain/model/AssetFile;", "destination", "Ljava/io/File;", "(Lcom/disney/ix/asset/domain/model/AssetFile;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AsyncFetchAssetUseCase {
    private final AssetDownloadService assetDownloadService;

    @Inject
    public AsyncFetchAssetUseCase(AssetDownloadService assetDownloadService) {
        Intrinsics.checkNotNullParameter(assetDownloadService, "assetDownloadService");
        this.assetDownloadService = assetDownloadService;
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.fetch.AsyncFetchAssetUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFetchAssetUseCase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.AsyncFetchAssetUseCase$invoke$2", f = "AsyncFetchAssetUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AssetFile $asset;
        final /* synthetic */ File $destination;
        int label;
        final /* synthetic */ AsyncFetchAssetUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AssetFile assetFile, File file, AsyncFetchAssetUseCase asyncFetchAssetUseCase, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$asset = assetFile;
            this.$destination = file;
            this.this$0 = asyncFetchAssetUseCase;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$asset, this.$destination, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.assetDownloadService.queueDownload(AssetFileKt.toDownloadInfo(this.$asset, new File(this.$destination, this.$asset.getFileName())));
            return Unit.INSTANCE;
        }
    }

    public final Object invoke(AssetFile assetFile, File file, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(assetFile, file, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
