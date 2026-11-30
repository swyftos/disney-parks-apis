package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nu.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\r0\tj\b\u0012\u0004\u0012\u00020\r`\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/e;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;", "Lku/a;", "apiClient", "<init>", "(Lku/a;)V", "", "guestId", "externalNumber", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsu/f;", "b", "Lku/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements d {

    @NotNull
    private final ku.a apiClient;

    @Inject
    public e(@NotNull ku.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        this.apiClient = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.domain.guest_products.repository.d
    @Nullable
    public Object a(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<String>> continuation) throws NoWhenBranchMatchedException {
        try {
            Result.Success result = ResultKt.toResult(this.apiClient.c().b(new n(new n.a(str), new ru.c(str2))));
            if (result instanceof Result.Success) {
                return new Result.Success(((su.n) result.getData()).a());
            }
            if (result instanceof Result.Failure) {
                return result;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.domain.guest_products.repository.d
    @Nullable
    public Object b(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<su.f>> continuation) throws NoWhenBranchMatchedException {
        try {
            Result.Success result = ResultKt.toResult(this.apiClient.c().a(new nu.d(new nu.d.a(str, str2))));
            if (result instanceof Result.Success) {
                return new Result.Success(result.getData());
            }
            if (result instanceof Result.Failure) {
                return result;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
