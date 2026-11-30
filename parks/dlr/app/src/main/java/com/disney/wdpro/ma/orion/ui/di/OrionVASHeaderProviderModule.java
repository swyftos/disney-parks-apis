package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.services.di.OrionServiceHeaderProvider;
import com.disney.wdpro.ma.orion.services.ea.di.OrionEaServiceHeaderProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionVASHeaderProviderModule;", "", "<init>", "()V", "provideEaServicesHeaderProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "serviceHeaderProvider", "provideEaServicesHeaderProvider$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionVASHeaderProviderModule {
    public static final int $stable = 0;

    @OrionEaServiceHeaderProvider
    @NotNull
    public final MAHeaderProvider provideEaServicesHeaderProvider$orion_ui_release(@OrionServiceHeaderProvider @NotNull MAHeaderProvider serviceHeaderProvider) {
        Intrinsics.checkNotNullParameter(serviceHeaderProvider, "serviceHeaderProvider");
        return serviceHeaderProvider;
    }
}
