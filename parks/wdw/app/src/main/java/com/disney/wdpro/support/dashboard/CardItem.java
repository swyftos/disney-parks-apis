package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@JsonIgnoreProperties(ignoreUnknown = PtrBaseContainer.DEFAULT_KEEP_HEADER_WHEN_REFRESH)
@JsonTypeInfo(include = JsonTypeInfo.As.PROPERTY, property = "templateType", use = JsonTypeInfo.Id.NAME)
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 32\u00020\u0001:\u00040123B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u001e\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R$\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010+8VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/\u0082\u0001\u001e456789:;<=>?@ABCDEFGHIJKLMNOPQ¨\u0006R"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardItem;", "", "<init>", "()V", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "getDynamicModuleId", "()Ljava/lang/String;", "sourceGroupId", "getSourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "updatedAt", "", "getUpdatedAt", "()J", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "getAnalyticsListValue", "topGrout", "", "getTopGrout", "()Ljava/lang/Boolean;", "setTopGrout", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "bottomGrout", "getBottomGrout", "setBottomGrout", "analyticsSListValues", "", "getAnalyticsSListValues", "()Ljava/util/List;", "setAnalyticsSListValues", "(Ljava/util/List;)V", "Module", "Template", "Feature", "Companion", "Lcom/disney/wdpro/support/dashboard/AnimatedImageCardItem;", "Lcom/disney/wdpro/support/dashboard/BigTwoButtonCardItem;", "Lcom/disney/wdpro/support/dashboard/DashboardDasCardItem;", "Lcom/disney/wdpro/support/dashboard/DashboardMobileOrderCardItem;", "Lcom/disney/wdpro/support/dashboard/DoubleCardCardItem;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/HubDisclaimerCardItem;", "Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "Lcom/disney/wdpro/support/dashboard/HubFeaturedCardItem;", "Lcom/disney/wdpro/support/dashboard/HubMainCopyCardItem;", "Lcom/disney/wdpro/support/dashboard/HubMenuCardItem;", "Lcom/disney/wdpro/support/dashboard/HubSectionHeaderCardItem;", "Lcom/disney/wdpro/support/dashboard/HubTitleAndImageCardItem;", "Lcom/disney/wdpro/support/dashboard/ImageCardItem;", "Lcom/disney/wdpro/support/dashboard/Inline2ButtonCardItem;", "Lcom/disney/wdpro/support/dashboard/MapCardItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", "Lcom/disney/wdpro/support/dashboard/MultiSinglePassBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/MultilineTextCardItem;", "Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;", "Lcom/disney/wdpro/support/dashboard/OrderingItem;", "Lcom/disney/wdpro/support/dashboard/PassesContainerModuleItem;", "Lcom/disney/wdpro/support/dashboard/RecommenderOngoingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;", "Lcom/disney/wdpro/support/dashboard/TitleAndIconCardItem;", "Lcom/disney/wdpro/support/dashboard/TodaysInfoCardItem;", "Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonSubTypes({@JsonSubTypes.Type(name = "com.disney.dashboard.template.image", value = ImageCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.inline_2_button_dialog", value = Inline2ButtonCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.map", value = MapCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.showcase_large", value = ShowcaseBaseCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.countdown", value = ShowcaseBaseCountdownCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.showcase_small", value = ShowcaseSmallCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.dlr_park_reservation_showcase_small", value = DLRParkReservationShowcaseSmallCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.showcase_large_n", value = ShowcaseLargeNCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.todaysinfo", value = TodaysInfoCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.big_two_button", value = BigTwoButtonCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.photopass", value = PhotoPassCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.titleAndIcon", value = TitleAndIconCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.ordering", value = OrderingItem.class), @JsonSubTypes.Type(name = "com.disney.hub.template.multilineText", value = MultilineTextCardItem.class), @JsonSubTypes.Type(name = "com.disney.hub.template.description", value = HubMainCopyCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.multi_card", value = MultiCardItem.class), @JsonSubTypes.Type(name = "com.disney.template.multivideo", value = HubMultiCardItem.class), @JsonSubTypes.Type(name = "com.disney.template.carouselctas", value = CarouselCTAsCardItem.class), @JsonSubTypes.Type(name = "com.disney.template.orderstatus", value = DashboardMobileOrderCardItem.class), @JsonSubTypes.Type(name = "com.disney.template.das_card", value = DashboardDasCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.onboarding", value = OnboardingCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.double_card", value = DoubleCardCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.showcase_banner", value = ShowcaseBannerCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.home_screen_banner", value = HomeScreenBannerCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.multi_line_information_variant1", value = RecommenderUpcomingVirtualQueueCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.multi_line_information", value = RecommenderOngoingVirtualQueueCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.vertical_card_container", value = VerticalModuleDashboardCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.showcase_large_variant1", value = MultiSinglePassBannerCardItem.class), @JsonSubTypes.Type(name = "com.disney.dashboard.template.simpleContainer", value = PassesContainerModuleItem.class)})
@SourceDebugExtension({"SMAP\nmodels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 models.kt\ncom/disney/wdpro/support/dashboard/CardItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1928:1\n1#2:1929\n*E\n"})
public abstract class CardItem {

