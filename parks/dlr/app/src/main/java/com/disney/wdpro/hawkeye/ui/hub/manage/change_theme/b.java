package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import android.content.Intent;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "resultCode", "Landroid/content/Intent;", "intent", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/ChangeThemeResult;", "b", "(ILandroid/content/Intent;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/ChangeThemeResult;", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ChangeThemeResult b(int i, Intent intent) {
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData parcelableExtra;
        if (i == -1) {
            return (intent == null || (parcelableExtra = intent.getParcelableExtra(HawkeyeChangeThemeModalActivity.NEW_ASSET_DATA_ARG)) == null) ? ChangeThemeResult.ThemeChangeFailed.INSTANCE : new ChangeThemeResult.ThemeChanged(parcelableExtra);
        }
        if (i != 0 && i == 93476391) {
            return ChangeThemeResult.ThemeChangeFailed.INSTANCE;
        }
        return ChangeThemeResult.Cancelled.INSTANCE;
    }
}
