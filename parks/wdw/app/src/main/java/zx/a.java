package zx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lzx/a;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lms/l;", "assetCache", "Lmr/c;", "externalDeeplinkCache", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lms/m;", "Lqr/a;", "a", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lmr/c;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "mapper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "dynamicData", "Lhr/b;", "b", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)Lhr/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public final ModelMapper<ms.m, qr.a> a(@NotNull MAAssetCache<ms.l> assetCache, @NotNull mr.c externalDeeplinkCache) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(externalDeeplinkCache, "externalDeeplinkCache");
        return new pr.a(assetCache, externalDeeplinkCache);
    }

    @NotNull
    public final hr.b<qr.a> b(@NotNull ModelMapper<ms.m, qr.a> mapper, @NotNull MagicAccessDynamicData<ms.l> dynamicData) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return new or.a(dynamicData, mapper);
    }
}
