package com.disney.wdpro.park.viewmodels;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/viewmodels/e;", "Landroidx/lifecycle/r1;", "Lz70/b;", "mapFeatureToggle", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/park/domain/interactors/b;", "enableMapPrivacyPermissionInteractor", "<init>", "(Lz70/b;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/park/domain/interactors/b;)V", "", "t", "()Z", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel$MapsToggleScreen;", "s", "()Lcom/disney/wdpro/facility/model/FinderConfigurationModel$MapsToggleScreen;", "isChecked", "", "r", "(Z)V", "Landroid/content/Context;", "context", "u", "(Landroid/content/Context;)V", "Lz70/b;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/park/domain/interactors/b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.domain.interactors.b enableMapPrivacyPermissionInteractor;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final z70.b mapFeatureToggle;

    public e(@NotNull z70.b bVar, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.park.domain.interactors.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(bVar2, "enableMapPrivacyPermissionInteractor");
        this.mapFeatureToggle = bVar;
        this.liveConfigurations = liveConfigurations;
        this.enableMapPrivacyPermissionInteractor = bVar2;
    }

    public final void r(boolean isChecked) {
        this.enableMapPrivacyPermissionInteractor.a(isChecked);
    }

    @Nullable
    public final FinderConfigurationModel.MapsToggleScreen s() {
        FinderConfigurationModel.FinderConfig config;
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        if (finderConfiguration == null || (config = finderConfiguration.getConfig()) == null) {
            return null;
        }
        return config.getMapsToggleScreen();
    }

    public final boolean t() {
        return this.mapFeatureToggle.a();
    }

    public final void u(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (x.i(context, "MAP_PERMISSION_LAST_SHOWN_AT", -1L) == -1) {
            x.p(context, "MAP_PERMISSION_LAST_SHOWN_AT", com.disney.wdpro.commons.x.v().getTime());
        }
    }
}
