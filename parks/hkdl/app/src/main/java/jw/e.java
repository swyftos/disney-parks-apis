package jw;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.badging.NotificationCenterDocumentsChangeListener;
import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CHARACTERS_APPEARANCES' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements ln0.i {
    private static final /* synthetic */ e[] $VALUES;
    public static final e ANALYTICS_WATCHER_SURVEY;
    public static final e CHARACTERS_APPEARANCES;
    public static final e CHARACTERS_APPEARANCES_V2;
    public static final e CONFIGURATIONS;
    public static final e CONTENT;
    public static final String DESTINATION = "hkdl";
    public static final e EXTENDED_CATEGORIES;
    public static final e FORECASTED_WAIT_TIME;
    public static final e GLOBAL_NAV;
    public static final e GLUETEXT;
    public static final e MAGIC_ACCESS;
    public static final e NOTIFICATION_CENTER;
    public static final e PERMISSIONS;
    private ep.i.a baseName;
    private final String completeName;
    private final boolean isMultiLanguage;
    private final String name;
    private final String simplifiedName;
    public static final e FACILITY_STATUS = new e("FACILITY_STATUS", 0, ep.i.a.FACILITY_STATUS, "facilitystatus", "1_0", false);
    public static final e ACTIONSHEET = new e("ACTIONSHEET", 1, ep.i.a.ACTIONSHEET, "actionsheet", "8_26", true);
    public static final e BLOCKOUT_DATES = new e("BLOCKOUT_DATES", 2, ep.i.a.BLOCKOUT_DATES, "blockouts", "2_0", true);
    public static final e TODAY = new e("TODAY", 3, ep.i.a.TODAY, "today", "1_0", false);
    public static final e CALENDAR = new e("CALENDAR", 4, ep.i.a.CALENDAR, "calendar", "1_0", false);
    public static final e FEATURED_HAPPENINGS = new e("FEATURED_HAPPENINGS", 5, ep.i.a.FEATURED_HAPPENINGS, "featured-happenings", "1_0", true);
    public static final e FACILITIES = new e("FACILITIES", 6, ep.i.a.FACILITIES, "facilities", "1_0", true);
    public static final e SEARCH_SUGGESTIONS = new e("SEARCH_SUGGESTIONS", 7, ep.i.a.SEARCH_SUGGESTIONS, "search_content-page", "1_0", true);
    public static final e CATEGORIES = new e("CATEGORIES", 8, ep.i.a.CATEGORIES, "categories", "2_0", true);
    public static final e CATEGORY_LIST = new e("CATEGORY_LIST", 9, ep.i.a.CATEGORY_LIST, "category-list", "1_0", true);
    public static final e CATEGORY_FILTERS = new e("CATEGORY_FILTERS", 10, ep.i.a.CATEGORY_FILTERS, "category-filters", "1_0", true);
    public static final e LINK_TO_ACCOUNT_CHANNEL = new e("LINK_TO_ACCOUNT_CHANNEL", 11, ep.i.a.LINK_TO_ACCOUNT_CHANNEL, "feature-link-account", "1_0", true);
    public static final e MOBILE_NETWORK = new e("MOBILE_NETWORK", 12, ep.i.a.MOBILE_NETWORK, "mobile-network", "1_0", true);
    public static final e FEATURE_MENU = new e("FEATURE_MENU", 13, ep.i.a.FEATURE_MENU, FeatureMenuFragment.FEATURE_MENU_ROUTE, "8_26", true);
    public static final e DASHBOARD = new e("DASHBOARD", 14, ep.i.a.DASHBOARD, "dashboard", "1_0", true);
    public static final e DASH_SECURE = new e("DASH_SECURE", 15, ep.i.a.DASH_SECURE, "exp", "1_0", true);
    public static final e DASH_SECURE_COMMON = new e("DASH_SECURE_COMMON", 16, ep.i.a.DASH_SECURE_COMMON, "expcommon", "1_0", false);
    public static final e USERDATA = new e("USERDATA", 17, ep.i.a.USERDATA, NotificationCenterDocumentsChangeListener.MESSAGE_STATE_CHANNEL_NAME, "1_0.en_intl", false);
    public static final e EXPERIENCE = new e("EXPERIENCE", 18, ep.i.a.EXPERIENCE, "experience", "8_26", true);
    public static final e HUB = new e("HUB", 19, ep.i.a.HUB, "hub", "1_0", true);
    public static final e CLOSED_RESTAURANTS = new e("CLOSED_RESTAURANTS", 20, ep.i.a.CLOSED_RESTAURANTS, "closedrestaurants", "1_0", false);

    private static /* synthetic */ e[] $values() {
        return new e[]{FACILITY_STATUS, ACTIONSHEET, BLOCKOUT_DATES, TODAY, CALENDAR, FEATURED_HAPPENINGS, FACILITIES, SEARCH_SUGGESTIONS, CATEGORIES, CATEGORY_LIST, CATEGORY_FILTERS, LINK_TO_ACCOUNT_CHANNEL, MOBILE_NETWORK, FEATURE_MENU, DASHBOARD, DASH_SECURE, DASH_SECURE_COMMON, USERDATA, EXPERIENCE, HUB, CLOSED_RESTAURANTS, CHARACTERS_APPEARANCES, CHARACTERS_APPEARANCES_V2, GLUETEXT, FORECASTED_WAIT_TIME, EXTENDED_CATEGORIES, ANALYTICS_WATCHER_SURVEY, PERMISSIONS, NOTIFICATION_CENTER, CONFIGURATIONS, CONTENT, GLOBAL_NAV, MAGIC_ACCESS};
    }

    static {
        ep.i.a aVar = ep.i.a.CHARACTERS_APPEARANCES;
        CHARACTERS_APPEARANCES = new e("CHARACTERS_APPEARANCES", 21, aVar, "characters", "1_0", false);
        CHARACTERS_APPEARANCES_V2 = new e("CHARACTERS_APPEARANCES_V2", 22, aVar, "characters", "2_0", true);
        GLUETEXT = new e("GLUETEXT", 23, ep.i.a.GLUETEXT, "gluetext", "1_0", true);
        FORECASTED_WAIT_TIME = new e("FORECASTED_WAIT_TIME", 24, ep.i.a.FORECASTED_WAIT_TIME, "forecastedwaittimes", "1_0", true);
        EXTENDED_CATEGORIES = new e("EXTENDED_CATEGORIES", 25, ep.i.a.EXTENDED_CATEGORIES, "extended-categories", "1_0", true);
        ANALYTICS_WATCHER_SURVEY = new e("ANALYTICS_WATCHER_SURVEY", 26, ep.i.a.ANALYTICS, "analytics", "1_0", true);
        PERMISSIONS = new e("PERMISSIONS", 27, ep.i.a.PERMISSIONS, "permissions", "2_0", true);
        NOTIFICATION_CENTER = new e("NOTIFICATION_CENTER", 28, ep.i.a.NOTIFICATION_CENTER, NotificationCenterDocumentsChangeListener.NOTIFICATION_CENTER_PUBLIC_CHANNEL_NAME, "1_0", true);
        CONFIGURATIONS = new e("CONFIGURATIONS", 29, ep.i.a.CONFIGURATIONS, "configurations", "1_0", false);
        CONTENT = new e("CONTENT", 30, ep.i.a.CONTENT, UXProxyConstants.FlowControl.CONTENT_KEY, "1_0", true);
        GLOBAL_NAV = new e("GLOBAL_NAV", 31, ep.i.a.GLOBAL_NAV, "global-nav", "1_0", true);
        MAGIC_ACCESS = new e("MAGIC_ACCESS", 32, ep.i.a.MAGIC_ACCESS, "mobile-magic-access", "1_0", true);
        $VALUES = $values();
    }

    private e(String str, int i, ep.i.a aVar, String str2, String str3, boolean z) {
        super(str, i);
        this.simplifiedName = str2;
        String str4 = String.format("%s.%s", "hkdl", str2);
        this.name = str4;
        this.completeName = String.format("%s.%s", str4, str3);
        this.isMultiLanguage = z;
        this.baseName = aVar;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    @Override // ln0.i
    public ep.i.a getBaseName() {
        return this.baseName;
    }

    @Override // ln0.i
    public String getCompleteName() {
        return this.completeName;
    }

    @Override // ln0.i
    public String getName() {
        return this.name;
    }

    @Override // ln0.i
    public String getSimplifiedName() {
        return this.simplifiedName;
    }

    @Override // ln0.i
    public /* bridge */ /* synthetic */ boolean isChannelNameEqualsTo(String str) {
        return super.isChannelNameEqualsTo(str);
    }

    @Override // ln0.i
    public boolean isMultiLanguage() {
        return this.isMultiLanguage;
    }
}
