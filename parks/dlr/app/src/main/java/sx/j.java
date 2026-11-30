package sx;

import androidx.lifecycle.u;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%¨\u0006'"}, d2 = {"Lsx/j;", "", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/appcompat/app/d;Landroidx/lifecycle/u;)V", "Lcs/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "e", "()Lcs/a;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "c", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lay/b;", "g", "()Lay/b;", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "f", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "b", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/e;", "dlrAssignAdmissionAdapterViewTypeFactory", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/g;", "h", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/e;)Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/g;", "", "a", "()Ljava/lang/String;", "Lhy/a;", "d", "()Lhy/a;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {
    private static final long TTL_ASSIGNABLE_GUESTS_CACHE = 60;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final u lifecycle;
    public static final int $stable = 8;

    public j(@NotNull androidx.appcompat.app.d dVar, @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.activity = dVar;
        this.lifecycle = uVar;
    }

    @MACallingClass
    @NotNull
    public final String a() {
        String simpleName = com.disney.wdpro.hawkeye.ui.link.assignAdmission.c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MABannerFactory b() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final hy.a d() {
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = daggerOptionalFoundationStackActivity instanceof DaggerOptionalFoundationStackActivity ? daggerOptionalFoundationStackActivity : null;
        if (daggerOptionalFoundationStackActivity2 != null) {
            return new hy.b(daggerOptionalFoundationStackActivity2);
        }
        com.disney.wdpro.support.activities.f fVar = this.activity;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new hy.d(fVar);
    }

    @NotNull
    public final cs.a<HawkeyeAssignableGuestsInfo> e() {
        return new cs.b(TTL_ASSIGNABLE_GUESTS_CACHE);
    }

    @NotNull
    public final MAHeaderHelper f() {
        return new MASnowballHeaderHelper(this.activity);
    }

    @NotNull
    public final ay.b g() {
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = daggerOptionalFoundationStackActivity instanceof DaggerOptionalFoundationStackActivity ? daggerOptionalFoundationStackActivity : null;
        if (daggerOptionalFoundationStackActivity2 != null) {
            return new ay.d(daggerOptionalFoundationStackActivity2);
        }
        com.disney.wdpro.support.activities.f fVar = this.activity;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new ay.c(fVar);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g h(@NotNull com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.e dlrAssignAdmissionAdapterViewTypeFactory) {
        Intrinsics.checkNotNullParameter(dlrAssignAdmissionAdapterViewTypeFactory, "dlrAssignAdmissionAdapterViewTypeFactory");
        return dlrAssignAdmissionAdapterViewTypeFactory;
    }
}
