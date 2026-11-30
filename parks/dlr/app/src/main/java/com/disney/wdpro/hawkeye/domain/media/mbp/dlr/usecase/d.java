package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/d;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/c;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/b;", "mbpDetailsRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/b;)V", StringUtils.EMPTY, "vid", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/b;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b mbpDetailsRepository;

    @Inject
    public d(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpDetailsRepository");
        this.mbpDetailsRepository = bVar;
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<HawkeyeMagicBandPlusDetails>> continuation) {
        return this.mbpDetailsRepository.get(str, continuation);
    }
}
