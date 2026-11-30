package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.result.Result;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/i;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/h;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "updateMbpWithNewAssets", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "mbpAssetRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;)V", StringUtils.EMPTY, "publicId", "mapId", "Llt/a;", "mbpHub", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/String;Llt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class i implements h {

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.theme.repository.a mbpAssetRepository;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.mbp.update.b updateMbpWithNewAssets;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeSaveSelectedThemeUseCaseImpl", f = "HawkeyeSaveSelectedThemeUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {27, 33}, m = "invoke", n = {"publicId", "mapId", "mbpHub", "publicId", "mapId", "mbpHub", "updateAssetResult", "newMbpAssets"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.a(null, null, null, this);
        }
    }

    public i(@NotNull com.disney.wdpro.hawkeye.domain.mbp.update.b bVar, @NotNull com.disney.wdpro.hawkeye.domain.theme.repository.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "updateMbpWithNewAssets");
        Intrinsics.checkNotNullParameter(aVar, "mbpAssetRepository");
        this.updateMbpWithNewAssets = bVar;
        this.mbpAssetRepository = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h
    @Nullable
    public Object a(@NotNull String str, @NotNull String str2, @NotNull lt.a aVar, @NotNull Continuation<? super Result<HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> continuation) throws NoWhenBranchMatchedException {
        a aVar2;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i = aVar2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar2.label = i - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        } else {
            aVar2 = new a(continuation);
        }
        a aVar3 = aVar2;
        Object objB = aVar3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar3.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                com.disney.wdpro.hawkeye.domain.theme.repository.a aVar4 = this.mbpAssetRepository;
                aVar3.L$0 = SpillingKt.nullOutSpilledVariable(str);
                aVar3.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                aVar3.L$2 = aVar;
                aVar3.label = 1;
                objB = aVar4.b(str, str2, aVar3);
                if (objB != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                aVar = (lt.a) aVar3.L$2;
                str2 = (String) aVar3.L$1;
                str = (String) aVar3.L$0;
                ResultKt.throwOnFailure(objB);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hawkeyeMbpAssetsData = (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData) aVar3.L$4;
                ResultKt.throwOnFailure(objB);
            }
            return new Result.Success(hawkeyeMbpAssetsData);
            Result.Success success = (Result) objB;
            if (!(success instanceof Result.Success)) {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                LogInstrumentation.d("***", String.valueOf(((Result.Failure) success).getException()));
                return success;
            }
            HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData2 = (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData) success.getData();
            com.disney.wdpro.hawkeye.domain.mbp.update.b bVar = this.updateMbpWithNewAssets;
            String mostRecentVersion = hawkeyeMbpAssetsData2.getMostRecentVersion();
            Map<Integer, String> mapD = hawkeyeMbpAssetsData2.d();
            HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor mostRecentPersonalizedColor = hawkeyeMbpAssetsData2.getMostRecentPersonalizedColor();
            aVar3.L$0 = SpillingKt.nullOutSpilledVariable(str);
            aVar3.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            aVar3.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
            aVar3.L$3 = SpillingKt.nullOutSpilledVariable(success);
            aVar3.L$4 = hawkeyeMbpAssetsData2;
            aVar3.label = 2;
            if (bVar.d(aVar, mostRecentVersion, mapD, mostRecentPersonalizedColor, aVar3) != coroutine_suspended) {
                hawkeyeMbpAssetsData = hawkeyeMbpAssetsData2;
                return new Result.Success(hawkeyeMbpAssetsData);
            }
            return coroutine_suspended;
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
