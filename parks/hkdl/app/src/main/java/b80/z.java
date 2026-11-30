package b80;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.google.common.collect.j0;
import java.util.List;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.i0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u000eJE\u0010!\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lb80/z;", "", "<init>", "()V", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Landroidx/lifecycle/r1;", "b", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;)Landroidx/lifecycle/r1;", "Lg80/e;", "ftueActionHelper", "Lqm/j;", "analyticsHelper", "d", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lg80/e;Lqm/j;)Landroidx/lifecycle/r1;", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lg80/e;Lqm/j;)Landroidx/lifecycle/r1;", "c", "f", "g", "", "Ls70/k;", "items", "Lq70/t;", "badgeCounterViewModel", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Ls70/i0;", "strategy", "Ls70/x;", "configSource", "a", "(Ljava/util/List;Lqm/j;Lq70/t;Lcom/disney/wdpro/commons/n;Ls70/i0;Ls70/x;)Landroidx/lifecycle/r1;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z {
    @Named("view_models")
    public final r1 a(List<ln0.k> items, qm.j analyticsHelper, q70.t badgeCounterViewModel, com.disney.wdpro.commons.n parkAppConfiguration, i0 strategy, ln0.x configSource) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(configSource, "configSource");
        j0 j0VarQ = j0.q(items);
        Intrinsics.checkNotNullExpressionValue(j0VarQ, "copyOf(...)");
        return new ln0.a(j0VarQ, analyticsHelper, badgeCounterViewModel, parkAppConfiguration, strategy.getType(), configSource);
    }

    @Named("view_models")
    public final r1 b(PermissionsRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new g80.g(repository);
    }

    @Named("view_models")
    public final r1 c(PermissionsRepository repository, g80.e ftueActionHelper, qm.j analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new j80.i(repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    public final r1 d(PermissionsRepository repository, g80.e ftueActionHelper, qm.j analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new h80.i(repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    public final r1 e(Context context, PermissionsRepository repository, g80.e ftueActionHelper, qm.j analyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new i80.h(context, repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    public final r1 f(PermissionsRepository repository, g80.e ftueActionHelper, qm.j analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new l80.h(repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    public final r1 g(PermissionsRepository repository, g80.e ftueActionHelper, qm.j analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new m80.g(repository, ftueActionHelper, analyticsHelper);
    }
}
