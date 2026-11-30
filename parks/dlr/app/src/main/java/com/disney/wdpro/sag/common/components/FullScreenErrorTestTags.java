package com.disney.wdpro.sag.common.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/common/components/FullScreenErrorTestTags;", "", "<init>", "()V", "SCREEN", "", "TOOLBAR", "TOOLBAR_TITLE", "TOOLBAR_CLOSE_BUTTON", "ERROR_CONTENT", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FullScreenErrorTestTags {
    public static final int $stable = 0;

    @NotNull
    public static final String ERROR_CONTENT = "full_screen_error_content";

    @NotNull
    public static final FullScreenErrorTestTags INSTANCE = new FullScreenErrorTestTags();

    @NotNull
    public static final String SCREEN = "full_screen_error";

    @NotNull
    public static final String TOOLBAR = "full_screen_error_toolbar";

    @NotNull
    public static final String TOOLBAR_CLOSE_BUTTON = "full_screen_error_toolbar_close_button";

    @NotNull
    public static final String TOOLBAR_TITLE = "full_screen_error_toolbar_title";

    private FullScreenErrorTestTags() {
    }
}
