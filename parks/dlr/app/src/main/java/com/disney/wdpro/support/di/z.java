package com.disney.wdpro.support.di;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.support.bottombar.i0;
import com.google.common.collect.v0;
import java.util.List;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u000eJE\u0010!\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/di/z;", "", "<init>", "()V", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Landroidx/lifecycle/r1;", "b", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "d", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)Landroidx/lifecycle/r1;", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)Landroidx/lifecycle/r1;", "c", "f", "g", "", "Lcom/disney/wdpro/support/bottombar/k;", "items", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/support/bottombar/i0;", "strategy", "Lcom/disney/wdpro/support/bottombar/x;", "configSource", "a", "(Ljava/util/List;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/support/bottombar/i0;Lcom/disney/wdpro/support/bottombar/x;)Landroidx/lifecycle/r1;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z {
    public static final int $stable = 0;

    @Named("view_models")
    @NotNull
    public final r1 a(@NotNull List<com.disney.wdpro.support.bottombar.k> items, @NotNull com.disney.wdpro.analytics.k analyticsHelper, @NotNull com.disney.wdpro.support.badging.u badgeCounterViewModel, @NotNull com.disney.wdpro.commons.n parkAppConfiguration, @NotNull i0 strategy, @NotNull com.disney.wdpro.support.bottombar.x configSource) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(configSource, "configSource");
        v0 v0VarR = v0.r(items);
        Intrinsics.checkNotNullExpressionValue(v0VarR, "copyOf(...)");
        return new com.disney.wdpro.support.bottombar.a(v0VarR, analyticsHelper, badgeCounterViewModel, parkAppConfiguration, strategy.getType(), configSource);
    }

    @Named("view_models")
    @NotNull
    public final r1 b(@NotNull PermissionsRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new com.disney.wdpro.support.ftue.g(repository);
    }

    @Named("view_models")
    @NotNull
    public final r1 c(@NotNull PermissionsRepository repository, @NotNull com.disney.wdpro.support.ftue.e ftueActionHelper, @NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new u70.i(repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    @NotNull
    public final r1 d(@NotNull PermissionsRepository repository, @NotNull com.disney.wdpro.support.ftue.e ftueActionHelper, @NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new com.disney.wdpro.support.ftue.full_stack.multi.i(repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    @NotNull
    public final r1 e(@NotNull Context context, @NotNull PermissionsRepository repository, @NotNull com.disney.wdpro.support.ftue.e ftueActionHelper, @NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new t70.h(context, repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    @NotNull
    public final r1 f(@NotNull PermissionsRepository repository, @NotNull com.disney.wdpro.support.ftue.e ftueActionHelper, @NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new v70.h(repository, ftueActionHelper, analyticsHelper);
    }

    @Named("view_models")
    @NotNull
    public final r1 g(@NotNull PermissionsRepository repository, @NotNull com.disney.wdpro.support.ftue.e ftueActionHelper, @NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new w70.g(repository, ftueActionHelper, analyticsHelper);
    }
}
