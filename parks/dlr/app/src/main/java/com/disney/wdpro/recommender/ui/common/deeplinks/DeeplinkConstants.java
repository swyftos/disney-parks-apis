package com.disney.wdpro.recommender.ui.common.deeplinks;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/deeplinks/DeeplinkConstants;", "", "<init>", "()V", "Placeholders", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DeeplinkConstants {
    public static final int $stable = 0;

    @NotNull
    public static final DeeplinkConstants INSTANCE = new DeeplinkConstants();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/deeplinks/DeeplinkConstants$Placeholders;", "", "<init>", "()V", "PARK_ID", "", "ONBOARDED_GUESTS", "COMPLETION_DEEPLINK", "SHOW_CLOSE_ICON", "SELECTION_DATE", "DISPLAY_DATE", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Placeholders {
        public static final int $stable = 0;

        @NotNull
        public static final String COMPLETION_DEEPLINK = "[completionDeepLink]";

        @NotNull
        public static final String DISPLAY_DATE = "%5BdisplayDate%5D";

        @NotNull
        public static final Placeholders INSTANCE = new Placeholders();

        @NotNull
        public static final String ONBOARDED_GUESTS = "[guests]";

        @NotNull
        public static final String PARK_ID = "[parkId]";

        @NotNull
        public static final String SELECTION_DATE = "[selectionDate]";

        @NotNull
        public static final String SHOW_CLOSE_ICON = "[showClose]";

        private Placeholders() {
        }
    }

    private DeeplinkConstants() {
    }
}
