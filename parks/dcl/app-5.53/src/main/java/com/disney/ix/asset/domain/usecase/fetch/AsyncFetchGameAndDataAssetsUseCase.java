package com.disney.ix.asset.domain.usecase.fetch;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase;
import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AsyncFetchGameAndDataAssetsUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0086B¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/fetch/AsyncFetchGameAndDataAssetsUseCase;", "", "deleteAssetsUseCase", "Lcom/disney/ix/asset/domain/usecase/DeleteAssetsUseCase;", "getAllMissingAssetVersionsUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase;", "fetchAllAssetsUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsUseCase;", "resolveActiveAssetPathUseCase", "Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;", "isValidAssetUseCase", "Lcom/disney/ix/asset/domain/usecase/IsValidAssetUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/usecase/DeleteAssetsUseCase;Lcom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase;Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsUseCase;Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;Lcom/disney/ix/asset/domain/usecase/IsValidAssetUseCase;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AsyncFetchGameAndDataAssetsUseCase {
    private final DeleteAssetsUseCase deleteAssetsUseCase;
    private final FetchAllRequiredAssetsUseCase fetchAllAssetsUseCase;
    private final GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase;
    private final IsValidAssetUseCase isValidAssetUseCase;
    private final ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase;
    private final CoroutineScope scope;

    @Inject
    public AsyncFetchGameAndDataAssetsUseCase(DeleteAssetsUseCase deleteAssetsUseCase, GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase, FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase, IsValidAssetUseCase isValidAssetUseCase) {
        Intrinsics.checkNotNullParameter(deleteAssetsUseCase, "deleteAssetsUseCase");
        Intrinsics.checkNotNullParameter(getAllMissingAssetVersionsUseCase, "getAllMissingAssetVersionsUseCase");
        Intrinsics.checkNotNullParameter(fetchAllRequiredAssetsUseCase, "fetchAllAssetsUseCase");
        Intrinsics.checkNotNullParameter(resolveActiveAssetPathUseCase, "resolveActiveAssetPathUseCase");
        Intrinsics.checkNotNullParameter(isValidAssetUseCase, "isValidAssetUseCase");
        this.deleteAssetsUseCase = deleteAssetsUseCase;
        this.getAllMissingAssetVersionsUseCase = getAllMissingAssetVersionsUseCase;
        this.fetchAllAssetsUseCase = fetchAllRequiredAssetsUseCase;
        this.resolveActiveAssetPathUseCase = resolveActiveAssetPathUseCase;
        this.isValidAssetUseCase = isValidAssetUseCase;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFetchGameAndDataAssetsUseCase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase$invoke$2", f = "AsyncFetchGameAndDataAssetsUseCase.kt", i = {1, 1}, l = {31, 44}, m = "invokeSuspend", n = {"gameAssets", "assetPath"}, s = {"L$0", "L$3"})
    @SourceDebugExtension({"SMAP\nAsyncFetchGameAndDataAssetsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncFetchGameAndDataAssetsUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/AsyncFetchGameAndDataAssetsUseCase$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1863#2:91\n1863#2,2:92\n1864#2:94\n1611#2,9:95\n1863#2:104\n774#2:105\n865#2,2:106\n1864#2:109\n1620#2:110\n1863#2,2:111\n1#3:108\n*S KotlinDebug\n*F\n+ 1 AsyncFetchGameAndDataAssetsUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/AsyncFetchGameAndDataAssetsUseCase$invoke$2\n*L\n38#1:91\n41#1:92,2\n38#1:94\n52#1:95,9\n52#1:104\n54#1:105\n54#1:106,2\n52#1:109\n52#1:110\n80#1:111,2\n52#1:108\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AsyncFetchGameAndDataAssetsUseCase.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x007c  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:39:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:42:0x0112  */
        /* JADX WARN: Code duplicated, block: B:48:0x0147  */
        /* JADX WARN: Code duplicated, block: B:53:0x0160  */
        /* JADX WARN: Code duplicated, block: B:55:0x0163  */
        /* JADX WARN: Code duplicated, block: B:58:0x016f A[LOOP:3: B:56:0x0169->B:58:0x016f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:65:0x00e0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00be A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:26:0x009c->B:68:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:0x0156 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:70:0x015a A[EDGE_INSN: B:70:0x015a->B:51:0x015a BREAK  A[LOOP:1: B:37:0x00f0->B:71:0x00f0], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:72:0x00f0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x013c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:77:0x010c A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:26:0x009c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00d5 -> B:34:0x00da). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:53:0x0160
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 420
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
