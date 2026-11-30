package com.disney.wdpro.hawkeye.domain.theme.repository;

import bu.GetMagicbandPlusAssetsPayload;
import bu.UpdatePackageAssetSelectionPayload;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import eu.UpdateProductAssetsBody;
import fu.AssetState;
import fu.MediaAssetPackageEligibility;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ss.HawkeyeMbpThemeCategory;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0012\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0010j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0010j\b\u0012\u0004\u0012\u00020\n`\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/theme/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/w;", StringUtils.EMPTY, "Lss/a;", "mapper", "Lfu/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "assetStateToAssetDataMapper", "<init>", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", StringUtils.EMPTY, "publicId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assetMap", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.hawkeye.domain.theme.repository.a {

    @NotNull
    private final xt.a apiClient;

    @NotNull
    private final ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> assetStateToAssetDataMapper;

    @NotNull
    private final ModelMapper<MediaAssetPackageEligibility, List<HawkeyeMbpThemeCategory>> mapper;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lss/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.theme.repository.HawkeyeMbpAssetsRepositoryImpl$getMbpAssets$2", f = "HawkeyeMbpAssetsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends HawkeyeMbpThemeCategory>>>, Object> {
        final /* synthetic */ String $publicId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$publicId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.$publicId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(b.this.apiClient.d().b(new GetMagicbandPlusAssetsPayload(new GetMagicbandPlusAssetsPayload.PathParameters(this.$publicId), new GetMagicbandPlusAssetsPayload.QueryParameters(Boxing.boxBoolean(false)))));
                if (result instanceof Result.Success) {
                    return new Result.Success(b.this.mapper.map(result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return result;
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<HawkeyeMbpThemeCategory>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.theme.repository.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.theme.repository.HawkeyeMbpAssetsRepositoryImpl$saveAssetForMagicBandPlus$2", f = "HawkeyeMbpAssetsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMbpAssetsRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpAssetsRepository.kt\ncom/disney/wdpro/hawkeye/domain/theme/repository/HawkeyeMbpAssetsRepositoryImpl$saveAssetForMagicBandPlus$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,81:1\n92#2,3:82\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpAssetsRepository.kt\ncom/disney/wdpro/hawkeye/domain/theme/repository/HawkeyeMbpAssetsRepositoryImpl$saveAssetForMagicBandPlus$2\n*L\n70#1:82,3\n*E\n"})
    static final class C0027b extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>>, Object> {
        final /* synthetic */ String $assetMap;
        final /* synthetic */ String $publicId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0027b(String str, String str2, Continuation<? super C0027b> continuation) {
            super(2, continuation);
            this.$publicId = str;
            this.$assetMap = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0027b(this.$publicId, this.$assetMap, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(b.this.apiClient.d().a(new UpdatePackageAssetSelectionPayload(new UpdatePackageAssetSelectionPayload.PathParameters(this.$publicId), new UpdatePackageAssetSelectionPayload.QueryParameters(Boxing.boxBoolean(true)), new UpdateProductAssetsBody(this.$assetMap))));
                b bVar = b.this;
                if (!(result instanceof Result.Success)) {
                    if (result instanceof Result.Failure) {
                        return new Result.Failure(((Result.Failure) result).getException());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData = (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData) bVar.assetStateToAssetDataMapper.map((AssetState) result.getData());
                if (hawkeyeMbpAssetsData != null) {
                    return new Result.Success(hawkeyeMbpAssetsData);
                }
                throw new IllegalStateException("Couldn't parse Asset Response");
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public b(@NotNull xt.a aVar, @NotNull ModelMapper<MediaAssetPackageEligibility, List<HawkeyeMbpThemeCategory>> modelMapper, @NotNull ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> modelMapper2) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "assetStateToAssetDataMapper");
        this.apiClient = aVar;
        this.mapper = modelMapper;
        this.assetStateToAssetDataMapper = modelMapper2;
    }

    @Override // com.disney.wdpro.hawkeye.domain.theme.repository.a
    @Nullable
    public Object a(@NotNull String str, @NotNull Continuation<? super Result<? extends List<HawkeyeMbpThemeCategory>>> continuation) {
        return i.g(g1.b(), new a(str, null), continuation);
    }

    @Override // com.disney.wdpro.hawkeye.domain.theme.repository.a
    @Nullable
    public Object b(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> continuation) {
        return i.g(g1.b(), new C0027b(str, str2, null), continuation);
    }
}
