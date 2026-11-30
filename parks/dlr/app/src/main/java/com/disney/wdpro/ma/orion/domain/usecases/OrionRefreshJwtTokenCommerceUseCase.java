package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0096B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenCommerceUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;", "commerceRefreshJwt", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionCommerceRefreshJwt;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/usecases/OrionCommerceRefreshJwt;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionRefreshJwtTokenCommerceUseCase implements OrionRefreshJwtTokenUseCase {

    @NotNull
    private final OrionCommerceRefreshJwt commerceRefreshJwt;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenCommerceUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenCommerceUseCase", f = "OrionRefreshJwtTokenUseCase.kt", i = {}, l = {25}, m = "invoke", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionRefreshJwtTokenCommerceUseCase.this.invoke(this);
        }
    }

    public OrionRefreshJwtTokenCommerceUseCase(@NotNull OrionCommerceRefreshJwt orionCommerceRefreshJwt) {
        Intrinsics.checkNotNullParameter(orionCommerceRefreshJwt, "commerceRefreshJwt");
        this.commerceRefreshJwt = orionCommerceRefreshJwt;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase
    @Nullable
    public Object invoke(@NotNull Continuation<? super Result<String>> continuation) {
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        String str = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                OrionRefreshJwtTokenCommerceUseCase$invoke$jwt$1 orionRefreshJwtTokenCommerceUseCase$invoke$jwt$1 = new OrionRefreshJwtTokenCommerceUseCase$invoke$jwt$1(this, null);
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, orionRefreshJwtTokenCommerceUseCase$invoke$jwt$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            str = (String) objG;
        } catch (Exception unused) {
        }
        return str == null ? new Result.Failure(new IllegalStateException("Invalid JWT")) : new Result.Success(str);
    }
}
