package com.disney.wdpro.opp.dine.common;

import android.location.Location;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.restaurant.utils.AnalyticsResourceWrapper;
import com.disney.wdpro.opp.dine.ui.model.MenuFeaturedProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductRecyclerModel;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.google.common.base.l;
import com.google.common.base.y;
import dp.c;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppAnalyticsHelper {
    private static final String ACTION_ADB_INTERNAL = "LifetimeValueIncrease";
    private static final String ACTION_ADD_PROMO_CODE = "AddPromoCode";
    private static final String ACTION_APPLY_PROMO = "ApplyPromo";
    private static final String ACTION_ARRIVAL_WINDOW_LOAD = "ArrivalWindowLoad";
    private static final String ACTION_AWARENESS_NOTIFICATION = "GeoFenceSent";
    private static final String ACTION_AWARENESS_NOTIFICATION_CLICKED = "OPPNotificationOpen";
    private static final String ACTION_BACK = "Back";
    private static final String ACTION_CANCEL_MY_ORDER_CANCEL = "CancelMyOrder_Cancel";
    private static final String ACTION_CANCEL_MY_ORDER_CONFIRM = "CancelMyOrder_Confirm";
    private static final String ACTION_CANCEL_ORDER = "CancelOrder";
    private static final String ACTION_CART = "Cart";
    private static final String ACTION_CART_LOAD_TIME = "CartLoadTime";
    private static final String ACTION_CHANGE_ARRIVAL_WINDOW = "ChangeArrivalWindow";
    private static final String ACTION_CHOOSE_DINE_PLAN_OPTION = "ChooseDinePlanOption";
    private static final String ACTION_COLLAPSE_ORDER_SUMMARY = "CollapseOrderSummary";
    private static final String ACTION_DECREMENT_QUANTITY = "DecrementItem";
    private static final String ACTION_DELETE_ITEM = "DeleteItem";
    private static final String ACTION_DINE_PLAN_BALANCE_FAQ = "FAQ";
    private static final String ACTION_DISMISS_REFRESH_ARRIVAL = "DismissRefreshArrival";
    private static final String ACTION_EDIT_ITEM = "EditItem";
    private static final String ACTION_ENTER_BEACON = "Beacon";
    private static final String ACTION_ENTER_GEOFENCE = "GeoFence";
    private static final String ACTION_EXPAND_ORDER_SUMMARY = "ExpandOrderSummary";
    private static final String ACTION_FEATURED_ITEM = "FeaturedItem";
    private static final String ACTION_GEOLOCATION_CLOSE = "Close";
    private static final String ACTION_GEOLOCATION_DISMISS = "Dismiss";
    private static final String ACTION_GEOLOCATION_OPEN_SETTINGS = "OpenSettings";
    private static final String ACTION_GEOLOCATION_USER_SETTINGS = "User Settings";
    private static final String ACTION_IM_HERE = "ImHere";
    private static final String ACTION_IM_HERE_NOTIFICATION = "GeoFenceImHere";
    private static final String ACTION_INCREMENT_QUANTITY = "IncrementItem";
    private static final String ACTION_INPUT_PROMO_CODE = "InputPromoCode";
    private static final String ACTION_LEAVE_CANCEL = "Leave_Cancel";
    private static final String ACTION_LEAVE_CONFIRM = "Leave_Confirm";
    private static final String ACTION_MODIFY_ORDER = "ModifyOrder";
    private static final String ACTION_MODULE_CLICK = "ModuleClick";
    private static final String ACTION_MODULE_IMPRESSION = "ModuleImpression";
    private static final String ACTION_MORE_TIMES = "MoreTimes";
    private static final String ACTION_ORDER_FOOD = "OrderFood";
    private static final String ACTION_ORDER_PULL_TO_REFRESH = "MobileOrder_PullDownRefresh";
    public static final String ACTION_ORDER_TAP_STATUS = "MobileOrderTap_";
    private static final String ACTION_ORDER_TILE_CANCELLED = "OrderTileCancelled";
    private static final String ACTION_ORDER_TILE_EXPIRED = "OrderTileExpired";
    private static final String ACTION_ORDER_TILE_INACTIVE = "OrderTileInactive";
    private static final String ACTION_ORDER_TILE_PAST = "OrderTilePast";
    private static final String ACTION_ORDER_TILE_REFUNDED = "OrderTileRefunded";
    private static final String ACTION_ORDER_TILE_UPCOMING = "OrderTileUpcoming";
    private static final String ACTION_PACKAGING_OPTION = "PackagingOption";
    private static final String ACTION_PREPARE_MOBILE_ORDER_CANCEL = "PrepareMobileOrder_Cancel";
    public static final String ACTION_PURCHASE = "Purchase";
    private static final String ACTION_PURCHASE_EVENT_TICKET = "PurchaseEventTicket";
    private static final String ACTION_REFRESH_ARRIVAL_WINDOW = "RefreshArrival";
    private static final String ACTION_REMOVE_PROMO_CODE = "RemovePromoCode";
    private static final String ACTION_REVIEW_AND_PURCHASE = "ReviewandPurchase";
    private static final String ACTION_SAVE = "Save";
    private static final String ACTION_SCAN = "Scan";
    private static final String ACTION_SEE_ALL_CATEGORIES_BUTTON = "SeeAllCategories";
    private static final String ACTION_SEE_CURRENT_PROMOTIONS = "SeeCurrentPromotions";
    private static final String ACTION_SELECT_ANOTHER_LOCATION = "SelectAnotherLocation";
    private static final String ACTION_SELECT_ANOTHER_RESTAURANT = "SelectAnotherRestaurant";
    private static final String ACTION_SELECT_ITEM = "SelectItem";
    private static final String ACTION_SELECT_TIME = "SelectTime";
    private static final String ACTION_SIP_AND_SAVOR_APPLY = "GCSipandSavorApply";
    private static final String ACTION_SIP_AND_SAVOR_LEARN_MORE = "GCSipandSavorLearnMore";
    private static final String ACTION_SPECIAL_EVENT_CONTINUE = "Continue";
    private static final String ACTION_TIMES_UP_NEW_ORDER = "StartNewOrder";
    private static final String ACTION_TUTORIAL_START_ORDER = "StartOrder";
    private static final String ACTION_VIEW_DINE_PLAN_BALANCE = "ViewYourBalance";
    private static final String ACTION_VIEW_MENU = "ViewMenu";
    private static final String ACTION_VIEW_MY_ORDER = "ViewMyOrder";
    private static final String ACTION_VIEW_OFFER_DETAILS = "ViewOfferDetails";
    private static final String ACTION_VIEW_ON_MAP = "ViewOnMap";
    private static final String ACTION_VIEW_ON_MAP_RETURN_TO_LIST = "ReturnToList";
    private static final String ALERT_MESSAGE_KEY = "alert.message";
    private static final String ALERT_TITLE_KEY = "alert.title";
    private static final String ALERT_TYPE_KEY = "alert.type";
    private static final String ALPHANUMERIC_REGEX = "[^a-zA-Z0-9À-ú]";
    private static final String BEACON_MAJOR = "major";
    private static final String BEACON_MINOR = "minor";
    private static final String BEACON_UUID = "uuid";
    private static final String BOOKING_DIFFERENCE_KEY = "booking.difference";
    private static final String BOOKING_TIME_KEY = "booking.time";
    private static final String BOOKING_WINDOW_KEY = "booking.window";
    private static final String CAMPAIGN_KEY = "campaign";
    public static final String CART_ITEMS_KEY = "cartitems";
    private static final String CART_OPEN_KEY = "cartopen";
    private static final String CART_REMOVE_KEY = "cartremove";
    private static final String CART_VALUE_KEY = "cart.value";
    private static final String CATEGORY_NAME_MENU_SUFFIX = "Menu";
    private static final String COLON_VALUE_STRING_DELIMITER = ":";
    private static final String COMMA_VALUE_STRING = ",";
    private static final int COMMON_ONE_INT_VALUE = 1;
    private static final String COMMON_ONE_VALUE = "1";
    private static final String COMMON_ZERO_VALUE = "0";
    public static final String CONFIRMATION_KEY = "confirmation";
    private static final String DEEPLINK_KEY = "deeplink";
    private static final int DEFAULT_START_TIME = -1;
    private static final String DINE_PLAN_ACCEPTED = "dineplanaccepted";
    private static final String DINE_PLAN_KEY = "dineplan";
    private static final String DINE_PLAN_LOAD_TIME_KEY = "loadtime";
    private static final String DINE_PLAN_REMAINING = "dineplan.remaining";
    private static final String DINING_PLAN_KEY = "diningplan";
    private static final String DINING_RES_KEY = "diningres";
    private static final String DISCOUNT_CODE_KEY = "discount.code";
    private static final String ENTITY_TYPE_KEY = "entity.type";
    private static final String EVENT_NAME_KEY = "event_name";
    private static final String FOOD_CATEGORY_KEY = "food.category";
    private static final String FOOD_ITEM_KEY = "fooditem";
    private static final String GEOFENCE_KEY = "geofence";
    private static final String IMAGE_ORDER_KEY = "imageorder";
    private static final String INVALID_PROMO_VALUE = "InvalidPromo";
    public static final String LINK_CATEGORY_KEY = "link.category";
    private static final String LINK_CONTENT = "Content";
    private static final String LINK_PRIMARY_BUTTON = "PrimaryButton";
    private static final String LINK_SECONDARY_BUTTON = "SecondaryButton";
    public static final String LINK_TYPE_KEY = "link.type";
    private static final String LOCATION_KEY = "location";
    private static final String LTTV_AMOUNT_KEY = "lttv.amount";
    private static final String LTV_INCREASE_KEY = "ltv.increase";
    private static final String MAP = "Map";
    private static final String MEAL_PERIOD_KEY = "mealperiod";
    private static final String MENU_SUFFIX = "Menu";
    private static final String MOBILE_ORDER_KEY = "mobileorder";
    private static final String MOBILE_ORDER_VALUE = "MobileOrder";
    private static final int NOT_INITIATED = -1;
    private static final String NOW_VALUE_STRING = "Now";
    private static final long NO_ARRIVAL_WINDOW = -1;
    private static final String NO_ARRIVAL_WINDOWS = "na";
    public static final String ONE_SOURCE_ID_KEY = "onesourceid";
    private static final String ORDERS_ACTIVE_KEY = "orders.active";
    private static final String ORDERS_LOCATIONS_KEY = "orders.locations";
    private static final String ORDERS_TOTAL_KEY = "orders.total";
    public static final String PAGE_DETAIL_NAME_KEY = "page.detailname";
    public static final String PARK_KEY = "park";
    public static final String PRODUCTS_KEY = "&&products";
    private static final String PROMO_VALUE = "Promo";
    private static final String SCREEN_VARIANT_KEY = "screen.variant";
    private static final int SCREEN_VARIANT_SUCCESSFUL = 1;
    private static final int SCREEN_VARIANT_UNSUCCESSFUL = 0;
    private static final String SCROLL_SUFFIX = "Scroll";
    private static final String SEARCH_AVAILABILITY_KEY = "search.availability";
    private static final String SEARCH_RESULTS_KEY = "search.results";
    private static final String SEARCH_RESULTS_NUMBER_KEY = "search.results.number";
    private static final String SEGMENTATION_ID_ALL = "All";
    private static final String STATE_MOBILE_MERCH_LOCATION_REMINDER = "shop/permissions/mobilemerch/locationreminder";
    private static final String STATE_MOBILE_MERCH_TOO_FAR_AWAY_ERROR = "commerce/mobileorder/selecttime/error";
    private static final String STATE_OPP_ALLERGY_MENU = "tools/mobileorder/menu/subcategory/allergy";
    private static final String STATE_OPP_ARRIVAL_WINDOW_ERROR = "tools/mobileorder/arrivalerror";
    private static final String STATE_OPP_CART_INTERSTITIAL = "tools/mobileorder/cart/interstitial";
    private static final String STATE_OPP_CHANGE_ARRIVAL_WINDOW = "tools/mobileorder/order/detail/changearrival";
    private static final String STATE_OPP_CURRENT_PROMOTIONS = "tools/mobileorder/promotionlist";
    private static final String STATE_OPP_DETAILS_STATE = "content/finder/detail";
    private static final String STATE_OPP_DINE_PLAN = "tools/mobileorder/diningplan";
    private static final String STATE_OPP_MENU = "tools/mobileorder/menu";
    private static final String STATE_OPP_MENU_ERROR = "tools/mobileorder/buildyourordererror";
    private static final String STATE_OPP_MY_ORDERS = "tools/mobileorder/orders/list";
    private static final String STATE_OPP_ORDER_DETAIL_CANCELLED = "tools/mobileorder/order/detail/cancelled";
    private static final String STATE_OPP_ORDER_DETAIL_FULFILLED = "tools/mobileorder/order/detail/fulfilled";
    private static final String STATE_OPP_ORDER_DETAIL_NOT_COLLECTED = "tools/mobileorder/order/detail/notcollected";
    private static final String STATE_OPP_ORDER_DETAIL_ORDERED = "tools/mobileorder/order/detail/ordered";
    private static final String STATE_OPP_ORDER_DETAIL_PREPPING = "tools/mobileorder/order/detail/prepping";
    private static final String STATE_OPP_ORDER_DETAIL_READY = "tools/mobileorder/order/detail/ready";
    private static final String STATE_OPP_ORDER_DETAIL_REFUNDED = "tools/mobileorder/order/detail/refunded";
    private static final String STATE_OPP_ORDER_DETAIL_UNKNOWN = "tools/mobileorder/order/detail/unknown";
    private static final String STATE_OPP_REDEEM = "tools/mobileorder/redeem";
    private static final String STATE_OPP_RESTAURANTS_LIST = "tools/mobileorder/list";
    private static final String STATE_OPP_SPECIAL_EVENT_PICK_UP = "tools/mobileorder/pickup";
    private static final String STATE_OPP_TIMES_UP_PAGE = "tools/mobileorder/timesup";
    private static final String STATE_OPP_TUTORIAL = "tools/mobileorder/tutorial";
    private static final String STATE_SCAN_CARD = "tools/mobileorder/scan/card";
    public static final String STATUS_KEY = "status";
    public static final String STORE_KEY = "store";
    private static final String SUBCATEGORY_TYPE_KEY = "subcategory.type";
    private static final String S_LIST_1_KEY = "s.list1";
    private static final String S_LIST_2_KEY = "s.list2";
    private static final String TAG = "OppAnalyticsHelper";
    private static final String TYPE_SHOWN_KEY = "type.shown";
    private static final String VIEW_TYPE_KEY = "view.type";
    private final k analyticsHelper;
    private final o crashHelper;
    private final MobileOrderFiltersRepository filtersRepository;
    private final OppTimeFormatter oppTimeFormatter;
    private final AnalyticsResourceWrapper resourceWrapper;
    private long startTime = NO_ARRIVAL_WINDOW;

    @Inject
    public OppAnalyticsHelper(k kVar, OppTimeFormatter oppTimeFormatter, o oVar, AnalyticsResourceWrapper analyticsResourceWrapper, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        this.analyticsHelper = kVar;
        this.oppTimeFormatter = oppTimeFormatter;
        this.crashHelper = oVar;
        this.resourceWrapper = analyticsResourceWrapper;
        this.filtersRepository = mobileOrderFiltersRepository;
    }

    private static void buildComboMealItemProductString(String str, List<String> list, CartEntryModifier cartEntryModifier, MenuProduct menuProduct, String str2) {
        list.add(getRequiredModifierProductString(menuProduct, str, str2).build());
        Collection<CartEntryModifier> modifiersCollection = cartEntryModifier.getModifiersCollection();
        if (d.a(modifiersCollection)) {
            return;
        }
        for (CartEntryModifier cartEntryModifier2 : modifiersCollection) {
            MenuProduct product = cartEntryModifier2.getProduct();
            if (cartEntryModifier2.isRequired()) {
                list.add(getRequiredModifierProductString(product, str, str2).build());
            } else {
                list.add(getOptionalModifierProductString(product, str, str2).build());
            }
        }
    }

    private FnbCommonsAnalyticsModel buildDismissLocationReminderModel() {
        HashMap map = new HashMap();
        map.put(LINK_CATEGORY_KEY, "MobileOrder");
        HashMap map2 = new HashMap();
        map2.put(ACTION_GEOLOCATION_DISMISS, map);
        return new FnbCommonsAnalyticsModel(c.ACTION_DISMISS_LOCATION_REMINDER, map2);
    }

    private FnbCommonsAnalyticsModel buildLocationReminderStateModel(String str) {
        HashMap map = new HashMap();
        map.put(PAGE_DETAIL_NAME_KEY, str);
        HashMap map2 = new HashMap();
        map2.put(STATE_MOBILE_MERCH_LOCATION_REMINDER, map);
        return new FnbCommonsAnalyticsModel(c.STATE_LOCATION_REMINDER, map2);
    }

    private FnbCommonsAnalyticsModel buildModelWithCommonsKeys(String str, c cVar, String str2, String str3) {
        HashMap map = new HashMap();
        map.put(LINK_CATEGORY_KEY, "MobileOrder");
        map.put(PAGE_DETAIL_NAME_KEY, str2);
        map.put(ONE_SOURCE_ID_KEY, str3);
        HashMap map2 = new HashMap();
        map2.put(str, map);
        return new FnbCommonsAnalyticsModel(cVar, map2);
    }

    private FnbCommonsAnalyticsModel buildOpenSettingsActionModel() {
        HashMap map = new HashMap();
        map.put(LINK_CATEGORY_KEY, "MobileOrder");
        HashMap map2 = new HashMap();
        map2.put(ACTION_GEOLOCATION_OPEN_SETTINGS, map);
        return new FnbCommonsAnalyticsModel(c.ACTION_OPEN_SETTINGS, map2);
    }

    private String buildOrderFoodActionLocationKey() {
        String name = this.filtersRepository.getHeaderToggleEnabled().getName();
        List list = (List) this.filtersRepository.getQuickFiltersEnabled().stream().map(new Function() { // from class: com.disney.wdpro.opp.dine.util.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((MobileOrderFilter) obj).getName();
            }
        }).collect(Collectors.toList());
        return COLON_VALUE_STRING_DELIMITER + (!list.isEmpty() ? l.k(",").f(list) : OppStringUtils.EMPTY_STRING) + COLON_VALUE_STRING_DELIMITER + name;
    }

    private FnbCommonsAnalyticsModel buildTooFarAwayState(String str, String str2) {
        HashMap map = new HashMap();
        map.put(PAGE_DETAIL_NAME_KEY, str);
        map.put(ONE_SOURCE_ID_KEY, str2);
        HashMap map2 = new HashMap();
        map2.put(STATE_MOBILE_MERCH_TOO_FAR_AWAY_ERROR, map);
        return new FnbCommonsAnalyticsModel(c.STATE_TOO_FAR_AWAY, map2);
    }

    private FnbCommonsAnalyticsModel buildUserSettingsActionModel() {
        HashMap map = new HashMap();
        map.put(ACTION_GEOLOCATION_USER_SETTINGS, new HashMap());
        return new FnbCommonsAnalyticsModel(c.ACTION_USER_SETTINGS, map);
    }

    private static ProductAnalyticsStringBuilder checkEventExistenceAndAppendExtras(MenuProduct menuProduct, String str, String str2) {
        ProductAnalyticsStringBuilder productStringBuilder = getProductStringBuilder(menuProduct);
        return !y.b(str2) ? productStringBuilder.appendItemPrice(str2, OppDineUtils.getFormattedPrice(menuProduct.getPrice())).appendParentIdWithVariableSeparator(str) : productStringBuilder;
    }

    private String composeAvailabilityFormat(String str, String str2, List<String> list) {
        int size = list.size();
        if (size == 1) {
            return String.format(Locale.US, this.resourceWrapper.multipleAvailabilityFormat(), str2, list.get(0), NO_ARRIVAL_WINDOWS, NO_ARRIVAL_WINDOWS);
        }
        if (size != 2) {
            return size != 3 ? str : String.format(Locale.US, this.resourceWrapper.multipleAvailabilityFormat(), str2, list.get(0), list.get(1), list.get(2));
        }
        return String.format(Locale.US, this.resourceWrapper.multipleAvailabilityFormat(), str2, list.get(0), list.get(1), NO_ARRIVAL_WINDOWS);
    }

    private String composeLoadActionListValues(x xVar, List<MobileOrderArrivalWindowTimeBrickModel> list) {
        if (xVar == null) {
            return OppStringUtils.EMPTY_STRING;
        }
        String name = xVar.getName();
        String str = String.format(Locale.US, this.resourceWrapper.multipleUnavailabilityFormat(), name);
        if (!d.a(list)) {
            if (getStartTime(list.get(0)) != NO_ARRIVAL_WINDOW) {
                ArrayList arrayList = new ArrayList(3);
                for (int i = 0; i < 3 && i != list.size(); i++) {
                    MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = list.get(i);
                    arrayList.add(getTimeMinutesDifference(mobileOrderArrivalWindowTimeBrickModel.getStartTime(), mobileOrderArrivalWindowTimeBrickModel.getAnalyticsStartTimestamp()));
                }
                return composeAvailabilityFormat(str, name, arrayList);
            }
        }
        return str;
    }

    private String composeSelectActionListValues(x xVar, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, List<MobileOrderArrivalWindowTimeBrickModel> list, boolean z) {
        if (xVar == null) {
            return OppStringUtils.EMPTY_STRING;
        }
        String name = xVar.getName();
        String str = String.format(Locale.US, this.resourceWrapper.multipleUnavailabilityFormat(), name);
        if (d.a(list) || getStartTime(list.get(0)) == NO_ARRIVAL_WINDOW) {
            return str;
        }
        ArrayList arrayList = new ArrayList(3);
        String startTime = mobileOrderArrivalWindowTimeBrickModel.getStartTime();
        String endTime = mobileOrderArrivalWindowTimeBrickModel.getEndTime();
        int iIndexOf = -1;
        int iIndexOf2 = -1;
        for (MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel2 : list) {
            if (mobileOrderArrivalWindowTimeBrickModel2.getStartTime().equals(startTime) && mobileOrderArrivalWindowTimeBrickModel2.getEndTime().equals(endTime) && (iIndexOf2 = (iIndexOf = list.indexOf(mobileOrderArrivalWindowTimeBrickModel2)) + 3) > list.size()) {
                iIndexOf2 = list.size();
            }
        }
        while (iIndexOf < iIndexOf2 && iIndexOf != iIndexOf2) {
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel3 = list.get(iIndexOf);
            arrayList.add(getTimeMinutesDifference(z ? NOW_VALUE_STRING : mobileOrderArrivalWindowTimeBrickModel3.getStartTime(), mobileOrderArrivalWindowTimeBrickModel3.getAnalyticsStartTimestamp()));
            iIndexOf++;
        }
        return composeAvailabilityFormat(str, name, arrayList);
    }

    private Map<String, String> createAnalyticsMap() {
        return this.analyticsHelper.r();
    }

    private Map<String, String> getActionCategoryDefaultContext(Facility facility, String str) {
        Map<String, String> mapR = this.analyticsHelper.r();
        mapR.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapR.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapR.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_MENU);
        mapR.put(FOOD_CATEGORY_KEY, getContextDataCategory(str));
        return mapR;
    }

    private String getArrivalWindowBookingTime(OppOrder oppOrder) {
        OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
        return oppOrderArrivalWindow == null ? OppStringUtils.EMPTY_STRING : getArrivalWindowBookingTime(oppOrderArrivalWindow.getStartDateTime());
    }

    private String getArrivalWindowBookingWindow(OppOrder oppOrder, boolean z) {
        if (z) {
            return getTimeMinutesDifference(NOW_VALUE_STRING, null);
        }
        return (oppOrder.getOppOrderArrivalWindow() == null || oppOrder.getOppOrderArrivalWindow().getStartDateTime() == null) ? OppStringUtils.EMPTY_STRING : getTimeMinutesDifference(oppOrder.getOppOrderArrivalWindow().getStartDateTime(), null);
    }

    private static String getContextDataCategory(String str) {
        if (y.b(str)) {
            return null;
        }
        return str.replaceAll("'", OppStringUtils.EMPTY_STRING).replaceAll(ALPHANUMERIC_REGEX, " ");
    }

    private Map<String, String> getDefaultArrivalWindowLoadActionContext(x xVar) {
        String id;
        String name;
        if (xVar != null) {
            id = xVar.getId();
            name = xVar.getName();
        } else {
            id = OppStringUtils.EMPTY_STRING;
            name = OppStringUtils.EMPTY_STRING;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_FINDER);
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, name);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(id));
        return mapCreateAnalyticsMap;
    }

    private Map<String, String> getDefaultMenuStateContext(OppSession oppSession) {
        Facility facility = oppSession.getFacility();
        if (facility == null) {
            return new HashMap();
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapCreateAnalyticsMap.put(LOCATION_KEY, facility.getLocationLandArea());
        mapCreateAnalyticsMap.put(PARK_KEY, facility.getLocationParkResort());
        mapCreateAnalyticsMap.put(MEAL_PERIOD_KEY, OppDineUtils.getMealPeriodName(facility));
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        DinePlanStatus dinePlanStatus = oppSession.getDinePlanStatus();
        mapCreateAnalyticsMap.put(DINE_PLAN_KEY, String.valueOf(getDinePlanIndicator(dinePlanStatus.hasDinePlan())));
        mapCreateAnalyticsMap.put(DINE_PLAN_ACCEPTED, String.valueOf(getDinePlanIndicator(dinePlanStatus.isAccepted())));
        ArrivalWindow arrivalWindow = oppSession.getArrivalWindow();
        if (arrivalWindow.hasArrivalWindowOffer()) {
            String startDateTime = arrivalWindow.getFrozenArrivalWindow().getArrivalWindowOffer().getStartDateTime();
            mapCreateAnalyticsMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(startDateTime));
            mapCreateAnalyticsMap.put(BOOKING_WINDOW_KEY, getTimeMinutesDifference(getStartDateTime(oppSession, startDateTime), null));
        }
        return mapCreateAnalyticsMap;
    }

    private Map<String, String> getDefaultTrackActionCartContext(Facility facility) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_MENU);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(CART_OPEN_KEY, COMMON_ONE_VALUE);
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        return mapCreateAnalyticsMap;
    }

    private int getDinePlanIndicator(boolean z) {
        return z ? 1 : 0;
    }

    private Map<String, String> getDpayContextMap(OppSession oppSession, boolean z) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        Facility facility = oppSession.getFacility();
        if (z) {
            mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        }
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        return mapCreateAnalyticsMap;
    }

    private static String getFacilityNameFromCart(Cart cart) {
        return (cart == null || cart.getFacility() == null) ? OppStringUtils.EMPTY_STRING : cart.getFacility().getName();
    }

    private String getFormattedPackagingOption(OppSession oppSession) {
        return OppOrderUtils.analyticsConvertStringToCamelCaseAndAppendSuffix(oppSession.getSelectedPackagingOption(), null);
    }

    private static String getOneSourceIdFromSession(OppSession oppSession) {
        return (oppSession == null || oppSession.getFacility() == null) ? OppStringUtils.EMPTY_STRING : com.disney.wdpro.fnb.commons.util.y.e(oppSession.getFacility().getId());
    }

    private static ProductAnalyticsStringBuilder getOptionalModifierProductString(MenuProduct menuProduct, String str, String str2) {
        ProductAnalyticsStringBuilder productAnalyticsStringBuilderCheckEventExistenceAndAppendExtras = checkEventExistenceAndAppendExtras(menuProduct, str, str2);
        productAnalyticsStringBuilderCheckEventExistenceAndAppendExtras.appendSelectedModifierId(menuProduct.getId());
        return productAnalyticsStringBuilderCheckEventExistenceAndAppendExtras;
    }

    public static String getProductString(OppOrder oppOrder) {
        if (oppOrder == null) {
            return OppStringUtils.EMPTY_STRING;
        }
        ArrayList orderProductList = oppOrder.getOrderProductList();
        return CollectionUtils.isNullOrEmpty(orderProductList) ? OppStringUtils.EMPTY_STRING : OppAnalyticsHelperUtilKt.getProductsStringforProductList(orderProductList);
    }

    private static ProductAnalyticsStringBuilder getProductStringBuilder(MenuProduct menuProduct, String str) {
        ProductAnalyticsStringBuilder productAnalyticsStringBuilder = new ProductAnalyticsStringBuilder();
        if (menuProduct == null) {
            return productAnalyticsStringBuilder;
        }
        String formattedPrice = OppDineUtils.getFormattedPrice(menuProduct.getPrice());
        productAnalyticsStringBuilder.start().append(menuProduct.getId()).append(1).end(formattedPrice).appendItemPrice(str, formattedPrice);
        return productAnalyticsStringBuilder;
    }

    private String getProductStringForCart(Cart cart, String str) {
        if (cart == null || cart.getTotalItemCount() < 1) {
            return OppStringUtils.EMPTY_STRING;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = cart.getCartEntryList().iterator();
        while (it.hasNext()) {
            arrayList.add(getProductStringWithModifiers((CartEntry) it.next(), str));
        }
        return ProductAnalyticsStringBuilder.joinProducts(arrayList);
    }

    private static String getProductStringWithModifiers(CartEntry cartEntry, String str) {
        if (cartEntry == null || cartEntry.getProduct() == null) {
            return OppStringUtils.EMPTY_STRING;
        }
        ArrayList arrayList = new ArrayList();
        MenuProduct product = cartEntry.getProduct();
        arrayList.add(getProductStringBuilder(product, str).build());
        for (CartEntryModifier cartEntryModifier : cartEntry.getModifiersCollection()) {
            MenuProduct product2 = cartEntryModifier.getProduct();
            if (product.isComboMeal()) {
                buildComboMealItemProductString(product.getId(), arrayList, cartEntryModifier, product2, str);
            } else {
                arrayList.add((cartEntryModifier.isRequired() ? getRequiredModifierProductString(product2, product.getId(), str) : getOptionalModifierProductString(product2, product.getId(), str)).build());
            }
        }
        return ProductAnalyticsStringBuilder.joinProducts(arrayList);
    }

    private static ProductAnalyticsStringBuilder getRequiredModifierProductString(MenuProduct menuProduct, String str, String str2) {
        return checkEventExistenceAndAppendExtras(menuProduct, str, str2);
    }

    private String getStartDateTime(OppSession oppSession, String str) {
        return (oppSession != null && oppSession.isNowBrickSelected()) ? NOW_VALUE_STRING : str;
    }

    private long getStartTime(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        Date startTimeDate;
        return (mobileOrderArrivalWindowTimeBrickModel == null || (startTimeDate = mobileOrderArrivalWindowTimeBrickModel.getStartTimeDate()) == null) ? NO_ARRIVAL_WINDOW : startTimeDate.getTime();
    }

    private void trackActionAdbValueIncrease(int i) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        String formattedPrice = OppDineUtils.getFormattedPrice(i);
        mapCreateAnalyticsMap.put(LTTV_AMOUNT_KEY, formattedPrice);
        mapCreateAnalyticsMap.put(LTV_INCREASE_KEY, formattedPrice);
        mapCreateAnalyticsMap.put(MOBILE_ORDER_KEY, COMMON_ONE_VALUE);
        this.analyticsHelper.b(ACTION_ADB_INTERNAL, mapCreateAnalyticsMap);
    }

    private void trackActionDashboardCardCtaTapped(MyOrderRecyclerModel myOrderRecyclerModel, String str, String str2) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_DASHBOARD);
        mapCreateAnalyticsMap.put(CONFIRMATION_KEY, myOrderRecyclerModel.getOrderId());
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, myOrderRecyclerModel.getName());
        mapCreateAnalyticsMap.put(PRODUCTS_KEY, myOrderRecyclerModel.getProductAnalyticsString());
        mapCreateAnalyticsMap.put(STATUS_KEY, str2);
        this.analyticsHelper.b(str, mapCreateAnalyticsMap);
    }

    private void trackActionFeaturedItem(MenuProduct menuProduct, String str, String str2, int i, int i2) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_MENU);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(str));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str2);
        if (menuProduct != null) {
            mapCreateAnalyticsMap.put(FOOD_ITEM_KEY, menuProduct.getName());
            mapCreateAnalyticsMap.put(PRODUCTS_KEY, getProductStringBuilder(menuProduct).build());
        }
        mapCreateAnalyticsMap.put(IMAGE_ORDER_KEY, i + COLON_VALUE_STRING_DELIMITER + i2);
        this.analyticsHelper.b(ACTION_FEATURED_ITEM, mapCreateAnalyticsMap);
    }

    private void trackActionLeaveMenu(OppSession oppSession, String str) {
        Facility facility = oppSession.getFacility();
        DismissFlowAnalyticsData dismissFlowAnalyticsData = oppSession.getDismissFlowAnalyticsData();
        if (facility == null || dismissFlowAnalyticsData == null) {
            return;
        }
        Map mapR = this.analyticsHelper.r();
        mapR.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_MENU_CATEGORY);
        mapR.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapR.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapR.put(FOOD_CATEGORY_KEY, getContextDataCategory(dismissFlowAnalyticsData.getCategoryName()));
        mapR.put(SUBCATEGORY_TYPE_KEY, getContextDataCategory(dismissFlowAnalyticsData.getSubCategoryName()));
        mapR.put(CART_OPEN_KEY, COMMON_ONE_VALUE);
        this.analyticsHelper.b(str, mapR);
    }

    private void trackActionSelectItem(MenuProduct menuProduct, String str, String str2, String str3, String str4, String str5) {
        String str6;
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(MEAL_PERIOD_KEY, str);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(str2));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str3);
        if (menuProduct != null) {
            mapCreateAnalyticsMap.put(FOOD_ITEM_KEY, menuProduct.getName());
            mapCreateAnalyticsMap.put(PRODUCTS_KEY, getProductStringBuilder(menuProduct).build());
        }
        mapCreateAnalyticsMap.put(FOOD_CATEGORY_KEY, getContextDataCategory(str4));
        if (y.b(str5)) {
            str6 = AnalyticsLinkCategory.CATEGORY_MENU;
        } else {
            mapCreateAnalyticsMap.put(SUBCATEGORY_TYPE_KEY, getContextDataCategory(str5));
            str6 = AnalyticsLinkCategory.CATEGORY_MENU_CATEGORY;
        }
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, str6);
        this.analyticsHelper.b(ACTION_SELECT_ITEM, mapCreateAnalyticsMap);
    }

    private void trackLocation(Location location) {
        this.analyticsHelper.p(location, createAnalyticsMap());
    }

    public List<FnbCommonsAnalyticsModel> buildGeolocationAnalyticsModels(String str, String str2) {
        String strE = com.disney.wdpro.fnb.commons.util.y.e(str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(buildUserSettingsActionModel());
        arrayList.add(buildLocationReminderStateModel(str));
        arrayList.add(buildOpenSettingsActionModel());
        arrayList.add(buildModelWithCommonsKeys(ACTION_GEOLOCATION_DISMISS, c.ACTION_DISMISS, str, strE));
        arrayList.add(buildModelWithCommonsKeys(ACTION_GEOLOCATION_CLOSE, c.ACTION_CLOSE, str, strE));
        arrayList.add(buildDismissLocationReminderModel());
        arrayList.add(buildTooFarAwayState(str, strE));
        return arrayList;
    }

    public Map<String, String> createOrderDetailMap(OppOrder oppOrder) {
        String orderNumber;
        String productString;
        String standName;
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        if (oppOrder != null) {
            orderNumber = OppOrderUtils.getOrderNumber(oppOrder);
            standName = oppOrder.getStandName();
            productString = getProductString(oppOrder);
        } else {
            orderNumber = OppStringUtils.EMPTY_STRING;
            productString = OppStringUtils.EMPTY_STRING;
            standName = productString;
        }
        mapCreateAnalyticsMap.put(CONFIRMATION_KEY, orderNumber);
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, standName);
        mapCreateAnalyticsMap.put(PRODUCTS_KEY, productString);
        return mapCreateAnalyticsMap;
    }

    public void endInterstitialTimeTracking() {
        if (this.startTime == NO_ARRIVAL_WINDOW) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "OPPCart");
        mapCreateAnalyticsMap.put(DINE_PLAN_LOAD_TIME_KEY, String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - this.startTime)));
        this.analyticsHelper.b(ACTION_CART_LOAD_TIME, mapCreateAnalyticsMap);
        this.startTime = NO_ARRIVAL_WINDOW;
    }

    public void endTimeTrackingAction() {
        this.crashHelper.trackTimedActionEnd(TrackTimeAction.CTA_RESPONSIVENESS_EVENT_NAME);
    }

    public String getStateTagByOrderState(OppOrder oppOrder) {
        if (oppOrder == null) {
            return STATE_OPP_ORDER_DETAIL_UNKNOWN;
        }
        int orderState = oppOrder.getOrderState();
        if (orderState == 1) {
            return STATE_OPP_ORDER_DETAIL_ORDERED;
        }
        if (orderState == 2) {
            return STATE_OPP_ORDER_DETAIL_PREPPING;
        }
        if (orderState == 3) {
            return STATE_OPP_ORDER_DETAIL_READY;
        }
        if (orderState == 4) {
            return STATE_OPP_ORDER_DETAIL_FULFILLED;
        }
        if (orderState == 6) {
            return STATE_OPP_ORDER_DETAIL_CANCELLED;
        }
        if (orderState == 7) {
            return STATE_OPP_ORDER_DETAIL_REFUNDED;
        }
        if (orderState != 10) {
            return orderState != 11 ? STATE_OPP_ORDER_DETAIL_UNKNOWN : STATE_OPP_ORDER_DETAIL_NOT_COLLECTED;
        }
        return STATE_OPP_ORDER_DETAIL_FULFILLED;
    }

    public String getTimeMinutesDifference(String str, String str2) {
        if (str.equals(NOW_VALUE_STRING)) {
            return COMMON_ZERO_VALUE;
        }
        if (str.equals(ACTION_MORE_TIMES)) {
            return str;
        }
        try {
            SimpleDateFormat fullDateTimeFormatterForDestination = this.oppTimeFormatter.getFullDateTimeFormatterForDestination();
            if (str2 != null) {
                str = str2;
            }
            long minutes = TimeUnit.MILLISECONDS.toMinutes(fullDateTimeFormatterForDestination.parse(str).getTime() - this.oppTimeFormatter.getDestinationTimeInMillis());
            return minutes > 0 ? Long.toString(minutes) : COMMON_ZERO_VALUE;
        } catch (ParseException unused) {
            return OppStringUtils.EMPTY_STRING;
        }
    }

    public void startInterstitialTimeTracking() {
        this.startTime = System.currentTimeMillis();
    }

    public void startTimeTrackingAction(TrackTimeAction trackTimeAction) {
        this.crashHelper.trackTimedActionStart(TrackTimeAction.CTA_RESPONSIVENESS_EVENT_NAME, trackTimeAction.getContextMap());
    }

    public void trackActionApplyPromo(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_OPP_PROMOTION);
        mapCreateAnalyticsMap.put(DISCOUNT_CODE_KEY, str);
        this.analyticsHelper.b(ACTION_APPLY_PROMO, mapCreateAnalyticsMap);
    }

    public void trackActionAwarenessNotification(NotificationAnalyticsAction notificationAnalyticsAction) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(DEEPLINK_KEY, notificationAnalyticsAction.getDeeplink());
        mapCreateAnalyticsMap.put(GEOFENCE_KEY, notificationAnalyticsAction.getGeofenceId());
        mapCreateAnalyticsMap.put(CAMPAIGN_KEY, notificationAnalyticsAction.getCampaignId());
        mapCreateAnalyticsMap.put(ALERT_TITLE_KEY, notificationAnalyticsAction.getTitle());
        mapCreateAnalyticsMap.put(ALERT_MESSAGE_KEY, notificationAnalyticsAction.getMessage());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(notificationAnalyticsAction.getFacilityId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, notificationAnalyticsAction.getPageDetailName());
        this.analyticsHelper.b(ACTION_AWARENESS_NOTIFICATION, mapCreateAnalyticsMap);
    }

    public void trackActionBack(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, str);
        this.analyticsHelper.b(ACTION_BACK, mapCreateAnalyticsMap);
    }

    public void trackActionCancelOrder(OppOrder oppOrder) {
        if (oppOrder == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_ORDER_DETAIL);
        mapCreateAnalyticsMap.put(CONFIRMATION_KEY, OppOrderUtils.getOrderNumber(oppOrder));
        mapCreateAnalyticsMap.put(PRODUCTS_KEY, getProductString(oppOrder));
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(oppOrder.getFacilityId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, oppOrder.getStandName());
        this.analyticsHelper.b(ACTION_CANCEL_ORDER, mapCreateAnalyticsMap);
    }

    public void trackActionCancelOrderConfirm(OppOrder oppOrder, boolean z) {
        if (oppOrder == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_ORDER_DETAIL);
        mapCreateAnalyticsMap.put(BOOKING_WINDOW_KEY, getArrivalWindowBookingWindow(oppOrder, z));
        mapCreateAnalyticsMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(oppOrder));
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(oppOrder.getFacilityId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, oppOrder.getStandName());
        mapCreateAnalyticsMap.put(PRODUCTS_KEY, getProductString(oppOrder));
        mapCreateAnalyticsMap.put(MEAL_PERIOD_KEY, oppOrder.getMealPeriodType());
        this.analyticsHelper.b(ACTION_CANCEL_MY_ORDER_CONFIRM, mapCreateAnalyticsMap);
    }

    public void trackActionCancelorderCanceled(OppOrder oppOrder) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_ORDER_DETAIL);
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, oppOrder.getStandName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(oppOrder.getFacilityId()));
        mapCreateAnalyticsMap.put(CONFIRMATION_KEY, OppOrderUtils.getOrderNumber(oppOrder));
        mapCreateAnalyticsMap.put(PRODUCTS_KEY, getProductString(oppOrder));
        this.analyticsHelper.b(ACTION_CANCEL_MY_ORDER_CANCEL, mapCreateAnalyticsMap);
    }

    public void trackActionCard(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        this.analyticsHelper.b(str, mapCreateAnalyticsMap);
    }

    public void trackActionCartItemDetail() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_DETAIL);
        mapCreateAnalyticsMap.put(CART_OPEN_KEY, COMMON_ONE_VALUE);
        this.analyticsHelper.b(ACTION_CART, mapCreateAnalyticsMap);
    }

    public void trackActionCartMenu(Facility facility) {
        if (facility == null) {
            return;
        }
        this.analyticsHelper.b(ACTION_CART, getDefaultTrackActionCartContext(facility));
    }

    public void trackActionCartSubMenu(Facility facility, String str, String str2) {
        if (facility == null) {
            return;
        }
        Map<String, String> defaultTrackActionCartContext = getDefaultTrackActionCartContext(facility);
        defaultTrackActionCartContext.put(FOOD_CATEGORY_KEY, getContextDataCategory(str2));
        defaultTrackActionCartContext.put(SUBCATEGORY_TYPE_KEY, getContextDataCategory(str));
        this.analyticsHelper.b(ACTION_CART, defaultTrackActionCartContext);
    }

    public void trackActionCategoryClicked(Facility facility, String str) {
        if (facility == null || y.b(str)) {
            return;
        }
        this.analyticsHelper.b(OppOrderUtils.analyticsConvertStringToCamelCaseAndAppendSuffix(str, "Menu"), getActionCategoryDefaultContext(facility, str));
    }

    public void trackActionCategoryScrolled(Facility facility, String str) {
        if (facility == null || y.b(str)) {
            return;
        }
        this.analyticsHelper.b(OppOrderUtils.analyticsConvertStringToCamelCaseAndAppendSuffix(str, SCROLL_SUFFIX), getActionCategoryDefaultContext(facility, str));
    }

    public void trackActionChangeArrivalWindow(OppOrder oppOrder, boolean z) {
        if (oppOrder == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_ORDER_DETAIL);
        mapCreateAnalyticsMap.put(BOOKING_WINDOW_KEY, getArrivalWindowBookingWindow(oppOrder, z));
        mapCreateAnalyticsMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(oppOrder));
        this.analyticsHelper.b(ACTION_CHANGE_ARRIVAL_WINDOW, mapCreateAnalyticsMap);
    }

    public void trackActionCheckoutOnMenu() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_MENU);
        mapCreateAnalyticsMap.put(CART_OPEN_KEY, COMMON_ONE_VALUE);
        this.analyticsHelper.b(ACTION_VIEW_MY_ORDER, mapCreateAnalyticsMap);
    }

    public void trackActionChooseDinePlanOption() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "OPPCart");
        this.analyticsHelper.b(ACTION_CHOOSE_DINE_PLAN_OPTION, mapCreateAnalyticsMap);
    }

    public void trackActionDashboardCardImHereTapped(MyOrderRecyclerModel myOrderRecyclerModel) {
        trackActionDashboardCardCtaTapped(myOrderRecyclerModel, ACTION_IM_HERE, OppOrderUtils.getAnalyticsStatusOfOrder(myOrderRecyclerModel));
    }

    public void trackActionDashboardCardViewDetailsTapped(MyOrderRecyclerModel myOrderRecyclerModel) {
        String analyticsStatusOfOrder = OppOrderUtils.getAnalyticsStatusOfOrder(myOrderRecyclerModel);
        trackActionDashboardCardCtaTapped(myOrderRecyclerModel, ACTION_ORDER_TAP_STATUS + analyticsStatusOfOrder, analyticsStatusOfOrder);
    }

    public void trackActionDeleteItem(CartEntry cartEntry, Cart cart) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, getFacilityNameFromCart(cart));
        mapCreateAnalyticsMap.put(PRODUCTS_KEY, getProductStringWithModifiers(cartEntry));
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "OPPCart");
        mapCreateAnalyticsMap.put(CART_REMOVE_KEY, COMMON_ONE_VALUE);
        mapCreateAnalyticsMap.put(CART_VALUE_KEY, OppDineUtils.getFormattedPrice(cart.getSubtotal()));
        this.analyticsHelper.b(ACTION_DELETE_ITEM, mapCreateAnalyticsMap);
    }

    public void trackActionDinePlanFaq() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_OPP_DINE_PLAN);
        this.analyticsHelper.b(ACTION_DINE_PLAN_BALANCE_FAQ, mapCreateAnalyticsMap);
    }

    public void trackActionDismissRefreshArrival() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        this.analyticsHelper.b(ACTION_DISMISS_REFRESH_ARRIVAL, mapCreateAnalyticsMap);
    }

    public void trackActionEditItem(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str);
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "OPPCart");
        this.analyticsHelper.b(ACTION_EDIT_ITEM, mapCreateAnalyticsMap);
    }

    public void trackActionEnterBeacon(OppBeaconAnalyticsAction oppBeaconAnalyticsAction) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(GEOFENCE_KEY, oppBeaconAnalyticsAction.getRegionId());
        mapCreateAnalyticsMap.put(BEACON_UUID, oppBeaconAnalyticsAction.getUuid());
        mapCreateAnalyticsMap.put(BEACON_MAJOR, String.valueOf(oppBeaconAnalyticsAction.getMajor()));
        mapCreateAnalyticsMap.put(BEACON_MINOR, String.valueOf(oppBeaconAnalyticsAction.getMinor()));
        this.analyticsHelper.b(ACTION_ENTER_BEACON, mapCreateAnalyticsMap);
    }

    public void trackActionEnterGeofence(NotificationAnalyticsAction notificationAnalyticsAction) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(GEOFENCE_KEY, notificationAnalyticsAction.getGeofenceId());
        mapCreateAnalyticsMap.put(DINING_RES_KEY, String.valueOf(notificationAnalyticsAction.hasDiningReservation()));
        this.analyticsHelper.b(ACTION_ENTER_GEOFENCE, mapCreateAnalyticsMap);
    }

    public void trackActionExpandOrderSummary(boolean z, String str, String str2) {
        String str3 = z ? ACTION_COLLAPSE_ORDER_SUMMARY : ACTION_EXPAND_ORDER_SUMMARY;
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(str));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str2);
        this.analyticsHelper.b(str3, mapCreateAnalyticsMap);
    }

    public void trackActionFromModel(m mVar) {
        this.analyticsHelper.l(mVar);
    }

    public void trackActionImHereNotification(NotificationAnalyticsAction notificationAnalyticsAction) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(GEOFENCE_KEY, notificationAnalyticsAction.getGeofenceId());
        mapCreateAnalyticsMap.put(DINING_RES_KEY, String.valueOf(notificationAnalyticsAction.hasDiningReservation()));
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(notificationAnalyticsAction.getFacilityId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, notificationAnalyticsAction.getPageDetailName());
        mapCreateAnalyticsMap.put(ALERT_TITLE_KEY, notificationAnalyticsAction.getTitle());
        mapCreateAnalyticsMap.put(ALERT_MESSAGE_KEY, notificationAnalyticsAction.getMessage());
        this.analyticsHelper.b(ACTION_IM_HERE_NOTIFICATION, mapCreateAnalyticsMap);
    }

    public void trackActionInputInvalidPromoCode(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        mapCreateAnalyticsMap.put(ALERT_TYPE_KEY, PROMO_VALUE);
        mapCreateAnalyticsMap.put(ALERT_TITLE_KEY, INVALID_PROMO_VALUE);
        mapCreateAnalyticsMap.put(ALERT_MESSAGE_KEY, str);
        this.analyticsHelper.b(ACTION_INPUT_PROMO_CODE, mapCreateAnalyticsMap);
    }

    public void trackActionLeaveMenuCancel(OppSession oppSession) {
        trackActionLeaveMenu(oppSession, ACTION_LEAVE_CANCEL);
    }

    public void trackActionLeaveMenuConfirm(OppSession oppSession) {
        trackActionLeaveMenu(oppSession, ACTION_LEAVE_CONFIRM);
    }

    public void trackActionMenuError(x xVar, String str) {
        if (xVar == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(xVar.getId()));
        this.analyticsHelper.b(str.replace(" ", OppStringUtils.EMPTY_STRING), mapCreateAnalyticsMap);
    }

    public void trackActionModifyOrder(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "OPPCart");
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str);
        this.analyticsHelper.b(ACTION_MODIFY_ORDER, mapCreateAnalyticsMap);
    }

    public void trackActionNewOrderTimesUpScreen() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_OPP_TIMES_UP);
        this.analyticsHelper.b(ACTION_TIMES_UP_NEW_ORDER, mapCreateAnalyticsMap);
    }

    public void trackActionNotificationClicked(NotificationAnalyticsAction notificationAnalyticsAction) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(GEOFENCE_KEY, notificationAnalyticsAction.getGeofenceId());
        mapCreateAnalyticsMap.put(CAMPAIGN_KEY, notificationAnalyticsAction.getCampaignId());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(notificationAnalyticsAction.getFacilityId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, notificationAnalyticsAction.getPageDetailName());
        this.analyticsHelper.b(ACTION_AWARENESS_NOTIFICATION_CLICKED, mapCreateAnalyticsMap);
    }

    public void trackActionOrderFood(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "OPPCart");
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str);
        this.analyticsHelper.b(ACTION_ORDER_FOOD, mapCreateAnalyticsMap);
    }

    public void trackActionOrderFoodFromMapView(x xVar) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_FINDER);
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(xVar.getId()));
        mapCreateAnalyticsMap.put(VIEW_TYPE_KEY, MAP);
        mapCreateAnalyticsMap.put(LOCATION_KEY, buildOrderFoodActionLocationKey());
        this.analyticsHelper.b(ACTION_ORDER_FOOD, mapCreateAnalyticsMap);
    }

    public void trackActionOrderPullToRefresh() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_ORDER_DETAIL);
        this.analyticsHelper.b(ACTION_ORDER_PULL_TO_REFRESH, mapCreateAnalyticsMap);
    }

    public void trackActionPackagingOption(OppSession oppSession) {
        trackActionPackagingOption(oppSession, ACTION_PACKAGING_OPTION);
    }

    public void trackActionPrepareMobileOrderCancel(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, str);
        this.analyticsHelper.b(ACTION_PREPARE_MOBILE_ORDER_CANCEL, mapCreateAnalyticsMap);
    }

    public void trackActionPromoCodeSelectionChange(String str, boolean z) {
        String str2 = z ? ACTION_ADD_PROMO_CODE : ACTION_REMOVE_PROMO_CODE;
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        mapCreateAnalyticsMap.put(DISCOUNT_CODE_KEY, str);
        this.analyticsHelper.b(str2, mapCreateAnalyticsMap);
    }

    public void trackActionQuantityChanged(int i, int i2) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_DETAIL);
        this.analyticsHelper.b(i < i2 ? ACTION_INCREMENT_QUANTITY : ACTION_DECREMENT_QUANTITY, mapCreateAnalyticsMap);
    }

    public void trackActionRefreshArrival(x xVar) {
        if (xVar == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(xVar.getId()));
        this.analyticsHelper.b(ACTION_REFRESH_ARRIVAL_WINDOW, mapCreateAnalyticsMap);
    }

    public void trackActionSeeAllCategoriesButton(Facility facility) {
        if (facility == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_MENU);
        this.analyticsHelper.b(ACTION_SEE_ALL_CATEGORIES_BUTTON, mapCreateAnalyticsMap);
    }

    public void trackActionSeeCurrentPromotions() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        this.analyticsHelper.b(ACTION_SEE_CURRENT_PROMOTIONS, mapCreateAnalyticsMap);
    }

    public void trackActionSelectAnotherLocation(x xVar) {
        if (xVar == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(xVar.getId()));
        this.analyticsHelper.b(ACTION_SELECT_ANOTHER_LOCATION, mapCreateAnalyticsMap);
    }

    public void trackActionSelectAnotherRestaurantClicked(OppSession oppSession) {
        Facility facility = oppSession.getFacility();
        if (facility == null) {
            return;
        }
        Map mapR = this.analyticsHelper.r();
        mapR.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_MENU_CATEGORY);
        mapR.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapR.put(MEAL_PERIOD_KEY, OppDineUtils.getMealPeriodName(facility));
        mapR.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        ArrivalWindow arrivalWindow = oppSession.getArrivalWindow();
        if (arrivalWindow.hasArrivalWindowOffer()) {
            String startDateTime = arrivalWindow.getFrozenArrivalWindow().getArrivalWindowOffer().getStartDateTime();
            mapR.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(startDateTime));
            mapR.put(BOOKING_WINDOW_KEY, getTimeMinutesDifference(getStartDateTime(oppSession, startDateTime), null));
        }
        DismissFlowAnalyticsData dismissFlowAnalyticsData = oppSession.getDismissFlowAnalyticsData();
        if (dismissFlowAnalyticsData != null) {
            mapR.put(FOOD_CATEGORY_KEY, getContextDataCategory(dismissFlowAnalyticsData.getCategoryName()));
            mapR.put(SUBCATEGORY_TYPE_KEY, getContextDataCategory(dismissFlowAnalyticsData.getSubCategoryName()));
        }
        this.analyticsHelper.b(ACTION_SELECT_ANOTHER_RESTAURANT, mapR);
    }

    public void trackActionSelectPackagingOption(OppSession oppSession) {
        trackActionPackagingOption(oppSession, OppOrderUtils.analyticsConvertStringToCamelCaseAndAppendSuffix(oppSession.getSelectedPackagingOption(), null));
    }

    public void trackActionSelectTimeFinderDetails(x xVar, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, List<MobileOrderArrivalWindowTimeBrickModel> list, boolean z) {
        String id;
        String name;
        if (xVar != null) {
            id = xVar.getId();
            name = xVar.getName();
        } else {
            id = OppStringUtils.EMPTY_STRING;
            name = OppStringUtils.EMPTY_STRING;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_FINDER);
        String analyticsStartTimestamp = mobileOrderArrivalWindowTimeBrickModel.getAnalyticsStartTimestamp();
        String startTime = z ? NOW_VALUE_STRING : mobileOrderArrivalWindowTimeBrickModel.getStartTime();
        mapCreateAnalyticsMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(analyticsStartTimestamp));
        mapCreateAnalyticsMap.put(BOOKING_WINDOW_KEY, getTimeMinutesDifference(startTime, analyticsStartTimestamp));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, name);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(id));
        mapCreateAnalyticsMap.put(S_LIST_2_KEY, composeSelectActionListValues(xVar, mobileOrderArrivalWindowTimeBrickModel, list, z));
        this.analyticsHelper.b(ACTION_SELECT_TIME, mapCreateAnalyticsMap);
    }

    public void trackActionSelectTimeOrderDetails(OppOrder oppOrder, boolean z, String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_ORDER_DETAIL);
        mapCreateAnalyticsMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(str));
        if (z) {
            str = NOW_VALUE_STRING;
        }
        mapCreateAnalyticsMap.put(BOOKING_WINDOW_KEY, getTimeMinutesDifference(str, null));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, oppOrder.getStandName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(oppOrder.getFacilityId()));
        this.analyticsHelper.b(ACTION_SELECT_TIME, mapCreateAnalyticsMap);
    }

    public void trackActionSipAndSavorApply(Facility facility) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        if (facility != null) {
            mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
            mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        }
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        this.analyticsHelper.b(ACTION_SIP_AND_SAVOR_APPLY, mapCreateAnalyticsMap);
    }

    public void trackActionSipAndSavorLearnMore() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        this.analyticsHelper.b(ACTION_SIP_AND_SAVOR_LEARN_MORE, mapCreateAnalyticsMap);
    }

    public void trackActionSpecialEventContinue(OppSession oppSession) {
        Facility facility = oppSession.getFacility();
        if (facility == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        ArrivalWindow arrivalWindow = oppSession.getArrivalWindow();
        if (arrivalWindow.hasArrivalWindowOffer()) {
            String startDateTime = arrivalWindow.getFrozenArrivalWindow().getArrivalWindowOffer().getStartDateTime();
            mapCreateAnalyticsMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(startDateTime));
            mapCreateAnalyticsMap.put(BOOKING_WINDOW_KEY, getTimeMinutesDifference(getStartDateTime(oppSession, startDateTime), null));
        }
        this.analyticsHelper.b(ACTION_SPECIAL_EVENT_CONTINUE, mapCreateAnalyticsMap);
    }

    public void trackActionSpecialEventCtaAction(OppSession oppSession, String str) {
        Facility facility = oppSession.getFacility();
        if (facility == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(PARK_KEY, facility.getLocationParkResort());
        mapCreateAnalyticsMap.put(EVENT_NAME_KEY, str);
        this.analyticsHelper.b(ACTION_PURCHASE_EVENT_TICKET, mapCreateAnalyticsMap);
    }

    public void trackActionStartOrder() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_OPP_TUTORIAL);
        this.analyticsHelper.b(ACTION_TUTORIAL_START_ORDER, mapCreateAnalyticsMap);
    }

    public void trackActionSubCategoryClicked(Facility facility, String str, String str2) {
        if (facility == null || y.b(str)) {
            return;
        }
        Map<String, String> actionCategoryDefaultContext = getActionCategoryDefaultContext(facility, str2);
        actionCategoryDefaultContext.put(SUBCATEGORY_TYPE_KEY, getContextDataCategory(str));
        this.analyticsHelper.b(OppOrderUtils.analyticsConvertStringToCamelCaseAndAppendSuffix(str, "Menu"), actionCategoryDefaultContext);
    }

    public void trackActionUpdateArrivalWindow(OppOrder oppOrder, String str, boolean z) {
        Date date;
        OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
        if (oppOrderArrivalWindow == null) {
            return;
        }
        Date date2 = null;
        try {
            SimpleDateFormat fullDateTimeFormatterForDestination = this.oppTimeFormatter.getFullDateTimeFormatterForDestination();
            date = fullDateTimeFormatterForDestination.parse(str);
            try {
                date2 = fullDateTimeFormatterForDestination.parse(oppOrderArrivalWindow.getStartDateTime());
            } catch (ParseException unused) {
            }
        } catch (ParseException unused2) {
            date = null;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        long destinationTimeInMillis = this.oppTimeFormatter.getDestinationTimeInMillis();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_ORDER_DETAIL);
        mapCreateAnalyticsMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(str));
        if (date != null && date2 != null) {
            mapCreateAnalyticsMap.put(BOOKING_WINDOW_KEY, z ? COMMON_ZERO_VALUE : String.valueOf(TimeUnit.MILLISECONDS.toMinutes(date.getTime() - destinationTimeInMillis)));
            mapCreateAnalyticsMap.put(BOOKING_DIFFERENCE_KEY, String.valueOf(TimeUnit.MILLISECONDS.toMinutes(date.getTime() - date2.getTime())));
        }
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, oppOrder.getStandName());
        this.analyticsHelper.b(ACTION_SAVE, mapCreateAnalyticsMap);
    }

    public void trackActionViewMenu(String str, String str2) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "OPPCart");
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(str2));
        this.analyticsHelper.b(ACTION_VIEW_MENU, mapCreateAnalyticsMap);
    }

    public void trackActionViewOnMap() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        this.analyticsHelper.b(ACTION_VIEW_ON_MAP, mapCreateAnalyticsMap);
    }

    public void trackActionViewOnMapReturnToList() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, "MobileOrder");
        this.analyticsHelper.b(ACTION_VIEW_ON_MAP_RETURN_TO_LIST, mapCreateAnalyticsMap);
    }

    public void trackActionViewPromoDetails(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_OPP_PROMOTION);
        mapCreateAnalyticsMap.put(DISCOUNT_CODE_KEY, str);
        this.analyticsHelper.b(ACTION_VIEW_OFFER_DETAILS, mapCreateAnalyticsMap);
    }

    public void trackActionViewYourBalance(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, str);
        this.analyticsHelper.b(ACTION_VIEW_DINE_PLAN_BALANCE, mapCreateAnalyticsMap);
    }

    public void trackArrivalWindowLoadAction(x xVar, List<MobileOrderArrivalWindowTimeBrickModel> list) {
        Map<String, String> defaultArrivalWindowLoadActionContext = getDefaultArrivalWindowLoadActionContext(xVar);
        int i = !d.a(list) ? 1 : 0;
        defaultArrivalWindowLoadActionContext.put(S_LIST_2_KEY, composeLoadActionListValues(xVar, list));
        defaultArrivalWindowLoadActionContext.put(SCREEN_VARIANT_KEY, String.valueOf(i));
        this.analyticsHelper.b(ACTION_ARRIVAL_WINDOW_LOAD, defaultArrivalWindowLoadActionContext);
    }

    public void trackConfirmation(int i, Location location) {
        trackLocation(location);
        trackActionAdbValueIncrease(i);
    }

    public void trackOnMenuProductSelected(MenuProductBaseRecyclerModel menuProductBaseRecyclerModel, MenuProduct menuProduct, Facility facility) {
        if (menuProductBaseRecyclerModel instanceof MenuProductRecyclerModel) {
            trackActionSelectItem(menuProduct, OppDineUtils.getMealPeriodName(facility), facility.getId(), facility.getName(), menuProductBaseRecyclerModel.getParentCategoryName(), menuProductBaseRecyclerModel.getCategoryName());
        } else if (menuProductBaseRecyclerModel instanceof MenuFeaturedProductRecyclerModel) {
            trackActionFeaturedItem(menuProduct, facility.getId(), facility.getName(), menuProductBaseRecyclerModel.getItemPositionAccessibility(), menuProductBaseRecyclerModel.getTotalItemsAccessibility());
        }
    }

    public void trackPaymentAnalyticsAction(OppSession oppSession, PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        if (oppSession == null) {
            return;
        }
        this.analyticsHelper.b(paymentsAnalyticsEvent.name(), getDpayContextMap(oppSession, true));
    }

    public void trackPaymentScanResultAnalyticsAction(OppSession oppSession, PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        Map<String, String> dpayContextMap = getDpayContextMap(oppSession, true);
        if (paymentsAnalyticsEvent == PaymentsAnalyticsEvent.Scan) {
            dpayContextMap.put(SEARCH_RESULTS_NUMBER_KEY, COMMON_ONE_VALUE);
        }
        this.analyticsHelper.b(ACTION_SCAN, dpayContextMap);
    }

    public void trackStateArrivalWindowNotAvailable(x xVar) {
        if (xVar == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LOCATION_KEY, xVar.getAncestorLand());
        mapCreateAnalyticsMap.put(PARK_KEY, xVar.getAncestorThemePark());
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(xVar.getId()));
        mapCreateAnalyticsMap.put(ENTITY_TYPE_KEY, AnalyticsLinkCategory.DINING);
        this.analyticsHelper.d(STATE_OPP_ARRIVAL_WINDOW_ERROR, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateCartInterstitial() {
        this.analyticsHelper.d(STATE_OPP_CART_INTERSTITIAL, TAG, createAnalyticsMap());
    }

    public void trackStateChangeArrival(OppOrder oppOrder) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LOCATION_KEY, oppOrder.getStandAncestorLocationLandArea());
        mapCreateAnalyticsMap.put(PARK_KEY, oppOrder.getStandAncestorLocationParkResort());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(oppOrder.getFacilityId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, oppOrder.getStandName());
        this.analyticsHelper.d(STATE_OPP_CHANGE_ARRIVAL_WINDOW, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateDinePlanBalance(OppSession oppSession) {
        Facility facility = oppSession.getFacility();
        DinePlan dinePlan = oppSession.getDinePlanStatus().getDinePlan();
        if (facility == null || dinePlan == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(MEAL_PERIOD_KEY, OppDineUtils.getMealPeriodName(facility));
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(DINE_PLAN_REMAINING, String.valueOf(dinePlan.getAvailableCoupons()));
        this.analyticsHelper.d(STATE_OPP_DINE_PLAN, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateMenu(OppSession oppSession, int i) {
        Map<String, String> defaultMenuStateContext = getDefaultMenuStateContext(oppSession);
        if (d.b(defaultMenuStateContext)) {
            return;
        }
        defaultMenuStateContext.put(SEARCH_AVAILABILITY_KEY, String.valueOf(i));
        this.analyticsHelper.d(STATE_OPP_MENU, TAG, defaultMenuStateContext);
    }

    public void trackStateMenuError(x xVar, String str) {
        if (xVar == null || str == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(ENTITY_TYPE_KEY, AnalyticsLinkCategory.DINING);
        mapCreateAnalyticsMap.put(LOCATION_KEY, xVar.getAncestorLand());
        mapCreateAnalyticsMap.put(PARK_KEY, xVar.getAncestorThemePark());
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(xVar.getId()));
        mapCreateAnalyticsMap.put(ALERT_MESSAGE_KEY, str);
        this.analyticsHelper.d(STATE_OPP_MENU_ERROR, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateMenuSpecialEvent(OppSession oppSession, String str) {
        Facility facility = oppSession.getFacility();
        if (facility == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        mapCreateAnalyticsMap.put(EVENT_NAME_KEY, str);
        this.analyticsHelper.d(STATE_OPP_SPECIAL_EVENT_PICK_UP, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateOrderDetail(OppOrder oppOrder, boolean z) {
        if (oppOrder == null) {
            return;
        }
        Map<String, String> mapCreateOrderDetailMap = createOrderDetailMap(oppOrder);
        mapCreateOrderDetailMap.put(BOOKING_WINDOW_KEY, getArrivalWindowBookingWindow(oppOrder, z));
        mapCreateOrderDetailMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(oppOrder));
        this.analyticsHelper.d(getStateTagByOrderState(oppOrder), TAG, mapCreateOrderDetailMap);
    }

    public void trackStatePayments(String str, Map<String, String> map) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.putAll(map);
        this.analyticsHelper.d(str, TAG, mapCreateAnalyticsMap);
    }

    public void trackStatePromotionsList() {
        this.analyticsHelper.d(STATE_OPP_CURRENT_PROMOTIONS, TAG, createAnalyticsMap());
    }

    public void trackStateRedeem(String str, String str2) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, str2);
        this.analyticsHelper.d(STATE_OPP_REDEEM, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateRestaurantDetails(x xVar) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(ENTITY_TYPE_KEY, AnalyticsLinkCategory.CATEGORY_DINING_MOBILE_ORDER);
        mapCreateAnalyticsMap.put(LOCATION_KEY, xVar.getAncestorLand());
        mapCreateAnalyticsMap.put(PARK_KEY, xVar.getAncestorLand());
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(xVar.getId()));
        this.analyticsHelper.d(STATE_OPP_DETAILS_STATE, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateRestaurantListScreen(int i, List<String> list) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(SEARCH_RESULTS_KEY, String.valueOf(i));
        if (!d.a(list)) {
            mapCreateAnalyticsMap.put(S_LIST_2_KEY, l.k(",").f(list));
        }
        this.analyticsHelper.d(STATE_OPP_RESTAURANTS_LIST, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateScanCard(OppSession oppSession) {
        if (oppSession == null) {
            return;
        }
        this.analyticsHelper.d(STATE_SCAN_CARD, TAG, getDpayContextMap(oppSession, false));
    }

    public void trackStateSubMenu(OppSession oppSession, String str, String str2, int i) {
        Map<String, String> defaultMenuStateContext = getDefaultMenuStateContext(oppSession);
        if (d.b(defaultMenuStateContext)) {
            return;
        }
        defaultMenuStateContext.put(FOOD_CATEGORY_KEY, getContextDataCategory(str2));
        defaultMenuStateContext.put(SUBCATEGORY_TYPE_KEY, getContextDataCategory(str));
        defaultMenuStateContext.put(SEARCH_RESULTS_KEY, String.valueOf(i));
        this.analyticsHelper.d(STATE_OPP_ALLERGY_MENU, TAG, defaultMenuStateContext);
    }

    public void trackStateTimesUpScreen(String str) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, str);
        this.analyticsHelper.d(STATE_OPP_TIMES_UP_PAGE, TAG, mapCreateAnalyticsMap);
    }

    public void trackStateTutorial(OppSession oppSession) {
        Facility facility = oppSession.getFacility();
        if (facility == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        this.analyticsHelper.d(STATE_OPP_TUTORIAL, TAG, mapCreateAnalyticsMap);
    }

    private void trackActionPackagingOption(OppSession oppSession, String str) {
        if (oppSession == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        mapCreateAnalyticsMap.put(TYPE_SHOWN_KEY, getFormattedPackagingOption(oppSession));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, getFacilityNameFromCart(oppSession.getCart()));
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, getOneSourceIdFromSession(oppSession));
        mapCreateAnalyticsMap.put(STORE_KEY, AnalyticsLinkCategory.DINING);
        this.analyticsHelper.b(str, mapCreateAnalyticsMap);
    }

    public void trackActionCard(String str, Facility facility) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        this.analyticsHelper.b(str, mapCreateAnalyticsMap);
    }

    public void trackActionSeeCurrentPromotions(Facility facility) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_REVIEW);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        this.analyticsHelper.b(ACTION_SEE_CURRENT_PROMOTIONS, mapCreateAnalyticsMap);
    }

    private String getArrivalWindowBookingTime(String str) {
        return OppDineArrivalWindowOrderUtils.formatAnalyticsServiceDate(str, this.oppTimeFormatter);
    }

    public void trackActionApplyPromo(String str, Facility facility) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_OPP_PROMOTION);
        mapCreateAnalyticsMap.put(DISCOUNT_CODE_KEY, str);
        mapCreateAnalyticsMap.put(ONE_SOURCE_ID_KEY, com.disney.wdpro.fnb.commons.util.y.e(facility.getId()));
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, facility.getName());
        this.analyticsHelper.b(ACTION_APPLY_PROMO, mapCreateAnalyticsMap);
    }

    public void trackStateOrderDetail(OppOrder oppOrder, boolean z, String str) {
        if (oppOrder != null || y.b(str)) {
            Map<String, String> mapCreateOrderDetailMap = createOrderDetailMap(oppOrder);
            mapCreateOrderDetailMap.put(BOOKING_WINDOW_KEY, getTimeMinutesDifference(z ? NOW_VALUE_STRING : str, null));
            mapCreateOrderDetailMap.put(BOOKING_TIME_KEY, getArrivalWindowBookingTime(str));
            this.analyticsHelper.d(getStateTagByOrderState(oppOrder), TAG, mapCreateOrderDetailMap);
        }
    }

    public void trackActionViewMenu(x xVar) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, AnalyticsLinkCategory.CATEGORY_FINDER);
        mapCreateAnalyticsMap.put(PAGE_DETAIL_NAME_KEY, xVar.getName());
        this.analyticsHelper.b(ACTION_VIEW_MENU, mapCreateAnalyticsMap);
    }

    public String getProductStringForCart(Cart cart) {
        return getProductStringForCart(cart, null);
    }

    private static ProductAnalyticsStringBuilder getProductStringBuilder(MenuProduct menuProduct) {
        return getProductStringBuilder(menuProduct, null);
    }

    public void trackActionCard(String str, String str2) {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(LINK_CATEGORY_KEY, str2);
        this.analyticsHelper.b(str, mapCreateAnalyticsMap);
    }

    private static String getProductStringWithModifiers(CartEntry cartEntry) {
        return getProductStringWithModifiers(cartEntry, null);
    }
}
