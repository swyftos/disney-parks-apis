package com.disney.wdpro.hawkeye.domain.media.mbp.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeMagicBandPlusTokens;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pu.f;
import pu.m;
import su.k;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000fj\b\u0012\u0004\u0012\u00020\u0007`\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000fj\b\u0012\u0004\u0012\u00020\u0012`\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\bH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR(\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/c;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "tokenDAO", "Lpu/m;", "productsResource", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lsu/k;", "", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", "tokensResponseToMbpTokensMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;Lpu/m;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getTokensResult", "", "e", "(Lcom/disney/wdpro/ma/support/core/result/Result;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mbpVids", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "Lpu/m;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusTokensRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusTokensRepository.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/repository/HawkeyeMagicBandPlusTokensRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n27#2,2:80\n29#2,3:83\n1#3:82\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusTokensRepository.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/repository/HawkeyeMagicBandPlusTokensRepositoryImpl\n*L\n72#1:80,2\n72#1:83,3\n*E\n"})
public final class c implements b {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final m productsResource;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.db.b tokenDAO;

    @NotNull
    private final ModelMapper<k, List<HawkeyeMagicBandPlusTokens>> tokensResponseToMbpTokensMapper;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.repository.HawkeyeMagicBandPlusTokensRepositoryImpl$refreshCache$2", f = "HawkeyeMagicBandPlusTokensRepository.kt", i = {0, 0, 0, 0}, l = {55}, m = "invokeSuspend", n = {"crashHelper$iv", "getTokensResult", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeMagicBandPlusTokensRepositoryImpl$refreshCache$2$1"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusTokensRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusTokensRepository.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/repository/HawkeyeMagicBandPlusTokensRepositoryImpl$refreshCache$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,79:1\n27#2,5:80\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusTokensRepository.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/repository/HawkeyeMagicBandPlusTokensRepositoryImpl$refreshCache$2\n*L\n46#1:80,5\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ List<String> $mbpVids;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<String> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$mbpVids = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(this.$mbpVids, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Exception exc;
            o oVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                o oVar2 = c.this.crashHelper;
                List<String> list = this.$mbpVids;
                c cVar = c.this;
                try {
                    CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                    Result result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(cVar.productsResource.f(new f(new f.a(list))));
                    this.L$0 = oVar2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    if (cVar.e(result, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    oVar = oVar2;
                } catch (Exception e) {
                    exc = e;
                    oVar = oVar2;
                    oVar.recordHandledException(exc);
                    return new Result.Failure(exc);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    exc = e2;
                    oVar.recordHandledException(exc);
                    return new Result.Failure(exc);
                }
            }
            return new Result.Success(Unit.INSTANCE);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.db.b bVar, @NotNull m mVar, @NotNull ModelMapper<k, List<HawkeyeMagicBandPlusTokens>> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "tokenDAO");
        Intrinsics.checkNotNullParameter(mVar, "productsResource");
        Intrinsics.checkNotNullParameter(modelMapper, "tokensResponseToMbpTokensMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.tokenDAO = bVar;
        this.productsResource = mVar;
        this.tokensResponseToMbpTokensMapper = modelMapper;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object e(Result<k> result, Continuation<? super Unit> continuation) throws Exception {
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Failure) {
                throw ((Result.Failure) result).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        List<HawkeyeMagicBandPlusTokens> list = (List) this.tokensResponseToMbpTokensMapper.map(((Result.Success) result).getData());
        if (list == null) {
            throw new d();
        }
        Object objA = this.tokenDAO.a(list, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.repository.b
    @Nullable
    public Object a(@NotNull List<String> list, @NotNull Continuation<? super Result<Unit>> continuation) {
        return i.g(g1.b(), new a(list, null), continuation);
    }
}
