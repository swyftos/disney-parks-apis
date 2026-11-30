package com.disney.ix.asset.domain.usecase;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.FetchStatus;
import com.disney.ix.asset.domain.model.Progress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: GetAllAssetsProgressUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/GetAllAssetsProgressUseCase;", "", "getAssetProgressUseCase", "Lcom/disney/ix/asset/domain/usecase/GetAssetProgressUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/usecase/GetAssetProgressUseCase;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/Progress;", "assets", "", "Lcom/disney/ix/asset/domain/model/AssetFile;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetAllAssetsProgressUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAllAssetsProgressUseCase.kt\ncom/disney/ix/asset/domain/usecase/GetAllAssetsProgressUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,41:1\n1557#2:42\n1628#2,3:43\n283#3:46\n284#3:51\n37#4:47\n36#4,3:48\n105#5:52\n*S KotlinDebug\n*F\n+ 1 GetAllAssetsProgressUseCase.kt\ncom/disney/ix/asset/domain/usecase/GetAllAssetsProgressUseCase\n*L\n18#1:42\n18#1:43,3\n22#1:46\n22#1:51\n22#1:47\n22#1:48,3\n22#1:52\n*E\n"})
public final class GetAllAssetsProgressUseCase {
    private final GetAssetProgressUseCase getAssetProgressUseCase;

    @Inject
    public GetAllAssetsProgressUseCase(GetAssetProgressUseCase getAssetProgressUseCase) {
        Intrinsics.checkNotNullParameter(getAssetProgressUseCase, "getAssetProgressUseCase");
        this.getAssetProgressUseCase = getAssetProgressUseCase;
    }

    public final Flow<Progress> invoke(List<AssetFile> assets) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        List<AssetFile> list = assets;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.getAssetProgressUseCase.invoke(((AssetFile) it.next()).getUrl()));
        }
        final Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        return new Flow<Progress>() { // from class: com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase$invoke$$inlined$combine$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Progress> flowCollector, Continuation continuation) {
                final Flow[] flowArr2 = flowArr;
                Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new Function0<FetchStatus[]>() { // from class: com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase$invoke$$inlined$combine$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final FetchStatus[] invoke() {
                        return new FetchStatus[flowArr2.length];
                    }
                }, new AnonymousClass3(null), continuation);
                return objCombineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase$invoke$$inlined$combine$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: Zip.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase$invoke$$inlined$combine$1$3", f = "GetAllAssetsProgressUseCase.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2\n+ 2 GetAllAssetsProgressUseCase.kt\ncom/disney/ix/asset/domain/usecase/GetAllAssetsProgressUseCase\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,288:1\n24#2,8:289\n23#2,11:297\n34#2,4:310\n12364#3,2:308\n*S KotlinDebug\n*F\n+ 1 GetAllAssetsProgressUseCase.kt\ncom/disney/ix/asset/domain/usecase/GetAllAssetsProgressUseCase\n*L\n33#1:308,2\n*E\n"})
            public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Progress>, FetchStatus[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public AnonymousClass3(Continuation continuation) {
                    super(3, continuation);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super Progress> flowCollector, FetchStatus[] fetchStatusArr, Continuation<? super Unit> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                    anonymousClass3.L$0 = flowCollector;
                    anonymousClass3.L$1 = fetchStatusArr;
                    return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Progress inProgress;
                    int progress;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                        FetchStatus[] fetchStatusArr = (FetchStatus[]) ((Object[]) this.L$1);
                        int i2 = 0;
                        int i3 = 0;
                        for (FetchStatus fetchStatus : fetchStatusArr) {
                            if ((fetchStatus instanceof FetchStatus.Failed) || Intrinsics.areEqual(fetchStatus, FetchStatus.NotFetched.INSTANCE) || Intrinsics.areEqual(fetchStatus, FetchStatus.Queued.INSTANCE) || Intrinsics.areEqual(fetchStatus, FetchStatus.Unknown.INSTANCE)) {
                                progress = 0;
                            } else if (fetchStatus instanceof FetchStatus.Fetching) {
                                progress = (int) ((FetchStatus.Fetching) fetchStatus).getProgress();
                            } else {
                                if (!Intrinsics.areEqual(fetchStatus, FetchStatus.Fetched.INSTANCE)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                progress = 100;
                            }
                            i3 += progress;
                        }
                        int length = i3 / fetchStatusArr.length;
                        int length2 = fetchStatusArr.length;
                        while (true) {
                            if (i2 < length2) {
                                if (!(fetchStatusArr[i2] instanceof FetchStatus.Fetched)) {
                                    inProgress = new Progress.InProgress(length);
                                    break;
                                }
                                i2++;
                            } else {
                                inProgress = Progress.Completed.INSTANCE;
                                break;
                            }
                        }
                        this.label = 1;
                        if (flowCollector.emit(inProgress, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }
}
