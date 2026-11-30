package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/ActivityResultUtils;", "", "<init>", "()V", "internalAndroidRequestCodeToFragment", "", "activityRequestCode", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActivityResultUtils {

    @NotNull
    public static final ActivityResultUtils INSTANCE = new ActivityResultUtils();

    private ActivityResultUtils() {
    }

    public final int internalAndroidRequestCodeToFragment(int activityRequestCode) {
        return 65535 & activityRequestCode;
    }
}
