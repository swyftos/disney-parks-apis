package com.disney.wdpro.facilityui.maps.provider.google;

import com.disney.wdpro.commons.config.LiveConfigurations;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/w0;", "Lcom/disney/wdpro/facilityui/maps/provider/j;", "Lz70/b;", "mapFeatureToggle", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lz70/b;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "", "a", "()Z", "Lz70/b;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w0 implements com.disney.wdpro.facilityui.maps.provider.j {

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final z70.b mapFeatureToggle;

    public w0(@NotNull z70.b bVar, @NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.mapFeatureToggle = bVar;
        this.liveConfigurations = liveConfigurations;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.j
    public boolean a() {
        return this.mapFeatureToggle.a() || !this.liveConfigurations.isOneTrustEnabled();
    }
}
