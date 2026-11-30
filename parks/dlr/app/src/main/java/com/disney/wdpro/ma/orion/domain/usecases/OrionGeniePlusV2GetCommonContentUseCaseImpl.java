package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.domain.repositories.common.mapper.OrionCommonScreenContentMapper;
import com.disney.wdpro.ma.orion.domain.repositories.common.model.OrionCommonScreenContent;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0096B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2GetCommonContentUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2GetContentUseCase;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;", "screenContentRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/model/OrionCommonScreenContent;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2GetCommonContentUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2GetCommonContentUseCase.kt\ncom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2GetCommonContentUseCaseImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,34:1\n27#2,5:35\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2GetCommonContentUseCase.kt\ncom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2GetCommonContentUseCaseImpl\n*L\n25#1:35,5\n*E\n"})
public final class OrionGeniePlusV2GetCommonContentUseCaseImpl implements OrionGeniePlusV2GetContentUseCase {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionCommonScreenContentRepositoryV2 screenContentRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2GetCommonContentUseCaseImpl$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2GetCommonContentUseCaseImpl", f = "OrionGeniePlusV2GetCommonContentUseCase.kt", i = {0, 0, 0}, l = {27}, m = "invoke", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusV2GetCommonContentUseCaseImpl$invoke$2"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGeniePlusV2GetCommonContentUseCaseImpl.this.invoke(this);
        }
    }

    @Inject
    public OrionGeniePlusV2GetCommonContentUseCaseImpl(@NotNull OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionCommonScreenContentRepositoryV2, "screenContentRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.screenContentRepository = orionCommonScreenContentRepositoryV2;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:12:0x0029, B:23:0x0059, B:25:0x0068, B:27:0x0072, B:28:0x0079), top: B:33:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:12:0x0029, B:23:0x0059, B:25:0x0068, B:27:0x0072, B:28:0x0079), top: B:33:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2GetContentUseCase
    @Nullable
    public Object invoke(@NotNull Continuation<? super Result<OrionCommonScreenContent>> continuation) {
        AnonymousClass1 anonymousClass1;
        Exception e;
        o oVar;
        OrionCommonScreenContentV2 orionCommonScreenContentV2;
        OrionCommonScreenContentMapper orionCommonScreenContentMapper;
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
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (o) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                orionCommonScreenContentV2 = (OrionCommonScreenContentV2) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) obj);
                orionCommonScreenContentMapper = new OrionCommonScreenContentMapper();
                if (orionCommonScreenContentV2 != null) {
                    return new Result.Success(orionCommonScreenContentMapper.invoke(orionCommonScreenContentV2));
                }
                throw new IllegalArgumentException("Required value was null.");
            } catch (Exception e2) {
                e = e2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }
        ResultKt.throwOnFailure(obj);
        o oVar2 = this.crashHelper;
        try {
            l0 l0VarB = g1.b();
            OrionGeniePlusV2GetCommonContentUseCaseImpl$invoke$2$screenContent$1 orionGeniePlusV2GetCommonContentUseCaseImpl$invoke$2$screenContent$1 = new OrionGeniePlusV2GetCommonContentUseCaseImpl$invoke$2$screenContent$1(this, null);
            anonymousClass1.L$0 = oVar2;
            anonymousClass1.I$0 = 0;
            anonymousClass1.I$1 = 0;
            anonymousClass1.label = 1;
            Object objG = i.g(l0VarB, orionGeniePlusV2GetCommonContentUseCaseImpl$invoke$2$screenContent$1, anonymousClass1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objG;
            orionCommonScreenContentV2 = (OrionCommonScreenContentV2) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) obj);
            orionCommonScreenContentMapper = new OrionCommonScreenContentMapper();
            if (orionCommonScreenContentV2 != null) {
                return new Result.Success(orionCommonScreenContentMapper.invoke(orionCommonScreenContentV2));
            }
            throw new IllegalArgumentException("Required value was null.");
        } catch (Exception e3) {
            e = e3;
            oVar = oVar2;
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
