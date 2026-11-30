package com.disney.wdpro.hawkeye.domain.mbp.update;

import com.disney.wdpro.hawkeye.domain.mbp.update.repository.HawkeyeMbpFirmwareQuery;
import com.disney.wdpro.hawkeye.domain.mbp.update.repository.c;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;", "firmwareRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;)V", StringUtils.EMPTY, "version", "downloadUrl", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final c firmwareRepository;

    public a(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "firmwareRepository");
        this.firmwareRepository = cVar;
    }

    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<byte[]>> continuation) {
        return this.firmwareRepository.a(new HawkeyeMbpFirmwareQuery(str, str2), continuation);
    }
}
