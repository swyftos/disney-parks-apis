package com.disney.wdpro.hawkeye.domain.link.usecase;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ts.HawkeyeClaimableProduct;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096B¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/link/usecase/b;", "Lcom/disney/wdpro/hawkeye/domain/link/usecase/a;", "Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "lookupRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/link/repository/a;)V", "Lts/b;", PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_TYPE, "", "id", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lts/a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lts/b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.hawkeye.domain.link.usecase.a {

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.link.repository.a lookupRepository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lts/a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.link.usecase.HawkeyeProductLookupUseCaseImpl$invoke$2", f = "HawkeyeProductLookupUseCase.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends HawkeyeClaimableProduct>>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ ts.b $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ts.b bVar, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$type = bVar;
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.$type, this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.domain.link.repository.a aVar = b.this.lookupRepository;
            ts.b bVar = this.$type;
            String str = this.$id;
            this.label = 1;
            Object objA = aVar.a(bVar, str, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<HawkeyeClaimableProduct>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(@NotNull com.disney.wdpro.hawkeye.domain.link.repository.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "lookupRepository");
        this.lookupRepository = aVar;
    }

    @Override // com.disney.wdpro.hawkeye.domain.link.usecase.a
    @Nullable
    public Object a(@NotNull ts.b bVar, @NotNull String str, @NotNull Continuation<? super Result<HawkeyeClaimableProduct>> continuation) {
        return i.g(g1.b(), new a(bVar, str, null), continuation);
    }
}
