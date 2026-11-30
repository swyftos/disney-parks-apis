package hv;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u;
import com.disney.wdpro.hawkeye.domain.guest.repository.j;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.l;
import yr.m;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0#2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170!H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+¨\u0006,"}, d2 = {"Lhv/b;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroidx/appcompat/app/d;Landroidx/lifecycle/u;)V", "b", "()Landroidx/fragment/app/FragmentManager;", "Lox/a;", "partyScreenNavigation", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "e", "(Lox/a;)Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/j;", "guestHubRepo", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;", "f", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/j;)Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/m;", "Lcr/a;", "c", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "mapper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "dynamicData", "Ltq/b;", "d", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)Ltq/b;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Landroidx/fragment/app/FragmentManager;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final FragmentManager fragmentManager;

    @NotNull
    private final u lifecycle;

    public b(@NotNull FragmentManager fragmentManager, @NotNull androidx.appcompat.app.d dVar, @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.fragmentManager = fragmentManager;
        this.activity = dVar;
        this.lifecycle = uVar;
    }

    @NotNull
    public final MABannerFactory a() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    @NotNull
    public final ModelMapper<m, cr.a> c(@NotNull MAAssetCache<l> assetCache, @NotNull yq.c externalDeeplinkCache) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(externalDeeplinkCache, "externalDeeplinkCache");
        return new br.a(assetCache, externalDeeplinkCache);
    }

    @NotNull
    public final tq.b<cr.a> d(@NotNull ModelMapper<m, cr.a> mapper, @NotNull MagicAccessDynamicData<l> dynamicData) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return new ar.a(dynamicData, mapper);
    }

    @NotNull
    public final HawkeyeScreenNavigator e(@NotNull ox.a partyScreenNavigation) {
        Intrinsics.checkNotNullParameter(partyScreenNavigation, "partyScreenNavigation");
        return partyScreenNavigation;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.repository.g f(@NotNull j guestHubRepo) {
        Intrinsics.checkNotNullParameter(guestHubRepo, "guestHubRepo");
        return guestHubRepo;
    }
}
