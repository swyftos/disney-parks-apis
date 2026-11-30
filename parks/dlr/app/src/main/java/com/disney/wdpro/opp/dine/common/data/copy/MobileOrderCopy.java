package com.disney.wdpro.opp.dine.common.data.copy;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bK\b\u0007\u0018\u00002\u00020\u0001:H\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006P"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy;", "", "<init>", "()V", "screens", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Screens;", "getScreens", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Screens;", "Screens", "OrderSummaryScreenCopy", "VisaDisclaimer", "DisneyVisaDisclaimer", "SipAndSavor", "NewAPPSessionError", "OrderSummaryDinningPlanCopy", "PaymentSummary", "CurrentPromotions", "DiscountFaq", "PromoCodes", "ErrorCodeBanner", "ErrorContent", "FinderDetailsCopy", "MenuScreenCopy", "MenuErrorCopy", "LocationClosed", "MaxOrdersErrorsCopy", "RestaurantListCopy", "GeolocationCopy", "LocationServicesCopy", "RestaurantListErrors", "ErrorCopy", "FreezeArrivalTimeWindowErrorCopy", "ArrivalTimeWindowBanner", "Icon", "AsapFilters", "Filter", "SectionItems", "AsapSectionItem", "SlfItem", "Unavailable", "ListSections", "SubHeaderSuffixesSection", "ListSection", "OtherSection", "SectionItemUnits", "SlfFilters", "ListToggles", "RestaurantMapCopy", "MapBubble", "MediaStory", "MediaStoryError", "FilterSheetCopy", "OrderDetailsScreenCopy", "DoubleConfirmAlertCopy", "CartDinePlanCopy", "CartDinePlanItem", "DoNotMissOutBanner", "DiningPlanOptions", "CartDineErrors", "CartScreenCopy", "RemoveCartEntryDialog", "SwipeToRemove", "CartUpsell", "FooterCart", "EmptyCart", "SwipeToRemoveCTA", "InventoryCheck", "AlcoholWarningScreenCopy", "RecommendArrivalWindowScreenCopy", "NewArrivalWindow", "UnavailableArrivalWindow", "ProductDetailScreenCopy", "OrderListScreenCopy", "BuildYourOrderScreenCopy", "DinePlanScreenCopy", "DiningMenuScreenCopy", "ChangeArrivalTimeWindowScreenCopy", "CurrentPromotionsScreenCopy", "OfferDetailsScreenCopy", "TimeUpScreenCopy", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderCopy {
    public static final int $stable = 8;

    @Nullable
    private final Screens screens;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AlcoholWarningScreenCopy;", "", "<init>", "()V", "topText", "", "getTopText", "()Ljava/lang/String;", "title", "getTitle", "icon", "getIcon", "defaultMessage", "getDefaultMessage", "cta", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AlcoholWarningScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String defaultMessage;

        @Nullable
        private final String icon;

        @Nullable
        private final String title;

        @Nullable
        private final String topText;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getDefaultMessage() {
            return this.defaultMessage;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTopText() {
            return this.topText;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ArrivalTimeWindowBanner;", "", "<init>", "()V", "body", "", "getBody", "()Ljava/lang/String;", "header", "getHeader", "icon", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Icon;", "getIcon", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Icon;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ArrivalTimeWindowBanner {
        public static final int $stable = 0;

        @Nullable
        private final String body;

        @Nullable
        private final String header;

        @Nullable
        private final Icon icon;

        @Nullable
        public final String getBody() {
            return this.body;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final Icon getIcon() {
            return this.icon;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AsapFilters;", "", "<init>", "()V", "availableNow", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Filter;", "getAvailableNow", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Filter;", "nearBy", "getNearBy", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AsapFilters {
        public static final int $stable = 0;

        @Nullable
        private final Filter availableNow;

        @Nullable
        private final Filter nearBy;

        @Nullable
        public final Filter getAvailableNow() {
            return this.availableNow;
        }

        @Nullable
        public final Filter getNearBy() {
            return this.nearBy;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AsapSectionItem;", "", "<init>", "()V", "detailCopy", "", "getDetailCopy", "()Ljava/lang/String;", "detailIcon", "getDetailIcon", "distanceIcon", "getDistanceIcon", "orderCTA", "getOrderCTA", "nextArrivalTimeMinutes", "getNextArrivalTimeMinutes", "opensAt", "getOpensAt", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AsapSectionItem {
        public static final int $stable = 0;

        @Nullable
        private final String detailCopy;

        @Nullable
        private final String detailIcon;

        @Nullable
        private final String distanceIcon;

        @Nullable
        private final String nextArrivalTimeMinutes;

        @Nullable
        private final String opensAt;

        @Nullable
        private final String orderCTA;

        @Nullable
        public final String getDetailCopy() {
            return this.detailCopy;
        }

        @Nullable
        public final String getDetailIcon() {
            return this.detailIcon;
        }

        @Nullable
        public final String getDistanceIcon() {
            return this.distanceIcon;
        }

        @Nullable
        public final String getNextArrivalTimeMinutes() {
            return this.nextArrivalTimeMinutes;
        }

        @Nullable
        public final String getOpensAt() {
            return this.opensAt;
        }

        @Nullable
        public final String getOrderCTA() {
            return this.orderCTA;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005\u001c\u001d\u001e\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "arrivalTimeWindows", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$ArrivalTimeWindows;", "getArrivalTimeWindows", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$ArrivalTimeWindows;", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Errors;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Errors;", "tutorial", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Tutorial;", "getTutorial", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Tutorial;", MooPath.PATH_MOBILE_ORDER_GATING, "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Gating;", "getGating", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Gating;", "geolocation", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Geolocation;", "getGeolocation", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Geolocation;", "ArrivalTimeWindows", "Errors", "Tutorial", "Gating", "Geolocation", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BuildYourOrderScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final ArrivalTimeWindows arrivalTimeWindows;

        @Nullable
        private final Errors errors;

        @Nullable
        private final Gating gating;

        @Nullable
        private final Geolocation geolocation;

        @Nullable
        private final String header;

        @Nullable
        private final Tutorial tutorial;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$ArrivalTimeWindows;", "", "<init>", "()V", "selectArrivalWindows", "", "getSelectArrivalWindows", "()Ljava/lang/String;", "unableToLoadArrivalWindowsError", "getUnableToLoadArrivalWindowsError", "arrivalWindowNoLongerAvailable", "getArrivalWindowNoLongerAvailable", "noArrivalWindowError", "getNoArrivalWindowError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ArrivalTimeWindows {
            public static final int $stable = 0;

            @Nullable
            private final String arrivalWindowNoLongerAvailable;

            @Nullable
            private final String noArrivalWindowError;

            @Nullable
            private final String selectArrivalWindows;

            @Nullable
            private final String unableToLoadArrivalWindowsError;

            @Nullable
            public final String getArrivalWindowNoLongerAvailable() {
                return this.arrivalWindowNoLongerAvailable;
            }

            @Nullable
            public final String getNoArrivalWindowError() {
                return this.noArrivalWindowError;
            }

            @Nullable
            public final String getSelectArrivalWindows() {
                return this.selectArrivalWindows;
            }

            @Nullable
            public final String getUnableToLoadArrivalWindowsError() {
                return this.unableToLoadArrivalWindowsError;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Errors;", "", "<init>", "()V", "timeNotAvailableError", "", "getTimeNotAvailableError", "()Ljava/lang/String;", "timeNotAvailableButton", "getTimeNotAvailableButton", "tryAgainErrorButton", "getTryAgainErrorButton", "gatedAffiliationsErrorTitle", "getGatedAffiliationsErrorTitle", "gatedAffiliationsErrorMessage", "getGatedAffiliationsErrorMessage", "selectAnotherLocationButton", "getSelectAnotherLocationButton", "orderDisableError", "getOrderDisableError", "restaurantClosedError", "getRestaurantClosedError", "menuFailure", "getMenuFailure", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Errors {
            public static final int $stable = 0;

            @Nullable
            private final String gatedAffiliationsErrorMessage;

            @Nullable
            private final String gatedAffiliationsErrorTitle;

            @Nullable
            private final String menuFailure;

            @Nullable
            private final String orderDisableError;

            @Nullable
            private final String restaurantClosedError;

            @Nullable
            private final String selectAnotherLocationButton;

            @Nullable
            private final String timeNotAvailableButton;

            @Nullable
            private final String timeNotAvailableError;

            @Nullable
            private final String tryAgainErrorButton;

            @Nullable
            public final String getGatedAffiliationsErrorMessage() {
                return this.gatedAffiliationsErrorMessage;
            }

            @Nullable
            public final String getGatedAffiliationsErrorTitle() {
                return this.gatedAffiliationsErrorTitle;
            }

            @Nullable
            public final String getMenuFailure() {
                return this.menuFailure;
            }

            @Nullable
            public final String getOrderDisableError() {
                return this.orderDisableError;
            }

            @Nullable
            public final String getRestaurantClosedError() {
                return this.restaurantClosedError;
            }

            @Nullable
            public final String getSelectAnotherLocationButton() {
                return this.selectAnotherLocationButton;
            }

            @Nullable
            public final String getTimeNotAvailableButton() {
                return this.timeNotAvailableButton;
            }

            @Nullable
            public final String getTimeNotAvailableError() {
                return this.timeNotAvailableError;
            }

            @Nullable
            public final String getTryAgainErrorButton() {
                return this.tryAgainErrorButton;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Gating;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "subtitleOneLabel", "getSubtitleOneLabel", "subtitleOneText", "getSubtitleOneText", "subtitleTwoLabel", "getSubtitleTwoLabel", "subtitleTwoText", "getSubtitleTwoText", "reserveDiningButton", "getReserveDiningButton", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Gating {
            public static final int $stable = 0;

            @Nullable
            private final String reserveDiningButton;

            @Nullable
            private final String subtitleOneLabel;

            @Nullable
            private final String subtitleOneText;

            @Nullable
            private final String subtitleTwoLabel;

            @Nullable
            private final String subtitleTwoText;

            @Nullable
            private final String title;

            @Nullable
            public final String getReserveDiningButton() {
                return this.reserveDiningButton;
            }

            @Nullable
            public final String getSubtitleOneLabel() {
                return this.subtitleOneLabel;
            }

            @Nullable
            public final String getSubtitleOneText() {
                return this.subtitleOneText;
            }

            @Nullable
            public final String getSubtitleTwoLabel() {
                return this.subtitleTwoLabel;
            }

            @Nullable
            public final String getSubtitleTwoText() {
                return this.subtitleTwoText;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Geolocation;", "", "<init>", "()V", "locationDisabledTitle", "", "getLocationDisabledTitle", "()Ljava/lang/String;", "locationDisabledHeader", "getLocationDisabledHeader", "locationDisabledSubHeader", "getLocationDisabledSubHeader", "locationDisabledButton", "getLocationDisabledButton", "preciseLocationDisabledTitlePage", "getPreciseLocationDisabledTitlePage", "preciseLocationDisabledHeader", "getPreciseLocationDisabledHeader", "preciseLocationDisabledSubHeader", "getPreciseLocationDisabledSubHeader", "preciseLocationDisabledButton", "getPreciseLocationDisabledButton", "locationTooFarHeader", "getLocationTooFarHeader", "locationTooFarSubHeader", "getLocationTooFarSubHeader", "locationTooFarButton", "getLocationTooFarButton", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Geolocation {
            public static final int $stable = 0;

            @Nullable
            private final String locationDisabledButton;

            @Nullable
            private final String locationDisabledHeader;

            @Nullable
            private final String locationDisabledSubHeader;

            @Nullable
            private final String locationDisabledTitle;

            @Nullable
            private final String locationTooFarButton;

            @Nullable
            private final String locationTooFarHeader;

            @Nullable
            private final String locationTooFarSubHeader;

            @Nullable
            private final String preciseLocationDisabledButton;

            @Nullable
            private final String preciseLocationDisabledHeader;

            @Nullable
            private final String preciseLocationDisabledSubHeader;

            @Nullable
            private final String preciseLocationDisabledTitlePage;

            @Nullable
            public final String getLocationDisabledButton() {
                return this.locationDisabledButton;
            }

            @Nullable
            public final String getLocationDisabledHeader() {
                return this.locationDisabledHeader;
            }

            @Nullable
            public final String getLocationDisabledSubHeader() {
                return this.locationDisabledSubHeader;
            }

            @Nullable
            public final String getLocationDisabledTitle() {
                return this.locationDisabledTitle;
            }

            @Nullable
            public final String getLocationTooFarButton() {
                return this.locationTooFarButton;
            }

            @Nullable
            public final String getLocationTooFarHeader() {
                return this.locationTooFarHeader;
            }

            @Nullable
            public final String getLocationTooFarSubHeader() {
                return this.locationTooFarSubHeader;
            }

            @Nullable
            public final String getPreciseLocationDisabledButton() {
                return this.preciseLocationDisabledButton;
            }

            @Nullable
            public final String getPreciseLocationDisabledHeader() {
                return this.preciseLocationDisabledHeader;
            }

            @Nullable
            public final String getPreciseLocationDisabledSubHeader() {
                return this.preciseLocationDisabledSubHeader;
            }

            @Nullable
            public final String getPreciseLocationDisabledTitlePage() {
                return this.preciseLocationDisabledTitlePage;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy$Tutorial;", "", "<init>", "()V", "tutorialHeader", "", "getTutorialHeader", "()Ljava/lang/String;", "tutorialDisclaimer", "getTutorialDisclaimer", "startOrderButton", "getStartOrderButton", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Tutorial {
            public static final int $stable = 0;

            @Nullable
            private final String startOrderButton;

            @Nullable
            private final String tutorialDisclaimer;

            @Nullable
            private final String tutorialHeader;

            @Nullable
            public final String getStartOrderButton() {
                return this.startOrderButton;
            }

            @Nullable
            public final String getTutorialDisclaimer() {
                return this.tutorialDisclaimer;
            }

            @Nullable
            public final String getTutorialHeader() {
                return this.tutorialHeader;
            }
        }

        @Nullable
        public final ArrivalTimeWindows getArrivalTimeWindows() {
            return this.arrivalTimeWindows;
        }

        @Nullable
        public final Errors getErrors() {
            return this.errors;
        }

        @Nullable
        public final Gating getGating() {
            return this.gating;
        }

        @Nullable
        public final Geolocation getGeolocation() {
            return this.geolocation;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final Tutorial getTutorial() {
            return this.tutorial;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDineErrors;", "", "<init>", "()V", "bannerErrorTitle", "", "getBannerErrorTitle", "()Ljava/lang/String;", "bannerErrorMessage", "getBannerErrorMessage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CartDineErrors {
        public static final int $stable = 0;

        @Nullable
        private final String bannerErrorMessage;

        @Nullable
        private final String bannerErrorTitle;

        @Nullable
        public final String getBannerErrorMessage() {
            return this.bannerErrorMessage;
        }

        @Nullable
        public final String getBannerErrorTitle() {
            return this.bannerErrorTitle;
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDinePlanCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "cartUpsell", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartUpsell;", "getCartUpsell", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartUpsell;", "doNotMissOutBanner", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DoNotMissOutBanner;", "getDoNotMissOutBanner", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DoNotMissOutBanner;", "empty", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$EmptyCart;", "getEmpty", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$EmptyCart;", "footer", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FooterCart;", "getFooter", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FooterCart;", "item", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDinePlanItem;", "getItem", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDinePlanItem;", "diningPlanOptions", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiningPlanOptions;", "getDiningPlanOptions", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiningPlanOptions;", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDineErrors;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDineErrors;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CartDinePlanCopy {
        public static final int $stable = 0;

        @Nullable
        private final CartUpsell cartUpsell;

        @Nullable
        private final DiningPlanOptions diningPlanOptions;

        @Nullable
        private final DoNotMissOutBanner doNotMissOutBanner;

        @Nullable
        private final EmptyCart empty;

        @Nullable
        private final CartDineErrors errors;

        @Nullable
        private final FooterCart footer;

        @Nullable
        private final String header;

        @Nullable
        private final CartDinePlanItem item;

        @Nullable
        public final CartUpsell getCartUpsell() {
            return this.cartUpsell;
        }

        @Nullable
        public final DiningPlanOptions getDiningPlanOptions() {
            return this.diningPlanOptions;
        }

        @Nullable
        public final DoNotMissOutBanner getDoNotMissOutBanner() {
            return this.doNotMissOutBanner;
        }

        @Nullable
        public final EmptyCart getEmpty() {
            return this.empty;
        }

        @Nullable
        public final CartDineErrors getErrors() {
            return this.errors;
        }

        @Nullable
        public final FooterCart getFooter() {
            return this.footer;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final CartDinePlanItem getItem() {
            return this.item;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDinePlanItem;", "", "<init>", "()V", "edit", "", "getEdit", "()Ljava/lang/String;", "delete", "getDelete", "changeDinePlanOptions", "getChangeDinePlanOptions", "perEntree", "getPerEntree", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CartDinePlanItem {
        public static final int $stable = 0;

        @Nullable
        private final String changeDinePlanOptions;

        @Nullable
        private final String delete;

        @Nullable
        private final String edit;

        @Nullable
        private final String perEntree;

        @Nullable
        public final String getChangeDinePlanOptions() {
            return this.changeDinePlanOptions;
        }

        @Nullable
        public final String getDelete() {
            return this.delete;
        }

        @Nullable
        public final String getEdit() {
            return this.edit;
        }

        @Nullable
        public final String getPerEntree() {
            return this.perEntree;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "cartUpsell", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartUpsell;", "getCartUpsell", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartUpsell;", "empty", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$EmptyCart;", "getEmpty", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$EmptyCart;", "footer", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FooterCart;", "getFooter", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FooterCart;", "removeCartEntryDialog", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RemoveCartEntryDialog;", "getRemoveCartEntryDialog", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RemoveCartEntryDialog;", "swipeToRemove", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SwipeToRemove;", "getSwipeToRemove", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SwipeToRemove;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CartScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final CartUpsell cartUpsell;

        @Nullable
        private final EmptyCart empty;

        @Nullable
        private final FooterCart footer;

        @Nullable
        private final String header;

        @Nullable
        private final RemoveCartEntryDialog removeCartEntryDialog;

        @Nullable
        private final SwipeToRemove swipeToRemove;

        @Nullable
        public final CartUpsell getCartUpsell() {
            return this.cartUpsell;
        }

        @Nullable
        public final EmptyCart getEmpty() {
            return this.empty;
        }

        @Nullable
        public final FooterCart getFooter() {
            return this.footer;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final RemoveCartEntryDialog getRemoveCartEntryDialog() {
            return this.removeCartEntryDialog;
        }

        @Nullable
        public final SwipeToRemove getSwipeToRemove() {
            return this.swipeToRemove;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartUpsell;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CartUpsell {
        public static final int $stable = 0;

        @Nullable
        private final String title;

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "saveCta", "getSaveCta", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy$Errors;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy$Errors;", "Errors", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ChangeArrivalTimeWindowScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final Errors errors;

        @Nullable
        private final String header;

        @Nullable
        private final String saveCta;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy$Errors;", "", "<init>", "()V", "unavailableArrivalWindows", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy$Errors$Error;", "getUnavailableArrivalWindows", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy$Errors$Error;", "unableToChangeTime", "getUnableToChangeTime", "missingAvailableOffers", "getMissingAvailableOffers", "unableToUpdateVN", "getUnableToUpdateVN", "unableToLoadArrivalWindowsBanner", "getUnableToLoadArrivalWindowsBanner", "Error", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Errors {
            public static final int $stable = 0;

            @Nullable
            private final Error missingAvailableOffers;

            @Nullable
            private final Error unableToChangeTime;

            @Nullable
            private final Error unableToLoadArrivalWindowsBanner;

            @Nullable
            private final Error unableToUpdateVN;

            @Nullable
            private final Error unavailableArrivalWindows;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy$Errors$Error;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "cta", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Error {
                public static final int $stable = 0;

                @Nullable
                private final String cta;

                @Nullable
                private final String message;

                @Nullable
                private final String title;

                @Nullable
                public final String getCta() {
                    return this.cta;
                }

                @Nullable
                public final String getMessage() {
                    return this.message;
                }

                @Nullable
                public final String getTitle() {
                    return this.title;
                }
            }

            @Nullable
            public final Error getMissingAvailableOffers() {
                return this.missingAvailableOffers;
            }

            @Nullable
            public final Error getUnableToChangeTime() {
                return this.unableToChangeTime;
            }

            @Nullable
            public final Error getUnableToLoadArrivalWindowsBanner() {
                return this.unableToLoadArrivalWindowsBanner;
            }

            @Nullable
            public final Error getUnableToUpdateVN() {
                return this.unableToUpdateVN;
            }

            @Nullable
            public final Error getUnavailableArrivalWindows() {
                return this.unavailableArrivalWindows;
            }
        }

        @Nullable
        public final Errors getErrors() {
            return this.errors;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getSaveCta() {
            return this.saveCta;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotions;", "", "<init>", "()V", "icon", "", "getIcon", "()Ljava/lang/String;", "label", "getLabel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CurrentPromotions {
        public static final int $stable = 0;

        @Nullable
        private final String icon;

        @Nullable
        private final String label;

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getLabel() {
            return this.label;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "offerDetailsLink", "getOfferDetailsLink", "applyPromotionCta", "getApplyPromotionCta", "promoCodeLabel", "getPromoCodeLabel", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy$CurrentPromotionsErrors;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy$CurrentPromotionsErrors;", "CurrentPromotionsErrors", "PromotionsServiceFailedErrorCopy", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CurrentPromotionsScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String applyPromotionCta;

        @Nullable
        private final CurrentPromotionsErrors errors;

        @Nullable
        private final String header;

        @Nullable
        private final String offerDetailsLink;

        @Nullable
        private final String promoCodeLabel;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy$CurrentPromotionsErrors;", "", "<init>", "()V", "promotionsUnavailable", "", "getPromotionsUnavailable", "()Ljava/lang/String;", "promotionsServiceFailed", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy$PromotionsServiceFailedErrorCopy;", "getPromotionsServiceFailed", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy$PromotionsServiceFailedErrorCopy;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CurrentPromotionsErrors {
            public static final int $stable = 0;

            @Nullable
            private final PromotionsServiceFailedErrorCopy promotionsServiceFailed;

            @Nullable
            private final String promotionsUnavailable;

            @Nullable
            public final PromotionsServiceFailedErrorCopy getPromotionsServiceFailed() {
                return this.promotionsServiceFailed;
            }

            @Nullable
            public final String getPromotionsUnavailable() {
                return this.promotionsUnavailable;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy$PromotionsServiceFailedErrorCopy;", "", "<init>", "()V", "message", "", "getMessage", "()Ljava/lang/String;", "cta", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PromotionsServiceFailedErrorCopy {
            public static final int $stable = 0;

            @Nullable
            private final String cta;

            @Nullable
            private final String message;

            @Nullable
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }
        }

        @Nullable
        public final String getApplyPromotionCta() {
            return this.applyPromotionCta;
        }

        @Nullable
        public final CurrentPromotionsErrors getErrors() {
            return this.errors;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getOfferDetailsLink() {
            return this.offerDetailsLink;
        }

        @Nullable
        public final String getPromoCodeLabel() {
            return this.promoCodeLabel;
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0006()*+,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006."}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "faq", "getFaq", "errorViewTitle", "getErrorViewTitle", "viewYourBalance", "getViewYourBalance", "lastUpdated", "getLastUpdated", "plan", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$PlanDetails;", "getPlan", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$PlanDetails;", "coupon", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$CouponDetails;", "getCoupon", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$CouponDetails;", "quickServiceMeals", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$QuickServiceMealsDetails;", "getQuickServiceMeals", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$QuickServiceMealsDetails;", "snacks", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$SnacksDetails;", "getSnacks", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$SnacksDetails;", "knowBeforeYouOrder", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$KnowBeforeYouOrderDetails;", "getKnowBeforeYouOrder", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$KnowBeforeYouOrderDetails;", ServicesConstants.DINING_PLANS, "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$DiningPlansDetails;", "getDiningPlans", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$DiningPlansDetails;", "PlanDetails", "CouponDetails", "QuickServiceMealsDetails", "SnacksDetails", "KnowBeforeYouOrderDetails", "DiningPlansDetails", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DinePlanScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final CouponDetails coupon;

        @Nullable
        private final DiningPlansDetails diningPlans;

        @Nullable
        private final String errorViewTitle;

        @Nullable
        private final String faq;

        @Nullable
        private final KnowBeforeYouOrderDetails knowBeforeYouOrder;

        @Nullable
        private final String lastUpdated;

        @Nullable
        private final PlanDetails plan;

        @Nullable
        private final QuickServiceMealsDetails quickServiceMeals;

        @Nullable
        private final SnacksDetails snacks;

        @Nullable
        private final String title;

        @Nullable
        private final String viewYourBalance;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$CouponDetails;", "", "<init>", "()V", "available", "", "getAvailable", "()Ljava/lang/String;", "redeemed", "getRedeemed", "issued", "getIssued", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CouponDetails {
            public static final int $stable = 0;

            @Nullable
            private final String available;

            @Nullable
            private final String issued;

            @Nullable
            private final String redeemed;

            @Nullable
            public final String getAvailable() {
                return this.available;
            }

            @Nullable
            public final String getIssued() {
                return this.issued;
            }

            @Nullable
            public final String getRedeemed() {
                return this.redeemed;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$DiningPlansDetails;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "detail2", "getDetail2", "detail3", "getDetail3", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DiningPlansDetails {
            public static final int $stable = 0;

            @Nullable
            private final String detail;

            @Nullable
            private final String detail2;

            @Nullable
            private final String detail3;

            @Nullable
            private final String title;

            @Nullable
            public final String getDetail() {
                return this.detail;
            }

            @Nullable
            public final String getDetail2() {
                return this.detail2;
            }

            @Nullable
            public final String getDetail3() {
                return this.detail3;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$KnowBeforeYouOrderDetails;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class KnowBeforeYouOrderDetails {
            public static final int $stable = 0;

            @Nullable
            private final String detail;

            @Nullable
            private final String title;

            @Nullable
            public final String getDetail() {
                return this.detail;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$PlanDetails;", "", "<init>", "()V", "planNotAccepted", "", "getPlanNotAccepted", "()Ljava/lang/String;", "planAccepted", "getPlanAccepted", "noAvailable", "getNoAvailable", "overlappingPlans", "getOverlappingPlans", "doubleEntitlement", "getDoubleEntitlement", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PlanDetails {
            public static final int $stable = 0;

            @Nullable
            private final String doubleEntitlement;

            @Nullable
            private final String noAvailable;

            @Nullable
            private final String overlappingPlans;

            @Nullable
            private final String planAccepted;

            @Nullable
            private final String planNotAccepted;

            @Nullable
            public final String getDoubleEntitlement() {
                return this.doubleEntitlement;
            }

            @Nullable
            public final String getNoAvailable() {
                return this.noAvailable;
            }

            @Nullable
            public final String getOverlappingPlans() {
                return this.overlappingPlans;
            }

            @Nullable
            public final String getPlanAccepted() {
                return this.planAccepted;
            }

            @Nullable
            public final String getPlanNotAccepted() {
                return this.planNotAccepted;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$QuickServiceMealsDetails;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class QuickServiceMealsDetails {
            public static final int $stable = 0;

            @Nullable
            private final String detail;

            @Nullable
            private final String title;

            @Nullable
            public final String getDetail() {
                return this.detail;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy$SnacksDetails;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SnacksDetails {
            public static final int $stable = 0;

            @Nullable
            private final String detail;

            @Nullable
            private final String title;

            @Nullable
            public final String getDetail() {
                return this.detail;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Nullable
        public final CouponDetails getCoupon() {
            return this.coupon;
        }

        @Nullable
        public final DiningPlansDetails getDiningPlans() {
            return this.diningPlans;
        }

        @Nullable
        public final String getErrorViewTitle() {
            return this.errorViewTitle;
        }

        @Nullable
        public final String getFaq() {
            return this.faq;
        }

        @Nullable
        public final KnowBeforeYouOrderDetails getKnowBeforeYouOrder() {
            return this.knowBeforeYouOrder;
        }

        @Nullable
        public final String getLastUpdated() {
            return this.lastUpdated;
        }

        @Nullable
        public final PlanDetails getPlan() {
            return this.plan;
        }

        @Nullable
        public final QuickServiceMealsDetails getQuickServiceMeals() {
            return this.quickServiceMeals;
        }

        @Nullable
        public final SnacksDetails getSnacks() {
            return this.snacks;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getViewYourBalance() {
            return this.viewYourBalance;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiningMenuScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "errorTitle", "getErrorTitle", "errorMessage", "getErrorMessage", "cta", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DiningMenuScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String errorMessage;

        @Nullable
        private final String errorTitle;

        @Nullable
        private final String header;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Nullable
        public final String getErrorTitle() {
            return this.errorTitle;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiningPlanOptions;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "title", "getTitle", "saveCTA", "getSaveCTA", "disclaimer", "getDisclaimer", "useCoupon", "getUseCoupon", "nonCouponDescription", "getNonCouponDescription", "errorApplyingCoupon", "getErrorApplyingCoupon", "savingChanges", "getSavingChanges", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DiningPlanOptions {
        public static final int $stable = 0;

        @Nullable
        private final String disclaimer;

        @Nullable
        private final String errorApplyingCoupon;

        @Nullable
        private final String header;

        @Nullable
        private final String nonCouponDescription;

        @Nullable
        private final String saveCTA;

        @Nullable
        private final String savingChanges;

        @Nullable
        private final String title;

        @Nullable
        private final String useCoupon;

        @Nullable
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @Nullable
        public final String getErrorApplyingCoupon() {
            return this.errorApplyingCoupon;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getNonCouponDescription() {
            return this.nonCouponDescription;
        }

        @Nullable
        public final String getSaveCTA() {
            return this.saveCTA;
        }

        @Nullable
        public final String getSavingChanges() {
            return this.savingChanges;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getUseCoupon() {
            return this.useCoupon;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiscountFaq;", "", "<init>", "()V", "icon", "", "getIcon", "()Ljava/lang/String;", "label", "getLabel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DiscountFaq {
        public static final int $stable = 0;

        @Nullable
        private final String icon;

        @Nullable
        private final String label;

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getLabel() {
            return this.label;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DisneyVisaDisclaimer;", "", "<init>", "()V", "checkoutVisaNoSelectedDiscountReminder", "", "getCheckoutVisaNoSelectedDiscountReminder", "()Ljava/lang/String;", "checkoutVisaUnSelectedDiscountRemovalReminder", "getCheckoutVisaUnSelectedDiscountRemovalReminder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisneyVisaDisclaimer {
        public static final int $stable = 0;

        @Nullable
        private final String checkoutVisaNoSelectedDiscountReminder;

        @Nullable
        private final String checkoutVisaUnSelectedDiscountRemovalReminder;

        @Nullable
        public final String getCheckoutVisaNoSelectedDiscountReminder() {
            return this.checkoutVisaNoSelectedDiscountReminder;
        }

        @Nullable
        public final String getCheckoutVisaUnSelectedDiscountRemovalReminder() {
            return this.checkoutVisaUnSelectedDiscountRemovalReminder;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DoNotMissOutBanner;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "addItemCTA", "getAddItemCTA", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DoNotMissOutBanner {
        public static final int $stable = 0;

        @Nullable
        private final String addItemCTA;

        @Nullable
        private final String description;

        @Nullable
        private final String title;

        @Nullable
        public final String getAddItemCTA() {
            return this.addItemCTA;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DoubleConfirmAlertCopy;", "", "<init>", "()V", "cancelCTA", "", "getCancelCTA", "()Ljava/lang/String;", "confirmCTA", "getConfirmCTA", "detail", "getDetail", "title", "getTitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DoubleConfirmAlertCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cancelCTA;

        @Nullable
        private final String confirmCTA;

        @Nullable
        private final String detail;

        @Nullable
        private final String title;

        @Nullable
        public final String getCancelCTA() {
            return this.cancelCTA;
        }

        @Nullable
        public final String getConfirmCTA() {
            return this.confirmCTA;
        }

        @Nullable
        public final String getDetail() {
            return this.detail;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$EmptyCart;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "viewMenuCTA", "getViewMenuCTA", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EmptyCart {
        public static final int $stable = 0;

        @Nullable
        private final String message;

        @Nullable
        private final String title;

        @Nullable
        private final String viewMenuCTA;

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getViewMenuCTA() {
            return this.viewMenuCTA;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorCodeBanner;", "", "<init>", "()V", "servicesError", "", "getServicesError", "()Ljava/lang/String;", "invalidParameters", "getInvalidParameters", "servicesUnavailable", "getServicesUnavailable", "missingParameters", "getMissingParameters", "servicesErrorRetryable", "getServicesErrorRetryable", "mooCouponReversalFailedDuplicateOrder", "getMooCouponReversalFailedDuplicateOrder", "invalidOrderParameters", "getInvalidOrderParameters", "mooCouponReversalFailed", "getMooCouponReversalFailed", "cartValErrOrdersDisabled", "getCartValErrOrdersDisabled", "genericError", "getGenericError", "bannerErrorTitle", "getBannerErrorTitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorCodeBanner {
        public static final int $stable = 0;

        @Nullable
        private final String bannerErrorTitle;

        @Nullable
        private final String cartValErrOrdersDisabled;

        @Nullable
        private final String genericError;

        @Nullable
        private final String invalidOrderParameters;

        @Nullable
        private final String invalidParameters;

        @Nullable
        private final String missingParameters;

        @Nullable
        private final String mooCouponReversalFailed;

        @Nullable
        private final String mooCouponReversalFailedDuplicateOrder;

        @Nullable
        private final String servicesError;

        @Nullable
        private final String servicesErrorRetryable;

        @Nullable
        private final String servicesUnavailable;

        @Nullable
        public final String getBannerErrorTitle() {
            return this.bannerErrorTitle;
        }

        @Nullable
        public final String getCartValErrOrdersDisabled() {
            return this.cartValErrOrdersDisabled;
        }

        @Nullable
        public final String getGenericError() {
            return this.genericError;
        }

        @Nullable
        public final String getInvalidOrderParameters() {
            return this.invalidOrderParameters;
        }

        @Nullable
        public final String getInvalidParameters() {
            return this.invalidParameters;
        }

        @Nullable
        public final String getMissingParameters() {
            return this.missingParameters;
        }

        @Nullable
        public final String getMooCouponReversalFailed() {
            return this.mooCouponReversalFailed;
        }

        @Nullable
        public final String getMooCouponReversalFailedDuplicateOrder() {
            return this.mooCouponReversalFailedDuplicateOrder;
        }

        @Nullable
        public final String getServicesError() {
            return this.servicesError;
        }

        @Nullable
        public final String getServicesErrorRetryable() {
            return this.servicesErrorRetryable;
        }

        @Nullable
        public final String getServicesUnavailable() {
            return this.servicesUnavailable;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorContent;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "cta", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorContent {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String message;

        @Nullable
        private final String title;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorCopy;", "", "<init>", "()V", "heading", "", "getHeading", "()Ljava/lang/String;", "subheading", "getSubheading", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorCopy {
        public static final int $stable = 0;

        @Nullable
        private final String heading;

        @Nullable
        private final String subheading;

        @Nullable
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final String getSubheading() {
            return this.subheading;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Filter;", "", "<init>", "()V", MooPath.PATH_PLACE_ORDER, "", "getOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "title", "", "getTitle", "()Ljava/lang/String;", ServicesConstants.VALUE, "", "getValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Filter {
        public static final int $stable = 0;

        @Nullable
        private final Integer order;

        @Nullable
        private final String title;

        @Nullable
        private final Double value;

        @Nullable
        public final Integer getOrder() {
            return this.order;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final Double getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FilterSheetCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "resetCTA", "getResetCTA", "applyCTA", "getApplyCTA", "popularFiltersTitle", "getPopularFiltersTitle", "locationsFiltersTitle", "getLocationsFiltersTitle", "resortsFiltersTitle", "getResortsFiltersTitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FilterSheetCopy {
        public static final int $stable = 0;

        @Nullable
        private final String applyCTA;

        @Nullable
        private final String locationsFiltersTitle;

        @Nullable
        private final String popularFiltersTitle;

        @Nullable
        private final String resetCTA;

        @Nullable
        private final String resortsFiltersTitle;

        @Nullable
        private final String title;

        @Nullable
        public final String getApplyCTA() {
            return this.applyCTA;
        }

        @Nullable
        public final String getLocationsFiltersTitle() {
            return this.locationsFiltersTitle;
        }

        @Nullable
        public final String getPopularFiltersTitle() {
            return this.popularFiltersTitle;
        }

        @Nullable
        public final String getResetCTA() {
            return this.resetCTA;
        }

        @Nullable
        public final String getResortsFiltersTitle() {
            return this.resortsFiltersTitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FinderDetailsCopy;", "", "<init>", "()V", "arrivalTimeWindows", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FinderDetailsCopy$ArrivalWindowsSection;", "getArrivalTimeWindows", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FinderDetailsCopy$ArrivalWindowsSection;", "ArrivalWindowsSection", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FinderDetailsCopy {
        public static final int $stable = 0;

        @Nullable
        private final ArrivalWindowsSection arrivalTimeWindows;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FinderDetailsCopy$ArrivalWindowsSection;", "", "<init>", "()V", "selectArrivalWindows", "", "getSelectArrivalWindows", "()Ljava/lang/String;", "noArrivalWindowsAvailableError", "getNoArrivalWindowsAvailableError", "couldNotLoadArrivalWindowsError", "getCouldNotLoadArrivalWindowsError", "unableArrivalWindowsError", "getUnableArrivalWindowsError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ArrivalWindowsSection {
            public static final int $stable = 0;

            @Nullable
            private final String couldNotLoadArrivalWindowsError;

            @Nullable
            private final String noArrivalWindowsAvailableError;

            @Nullable
            private final String selectArrivalWindows;

            @Nullable
            private final String unableArrivalWindowsError;

            @Nullable
            public final String getCouldNotLoadArrivalWindowsError() {
                return this.couldNotLoadArrivalWindowsError;
            }

            @Nullable
            public final String getNoArrivalWindowsAvailableError() {
                return this.noArrivalWindowsAvailableError;
            }

            @Nullable
            public final String getSelectArrivalWindows() {
                return this.selectArrivalWindows;
            }

            @Nullable
            public final String getUnableArrivalWindowsError() {
                return this.unableArrivalWindowsError;
            }
        }

        @Nullable
        public final ArrivalWindowsSection getArrivalTimeWindows() {
            return this.arrivalTimeWindows;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FooterCart;", "", "<init>", "()V", "diningPlanTotal", "", "getDiningPlanTotal", "()Ljava/lang/String;", "subtotal", "getSubtotal", "reviewOrderSummaryCTA", "getReviewOrderSummaryCTA", "addMoreItemsCTA", "getAddMoreItemsCTA", "modifyOrderCTA", "getModifyOrderCTA", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FooterCart {
        public static final int $stable = 0;

        @Nullable
        private final String addMoreItemsCTA;

        @Nullable
        private final String diningPlanTotal;

        @Nullable
        private final String modifyOrderCTA;

        @Nullable
        private final String reviewOrderSummaryCTA;

        @Nullable
        private final String subtotal;

        @Nullable
        public final String getAddMoreItemsCTA() {
            return this.addMoreItemsCTA;
        }

        @Nullable
        public final String getDiningPlanTotal() {
            return this.diningPlanTotal;
        }

        @Nullable
        public final String getModifyOrderCTA() {
            return this.modifyOrderCTA;
        }

        @Nullable
        public final String getReviewOrderSummaryCTA() {
            return this.reviewOrderSummaryCTA;
        }

        @Nullable
        public final String getSubtotal() {
            return this.subtotal;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FreezeArrivalTimeWindowErrorCopy;", "", "<init>", "()V", "text", "", "getText", "()Ljava/lang/String;", "cta", "getCta", "icon", "getIcon", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FreezeArrivalTimeWindowErrorCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String icon;

        @Nullable
        private final String text;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$GeolocationCopy;", "", "<init>", "()V", "locationServicesOff", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$LocationServicesCopy;", "getLocationServicesOff", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$LocationServicesCopy;", "preciseLocationOff", "getPreciseLocationOff", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GeolocationCopy {
        public static final int $stable = 0;

        @Nullable
        private final LocationServicesCopy locationServicesOff;

        @Nullable
        private final LocationServicesCopy preciseLocationOff;

        @Nullable
        public final LocationServicesCopy getLocationServicesOff() {
            return this.locationServicesOff;
        }

        @Nullable
        public final LocationServicesCopy getPreciseLocationOff() {
            return this.preciseLocationOff;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Icon;", "", "<init>", "()V", ServicesConstants.TYPE, "", "getType", "()Ljava/lang/String;", ServicesConstants.VALUE, "getValue", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Icon {
        public static final int $stable = 0;

        @Nullable
        private final String type;

        @Nullable
        private final String value;

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$InventoryCheck;", "", "<init>", "()V", "cartContinueCta", "", "getCartContinueCta", "()Ljava/lang/String;", "reviewContinueCta", "getReviewContinueCta", "goBackCta", "getGoBackCta", "allUnavailableCta", "getAllUnavailableCta", "allUnavailableHeader", "getAllUnavailableHeader", "allUnavailableBody", "getAllUnavailableBody", "unavailableItemsHeader", "getUnavailableItemsHeader", "unavailableItemsBody", "getUnavailableItemsBody", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InventoryCheck {
        public static final int $stable = 0;

        @Nullable
        private final String allUnavailableBody;

        @Nullable
        private final String allUnavailableCta;

        @Nullable
        private final String allUnavailableHeader;

        @Nullable
        private final String cartContinueCta;

        @Nullable
        private final String goBackCta;

        @Nullable
        private final String reviewContinueCta;

        @Nullable
        private final String unavailableItemsBody;

        @Nullable
        private final String unavailableItemsHeader;

        @Nullable
        public final String getAllUnavailableBody() {
            return this.allUnavailableBody;
        }

        @Nullable
        public final String getAllUnavailableCta() {
            return this.allUnavailableCta;
        }

        @Nullable
        public final String getAllUnavailableHeader() {
            return this.allUnavailableHeader;
        }

        @Nullable
        public final String getCartContinueCta() {
            return this.cartContinueCta;
        }

        @Nullable
        public final String getGoBackCta() {
            return this.goBackCta;
        }

        @Nullable
        public final String getReviewContinueCta() {
            return this.reviewContinueCta;
        }

        @Nullable
        public final String getUnavailableItemsBody() {
            return this.unavailableItemsBody;
        }

        @Nullable
        public final String getUnavailableItemsHeader() {
            return this.unavailableItemsHeader;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListSection;", "", "<init>", "()V", "color", "", "getColor", "()Ljava/lang/String;", "icon", "getIcon", OrionDeepLinkConstants.ID_KEY, "getId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ListSection {
        public static final int $stable = 0;

        @Nullable
        private final String color;

        @Nullable
        private final String icon;

        @Nullable
        private final String id;

        @Nullable
        public final String getColor() {
            return this.color;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListSections;", "", "<init>", "()V", "emptySectionMessage", "", "getEmptySectionMessage", "()Ljava/lang/String;", "subheaderSuffixes", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SubHeaderSuffixesSection;", "getSubheaderSuffixes", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SubHeaderSuffixesSection;", OrionDeepLinkConstants.PAM_DEFAULT, "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListSection;", "getDefault", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListSection;", MooPath.PATH_LOCATIONS, "", "getLocations", "()Ljava/util/List;", "unavailable", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OtherSection;", "getUnavailable", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OtherSection;", "otherLocations", "getOtherLocations", "closed", "getClosed", "units", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SectionItemUnits;", "getUnits", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SectionItemUnits;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ListSections {
        public static final int $stable = 8;

        @Nullable
        private final String closed;

        @Nullable
        private final ListSection default;

        @Nullable
        private final String emptySectionMessage;

        @Nullable
        private final List<ListSection> locations;

        @Nullable
        private final OtherSection otherLocations;

        @Nullable
        private final SubHeaderSuffixesSection subheaderSuffixes;

        @Nullable
        private final OtherSection unavailable;

        @Nullable
        private final SectionItemUnits units;

        @Nullable
        public final String getClosed() {
            return this.closed;
        }

        @Nullable
        public final ListSection getDefault() {
            return this.default;
        }

        @Nullable
        public final String getEmptySectionMessage() {
            return this.emptySectionMessage;
        }

        @Nullable
        public final List<ListSection> getLocations() {
            return this.locations;
        }

        @Nullable
        public final OtherSection getOtherLocations() {
            return this.otherLocations;
        }

        @Nullable
        public final SubHeaderSuffixesSection getSubheaderSuffixes() {
            return this.subheaderSuffixes;
        }

        @Nullable
        public final OtherSection getUnavailable() {
            return this.unavailable;
        }

        @Nullable
        public final SectionItemUnits getUnits() {
            return this.units;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListToggles;", "", "<init>", "()V", "asSoonAsPossible", "", "getAsSoonAsPossible", "()Ljava/lang/String;", "scheduleForLater", "getScheduleForLater", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ListToggles {
        public static final int $stable = 0;

        @Nullable
        private final String asSoonAsPossible;

        @Nullable
        private final String scheduleForLater;

        @Nullable
        public final String getAsSoonAsPossible() {
            return this.asSoonAsPossible;
        }

        @Nullable
        public final String getScheduleForLater() {
            return this.scheduleForLater;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$LocationClosed;", "", "<init>", "()V", "detail", "", "getDetail", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LocationClosed {
        public static final int $stable = 0;

        @Nullable
        private final String detail;

        @Nullable
        public final String getDetail() {
            return this.detail;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$LocationServicesCopy;", "", "<init>", "()V", "heading", "", "getHeading", "()Ljava/lang/String;", "subheading", "getSubheading", "cta", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LocationServicesCopy {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String heading;

        @Nullable
        private final String subheading;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final String getSubheading() {
            return this.subheading;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MapBubble;", "", "<init>", "()V", "primaryCTA", "", "getPrimaryCTA", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MapBubble {
        public static final int $stable = 0;

        @Nullable
        private final String primaryCTA;

        @Nullable
        public final String getPrimaryCTA() {
            return this.primaryCTA;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MaxOrdersErrorsCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MaxOrdersErrorsCopy {
        public static final int $stable = 0;

        @Nullable
        private final String detail;

        @Nullable
        private final String title;

        @Nullable
        public final String getDetail() {
            return this.detail;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MediaStory;", "", "<init>", "()V", "error", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MediaStoryError;", "getError", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MediaStoryError;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MediaStory {
        public static final int $stable = 0;

        @Nullable
        private final MediaStoryError error;

        @Nullable
        public final MediaStoryError getError() {
            return this.error;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MediaStoryError;", "", "<init>", "()V", "icon", "", "getIcon", "()Ljava/lang/String;", "description", "getDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MediaStoryError {
        public static final int $stable = 0;

        @Nullable
        private final String description;

        @Nullable
        private final String icon;

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuErrorCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MenuErrorCopy {
        public static final int $stable = 0;

        @Nullable
        private final String detail;

        @Nullable
        private final String title;

        @Nullable
        public final String getDetail() {
            return this.detail;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\b12345678B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u00069"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "getMenuErrors", "", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuErrorCopy;", "getGetMenuErrors", "()Ljava/util/Map;", "maxOrdersErrors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MaxOrdersErrorsCopy;", "getMaxOrdersErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MaxOrdersErrorsCopy;", "locationClosed", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$LocationClosed;", "getLocationClosed", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$LocationClosed;", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuErrors;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuErrors;", "categories", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuCategories;", "getCategories", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuCategories;", "pickupTime", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuPickupTime;", "getPickupTime", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuPickupTime;", "specialEvent", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuSpecialEvent;", "getSpecialEvent", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuSpecialEvent;", "submenu", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuSubMenu;", "getSubmenu", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuSubMenu;", "item", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuItem;", "getItem", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuItem;", "disclaimers", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuDisclaimers;", "getDisclaimers", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuDisclaimers;", "MenuErrors", "MenuCategories", "MenuPickupTime", "MenuSpecialEvent", "MenuSubMenu", "MenuItem", "MenuDisclaimers", "MenuDisclaimer", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MenuScreenCopy {
        public static final int $stable = 8;

        @Nullable
        private final MenuCategories categories;

        @Nullable
        private final MenuDisclaimers disclaimers;

        @Nullable
        private final MenuErrors errors;

        @Nullable
        private final Map<String, MenuErrorCopy> getMenuErrors;

        @Nullable
        private final String header;

        @Nullable
        private final MenuItem item;

        @Nullable
        private final LocationClosed locationClosed;

        @Nullable
        private final MaxOrdersErrorsCopy maxOrdersErrors;

        @Nullable
        private final MenuPickupTime pickupTime;

        @Nullable
        private final MenuSpecialEvent specialEvent;

        @Nullable
        private final MenuSubMenu submenu;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuCategories;", "", "<init>", "()V", "seeAllCategoryCta", "", "getSeeAllCategoryCta", "()Ljava/lang/String;", "emptySubCategoryCta", "getEmptySubCategoryCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuCategories {
            public static final int $stable = 0;

            @Nullable
            private final String emptySubCategoryCta;

            @Nullable
            private final String seeAllCategoryCta;

            @Nullable
            public final String getEmptySubCategoryCta() {
                return this.emptySubCategoryCta;
            }

            @Nullable
            public final String getSeeAllCategoryCta() {
                return this.seeAllCategoryCta;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuDisclaimer;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuDisclaimer {
            public static final int $stable = 0;

            @Nullable
            private final String message;

            @Nullable
            private final String title;

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuDisclaimers;", "", "<init>", "()V", "mickeyCheck", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuDisclaimer;", "getMickeyCheck", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuDisclaimer;", "allergies", "", "getAllergies", "()Ljava/util/List;", "specialDietaryRestaurant", "getSpecialDietaryRestaurant", "allergyProcessRestaurant", "getAllergyProcessRestaurant", "cookToOrder", "getCookToOrder", "merchAllergies", "getMerchAllergies", "plantBased", "getPlantBased", "alcohol", "getAlcohol", "salesTax", "getSalesTax", "salesTaxIncluded", "getSalesTaxIncluded", "dinePlan", "getDinePlan", "merchDinePlan", "getMerchDinePlan", "prop65Alcohol", "getProp65Alcohol", "prop65Restaurant", "getProp65Restaurant", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuDisclaimers {
            public static final int $stable = 8;

            @Nullable
            private final MenuDisclaimer alcohol;

            @Nullable
            private final List<MenuDisclaimer> allergies;

            @Nullable
            private final MenuDisclaimer allergyProcessRestaurant;

            @Nullable
            private final MenuDisclaimer cookToOrder;

            @Nullable
            private final MenuDisclaimer dinePlan;

            @Nullable
            private final MenuDisclaimer merchAllergies;

            @Nullable
            private final MenuDisclaimer merchDinePlan;

            @Nullable
            private final MenuDisclaimer mickeyCheck;

            @Nullable
            private final MenuDisclaimer plantBased;

            @Nullable
            private final MenuDisclaimer prop65Alcohol;

            @Nullable
            private final MenuDisclaimer prop65Restaurant;

            @Nullable
            private final MenuDisclaimer salesTax;

            @Nullable
            private final MenuDisclaimer salesTaxIncluded;

            @Nullable
            private final MenuDisclaimer specialDietaryRestaurant;

            @Nullable
            public final MenuDisclaimer getAlcohol() {
                return this.alcohol;
            }

            @Nullable
            public final List<MenuDisclaimer> getAllergies() {
                return this.allergies;
            }

            @Nullable
            public final MenuDisclaimer getAllergyProcessRestaurant() {
                return this.allergyProcessRestaurant;
            }

            @Nullable
            public final MenuDisclaimer getCookToOrder() {
                return this.cookToOrder;
            }

            @Nullable
            public final MenuDisclaimer getDinePlan() {
                return this.dinePlan;
            }

            @Nullable
            public final MenuDisclaimer getMerchAllergies() {
                return this.merchAllergies;
            }

            @Nullable
            public final MenuDisclaimer getMerchDinePlan() {
                return this.merchDinePlan;
            }

            @Nullable
            public final MenuDisclaimer getMickeyCheck() {
                return this.mickeyCheck;
            }

            @Nullable
            public final MenuDisclaimer getPlantBased() {
                return this.plantBased;
            }

            @Nullable
            public final MenuDisclaimer getProp65Alcohol() {
                return this.prop65Alcohol;
            }

            @Nullable
            public final MenuDisclaimer getProp65Restaurant() {
                return this.prop65Restaurant;
            }

            @Nullable
            public final MenuDisclaimer getSalesTax() {
                return this.salesTax;
            }

            @Nullable
            public final MenuDisclaimer getSalesTaxIncluded() {
                return this.salesTaxIncluded;
            }

            @Nullable
            public final MenuDisclaimer getSpecialDietaryRestaurant() {
                return this.specialDietaryRestaurant;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuErrors;", "", "<init>", "()V", "sessionExpired", "", "getSessionExpired", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuErrors {
            public static final int $stable = 0;

            @Nullable
            private final String sessionExpired;

            @Nullable
            public final String getSessionExpired() {
                return this.sessionExpired;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuItem;", "", "<init>", "()V", "qualifiesAsSnack", "", "getQualifiesAsSnack", "()Ljava/lang/String;", "unavailable", "getUnavailable", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuItem {
            public static final int $stable = 0;

            @Nullable
            private final String qualifiesAsSnack;

            @Nullable
            private final String unavailable;

            @Nullable
            public final String getQualifiesAsSnack() {
                return this.qualifiesAsSnack;
            }

            @Nullable
            public final String getUnavailable() {
                return this.unavailable;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuPickupTime;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "format", "getFormat", "now", "getNow", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuPickupTime {
            public static final int $stable = 0;

            @Nullable
            private final String format;

            @Nullable
            private final String now;

            @Nullable
            private final String title;

            @Nullable
            public final String getFormat() {
                return this.format;
            }

            @Nullable
            public final String getNow() {
                return this.now;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuSpecialEvent;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "summary", "getSummary", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuSpecialEvent {
            public static final int $stable = 0;

            @Nullable
            private final String summary;

            @Nullable
            private final String title;

            @Nullable
            public final String getSummary() {
                return this.summary;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy$MenuSubMenu;", "", "<init>", "()V", "messageAction", "", "getMessageAction", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MenuSubMenu {
            public static final int $stable = 0;

            @Nullable
            private final String messageAction;

            @Nullable
            public final String getMessageAction() {
                return this.messageAction;
            }
        }

        @Nullable
        public final MenuCategories getCategories() {
            return this.categories;
        }

        @Nullable
        public final MenuDisclaimers getDisclaimers() {
            return this.disclaimers;
        }

        @Nullable
        public final MenuErrors getErrors() {
            return this.errors;
        }

        @Nullable
        public final Map<String, MenuErrorCopy> getGetMenuErrors() {
            return this.getMenuErrors;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final MenuItem getItem() {
            return this.item;
        }

        @Nullable
        public final LocationClosed getLocationClosed() {
            return this.locationClosed;
        }

        @Nullable
        public final MaxOrdersErrorsCopy getMaxOrdersErrors() {
            return this.maxOrdersErrors;
        }

        @Nullable
        public final MenuPickupTime getPickupTime() {
            return this.pickupTime;
        }

        @Nullable
        public final MenuSpecialEvent getSpecialEvent() {
            return this.specialEvent;
        }

        @Nullable
        public final MenuSubMenu getSubmenu() {
            return this.submenu;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$NewAPPSessionError;", "", "<init>", "()V", "newAPPSession", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorContent;", "getNewAPPSession", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorContent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NewAPPSessionError {
        public static final int $stable = 0;

        @Nullable
        private final ErrorContent newAPPSession;

        @Nullable
        public final ErrorContent getNewAPPSession() {
            return this.newAPPSession;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$NewArrivalWindow;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "subtitle", "getSubtitle", "footerTitle", "getFooterTitle", "primaryCta", "getPrimaryCta", "secondaryCta", "getSecondaryCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NewArrivalWindow {
        public static final int $stable = 0;

        @Nullable
        private final String footerTitle;

        @Nullable
        private final String primaryCta;

        @Nullable
        private final String secondaryCta;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String title;

        @Nullable
        public final String getFooterTitle() {
            return this.footerTitle;
        }

        @Nullable
        public final String getPrimaryCta() {
            return this.primaryCta;
        }

        @Nullable
        public final String getSecondaryCta() {
            return this.secondaryCta;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OfferDetailsScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OfferDetailsScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String header;

        @Nullable
        public final String getHeader() {
            return this.header;
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\t,-./01234B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u00065"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "doubleConfirmAlert", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DoubleConfirmAlertCopy;", "getDoubleConfirmAlert", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DoubleConfirmAlertCopy;", "paymentSummary", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsPaymentSummary;", "getPaymentSummary", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsPaymentSummary;", "dinePlanSummary", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsDinePlanSummary;", "getDinePlanSummary", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsDinePlanSummary;", "summaryOrder", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsSummaryOrder;", "getSummaryOrder", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsSummaryOrder;", "cancelDialog", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsCancelDialog;", "getCancelDialog", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsCancelDialog;", OrionCommonAnalyticsConstants.KEY_STATUS, "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsStatus;", "getStatus", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsStatus;", "notificationWarning", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsNotificationWarning;", "getNotificationWarning", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsNotificationWarning;", "errorMessages", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsErrorMessages;", "getErrorMessages", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsErrorMessages;", "autoVended", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$AutoVendedCopy;", "getAutoVended", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$AutoVendedCopy;", "OrderDetailsPaymentSummary", "OrderDetailsDinePlanSummary", "OrderDetailsSummaryOrder", "OrderDetailsCancelDialog", "OrderDetailsStatus", "OrderDetailsNotificationWarning", "OrderDetailsErrorMessages", "AutoVendedCopy", "AutoVendedErrorCopy", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrderDetailsScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final AutoVendedCopy autoVended;

        @Nullable
        private final OrderDetailsCancelDialog cancelDialog;

        @Nullable
        private final OrderDetailsDinePlanSummary dinePlanSummary;

        @Nullable
        private final DoubleConfirmAlertCopy doubleConfirmAlert;

        @Nullable
        private final OrderDetailsErrorMessages errorMessages;

        @Nullable
        private final String header;

        @Nullable
        private final OrderDetailsNotificationWarning notificationWarning;

        @Nullable
        private final OrderDetailsPaymentSummary paymentSummary;

        @Nullable
        private final OrderDetailsStatus status;

        @Nullable
        private final OrderDetailsSummaryOrder summaryOrder;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$AutoVendedCopy;", "", "<init>", "()V", "communicationsError", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$AutoVendedErrorCopy;", "getCommunicationsError", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$AutoVendedErrorCopy;", "maintenanceError", "getMaintenanceError", "inventoryError", "getInventoryError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AutoVendedCopy {
            public static final int $stable = 0;

            @Nullable
            private final AutoVendedErrorCopy communicationsError;

            @Nullable
            private final AutoVendedErrorCopy inventoryError;

            @Nullable
            private final AutoVendedErrorCopy maintenanceError;

            @Nullable
            public final AutoVendedErrorCopy getCommunicationsError() {
                return this.communicationsError;
            }

            @Nullable
            public final AutoVendedErrorCopy getInventoryError() {
                return this.inventoryError;
            }

            @Nullable
            public final AutoVendedErrorCopy getMaintenanceError() {
                return this.maintenanceError;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$AutoVendedErrorCopy;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AutoVendedErrorCopy {
            public static final int $stable = 0;

            @Nullable
            private final String description;

            @Nullable
            private final String title;

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsCancelDialog;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "positiveCTA", "getPositiveCTA", "negativeCTA", "getNegativeCTA", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderDetailsCancelDialog {
            public static final int $stable = 0;

            @Nullable
            private final String message;

            @Nullable
            private final String negativeCTA;

            @Nullable
            private final String positiveCTA;

            @Nullable
            private final String title;

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getNegativeCTA() {
                return this.negativeCTA;
            }

            @Nullable
            public final String getPositiveCTA() {
                return this.positiveCTA;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsDinePlanSummary;", "", "<init>", "()V", "titleTotal", "", "getTitleTotal", "()Ljava/lang/String;", "includedWithMeals", "getIncludedWithMeals", "doubleEntitlements", "getDoubleEntitlements", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderDetailsDinePlanSummary {
            public static final int $stable = 0;

            @Nullable
            private final String doubleEntitlements;

            @Nullable
            private final String includedWithMeals;

            @Nullable
            private final String titleTotal;

            @Nullable
            public final String getDoubleEntitlements() {
                return this.doubleEntitlements;
            }

            @Nullable
            public final String getIncludedWithMeals() {
                return this.includedWithMeals;
            }

            @Nullable
            public final String getTitleTotal() {
                return this.titleTotal;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsErrorMessages;", "", "<init>", "()V", "genericError", "", "getGenericError", "()Ljava/lang/String;", "serviceErrorRetryable", "getServiceErrorRetryable", "serviceUnavailable", "getServiceUnavailable", "invalidParameters", "getInvalidParameters", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderDetailsErrorMessages {
            public static final int $stable = 0;

            @Nullable
            private final String genericError;

            @Nullable
            private final String invalidParameters;

            @Nullable
            private final String serviceErrorRetryable;

            @Nullable
            private final String serviceUnavailable;

            @Nullable
            public final String getGenericError() {
                return this.genericError;
            }

            @Nullable
            public final String getInvalidParameters() {
                return this.invalidParameters;
            }

            @Nullable
            public final String getServiceErrorRetryable() {
                return this.serviceErrorRetryable;
            }

            @Nullable
            public final String getServiceUnavailable() {
                return this.serviceUnavailable;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsNotificationWarning;", "", "<init>", "()V", "message", "", "getMessage", "()Ljava/lang/String;", "settingsCta", "getSettingsCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderDetailsNotificationWarning {
            public static final int $stable = 0;

            @Nullable
            private final String message;

            @Nullable
            private final String settingsCta;

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getSettingsCta() {
                return this.settingsCta;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsPaymentSummary;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "placedOn", "getPlacedOn", "endingIn", "getEndingIn", "disneyGiftCard", "getDisneyGiftCard", "disneyRewardsCard", "getDisneyRewardsCard", "amountChargedWithApplePay", "getAmountChargedWithApplePay", "originalPrice", "getOriginalPrice", "tax", "getTax", "includedTax", "getIncludedTax", "totalPaymentDue", "getTotalPaymentDue", "totalPayment", "getTotalPayment", "pricesAreInUSD", "getPricesAreInUSD", "tapTermsAndConditions", "getTapTermsAndConditions", "totalDiscount", "getTotalDiscount", "subtotal", "getSubtotal", "preTaxSubtotal", "getPreTaxSubtotal", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderDetailsPaymentSummary {
            public static final int $stable = 0;

            @Nullable
            private final String amountChargedWithApplePay;

            @Nullable
            private final String disneyGiftCard;

            @Nullable
            private final String disneyRewardsCard;

            @Nullable
            private final String endingIn;

            @Nullable
            private final String includedTax;

            @Nullable
            private final String originalPrice;

            @Nullable
            private final String placedOn;

            @Nullable
            private final String preTaxSubtotal;

            @Nullable
            private final String pricesAreInUSD;

            @Nullable
            private final String subtotal;

            @Nullable
            private final String tapTermsAndConditions;

            @Nullable
            private final String tax;

            @Nullable
            private final String title;

            @Nullable
            private final String totalDiscount;

            @Nullable
            private final String totalPayment;

            @Nullable
            private final String totalPaymentDue;

            @Nullable
            public final String getAmountChargedWithApplePay() {
                return this.amountChargedWithApplePay;
            }

            @Nullable
            public final String getDisneyGiftCard() {
                return this.disneyGiftCard;
            }

            @Nullable
            public final String getDisneyRewardsCard() {
                return this.disneyRewardsCard;
            }

            @Nullable
            public final String getEndingIn() {
                return this.endingIn;
            }

            @Nullable
            public final String getIncludedTax() {
                return this.includedTax;
            }

            @Nullable
            public final String getOriginalPrice() {
                return this.originalPrice;
            }

            @Nullable
            public final String getPlacedOn() {
                return this.placedOn;
            }

            @Nullable
            public final String getPreTaxSubtotal() {
                return this.preTaxSubtotal;
            }

            @Nullable
            public final String getPricesAreInUSD() {
                return this.pricesAreInUSD;
            }

            @Nullable
            public final String getSubtotal() {
                return this.subtotal;
            }

            @Nullable
            public final String getTapTermsAndConditions() {
                return this.tapTermsAndConditions;
            }

            @Nullable
            public final String getTax() {
                return this.tax;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            public final String getTotalDiscount() {
                return this.totalDiscount;
            }

            @Nullable
            public final String getTotalPayment() {
                return this.totalPayment;
            }

            @Nullable
            public final String getTotalPaymentDue() {
                return this.totalPaymentDue;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsStatus;", "", "<init>", "()V", "arriveBefore", "", "getArriveBefore", "()Ljava/lang/String;", "labelOrderNumber", "getLabelOrderNumber", "pickupLocation", "getPickupLocation", "pullToRefreshMessage", "getPullToRefreshMessage", "pullToRefreshLastUpdate", "getPullToRefreshLastUpdate", "imHereCta", "getImHereCta", "changeArrivalWindowCta", "getChangeArrivalWindowCta", "cancelOrderCta", "getCancelOrderCta", "orderPlacedStatusText", "getOrderPlacedStatusText", "arrivalWindows", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsStatus$OrderDetailsStatusArrivalWindows;", "getArrivalWindows", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsStatus$OrderDetailsStatusArrivalWindows;", "OrderDetailsStatusArrivalWindows", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderDetailsStatus {
            public static final int $stable = 0;

            @Nullable
            private final OrderDetailsStatusArrivalWindows arrivalWindows;

            @Nullable
            private final String arriveBefore;

            @Nullable
            private final String cancelOrderCta;

            @Nullable
            private final String changeArrivalWindowCta;

            @Nullable
            private final String imHereCta;

            @Nullable
            private final String labelOrderNumber;

            @Nullable
            private final String orderPlacedStatusText;

            @Nullable
            private final String pickupLocation;

            @Nullable
            private final String pullToRefreshLastUpdate;

            @Nullable
            private final String pullToRefreshMessage;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsStatus$OrderDetailsStatusArrivalWindows;", "", "<init>", "()V", "expiredTitle", "", "getExpiredTitle", "()Ljava/lang/String;", "expiredSubtitle", "getExpiredSubtitle", "inactiveTitle", "getInactiveTitle", "inactiveSubtitle", "getInactiveSubtitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class OrderDetailsStatusArrivalWindows {
                public static final int $stable = 0;

                @Nullable
                private final String expiredSubtitle;

                @Nullable
                private final String expiredTitle;

                @Nullable
                private final String inactiveSubtitle;

                @Nullable
                private final String inactiveTitle;

                @Nullable
                public final String getExpiredSubtitle() {
                    return this.expiredSubtitle;
                }

                @Nullable
                public final String getExpiredTitle() {
                    return this.expiredTitle;
                }

                @Nullable
                public final String getInactiveSubtitle() {
                    return this.inactiveSubtitle;
                }

                @Nullable
                public final String getInactiveTitle() {
                    return this.inactiveTitle;
                }
            }

            @Nullable
            public final OrderDetailsStatusArrivalWindows getArrivalWindows() {
                return this.arrivalWindows;
            }

            @Nullable
            public final String getArriveBefore() {
                return this.arriveBefore;
            }

            @Nullable
            public final String getCancelOrderCta() {
                return this.cancelOrderCta;
            }

            @Nullable
            public final String getChangeArrivalWindowCta() {
                return this.changeArrivalWindowCta;
            }

            @Nullable
            public final String getImHereCta() {
                return this.imHereCta;
            }

            @Nullable
            public final String getLabelOrderNumber() {
                return this.labelOrderNumber;
            }

            @Nullable
            public final String getOrderPlacedStatusText() {
                return this.orderPlacedStatusText;
            }

            @Nullable
            public final String getPickupLocation() {
                return this.pickupLocation;
            }

            @Nullable
            public final String getPullToRefreshLastUpdate() {
                return this.pullToRefreshLastUpdate;
            }

            @Nullable
            public final String getPullToRefreshMessage() {
                return this.pullToRefreshMessage;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy$OrderDetailsSummaryOrder;", "", "<init>", "()V", "summaryForOrder", "", "getSummaryForOrder", "()Ljava/lang/String;", "itemSummary", "getItemSummary", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderDetailsSummaryOrder {
            public static final int $stable = 0;

            @Nullable
            private final String itemSummary;

            @Nullable
            private final String summaryForOrder;

            @Nullable
            public final String getItemSummary() {
                return this.itemSummary;
            }

            @Nullable
            public final String getSummaryForOrder() {
                return this.summaryForOrder;
            }
        }

        @Nullable
        public final AutoVendedCopy getAutoVended() {
            return this.autoVended;
        }

        @Nullable
        public final OrderDetailsCancelDialog getCancelDialog() {
            return this.cancelDialog;
        }

        @Nullable
        public final OrderDetailsDinePlanSummary getDinePlanSummary() {
            return this.dinePlanSummary;
        }

        @Nullable
        public final DoubleConfirmAlertCopy getDoubleConfirmAlert() {
            return this.doubleConfirmAlert;
        }

        @Nullable
        public final OrderDetailsErrorMessages getErrorMessages() {
            return this.errorMessages;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final OrderDetailsNotificationWarning getNotificationWarning() {
            return this.notificationWarning;
        }

        @Nullable
        public final OrderDetailsPaymentSummary getPaymentSummary() {
            return this.paymentSummary;
        }

        @Nullable
        public final OrderDetailsStatus getStatus() {
            return this.status;
        }

        @Nullable
        public final OrderDetailsSummaryOrder getSummaryOrder() {
            return this.summaryOrder;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0018\u0019\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "empty", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListEmpty;", "getEmpty", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListEmpty;", "headerGroup", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListHeaderGroup;", "getHeaderGroup", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListHeaderGroup;", "item", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListItem;", "getItem", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListItem;", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListErrors;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListErrors;", "OrderListEmpty", "OrderListHeaderGroup", "OrderListItem", "OrderListErrors", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrderListScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final OrderListEmpty empty;

        @Nullable
        private final OrderListErrors errors;

        @Nullable
        private final String header;

        @Nullable
        private final OrderListHeaderGroup headerGroup;

        @Nullable
        private final OrderListItem item;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListEmpty;", "", "<init>", "()V", "icon", "", "getIcon", "()Ljava/lang/String;", "title", "getTitle", "createCta", "getCreateCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderListEmpty {
            public static final int $stable = 0;

            @Nullable
            private final String createCta;

            @Nullable
            private final String icon;

            @Nullable
            private final String title;

            @Nullable
            public final String getCreateCta() {
                return this.createCta;
            }

            @Nullable
            public final String getIcon() {
                return this.icon;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListErrors;", "", "<init>", "()V", "bannerErrorTitle", "", "getBannerErrorTitle", "()Ljava/lang/String;", "bannerErrorMessage", "getBannerErrorMessage", "bannerErrorTimeOut", "getBannerErrorTimeOut", "servicesError", "getServicesError", "invalidParameters", "getInvalidParameters", "servicesUnavailable", "getServicesUnavailable", "cartValErrOrdersDisabled", "getCartValErrOrdersDisabled", "genericError", "getGenericError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderListErrors {
            public static final int $stable = 0;

            @Nullable
            private final String bannerErrorMessage;

            @Nullable
            private final String bannerErrorTimeOut;

            @Nullable
            private final String bannerErrorTitle;

            @Nullable
            private final String cartValErrOrdersDisabled;

            @Nullable
            private final String genericError;

            @Nullable
            private final String invalidParameters;

            @Nullable
            private final String servicesError;

            @Nullable
            private final String servicesUnavailable;

            @Nullable
            public final String getBannerErrorMessage() {
                return this.bannerErrorMessage;
            }

            @Nullable
            public final String getBannerErrorTimeOut() {
                return this.bannerErrorTimeOut;
            }

            @Nullable
            public final String getBannerErrorTitle() {
                return this.bannerErrorTitle;
            }

            @Nullable
            public final String getCartValErrOrdersDisabled() {
                return this.cartValErrOrdersDisabled;
            }

            @Nullable
            public final String getGenericError() {
                return this.genericError;
            }

            @Nullable
            public final String getInvalidParameters() {
                return this.invalidParameters;
            }

            @Nullable
            public final String getServicesError() {
                return this.servicesError;
            }

            @Nullable
            public final String getServicesUnavailable() {
                return this.servicesUnavailable;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListHeaderGroup;", "", "<init>", "()V", "upcoming", "", "getUpcoming", "()Ljava/lang/String;", "past", "getPast", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderListHeaderGroup {
            public static final int $stable = 0;

            @Nullable
            private final String past;

            @Nullable
            private final String upcoming;

            @Nullable
            public final String getPast() {
                return this.past;
            }

            @Nullable
            public final String getUpcoming() {
                return this.upcoming;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy$OrderListItem;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "headerIcon", "getHeaderIcon", "arriveBetween", "getArriveBetween", "arrivalExpired", "getArrivalExpired", "imHereCta", "getImHereCta", "viewMyOrderDetailsCta", "getViewMyOrderDetailsCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OrderListItem {
            public static final int $stable = 0;

            @Nullable
            private final String arrivalExpired;

            @Nullable
            private final String arriveBetween;

            @Nullable
            private final String header;

            @Nullable
            private final String headerIcon;

            @Nullable
            private final String imHereCta;

            @Nullable
            private final String viewMyOrderDetailsCta;

            @Nullable
            public final String getArrivalExpired() {
                return this.arrivalExpired;
            }

            @Nullable
            public final String getArriveBetween() {
                return this.arriveBetween;
            }

            @Nullable
            public final String getHeader() {
                return this.header;
            }

            @Nullable
            public final String getHeaderIcon() {
                return this.headerIcon;
            }

            @Nullable
            public final String getImHereCta() {
                return this.imHereCta;
            }

            @Nullable
            public final String getViewMyOrderDetailsCta() {
                return this.viewMyOrderDetailsCta;
            }
        }

        @Nullable
        public final OrderListEmpty getEmpty() {
            return this.empty;
        }

        @Nullable
        public final OrderListErrors getErrors() {
            return this.errors;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final OrderListHeaderGroup getHeaderGroup() {
            return this.headerGroup;
        }

        @Nullable
        public final OrderListItem getItem() {
            return this.item;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderSummaryDinningPlanCopy;", "", "<init>", "()V", "diningPlanTotalLabel", "", "getDiningPlanTotalLabel", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrderSummaryDinningPlanCopy {
        public static final int $stable = 0;

        @Nullable
        private final String diningPlanTotalLabel;

        @Nullable
        public final String getDiningPlanTotalLabel() {
            return this.diningPlanTotalLabel;
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0013R\u0013\u0010*\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0013R\u0013\u0010,\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0013R\u0013\u0010.\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0013R\u0013\u00100\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0013R\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderSummaryScreenCopy;", "", "<init>", "()V", "disneyVisaDisclaimers", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$VisaDisclaimer;", "getDisneyVisaDisclaimers", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$VisaDisclaimer;", "sipAndSavor", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SipAndSavor;", "getSipAndSavor", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SipAndSavor;", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$NewAPPSessionError;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$NewAPPSessionError;", "alcoholCheck", "", "getAlcoholCheck", "()Ljava/lang/String;", "diningPlan", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderSummaryDinningPlanCopy;", "getDiningPlan", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderSummaryDinningPlanCopy;", "paymentSummary", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$PaymentSummary;", "getPaymentSummary", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$PaymentSummary;", "currentPromotions", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotions;", "getCurrentPromotions", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotions;", "promoCodes", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$PromoCodes;", "getPromoCodes", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$PromoCodes;", "discountFaq", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiscountFaq;", "getDiscountFaq", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiscountFaq;", "genericErrorLoadingInformation", "getGenericErrorLoadingInformation", "cardsProcessingFailure", "getCardsProcessingFailure", "purchaseCta", "getPurchaseCta", "singularNumberOfItems", "getSingularNumberOfItems", "pluralNumberOfItems", "getPluralNumberOfItems", "errorBanner", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorCodeBanner;", "getErrorBanner", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorCodeBanner;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrderSummaryScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String alcoholCheck;

        @Nullable
        private final String cardsProcessingFailure;

        @Nullable
        private final CurrentPromotions currentPromotions;

        @Nullable
        private final OrderSummaryDinningPlanCopy diningPlan;

        @Nullable
        private final DiscountFaq discountFaq;

        @Nullable
        private final VisaDisclaimer disneyVisaDisclaimers;

        @Nullable
        private final ErrorCodeBanner errorBanner;

        @Nullable
        private final NewAPPSessionError errors;

        @Nullable
        private final String genericErrorLoadingInformation;

        @Nullable
        private final PaymentSummary paymentSummary;

        @Nullable
        private final String pluralNumberOfItems;

        @Nullable
        private final PromoCodes promoCodes;

        @Nullable
        private final String purchaseCta;

        @Nullable
        private final String singularNumberOfItems;

        @Nullable
        private final SipAndSavor sipAndSavor;

        @Nullable
        public final String getAlcoholCheck() {
            return this.alcoholCheck;
        }

        @Nullable
        public final String getCardsProcessingFailure() {
            return this.cardsProcessingFailure;
        }

        @Nullable
        public final CurrentPromotions getCurrentPromotions() {
            return this.currentPromotions;
        }

        @Nullable
        public final OrderSummaryDinningPlanCopy getDiningPlan() {
            return this.diningPlan;
        }

        @Nullable
        public final DiscountFaq getDiscountFaq() {
            return this.discountFaq;
        }

        @Nullable
        public final VisaDisclaimer getDisneyVisaDisclaimers() {
            return this.disneyVisaDisclaimers;
        }

        @Nullable
        public final ErrorCodeBanner getErrorBanner() {
            return this.errorBanner;
        }

        @Nullable
        public final NewAPPSessionError getErrors() {
            return this.errors;
        }

        @Nullable
        public final String getGenericErrorLoadingInformation() {
            return this.genericErrorLoadingInformation;
        }

        @Nullable
        public final PaymentSummary getPaymentSummary() {
            return this.paymentSummary;
        }

        @Nullable
        public final String getPluralNumberOfItems() {
            return this.pluralNumberOfItems;
        }

        @Nullable
        public final PromoCodes getPromoCodes() {
            return this.promoCodes;
        }

        @Nullable
        public final String getPurchaseCta() {
            return this.purchaseCta;
        }

        @Nullable
        public final String getSingularNumberOfItems() {
            return this.singularNumberOfItems;
        }

        @Nullable
        public final SipAndSavor getSipAndSavor() {
            return this.sipAndSavor;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OtherSection;", "", "<init>", "()V", "color", "", "getColor", "()Ljava/lang/String;", "title", "getTitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OtherSection {
        public static final int $stable = 0;

        @Nullable
        private final String color;

        @Nullable
        private final String title;

        @Nullable
        public final String getColor() {
            return this.color;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$PaymentSummary;", "", "<init>", "()V", "paymentMethodsHeader", "", "getPaymentMethodsHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PaymentSummary {
        public static final int $stable = 0;

        @Nullable
        private final String paymentMethodsHeader;

        @Nullable
        public final String getPaymentMethodsHeader() {
            return this.paymentMethodsHeader;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ProductDetailScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "noThanksModifier", "getNoThanksModifier", "addModifier", "getAddModifier", "allergyFriendlyTitle", "getAllergyFriendlyTitle", "allergyFriendlyDescription", "getAllergyFriendlyDescription", "beverageDescription", "getBeverageDescription", "requiredModifierMessage", "getRequiredModifierMessage", "requiredModifierTitle", "getRequiredModifierTitle", "update", "getUpdate", "add", "getAdd", "addToOrder", "getAddToOrder", "customized", "getCustomized", "customSelection", "getCustomSelection", "addItemLoader", "getAddItemLoader", "quantityStepperHeader", "getQuantityStepperHeader", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProductDetailScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String add;

        @Nullable
        private final String addItemLoader;

        @Nullable
        private final String addModifier;

        @Nullable
        private final String addToOrder;

        @Nullable
        private final String allergyFriendlyDescription;

        @Nullable
        private final String allergyFriendlyTitle;

        @Nullable
        private final String beverageDescription;

        @Nullable
        private final String customSelection;

        @Nullable
        private final String customized;

        @Nullable
        private final String header;

        @Nullable
        private final String noThanksModifier;

        @Nullable
        private final String quantityStepperHeader;

        @Nullable
        private final String requiredModifierMessage;

        @Nullable
        private final String requiredModifierTitle;

        @Nullable
        private final String update;

        @Nullable
        public final String getAdd() {
            return this.add;
        }

        @Nullable
        public final String getAddItemLoader() {
            return this.addItemLoader;
        }

        @Nullable
        public final String getAddModifier() {
            return this.addModifier;
        }

        @Nullable
        public final String getAddToOrder() {
            return this.addToOrder;
        }

        @Nullable
        public final String getAllergyFriendlyDescription() {
            return this.allergyFriendlyDescription;
        }

        @Nullable
        public final String getAllergyFriendlyTitle() {
            return this.allergyFriendlyTitle;
        }

        @Nullable
        public final String getBeverageDescription() {
            return this.beverageDescription;
        }

        @Nullable
        public final String getCustomSelection() {
            return this.customSelection;
        }

        @Nullable
        public final String getCustomized() {
            return this.customized;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getNoThanksModifier() {
            return this.noThanksModifier;
        }

        @Nullable
        public final String getQuantityStepperHeader() {
            return this.quantityStepperHeader;
        }

        @Nullable
        public final String getRequiredModifierMessage() {
            return this.requiredModifierMessage;
        }

        @Nullable
        public final String getRequiredModifierTitle() {
            return this.requiredModifierTitle;
        }

        @Nullable
        public final String getUpdate() {
            return this.update;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$PromoCodes;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "inputHint", "getInputHint", "invalidCode", "getInvalidCode", "errorCode", "getErrorCode", "nonEligibleCode", "getNonEligibleCode", "viewOfferCta", "getViewOfferCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PromoCodes {
        public static final int $stable = 0;

        @Nullable
        private final String errorCode;

        @Nullable
        private final String inputHint;

        @Nullable
        private final String invalidCode;

        @Nullable
        private final String nonEligibleCode;

        @Nullable
        private final String title;

        @Nullable
        private final String viewOfferCta;

        @Nullable
        public final String getErrorCode() {
            return this.errorCode;
        }

        @Nullable
        public final String getInputHint() {
            return this.inputHint;
        }

        @Nullable
        public final String getInvalidCode() {
            return this.invalidCode;
        }

        @Nullable
        public final String getNonEligibleCode() {
            return this.nonEligibleCode;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getViewOfferCta() {
            return this.viewOfferCta;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RecommendArrivalWindowScreenCopy;", "", "<init>", "()V", "newArrivalWindow", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$NewArrivalWindow;", "getNewArrivalWindow", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$NewArrivalWindow;", "unavailableArrivalWindow", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$UnavailableArrivalWindow;", "getUnavailableArrivalWindow", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$UnavailableArrivalWindow;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RecommendArrivalWindowScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final NewArrivalWindow newArrivalWindow;

        @Nullable
        private final UnavailableArrivalWindow unavailableArrivalWindow;

        @Nullable
        public final NewArrivalWindow getNewArrivalWindow() {
            return this.newArrivalWindow;
        }

        @Nullable
        public final UnavailableArrivalWindow getUnavailableArrivalWindow() {
            return this.unavailableArrivalWindow;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RemoveCartEntryDialog;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "cancelCTA", "getCancelCTA", "removeCTA", "getRemoveCTA", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RemoveCartEntryDialog {
        public static final int $stable = 0;

        @Nullable
        private final String cancelCTA;

        @Nullable
        private final String removeCTA;

        @Nullable
        private final String title;

        @Nullable
        public final String getCancelCTA() {
            return this.cancelCTA;
        }

        @Nullable
        public final String getRemoveCTA() {
            return this.removeCTA;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListCopy;", "", "<init>", "()V", "arrivalTimeWindowBanner", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ArrivalTimeWindowBanner;", "getArrivalTimeWindowBanner", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ArrivalTimeWindowBanner;", "asapFilters", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AsapFilters;", "getAsapFilters", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AsapFilters;", "sectionItems", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SectionItems;", "getSectionItems", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SectionItems;", "sections", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListSections;", "getSections", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListSections;", "sflFilters", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SlfFilters;", "getSflFilters", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SlfFilters;", "title", "", "getTitle", "()Ljava/lang/String;", "subtitle", "getSubtitle", "quickFiltersTitle", "getQuickFiltersTitle", "toggles", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListToggles;", "getToggles", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ListToggles;", "geolocation", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$GeolocationCopy;", "getGeolocation", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$GeolocationCopy;", "errors", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListErrors;", "getErrors", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListErrors;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RestaurantListCopy {
        public static final int $stable = 8;

        @Nullable
        private final ArrivalTimeWindowBanner arrivalTimeWindowBanner;

        @Nullable
        private final AsapFilters asapFilters;

        @Nullable
        private final RestaurantListErrors errors;

        @Nullable
        private final GeolocationCopy geolocation;

        @Nullable
        private final String quickFiltersTitle;

        @Nullable
        private final SectionItems sectionItems;

        @Nullable
        private final ListSections sections;

        @Nullable
        private final SlfFilters sflFilters;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String title;

        @Nullable
        private final ListToggles toggles;

        @Nullable
        public final ArrivalTimeWindowBanner getArrivalTimeWindowBanner() {
            return this.arrivalTimeWindowBanner;
        }

        @Nullable
        public final AsapFilters getAsapFilters() {
            return this.asapFilters;
        }

        @Nullable
        public final RestaurantListErrors getErrors() {
            return this.errors;
        }

        @Nullable
        public final GeolocationCopy getGeolocation() {
            return this.geolocation;
        }

        @Nullable
        public final String getQuickFiltersTitle() {
            return this.quickFiltersTitle;
        }

        @Nullable
        public final SectionItems getSectionItems() {
            return this.sectionItems;
        }

        @Nullable
        public final ListSections getSections() {
            return this.sections;
        }

        @Nullable
        public final SlfFilters getSflFilters() {
            return this.sflFilters;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final ListToggles getToggles() {
            return this.toggles;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListErrors;", "", "<init>", "()V", "initialization", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorCopy;", "getInitialization", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ErrorCopy;", "freezeArrivalTimeWindow", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FreezeArrivalTimeWindowErrorCopy;", "getFreezeArrivalTimeWindow", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FreezeArrivalTimeWindowErrorCopy;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RestaurantListErrors {
        public static final int $stable = 0;

        @Nullable
        private final FreezeArrivalTimeWindowErrorCopy freezeArrivalTimeWindow;

        @Nullable
        private final ErrorCopy initialization;

        @Nullable
        public final FreezeArrivalTimeWindowErrorCopy getFreezeArrivalTimeWindow() {
            return this.freezeArrivalTimeWindow;
        }

        @Nullable
        public final ErrorCopy getInitialization() {
            return this.initialization;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantMapCopy;", "", "<init>", "()V", "viewFilters", "", "getViewFilters", "()Ljava/lang/String;", "hideFilters", "getHideFilters", "showList", "getShowList", "quickFiltersTitle", "getQuickFiltersTitle", "bubble", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MapBubble;", "getBubble", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MapBubble;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RestaurantMapCopy {
        public static final int $stable = 0;

        @Nullable
        private final MapBubble bubble;

        @Nullable
        private final String hideFilters;

        @Nullable
        private final String quickFiltersTitle;

        @Nullable
        private final String showList;

        @Nullable
        private final String viewFilters;

        @Nullable
        public final MapBubble getBubble() {
            return this.bubble;
        }

        @Nullable
        public final String getHideFilters() {
            return this.hideFilters;
        }

        @Nullable
        public final String getQuickFiltersTitle() {
            return this.quickFiltersTitle;
        }

        @Nullable
        public final String getShowList() {
            return this.showList;
        }

        @Nullable
        public final String getViewFilters() {
            return this.viewFilters;
        }
    }

    @Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u000109¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010<\u001a\u0004\u0018\u00010=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010@\u001a\u0004\u0018\u00010A¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010D\u001a\u0004\u0018\u00010E¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010H\u001a\u0004\u0018\u00010I¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010L\u001a\u0004\u0018\u00010M¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0013\u0010P\u001a\u0004\u0018\u00010Q¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010T\u001a\u0004\u0018\u00010U¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0013\u0010X\u001a\u0004\u0018\u00010Y¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Screens;", "", "<init>", "()V", "orderSummary", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderSummaryScreenCopy;", "getOrderSummary", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderSummaryScreenCopy;", MenuListFragment.MENU, "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy;", "getMenu", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MenuScreenCopy;", "restaurantList", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListCopy;", "getRestaurantList", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListCopy;", "map", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantMapCopy;", "getMap", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantMapCopy;", "mediaStory", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MediaStory;", "getMediaStory", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$MediaStory;", "filterSheet", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FilterSheetCopy;", "getFilterSheet", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FilterSheetCopy;", "orderDetails", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy;", "getOrderDetails", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderDetailsScreenCopy;", "cart", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartScreenCopy;", "getCart", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartScreenCopy;", "cartDinePlan", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDinePlanCopy;", "getCartDinePlan", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CartDinePlanCopy;", "recommendedArrivalWindow", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RecommendArrivalWindowScreenCopy;", "getRecommendedArrivalWindow", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RecommendArrivalWindowScreenCopy;", "finderDetails", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FinderDetailsCopy;", "getFinderDetails", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$FinderDetailsCopy;", "productDetails", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ProductDetailScreenCopy;", "getProductDetails", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ProductDetailScreenCopy;", "orderList", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy;", "getOrderList", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OrderListScreenCopy;", "buildYourOrder", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy;", "getBuildYourOrder", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$BuildYourOrderScreenCopy;", "dinePlan", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy;", "getDinePlan", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DinePlanScreenCopy;", "diningMenu", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiningMenuScreenCopy;", "getDiningMenu", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DiningMenuScreenCopy;", "changeArrivalWindow", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy;", "getChangeArrivalWindow", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$ChangeArrivalTimeWindowScreenCopy;", "currentPromotions", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy;", "getCurrentPromotions", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$CurrentPromotionsScreenCopy;", "offerDetails", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OfferDetailsScreenCopy;", "getOfferDetails", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$OfferDetailsScreenCopy;", "timeUp", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$TimeUpScreenCopy;", "getTimeUp", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$TimeUpScreenCopy;", "inventoryCheck", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$InventoryCheck;", "getInventoryCheck", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$InventoryCheck;", "alcoholWarning", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AlcoholWarningScreenCopy;", "getAlcoholWarning", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AlcoholWarningScreenCopy;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Screens {
        public static final int $stable = 8;

        @Nullable
        private final AlcoholWarningScreenCopy alcoholWarning;

        @Nullable
        private final BuildYourOrderScreenCopy buildYourOrder;

        @Nullable
        private final CartScreenCopy cart;

        @Nullable
        private final CartDinePlanCopy cartDinePlan;

        @Nullable
        private final ChangeArrivalTimeWindowScreenCopy changeArrivalWindow;

        @Nullable
        private final CurrentPromotionsScreenCopy currentPromotions;

        @Nullable
        private final DinePlanScreenCopy dinePlan;

        @Nullable
        private final DiningMenuScreenCopy diningMenu;

        @Nullable
        private final FilterSheetCopy filterSheet;

        @Nullable
        private final FinderDetailsCopy finderDetails;

        @Nullable
        private final InventoryCheck inventoryCheck;

        @Nullable
        private final RestaurantMapCopy map;

        @Nullable
        private final MediaStory mediaStory;

        @Nullable
        private final MenuScreenCopy menu;

        @Nullable
        private final OfferDetailsScreenCopy offerDetails;

        @Nullable
        private final OrderDetailsScreenCopy orderDetails;

        @Nullable
        private final OrderListScreenCopy orderList;

        @Nullable
        private final OrderSummaryScreenCopy orderSummary;

        @Nullable
        private final ProductDetailScreenCopy productDetails;

        @Nullable
        private final RecommendArrivalWindowScreenCopy recommendedArrivalWindow;

        @Nullable
        private final RestaurantListCopy restaurantList;

        @Nullable
        private final TimeUpScreenCopy timeUp;

        @Nullable
        public final AlcoholWarningScreenCopy getAlcoholWarning() {
            return this.alcoholWarning;
        }

        @Nullable
        public final BuildYourOrderScreenCopy getBuildYourOrder() {
            return this.buildYourOrder;
        }

        @Nullable
        public final CartScreenCopy getCart() {
            return this.cart;
        }

        @Nullable
        public final CartDinePlanCopy getCartDinePlan() {
            return this.cartDinePlan;
        }

        @Nullable
        public final ChangeArrivalTimeWindowScreenCopy getChangeArrivalWindow() {
            return this.changeArrivalWindow;
        }

        @Nullable
        public final CurrentPromotionsScreenCopy getCurrentPromotions() {
            return this.currentPromotions;
        }

        @Nullable
        public final DinePlanScreenCopy getDinePlan() {
            return this.dinePlan;
        }

        @Nullable
        public final DiningMenuScreenCopy getDiningMenu() {
            return this.diningMenu;
        }

        @Nullable
        public final FilterSheetCopy getFilterSheet() {
            return this.filterSheet;
        }

        @Nullable
        public final FinderDetailsCopy getFinderDetails() {
            return this.finderDetails;
        }

        @Nullable
        public final InventoryCheck getInventoryCheck() {
            return this.inventoryCheck;
        }

        @Nullable
        public final RestaurantMapCopy getMap() {
            return this.map;
        }

        @Nullable
        public final MediaStory getMediaStory() {
            return this.mediaStory;
        }

        @Nullable
        public final MenuScreenCopy getMenu() {
            return this.menu;
        }

        @Nullable
        public final OfferDetailsScreenCopy getOfferDetails() {
            return this.offerDetails;
        }

        @Nullable
        public final OrderDetailsScreenCopy getOrderDetails() {
            return this.orderDetails;
        }

        @Nullable
        public final OrderListScreenCopy getOrderList() {
            return this.orderList;
        }

        @Nullable
        public final OrderSummaryScreenCopy getOrderSummary() {
            return this.orderSummary;
        }

        @Nullable
        public final ProductDetailScreenCopy getProductDetails() {
            return this.productDetails;
        }

        @Nullable
        public final RecommendArrivalWindowScreenCopy getRecommendedArrivalWindow() {
            return this.recommendedArrivalWindow;
        }

        @Nullable
        public final RestaurantListCopy getRestaurantList() {
            return this.restaurantList;
        }

        @Nullable
        public final TimeUpScreenCopy getTimeUp() {
            return this.timeUp;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SectionItemUnits;", "", "<init>", "()V", "miles", "", "getMiles", "()Ljava/lang/String;", "feet", "getFeet", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SectionItemUnits {
        public static final int $stable = 0;

        @Nullable
        private final String feet;

        @Nullable
        private final String miles;

        @Nullable
        public final String getFeet() {
            return this.feet;
        }

        @Nullable
        public final String getMiles() {
            return this.miles;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SectionItems;", "", "<init>", "()V", "proximityFeetUnitThreshold", "", "getProximityFeetUnitThreshold", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "asap", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AsapSectionItem;", "getAsap", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$AsapSectionItem;", "sfl", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SlfItem;", "getSfl", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SlfItem;", "unavailable", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Unavailable;", "getUnavailable", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Unavailable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SectionItems {
        public static final int $stable = 0;

        @Nullable
        private final AsapSectionItem asap;

        @Nullable
        private final Integer proximityFeetUnitThreshold;

        @Nullable
        private final SlfItem sfl;

        @Nullable
        private final Unavailable unavailable;

        @Nullable
        public final AsapSectionItem getAsap() {
            return this.asap;
        }

        @Nullable
        public final Integer getProximityFeetUnitThreshold() {
            return this.proximityFeetUnitThreshold;
        }

        @Nullable
        public final SlfItem getSfl() {
            return this.sfl;
        }

        @Nullable
        public final Unavailable getUnavailable() {
            return this.unavailable;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SipAndSavor;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "body", "getBody", "linkText", "getLinkText", "ctaText", "getCtaText", "learnMoreDescription", "getLearnMoreDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SipAndSavor {
        public static final int $stable = 0;

        @Nullable
        private final String body;

        @Nullable
        private final String ctaText;

        @Nullable
        private final String header;

        @Nullable
        private final String learnMoreDescription;

        @Nullable
        private final String linkText;

        @Nullable
        public final String getBody() {
            return this.body;
        }

        @Nullable
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getLearnMoreDescription() {
            return this.learnMoreDescription;
        }

        @Nullable
        public final String getLinkText() {
            return this.linkText;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SlfFilters;", "", "<init>", "()V", "resorts", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Filter;", "getResorts", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Filter;", "themePark", "getThemePark", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SlfFilters {
        public static final int $stable = 0;

        @Nullable
        private final Filter resorts;

        @Nullable
        private final Filter themePark;

        @Nullable
        public final Filter getResorts() {
            return this.resorts;
        }

        @Nullable
        public final Filter getThemePark() {
            return this.themePark;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SlfItem;", "", "<init>", "()V", "detailCopy", "", "getDetailCopy", "()Ljava/lang/String;", "detailCopyBoldPart", "getDetailCopyBoldPart", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SlfItem {
        public static final int $stable = 0;

        @Nullable
        private final String detailCopy;

        @Nullable
        private final String detailCopyBoldPart;

        @Nullable
        public final String getDetailCopy() {
            return this.detailCopy;
        }

        @Nullable
        public final String getDetailCopyBoldPart() {
            return this.detailCopyBoldPart;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SubHeaderSuffixesSection;", "", "<init>", "()V", "singularSuffix", "", "getSingularSuffix", "()Ljava/lang/String;", "pluralSuffix", "getPluralSuffix", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubHeaderSuffixesSection {
        public static final int $stable = 0;

        @Nullable
        private final String pluralSuffix;

        @Nullable
        private final String singularSuffix;

        @Nullable
        public final String getPluralSuffix() {
            return this.pluralSuffix;
        }

        @Nullable
        public final String getSingularSuffix() {
            return this.singularSuffix;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SwipeToRemove;", "", "<init>", "()V", "removeCTA", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SwipeToRemoveCTA;", "getRemoveCTA", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SwipeToRemoveCTA;", "modifyCTA", "getModifyCTA", "deleteCTA", "getDeleteCTA", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SwipeToRemove {
        public static final int $stable = 0;

        @Nullable
        private final SwipeToRemoveCTA deleteCTA;

        @Nullable
        private final SwipeToRemoveCTA modifyCTA;

        @Nullable
        private final SwipeToRemoveCTA removeCTA;

        @Nullable
        public final SwipeToRemoveCTA getDeleteCTA() {
            return this.deleteCTA;
        }

        @Nullable
        public final SwipeToRemoveCTA getModifyCTA() {
            return this.modifyCTA;
        }

        @Nullable
        public final SwipeToRemoveCTA getRemoveCTA() {
            return this.removeCTA;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$SwipeToRemoveCTA;", "", "<init>", "()V", "icon", "", "getIcon", "()Ljava/lang/String;", "text", "getText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SwipeToRemoveCTA {
        public static final int $stable = 0;

        @Nullable
        private final String icon;

        @Nullable
        private final String text;

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$TimeUpScreenCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "body", "getBody", "cta", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TimeUpScreenCopy {
        public static final int $stable = 0;

        @Nullable
        private final String body;

        @Nullable
        private final String cta;

        @Nullable
        private final String header;

        @Nullable
        public final String getBody() {
            return this.body;
        }

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Unavailable;", "", "<init>", "()V", "noArrivalWindowsCopy", "", "getNoArrivalWindowsCopy", "()Ljava/lang/String;", "noArrivalWindowsIcon", "getNoArrivalWindowsIcon", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unavailable {
        public static final int $stable = 0;

        @Nullable
        private final String noArrivalWindowsCopy;

        @Nullable
        private final String noArrivalWindowsIcon;

        @Nullable
        public final String getNoArrivalWindowsCopy() {
            return this.noArrivalWindowsCopy;
        }

        @Nullable
        public final String getNoArrivalWindowsIcon() {
            return this.noArrivalWindowsIcon;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$UnavailableArrivalWindow;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "subtitle", "getSubtitle", "primaryCta", "getPrimaryCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnavailableArrivalWindow {
        public static final int $stable = 0;

        @Nullable
        private final String primaryCta;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String title;

        @Nullable
        public final String getPrimaryCta() {
            return this.primaryCta;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$VisaDisclaimer;", "", "<init>", "()V", "fnb", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DisneyVisaDisclaimer;", "getFnb", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$DisneyVisaDisclaimer;", "merch", "getMerch", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VisaDisclaimer {
        public static final int $stable = 0;

        @Nullable
        private final DisneyVisaDisclaimer fnb;

        @Nullable
        private final DisneyVisaDisclaimer merch;

        @Nullable
        public final DisneyVisaDisclaimer getFnb() {
            return this.fnb;
        }

        @Nullable
        public final DisneyVisaDisclaimer getMerch() {
            return this.merch;
        }
    }

    @Nullable
    public final Screens getScreens() {
        return this.screens;
    }
}
