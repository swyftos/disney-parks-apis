package com.disney.wdpro.my_plans_ui.ui.activity.plugin;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/ItineraryPluginListener;", "", "clearCache", "", "enableSpinner", "disableSpinner", "unlockDoor", "deepLink", "", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ItineraryPluginListener {
    void clearCache();

    void disableSpinner();

    void enableSpinner();

    void unlockDoor(@NotNull String deepLink);
}
