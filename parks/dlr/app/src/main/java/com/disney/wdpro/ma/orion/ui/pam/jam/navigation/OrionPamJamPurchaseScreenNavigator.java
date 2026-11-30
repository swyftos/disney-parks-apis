package com.disney.wdpro.ma.orion.ui.pam.jam.navigation;

import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseScreenNavigator;", "", "navigateToPremierModifyFlow", "", "config", "Lcom/disney/wdpro/ma/orion/ui/pam/OrionFlutterActivityConfig;", "navigateToPamModifySinglePassFlow", "navigateToPamModifyBundleProductFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamJamPurchaseScreenNavigator {
    void navigateToPamModifyBundleProductFlow(@NotNull OrionFlutterActivityConfig config);

    void navigateToPamModifySinglePassFlow(@NotNull OrionFlutterActivityConfig config);

    void navigateToPremierModifyFlow(@NotNull OrionFlutterActivityConfig config);
}
