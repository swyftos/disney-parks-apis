package com.disney.wdpro.support.bottombar;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.park.data.repositories.a;
import com.disney.wdpro.park.fragments.j2;
import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.park.viewmodels.e;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z70.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/di/y0;", "", "<init>", "()V", "Lz70/b;", "mapFeatureToggle", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/park/domain/interactors/b;", "enableMapPrivacyPermissionInteractor", "Landroidx/lifecycle/r1;", "a", "(Lz70/b;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/park/domain/interactors/b;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/park/data/repositories/a;", "aboutRepository", "b", "(Lcom/disney/wdpro/park/data/repositories/a;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "c", "(Lcom/disney/wdpro/park/settings/u;)Landroidx/lifecycle/r1;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class y0 {
    public static final int $stable = 0;

    @Named("view_models")
    @NotNull
    public final r1 a(@NotNull b mapFeatureToggle, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.park.domain.interactors.b enableMapPrivacyPermissionInteractor) {
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(enableMapPrivacyPermissionInteractor, "enableMapPrivacyPermissionInteractor");
        return new e(mapFeatureToggle, liveConfigurations, enableMapPrivacyPermissionInteractor);
    }

    @Named("view_models")
    @NotNull
    public final r1 b(@NotNull a aboutRepository) {
        Intrinsics.checkNotNullParameter(aboutRepository, "aboutRepository");
        return new j2(aboutRepository);
    }

    @Named("view_models")
    @NotNull
    public final r1 c(@NotNull u parkLibSecretConfig) {
        Intrinsics.checkNotNullParameter(parkLibSecretConfig, "parkLibSecretConfig");
        return new com.disney.wdpro.park.viewmodels.a(parkLibSecretConfig);
    }
}
