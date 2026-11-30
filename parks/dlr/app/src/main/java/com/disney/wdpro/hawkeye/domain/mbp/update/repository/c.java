package com.disney.wdpro.hawkeye.domain.mbp.update.repository;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/b;", "query", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {
    @Nullable
    Object a(@NotNull HawkeyeMbpFirmwareQuery hawkeyeMbpFirmwareQuery, @NotNull Continuation<? super Result<byte[]>> continuation);
}
