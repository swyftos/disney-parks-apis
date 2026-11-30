package ew;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lew/q;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Lhw/a;", "launcherForResult", "<init>", "(Landroidx/fragment/app/Fragment;Lhw/a;)V", "Ltq/b;", "Llr/b;", "screenContent", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;", "e", "(Ltq/b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lhw/b;", "f", "(Lcom/disney/wdpro/aligator/c;)Lhw/b;", "Lcom/disney/wdpro/hawkeye/ui/common/d;", "g", "()Lcom/disney/wdpro/hawkeye/ui/common/d;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "d", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lsu/a;", "reporterImpl", "Lsu/c;", "c", "(Lsu/a;)Lsu/c;", "", "b", "()Ljava/lang/String;", "Landroidx/fragment/app/Fragment;", "Lhw/a;", "getLauncherForResult", "()Lhw/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    @NotNull
    private final hw.a launcherForResult;

    public q(@NotNull Fragment fragment, @NotNull hw.a aVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(aVar, "launcherForResult");
        this.fragment = fragment;
        this.launcherForResult = aVar;
    }

    @NotNull
    public final MABannerFactory a() {
        androidx.fragment.app.r rVarRequireActivity = this.fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        androidx.lifecycle.u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return new MADefaultBannerFactory(rVarRequireActivity, lifecycle);
    }

    @MACallingClass
    @NotNull
    public final String b() {
        String simpleName = HawkeyeMagicBandPlusFragmentCompose.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final su.c c(@NotNull su.a reporterImpl) {
        Intrinsics.checkNotNullParameter(reporterImpl, "reporterImpl");
        return reporterImpl;
    }

    @NotNull
    public final MAHeaderHelper d() {
        androidx.appcompat.app.d dVarRequireActivity = this.fragment.requireActivity();
        Intrinsics.checkNotNull(dVarRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        return new MASnowballHeaderHelper(dVarRequireActivity);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e e(@NotNull tq.b<lr.b> screenContent) {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        return new com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e(screenContent);
    }

    @NotNull
    public final hw.b f(@NotNull com.disney.wdpro.aligator.c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return new com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation.a(navigator, this.launcherForResult);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.common.d g() {
        return new com.disney.wdpro.hawkeye.ui.common.d(2000L);
    }
}
