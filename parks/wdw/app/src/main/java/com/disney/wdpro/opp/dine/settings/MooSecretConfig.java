package com.disney.wdpro.opp.dine.settings;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u0018\u0010\u000b\u001a\u00020\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/settings/MooSecretConfig;", "Lcom/disney/wdpro/opp/dine/settings/MobileOrderSettings;", "mooAutomaticEnvironmentSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMooAutomaticEnvironmentSelected", "()Z", "setMooAutomaticEnvironmentSelected", "(Z)V", "mooPreviewMenuEnabled", "getMooPreviewMenuEnabled", "setMooPreviewMenuEnabled", "mooArrivalWindowTimeRange", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMooArrivalWindowTimeRange", "()Ljava/lang/String;", "setMooArrivalWindowTimeRange", "(Ljava/lang/String;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MooSecretConfig extends MobileOrderSettings {
    @NotNull
    String getMooArrivalWindowTimeRange();

    boolean getMooAutomaticEnvironmentSelected();

    boolean getMooPreviewMenuEnabled();

    void setMooArrivalWindowTimeRange(@NotNull String str);

    void setMooAutomaticEnvironmentSelected(boolean z);

    void setMooPreviewMenuEnabled(boolean z);
}
