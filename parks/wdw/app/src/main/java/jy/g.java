package jy;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Ljy/g;", "", "<init>", "()V", "Lqs/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "c", "()Lqs/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lms/l;", "assetCache", "Ljr/a;", "iconMapper", "Lmr/c;", "deeplinkCache", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lms/j;", "Lsr/a;", "a", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Ljr/a;Lmr/c;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "mapper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "dynamicData", "Lhr/b;", "b", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)Lhr/b;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {
    public static final int $stable = 0;
    private static final long TTL_ASSIGNABLE_GUESTS_CACHE = 60;

    @NotNull
    public final ModelMapper<ms.j, sr.a> a(@NotNull MAAssetCache<ms.l> assetCache, @NotNull jr.a iconMapper, @NotNull mr.c deeplinkCache) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(iconMapper, "iconMapper");
        Intrinsics.checkNotNullParameter(deeplinkCache, "deeplinkCache");
        return new sr.b(iconMapper, deeplinkCache, assetCache);
    }

    @NotNull
    public final hr.b<sr.a> b(@NotNull ModelMapper<ms.j, sr.a> mapper, @NotNull MagicAccessDynamicData<ms.l> dynamicData) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return new sr.c(dynamicData, mapper);
    }

    @NotNull
    public final qs.a<HawkeyeAssignableGuestsInfo> c() {
        return new qs.b(TTL_ASSIGNABLE_GUESTS_CACHE);
    }
}
