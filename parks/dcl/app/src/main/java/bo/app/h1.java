package bo.app;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.braze.models.IPutIntoJson;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jivesoftware.smackx.si.packet.StreamInitiation;

/* JADX INFO: loaded from: classes2.dex */
public enum h1 implements IPutIntoJson {
    LOCATION_RECORDED("lr"),
    CUSTOM_EVENT(AnalyticsConstants.ANALYTICS_REQUEST_CHARSET_KEY),
    PURCHASE("p"),
    PUSH_STORY_PAGE_CLICK("cic"),
    PUSH_CLICKED("pc"),
    PUSH_ACTION_BUTTON_CLICKED(OTCCPAGeolocationConstants.CA),
    INTERNAL("i"),
    INTERNAL_ERROR("ie"),
    NEWS_FEED_CARD_IMPRESSION("ci"),
    NEWS_FEED_CARD_CLICK("cc"),
    GEOFENCE("g"),
    CONTENT_CARDS_CLICK("ccc"),
    CONTENT_CARDS_IMPRESSION("cci"),
    CONTENT_CARDS_CONTROL_IMPRESSION("ccic"),
    CONTENT_CARDS_DISMISS("ccd"),
    INCREMENT("inc"),
    ADD_TO_CUSTOM_ATTRIBUTE_ARRAY(ProductAction.ACTION_ADD),
    REMOVE_FROM_CUSTOM_ATTRIBUTE_ARRAY("rem"),
    SET_CUSTOM_ATTRIBUTE_ARRAY("set"),
    INAPP_MESSAGE_IMPRESSION(StreamInitiation.ELEMENT),
    INAPP_MESSAGE_CONTROL_IMPRESSION("iec"),
    INAPP_MESSAGE_CLICK("sc"),
    INAPP_MESSAGE_BUTTON_CLICK("sbc"),
    USER_ALIAS("uae"),
    SESSION_START("ss"),
    SESSION_END("se"),
    TEST_TYPE("tt"),
    LOCATION_CUSTOM_ATTRIBUTE_ADD("lcaa"),
    LOCATION_CUSTOM_ATTRIBUTE_REMOVE("lcar"),
    NESTED_CUSTOM_ATTRIBUTE_MERGE("ncam"),
    SUBSCRIPTION_GROUP_UPDATE("sgu"),
    FEATURE_FLAG_IMPRESSION_EVENT("ffi"),
    PUSH_DELIVERY_EVENT("pde"),
    UNKNOWN("");

    public static final a c = new a(null);
    private static final Map d;
    private final String b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h1 a(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Object obj = h1.d.get(value);
            if (obj == null) {
                obj = h1.UNKNOWN;
            }
            return (h1) obj;
        }

        private a() {
        }
    }

    static {
        h1[] h1VarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(h1VarArrValues.length), 16));
        for (h1 h1Var : h1VarArrValues) {
            linkedHashMap.put(h1Var.b, h1Var);
        }
        d = linkedHashMap;
    }

    h1(String str) {
        this.b = str;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public String getJsonKey() {
        return this.b;
    }
}
