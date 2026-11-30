package com.disney.wdpro.opp.dine.settings;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/settings/MobileOrderSettings;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hybridMenuMinAppVersionOverride", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getHybridMenuMinAppVersionOverride", "()Ljava/lang/String;", "setHybridMenuMinAppVersionOverride", "(Ljava/lang/String;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderSettings {
    @Nullable
    String getHybridMenuMinAppVersionOverride();

    void setHybridMenuMinAppVersionOverride(@Nullable String str);
}
