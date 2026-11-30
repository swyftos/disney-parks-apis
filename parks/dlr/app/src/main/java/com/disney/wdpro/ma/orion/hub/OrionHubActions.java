package com.disney.wdpro.ma.orion.hub;

import java.time.LocalDate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000e\u001a\u00020\u0007H&J\b\u0010\u000f\u001a\u00020\u0010H&J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "", "setTabSelected", "", "tabType", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "isAnimated", "", "getToolbarState", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "setToolbarExpanded", "expanded", "getDisplayDate", "Ljava/time/LocalDate;", "shouldRefreshPlans", "shouldEnableLLToggle", "Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", "switchTab", "parkId", "", "orion-hub_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionHubActions {
    @Nullable
    LocalDate getDisplayDate();

    @NotNull
    OrionHubViewModel.OrionHubToolbarState getToolbarState();

    void setTabSelected(@NotNull OrionHubTabType tabType, boolean isAnimated);

    void setToolbarExpanded(boolean expanded);

    @NotNull
    ShouldEnableLLTogglePreset shouldEnableLLToggle();

    boolean shouldRefreshPlans();

    void switchTab(@NotNull OrionHubTabType tabType, @Nullable String parkId);
}
