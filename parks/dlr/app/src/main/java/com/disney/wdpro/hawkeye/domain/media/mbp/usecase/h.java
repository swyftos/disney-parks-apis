package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦B¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/h;", StringUtils.EMPTY, StringUtils.EMPTY, "publicId", "mapId", "Llt/a;", "mbpHub", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/String;Llt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {
    @Nullable
    Object a(@NotNull String str, @NotNull String str2, @NotNull lt.a aVar, @NotNull Continuation<? super Result<HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> continuation);
}
