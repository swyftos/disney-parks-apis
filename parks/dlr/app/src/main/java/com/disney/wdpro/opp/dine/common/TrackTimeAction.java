package com.disney.wdpro.opp.dine.common;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\rH\u0007J\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u0010j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/TrackTimeAction;", OppStringUtils.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "addItem", "createOder", "orderFood", "purchase", "reviewOrder", "selectArrivalWindow", "selectRestaurant", "viewOrder", "getScreenName", OppStringUtils.EMPTY_STRING, "getSourceCtaName", "getContextMap", OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TrackTimeAction {
    addItem,
    createOder,
    orderFood,
    purchase,
    reviewOrder,
    selectArrivalWindow,
    selectRestaurant,
    viewOrder;


    @NotNull
    public static final String CTA_RESPONSIVENESS_EVENT_NAME = "LoadTimeTracking";

    @NotNull
    public static final String FEATURE = "feature";

    @NotNull
    public static final String FEATURE_NAME = "dineopp";

    @NotNull
    public static final String SOURCE_NAME = "sourceCTAName";

    @NotNull
    public static final String TARGET_SCREEN_NAME = "targetScreenName";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<TrackTimeAction> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final Map<String, Object> getContextMap() {
        return MapsKt.hashMapOf(new Pair[]{TuplesKt.to(FEATURE, FEATURE_NAME), TuplesKt.to(SOURCE_NAME, getSourceCtaName()), TuplesKt.to(TARGET_SCREEN_NAME, getScreenName())});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    @NotNull
    public final String getScreenName() {
        String screenName;
        switch (name()) {
            case "viewOrder":
                screenName = ScreenName.CART.getScreenName();
                break;
            case "selectRestaurant":
                screenName = ScreenName.RESTAURANT_DETAILS.getScreenName();
                break;
            case "addItem":
                screenName = ScreenName.MENU.getScreenName();
                break;
            case "orderFood":
                screenName = ScreenName.RESTAURANT_LIST.getScreenName();
                break;
            case "selectArrivalWindow":
                screenName = ScreenName.MENU.getScreenName();
                break;
            case "reviewOrder":
                screenName = ScreenName.CONFIRMATION.getScreenName();
                break;
            case "createOder":
                screenName = ScreenName.RESTAURANT_LIST.getScreenName();
                break;
            case "purchase":
                screenName = ScreenName.ORDER_DETAILS.getScreenName();
                break;
            default:
                screenName = OppStringUtils.EMPTY_STRING;
                break;
        }
        return "dineopp-" + screenName;
    }

    @NotNull
    public final String getSourceCtaName() {
        return "dineopp-" + name();
    }
}
