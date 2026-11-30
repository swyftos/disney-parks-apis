package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionDestinationModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "provideOrionDestination$orion_ui_release", "(Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "provideOrionDestination", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDestinationModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final OrionDestination provideOrionDestination$orion_ui_release(@NotNull com.disney.wdpro.commons.n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        String strH = parkAppConfiguration.h();
        if (Intrinsics.areEqual(strH, "WDW")) {
            return OrionDestination.WDW;
        }
        return Intrinsics.areEqual(strH, "DLR") ? OrionDestination.DLR : OrionDestination.UNKNOWN;
    }
}
