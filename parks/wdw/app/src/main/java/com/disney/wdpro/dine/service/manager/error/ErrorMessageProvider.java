package com.disney.wdpro.dine.service.manager.error;

import android.content.Context;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.EnumUtils;
import com.google.common.collect.t1;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0002JS\u0010\u0010\u001a\u00020\u0011\"\u0010\b\u0000\u0010\u0012*\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u0002H\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "createServiceErrorCodeToBookingErrorType", "", "", "Lcom/disney/wdpro/dine/service/manager/error/BookingApiErrorType;", "bookingErrorMessage", "Ljava/util/EnumMap;", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getBookingErrorMessage", "()Ljava/util/EnumMap;", "createMessageMap", "putToMap", "", "K", "", "map", PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_TYPE, "titleId", "", "bodyId", "(Ljava/util/EnumMap;Ljava/lang/Enum;Landroid/content/Context;II)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ErrorMessageProvider {

    @NotNull
    private final Context context;

    @Inject
    public ErrorMessageProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final EnumMap<BookingApiErrorType, ErrorMessage> createMessageMap() {
        EnumMap<BookingApiErrorType, ErrorMessage> enumMapS = t1.s(BookingApiErrorType.class);
        Intrinsics.checkNotNull(enumMapS);
        putToMap(enumMapS, BookingApiErrorType.FREEZING_OFFER, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.FREEZING_OFFER_DINNER_SHOW, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.DATE_OUT_OF_RANGE, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.DATE_OUT_OF_RANGE_DINNER_SHOW, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.ITEM_INVENTORY_DETAILS, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.ITEM_INVENTORY_DETAILS_DINNER_SHOW, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.GETTING_OFFER, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.GETTING_OFFER_DINNER_SHOW, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.DINING_PRICING, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.DINING_PRICING_DINNER_SHOW, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.APP_INVALID_RESPONSE, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.APP_INVALID_RESPONSE_DINNER_SHOW, this.context, R.string.dine_booking_search_not_available, R.string.dine_booking_search_meal_period_no_results);
        putToMap(enumMapS, BookingApiErrorType.INVALID_TX_BOOK_RESPONSE, this.context, R.string.booking_banner_submit_generic_error_title, R.string.booking_banner_submit_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.PENDED_OR_ALREADY_BOOKED, this.context, R.string.booking_banner_submit_generic_error_title, R.string.booking_banner_error_pended_or_already_booked);
        putToMap(enumMapS, BookingApiErrorType.INVALID_SESSION_TOKEN, this.context, R.string.booking_banner_submit_generic_error_title, R.string.booking_banner_submit_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.NO_COMPONENTS_FOUND, this.context, R.string.booking_banner_submit_generic_error_title, R.string.booking_banner_submit_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.MISSING_PARTICIPANTS_AGE, this.context, R.string.booking_banner_submit_generic_error_title, R.string.booking_banner_submit_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.MISSING_PARTICIPANTS_IDS, this.context, R.string.booking_banner_submit_generic_error_title, R.string.booking_banner_submit_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.PROCESS_CARD_ERROR, this.context, R.string.booking_banner_error_services_title, R.string.booking_banner_process_card_error_message);
        putToMap(enumMapS, BookingApiErrorType.UNKNOWN_NEW_BOOKING_CREATE_ORDER_ERROR, this.context, 0, R.string.dine_booking_search_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR, this.context, 0, R.string.dine_booking_search_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.UNKNOWN_DINNER_SHOW_CREATE_ORDER_ERROR, this.context, 0, R.string.dine_booking_search_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.UNKNOWN, this.context, 0, R.string.dine_booking_search_generic_error_message);
        putToMap(enumMapS, BookingApiErrorType.CONNECTION_ISSUE, this.context, 0, R.string.booking_banner_error_connection);
        return enumMapS;
    }

    private final <K extends Enum<K>> void putToMap(EnumMap<K, ErrorMessage> map, K type, Context context, int titleId, int bodyId) {
        String string = context.getString(bodyId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        map.put(type, new ErrorMessage(titleId != 0 ? context.getString(titleId) : null, string));
    }

    @NotNull
    public final Map<String, BookingApiErrorType> createServiceErrorCodeToBookingErrorType() {
        HashMap mapT = t1.t();
        Intrinsics.checkNotNullExpressionValue(mapT, "newHashMap(...)");
        mapT.put("071228", BookingApiErrorType.FREEZING_OFFER);
        mapT.put("071228DINNER_SHOW_CREATE_ORDER", BookingApiErrorType.FREEZING_OFFER_DINNER_SHOW);
        mapT.put("071122", BookingApiErrorType.DATE_OUT_OF_RANGE);
        mapT.put("071122DINNER_SHOW_CREATE_ORDER", BookingApiErrorType.DATE_OUT_OF_RANGE_DINNER_SHOW);
        mapT.put("071229", BookingApiErrorType.ITEM_INVENTORY_DETAILS);
        mapT.put("071229DINNER_SHOW_CREATE_ORDER", BookingApiErrorType.ITEM_INVENTORY_DETAILS_DINNER_SHOW);
        mapT.put("071225", BookingApiErrorType.GETTING_OFFER);
        mapT.put("071225DINNER_SHOW_CREATE_ORDER", BookingApiErrorType.GETTING_OFFER_DINNER_SHOW);
        mapT.put("071227", BookingApiErrorType.DINING_PRICING);
        mapT.put("071227DINNER_SHOW_CREATE_ORDER", BookingApiErrorType.DINING_PRICING_DINNER_SHOW);
        mapT.put("078401", BookingApiErrorType.APP_INVALID_RESPONSE);
        mapT.put("078401DINNER_SHOW_CREATE_ORDER", BookingApiErrorType.APP_INVALID_RESPONSE_DINNER_SHOW);
        mapT.put("071207", BookingApiErrorType.INVALID_TX_BOOK_RESPONSE);
        mapT.put("074420", BookingApiErrorType.PENDED_OR_ALREADY_BOOKED);
        mapT.put("078423", BookingApiErrorType.INVALID_SESSION_TOKEN);
        mapT.put("074411", BookingApiErrorType.MISSING_PARTICIPANTS_AGE);
        mapT.put("074117", BookingApiErrorType.NO_COMPONENTS_FOUND);
        mapT.put("074429", BookingApiErrorType.MISSING_PARTICIPANTS_IDS);
        return mapT;
    }

    @NotNull
    public final EnumMap<BookingApiErrorType, ErrorMessage> getBookingErrorMessage() {
        EnumMap<BookingApiErrorType, ErrorMessage> enumMapCheckMapMatchToEnum = EnumUtils.checkMapMatchToEnum(BookingApiErrorType.class, createMessageMap());
        Intrinsics.checkNotNullExpressionValue(enumMapCheckMapMatchToEnum, "checkMapMatchToEnum(...)");
        return enumMapCheckMapMatchToEnum;
    }
}
