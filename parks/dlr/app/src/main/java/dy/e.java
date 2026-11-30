package dy;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ldy/e;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "dynamicData", "Ltq/b;", "Lgr/a;", "a", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)Ltq/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 0;

    @NotNull
    public final tq.b<gr.a> a(@NotNull MAAssetCache<yr.l> assetCache, @NotNull MagicAccessDynamicData<yr.l> dynamicData) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return new gr.c(dynamicData, new gr.b(assetCache));
    }
}
