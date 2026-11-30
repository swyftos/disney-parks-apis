package com.disney.wdpro.magicble.settings;

import com.disney.wdpro.commons.settings.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "", "Lcom/disney/wdpro/commons/settings/f$b;", "getLocationRegionsFeatureState", "()Lcom/disney/wdpro/commons/settings/f$b;", "setLocationRegionsFeatureState", "(Lcom/disney/wdpro/commons/settings/f$b;)V", "locationRegionsFeatureState", "", "getLocationRegionParentId", "()Ljava/lang/String;", "setLocationRegionParentId", "(Ljava/lang/String;)V", "locationRegionParentId", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LocationRegionsSecretConfig {
    @NotNull
    String getLocationRegionParentId();

    @NotNull
    f.b getLocationRegionsFeatureState();

    void setLocationRegionParentId(@NotNull String str);

    void setLocationRegionsFeatureState(@NotNull f.b bVar);
}
