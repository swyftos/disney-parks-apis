package com.go.disney.disneycruise.onboard.data.magicband;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.model.MagicBandGuidePageResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: MagicBandGuideApiRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/MagicBandGuideApiRepository;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "unauthorizedHelper", "Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/network/UnauthorizedHelper;)V", "fetchMagicBandGuide", "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MagicBandGuideApiRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final UnauthorizedHelper unauthorizedHelper;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository$fetchMagicBandGuide$1, reason: invalid class name */
    /* JADX INFO: compiled from: MagicBandGuideApiRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository", f = "MagicBandGuideApiRepository.kt", i = {0}, l = {DelegateType.MY_PLAN_IMAGE_ITEM}, m = "fetchMagicBandGuide", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandGuideApiRepository.this.fetchMagicBandGuide(this);
        }
    }

    @Inject
    public MagicBandGuideApiRepository(AssemblyServiceApiClient assemblyServiceApiClient, UnauthorizedHelper unauthorizedHelper) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(unauthorizedHelper, "unauthorizedHelper");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.unauthorizedHelper = unauthorizedHelper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchMagicBandGuide(Continuation<? super MagicBandGuidePageResponse> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objFetchAssemblyMagicBandGuideContent = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFetchAssemblyMagicBandGuideContent);
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objFetchAssemblyMagicBandGuideContent = assemblyServiceApiClient.fetchAssemblyMagicBandGuideContent(anonymousClass1);
                if (objFetchAssemblyMagicBandGuideContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (MagicBandGuideApiRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objFetchAssemblyMagicBandGuideContent);
            }
            Response response = (Response) objFetchAssemblyMagicBandGuideContent;
            if (response != null) {
                int iCode = response.code();
                if (iCode == 200) {
                    MagicBandGuidePageResponse magicBandGuidePageResponse = (MagicBandGuidePageResponse) response.body();
                    if (magicBandGuidePageResponse != null) {
                        return magicBandGuidePageResponse;
                    }
                } else if (iCode == 401) {
                    this.unauthorizedHelper.forceClean();
                    return null;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
