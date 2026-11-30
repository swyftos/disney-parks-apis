package com.disney.wdpro.hawkeye.domain.link.repository;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import cu.LookupProductPayload;
import fs.HawkeyeClaimableProduct;
import fu.ClaimableProduct;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u000ej\b\u0012\u0004\u0012\u00020\u0006`\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/link/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/d;", "Lfs/a;", "modelMapper", "<init>", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lfs/b;", "type", StringUtils.EMPTY, "id", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lfs/b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.hawkeye.domain.link.repository.a {

    @NotNull
    private final xt.a apiClient;

    @NotNull
    private final ModelMapper<ClaimableProduct, HawkeyeClaimableProduct> modelMapper;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lfs/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.link.repository.HawkeyeProductLookupRepositoryImpl$getProductByLookup$2", f = "HawkeyeProductLookupRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeProductLookupRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeProductLookupRepository.kt\ncom/disney/wdpro/hawkeye/domain/link/repository/HawkeyeProductLookupRepositoryImpl$getProductByLookup$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends HawkeyeClaimableProduct>>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ fs.b $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(fs.b bVar, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$type = bVar;
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.$type, this.$id, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(b.this.apiClient.a().e(new LookupProductPayload(new LookupProductPayload.PathParameters(this.$type.name(), this.$id))));
                if (result instanceof Result.Success) {
                    HawkeyeClaimableProduct hawkeyeClaimableProduct = (HawkeyeClaimableProduct) b.this.modelMapper.map(result.getData());
                    return hawkeyeClaimableProduct != null ? new Result.Success(hawkeyeClaimableProduct) : new Result.Failure(new Exception("Invalid response"));
                }
                if (result instanceof Result.Failure) {
                    return result;
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<HawkeyeClaimableProduct>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public b(@NotNull xt.a aVar, @NotNull ModelMapper<ClaimableProduct, HawkeyeClaimableProduct> modelMapper) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        Intrinsics.checkNotNullParameter(modelMapper, "modelMapper");
        this.apiClient = aVar;
        this.modelMapper = modelMapper;
    }

    @Override // com.disney.wdpro.hawkeye.domain.link.repository.a
    @Nullable
    public Object a(@NotNull fs.b bVar, @NotNull String str, @NotNull Continuation<? super Result<HawkeyeClaimableProduct>> continuation) {
        return i.g(g1.b(), new a(bVar, str, null), continuation);
    }
}
