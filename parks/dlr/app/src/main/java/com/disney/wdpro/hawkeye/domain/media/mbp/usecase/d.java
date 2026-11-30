package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jp\u0010\f\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\u0007j\b\u0012\u0004\u0012\u00020\n`\u000b0\b0\u0007j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\u0007j\b\u0012\u0004\u0012\u00020\n`\u000b0\b`\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H¦B¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/c;", "input", StringUtils.EMPTY, "forceUpdate", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface d {
    static /* synthetic */ Object b(d dVar, List list, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return dVar.a(list, z, continuation);
    }

    @Nullable
    Object a(@NotNull List<HawkeyeGetMagicBandPlusDetailsRequest> list, boolean z, @NotNull Continuation<? super Result<? extends Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>>>> continuation);
}