    @Nullable
    private List<String> analyticsSListValues;

    @Nullable
    private Boolean bottomGrout;

    @Nullable
    private Boolean topGrout;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static Map<String, Class<? extends CardItem>> values = new LinkedHashMap();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003RF\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00052\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardItem$Companion;", "", "<init>", "()V", "value", "", "", "Ljava/lang/Class;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "values", "getValues", "()Ljava/util/Map;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, Class<? extends CardItem>> getValues() {
            return CardItem.values;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "", "<init>", "(Ljava/lang/String;I)V", "DASHBOARD", "HUB", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Feature {
        DASHBOARD,
        HUB;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Feature> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "", "id", "", "analyticsName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAnalyticsName", "DISNEY_HEADER", "DLR_PARK_RESERVATION", "MAP", "COUNTDOWN", "HEALTH_CHECK", "LOGIN", "NEXT_PLAN", "WALK_UP", "MOBILE_ORDER", "RESORT_RESERVATION", "PHOTOPASS", "OFFER_LOB_1", "OFFER_LOB_2", "FEATURED_HAPPENINGS", "TODAYS_INFO", "PARK_ENTRY", "ORDERING", "MULTI_VIDEO", "VIRTUAL_QUEUE_ENTRY", "RECOMMENDER_VIRTUAL_QUEUE_MODULE", "HUB_IMAGE", "HUB_COPY", "HUB_MAP", "HUB_MENU", "HUB_DISCLAIMER", "ONBOARDING", "HUB_TITLE_AND_IMAGE", "HUB_FEATURED", "VERTICAL_MODULE", "PASSES_CONTAINER_MODULE", "HUB_FACILITY", "HUB_SECTION_HEADER", "HUB_MULTI_VIDEOS", "HUB_SHOWCASE", "HUB_CAROUSEL_ITEMS", "HUB_NAVIGATION_ITEMS", "DYNAMIC_ID", "MAGIC_BAND", "RECOMMENDER_OFFER", "MULTI_SINGLE_PASS_BANNER", "PREMIER_PASS_BANNER", "CAROUSEL_CTAS", "ORDER_STATUS", "DAS_BOOKING", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Module {
        DISNEY_HEADER("com.disney.dashboard.module.disney_header", "Header"),
        DLR_PARK_RESERVATION("com.disney.dashboard.module.parkreservation", "dlr park reservation"),
        MAP("com.disney.dashboard.module.map", "Map"),
        COUNTDOWN("com.disney.dashboard.module.countdown", "Countdown"),
        HEALTH_CHECK("com.disney.dashboard.module.healthcheck", "HealthCheck"),
        LOGIN("com.disney.dashboard.module.login", "SignIn"),
        NEXT_PLAN("com.disney.dashboard.module.next_plan", "NextPlan"),
        WALK_UP("com.disney.dashboard.module.cancelwalkup", "WalkUp"),
        MOBILE_ORDER("com.disney.dashboard.module.mobile_order", "MobileOrder"),
        RESORT_RESERVATION("com.disney.dashboard.module.resort_reservation", "ResortReservation"),
        PHOTOPASS("com.disney.dashboard.module.photopass", "PhotoPass"),
        OFFER_LOB_1("com.disney.dashboard.module.offer_lob_1", "LOB1"),
        OFFER_LOB_2("com.disney.dashboard.module.offer_lob_2", "LOB2"),
        FEATURED_HAPPENINGS("com.disney.dashboard.module.featured_happenings", "FeatureHappenings"),
        TODAYS_INFO("com.disney.dashboard.module.todayInfo", "TodayInfo"),
        PARK_ENTRY("com.disney.dashboard.module.park_entry", "TicketsAndApCalendar"),
        ORDERING("com.disney.dashboard.module.ordering", "Ordering"),
        MULTI_VIDEO("com.disney.dashboard.module.multi_video", "MultiVideo"),
        VIRTUAL_QUEUE_ENTRY("com.disney.dashboard.module.virtualqueue", "VQ"),
        RECOMMENDER_VIRTUAL_QUEUE_MODULE("com.disney.dashboard.module.recommender", "RecommenderDashboard"),
        HUB_IMAGE("com.disney.module.media", "HubImage"),
        HUB_COPY("com.disney.module.copy", "HubCopy"),
        HUB_MAP("com.disney.module.map", "HubMap"),
        HUB_MENU("com.disney.module.blade", "HubMenu"),
        HUB_DISCLAIMER("com.disney.hub.module.disclaimer", "HubDisclaimer"),
        ONBOARDING("com.disney.dashboard.module.onboarding", "OnBoarding"),
        HUB_TITLE_AND_IMAGE("com.disney.hub.module.titleAndImage", "HubTitleAndImage"),
        HUB_FEATURED("com.disney.module.featured", "HubFeatured"),
        VERTICAL_MODULE("com.disney.dashboard.module.genie", "RecommenderNextPlan"),
        PASSES_CONTAINER_MODULE("com.disney.dashboard.module.passesContainer", "LightningLaneEntrySection"),
        HUB_FACILITY("com.disney.module.entitySmall", "HubFacility"),
        HUB_SECTION_HEADER("com.disney.module.header", "HubSectionHeader"),
        HUB_MULTI_VIDEOS("com.disney.module.multivideo", "HubMultiVideos"),
        HUB_SHOWCASE("com.disney.module.contextual", "HubShowcase"),
        HUB_CAROUSEL_ITEMS("com.disney.module.carousel", "HubCarousel"),
        HUB_NAVIGATION_ITEMS("com.disney.module.navigation", "HubNavigation"),
        DYNAMIC_ID("com.disney.hub.module.dynamicId", "DynamicId"),
        MAGIC_BAND("com.disney.dashboard.module.magicband", "MagicBand"),
        RECOMMENDER_OFFER("com.disney.dashboard.module.genieoffer", "RecommenderOffer"),
        MULTI_SINGLE_PASS_BANNER("com.disney.dashboard.module.multiSinglePassBanner", "MultiSinglePassBanner"),
        PREMIER_PASS_BANNER("com.disney.dashboard.module.premierPassBanner", "PremierPassBanner"),
        CAROUSEL_CTAS("com.disney.dashboard.module.carouselctas", "CarouselCTA"),
        ORDER_STATUS("com.disney.dashboard.module.orderstatus", "OrderStatus"),
        DAS_BOOKING("com.disney.dashboard.module.dasBooking", "DASBooking");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String analyticsName;

        @NotNull
        private final String id;

        Module(String str, String str2) {
            this.id = str;
            this.analyticsName = str2;
        }

        @NotNull
        public static EnumEntries<Module> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getAnalyticsName() {
            return this.analyticsName;
        }

        @JsonValue
        @NotNull
        public final String getId() {
            return this.id;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b/\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1¨\u00062"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "IMAGE", "INLINE_2_BUTTON", "HUB_MAP", "MAP", "COUNTDOWN", "SHOWCASE", "UPCOMING_VIRTUAL_QUEUE", "ONGOING_VIRTUAL_QUEUE", "SHOWCASE_SMALL", "DLR_PARK_RESERVATION_SHOWCASE_SMALL", "SHOWCASE_N", "TODAYS_INFO", "BIG_TWO_BUTTON", "PHOTOPASS", "TITLE_AND_ICON", "ORDERING", "MULTILINE_TEXT", "MULTI_CARD", "ONBOARDING", "HUB_COPY", "DOUBLE_CARD", "SHOWCASE_BANNER", "HOME_SCREEN_BANNER", "HUB_IMAGE", "HUB_DISCLAIMER", "HUB_MENU", "HUB_FEATURED", "HUB_TITLE_AND_IMAGE", "HUB_FACILITY", "HUB_FACILITY_LARGE", "HUB_SECTION_HEADER", "HUB_MULTI_VIDEOS", "VERTICAL_MODULE", "VERTICAL_PASSES_CONTAINER_MODULE", "HUB_PREFERENCE", "HUB_SHOWCASE", "HUB_CAROUSEL_ITEMS", "HUB_NAVIGATION_ITEMS", "SHOWCASE_LARGE_VARIANT1", "CAROUSEL_CTAS", "ORDER_STATUS", "DAS_CARD", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Template {
        IMAGE("com.disney.dashboard.template.image"),
        INLINE_2_BUTTON("com.disney.dashboard.template.inline_2_button_dialog"),
        HUB_MAP("com.disney.template.map"),
        MAP("com.disney.dashboard.template.map"),
        COUNTDOWN("com.disney.dashboard.template.countdown"),
        SHOWCASE("com.disney.dashboard.template.showcase_large"),
        UPCOMING_VIRTUAL_QUEUE("com.disney.dashboard.template.multi_line_information_variant1"),
        ONGOING_VIRTUAL_QUEUE("com.disney.dashboard.template.multi_line_information"),
        SHOWCASE_SMALL("com.disney.dashboard.template.showcase_small"),
        DLR_PARK_RESERVATION_SHOWCASE_SMALL("com.disney.dashboard.template.dlr_park_reservation_showcase_small"),
        SHOWCASE_N("com.disney.dashboard.template.showcase_large_n"),
        TODAYS_INFO("com.disney.dashboard.template.todaysinfo"),
        BIG_TWO_BUTTON("com.disney.dashboard.template.big_two_button"),
        PHOTOPASS("com.disney.dashboard.template.photopass"),
        TITLE_AND_ICON("com.disney.dashboard.template.titleAndIcon"),
        ORDERING("com.disney.dashboard.template.ordering"),
        MULTILINE_TEXT("com.disney.hub.template.multilineText"),
        MULTI_CARD("com.disney.dashboard.template.multi_card"),
        ONBOARDING("com.disney.dashboard.template.onboarding"),
        HUB_COPY("com.disney.template.copy"),
        DOUBLE_CARD("com.disney.dashboard.template.double_card"),
        SHOWCASE_BANNER("com.disney.dashboard.template.showcase_banner"),
        HOME_SCREEN_BANNER("com.disney.dashboard.template.home_screen_banner"),
        HUB_IMAGE("com.disney.template.media"),
        HUB_DISCLAIMER("com.disney.hub.template.disclaimer"),
        HUB_MENU("com.disney.template.blade"),
        HUB_FEATURED("com.disney.template.featured"),
        HUB_TITLE_AND_IMAGE("com.disney.hub.template.titleAndImage"),
        HUB_FACILITY("com.disney.template.entitySmall"),
        HUB_FACILITY_LARGE("com.disney.template.entityLarge"),
        HUB_SECTION_HEADER("com.disney.template.header"),
        HUB_MULTI_VIDEOS("com.disney.template.multivideo"),
        VERTICAL_MODULE("com.disney.dashboard.template.vertical_card_container"),
        VERTICAL_PASSES_CONTAINER_MODULE("com.disney.dashboard.template.simpleContainer"),
        HUB_PREFERENCE("com.disney.template.preference"),
        HUB_SHOWCASE("com.disney.template.contextual"),
        HUB_CAROUSEL_ITEMS("com.disney.template.carousel"),
        HUB_NAVIGATION_ITEMS("com.disney.template.navigation"),
        SHOWCASE_LARGE_VARIANT1("com.disney.dashboard.template.showcase_large_variant1"),
        CAROUSEL_CTAS("com.disney.template.carouselctas"),
        ORDER_STATUS("com.disney.template.orderstatus"),
        DAS_CARD("com.disney.template.das_card");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String id;

        Template(String str) {
            this.id = str;
        }

        @NotNull
        public static EnumEntries<Template> getEntries() {
            return $ENTRIES;
        }

        @JsonValue
        @NotNull
        public final String getId() {
            return this.id;
        }
    }

    public /* synthetic */ CardItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public abstract String getAnalyticsListValue();

    @Nullable
    public List<String> getAnalyticsSListValues() {
        List<String> list = this.analyticsSListValues;
        if (list != null) {
            return list;
        }
        String analyticsListValue = getAnalyticsListValue();
        if (analyticsListValue != null) {
            return CollectionsKt.listOf(analyticsListValue);
        }
        return null;
    }

    @Nullable
    public final Boolean getBottomGrout() {
        return this.bottomGrout;
    }

    @NotNull
    public abstract String getDynamicModuleId();

    @NotNull
    public abstract Feature getFeature();

    @NotNull
    public abstract Module getModuleId();

    @Nullable
    public abstract Text getModuleName();

    @Nullable
    public abstract String getSourceGroupId();

    @NotNull
    public abstract Template getTemplateType();

    @Nullable
    public final Boolean getTopGrout() {
        return this.topGrout;
    }

    public abstract long getUpdatedAt();

    public void setAnalyticsSListValues(@Nullable List<String> list) {
        this.analyticsSListValues = list;
    }

    public final void setBottomGrout(@Nullable Boolean bool) {
        this.bottomGrout = bool;
    }

    public final void setTopGrout(@Nullable Boolean bool) {
        this.topGrout = bool;
    }

    private CardItem() {
        values.put(getClass().getSimpleName(), (Class<? extends CardItem>) getClass());
    }
}
