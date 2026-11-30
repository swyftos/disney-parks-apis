package pv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00072\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00140\u00072\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u001a2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00140\u001a2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00140\u0007H\u0001¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lpv/e;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/a0;", "Lmr/b;", "b", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Las/a$a;", "Lnr/b;", "d", "(Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "rawThemeMapper", "Las/a;", "", "e", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "dynamicData", "modelMapper", "Ltq/b;", "a", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Ltq/b;", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 0;

    @NotNull
    public final tq.b<mr.b> a(@NotNull MagicAccessDynamicData<yr.l> dynamicData, @NotNull ModelMapper<yr.a0, mr.b> modelMapper) {
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "modelMapper");
        return new mr.c(dynamicData, modelMapper);
    }

    @NotNull
    public final ModelMapper<yr.a0, mr.b> b(@NotNull MAAssetCache<yr.l> assetCache) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        return new mr.a(assetCache);
    }

    @NotNull
    public final tq.b<List<nr.b>> c(@NotNull MagicAccessDynamicData<as.a> dynamicData, @NotNull ModelMapper<as.a, List<nr.b>> modelMapper) {
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "modelMapper");
        return new nr.e(dynamicData, modelMapper);
    }

    @NotNull
    public final ModelMapper<as.a.a, nr.b> d(@NotNull com.disney.wdpro.analytics.o crashHelper) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new nr.c(crashHelper);
    }

    @NotNull
    public final ModelMapper<as.a, List<nr.b>> e(@NotNull ModelMapper<as.a.a, nr.b> rawThemeMapper) {
        Intrinsics.checkNotNullParameter(rawThemeMapper, "rawThemeMapper");
        return new nr.d(rawThemeMapper);
    }
}
