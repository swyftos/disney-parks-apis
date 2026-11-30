package yx;

import androidx.lifecycle.u;
import com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationFragment;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lyx/d;", "", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/appcompat/app/d;Landroidx/lifecycle/u;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "b", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lhy/a;", "c", "()Lhy/a;", "", "a", "()Ljava/lang/String;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final u lifecycle;

    public d(@NotNull androidx.appcompat.app.d dVar, @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.activity = dVar;
        this.lifecycle = uVar;
    }

    @MACallingClass
    @NotNull
    public final String a() {
        String simpleName = HawkeyeLinkingConfirmationFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MABannerFactory b() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @NotNull
    public final hy.a c() {
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = daggerOptionalFoundationStackActivity instanceof DaggerOptionalFoundationStackActivity ? daggerOptionalFoundationStackActivity : null;
        if (daggerOptionalFoundationStackActivity2 != null) {
            return new hy.b(daggerOptionalFoundationStackActivity2);
        }
        com.disney.wdpro.support.activities.f fVar = this.activity;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new hy.d(fVar);
    }
}
