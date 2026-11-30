package com.disney.wdpro.fnb.commons.analytics.mobileorder.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/f;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", StringUtils.EMPTY, "getScreenName", "()Ljava/lang/String;", "getSourceCtaName", StringUtils.EMPTY, StringUtils.EMPTY, "getContextMap", "()Ljava/util/Map;", "Companion", "a", "addItem", "createOder", "orderFood", "purchase", "reviewOrder", "selectArrivalWindow", "selectRestaurant", "viewOrder", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum f {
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
    public static EnumEntries<f> getEntries() {
        return $ENTRIES;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    private final String getScreenName() {
        String screenName;
        switch (name()) {
            case "viewOrder":
                screenName = e.CART.getScreenName();
                break;
            case "selectRestaurant":
                screenName = e.RESTAURANT_DETAILS.getScreenName();
                break;
            case "addItem":
                screenName = e.MENU.getScreenName();
                break;
            case "orderFood":
                screenName = e.RESTAURANT_LIST.getScreenName();
                break;
            case "selectArrivalWindow":
                screenName = e.MENU.getScreenName();
                break;
            case "reviewOrder":
                screenName = e.CONFIRMATION.getScreenName();
                break;
            case "createOder":
                screenName = e.RESTAURANT_LIST.getScreenName();
                break;
            case "purchase":
                screenName = e.ORDER_DETAILS.getScreenName();
                break;
            default:
                screenName = StringUtils.EMPTY;
                break;
        }
        return "dineopp-" + screenName;
    }

    private final String getSourceCtaName() {
        return "dineopp-" + name();
    }

    @NotNull
    public final Map<String, Object> getContextMap() {
        return MapsKt.hashMapOf(new Pair[]{TuplesKt.to(FEATURE, FEATURE_NAME), TuplesKt.to(SOURCE_NAME, getSourceCtaName()), TuplesKt.to(TARGET_SCREEN_NAME, getScreenName())});
    }
}
