package xv;

import androidx.lifecycle.u;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0013\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"¨\u0006#"}, d2 = {"Lxv/g;", "", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "Lzv/b;", "launcherForResult", "<init>", "(Landroidx/appcompat/app/d;Landroidx/lifecycle/u;Lzv/b;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "e", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lms/l;", "assetCache", "Lyv/f;", "impl", "Lyv/a;", "d", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyv/f;)Lyv/a;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "c", "(Lcom/disney/wdpro/aligator/c;)Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "", "b", "()Ljava/lang/String;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "Lzv/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final zv.b launcherForResult;

    @NotNull
    private final u lifecycle;

    public g(@NotNull androidx.appcompat.app.d dVar, @NotNull u uVar, @NotNull zv.b bVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        Intrinsics.checkNotNullParameter(bVar, "launcherForResult");
        this.activity = dVar;
        this.lifecycle = uVar;
        this.launcherForResult = bVar;
    }

    @NotNull
    public final MABannerFactory a() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @MACallingClass
    @NotNull
    public final String b() {
        return com.disney.wdpro.hawkeye.ui.hub.magicbands.h.class.getSimpleName();
    }

    @NotNull
    public final HawkeyeScreenNavigator c(@NotNull com.disney.wdpro.aligator.c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return new zv.a(navigator, this.launcherForResult);
    }

    @NotNull
    public final yv.a d(@NotNull MAAssetCache<ms.l> assetCache, @NotNull yv.f impl) {
        Intrinsics.checkNotNullParameter(assetCache, "assetCache");
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new yv.f(assetCache);
    }

    @NotNull
    public final MAHeaderHelper e() {
        return new MASnowballHeaderHelper(this.activity);
    }
}
