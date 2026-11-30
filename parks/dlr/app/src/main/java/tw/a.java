package tw;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J_\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001a\u0010\u0019J)\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, d2 = {"Ltw/a;", "", "Lvw/b;", "simpleMediaType", "<init>", "(Lvw/b;)V", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lyr/l;", "dynamicData", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/r;", "Lwr/b;", "magicBandContentModelMapper", "Lyr/g;", "admissionCardContentModelMapper", "Lyr/u;", "mepContentModelMapper", "Ltq/b;", "b", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Ltq/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "a", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "c", "d", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lvw/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    private final vw.b simpleMediaType;

    /* JADX INFO: renamed from: tw.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0149a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[vw.b.values().length];
            try {
                iArr[vw.b.MAGIC_BAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vw.b.ADMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vw.b.MAIN_ENTRANCE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public a(@NotNull vw.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "simpleMediaType");
        this.simpleMediaType = bVar;
    }

    @NotNull
    public final ModelMapper<yr.g, wr.b> a(@NotNull MAAssetCache<yr.l> assetCache, @NotNull yq.c externalDeeplinkCache) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(externalDeeplinkCache, "externalDeeplinkCache");
        return new jr.a(assetCache, externalDeeplinkCache);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final tq.b<wr.b> b(@NotNull MagicAccessDynamicData<yr.l> dynamicData, @NotNull ModelMapper<yr.r, wr.b> magicBandContentModelMapper, @NotNull ModelMapper<yr.g, wr.b> admissionCardContentModelMapper, @NotNull ModelMapper<yr.u, wr.b> mepContentModelMapper) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(magicBandContentModelMapper, "magicBandContentModelMapper");
        Intrinsics.checkNotNullParameter(admissionCardContentModelMapper, "admissionCardContentModelMapper");
        Intrinsics.checkNotNullParameter(mepContentModelMapper, "mepContentModelMapper");
        int i = C0149a.$EnumSwitchMapping$0[this.simpleMediaType.ordinal()];
        if (i == 1) {
            return new qr.b(dynamicData, magicBandContentModelMapper);
        }
        if (i == 2) {
            return new jr.b(dynamicData, admissionCardContentModelMapper);
        }
        if (i == 3) {
            return new sr.b(dynamicData, mepContentModelMapper);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final ModelMapper<yr.r, wr.b> c(@NotNull MAAssetCache<yr.l> assetCache, @NotNull yq.c externalDeeplinkCache) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(externalDeeplinkCache, "externalDeeplinkCache");
        return new qr.a(assetCache, externalDeeplinkCache);
    }

    @NotNull
    public final ModelMapper<yr.u, wr.b> d(@NotNull MAAssetCache<yr.l> assetCache) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        return new sr.a(assetCache);
    }
}
