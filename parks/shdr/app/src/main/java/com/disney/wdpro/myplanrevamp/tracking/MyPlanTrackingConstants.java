package com.disney.wdpro.myplanrevamp.tracking;

import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bk\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010n\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006p"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingConstants;", "", "<init>", "()V", "MYPLAN_POPUP_VIEW_EVENT", "", "EVENT_POPUP_CLICK", "EVENT_POPUP_VIEW", "EVENT_POPUP_TEXT", "EVENT_DSP_CANCEL_CLICK", "EVENT_DSP_CANCEL_SUCCESS", "PAGE_NAME_HOMEPAGE", "PAGE_NAME_TEMPLATE_DETAIL", "PAGE_NAME_PLAN_DETAIL", "KEY_EVENT_POPUP_NAME", "KEY_EVENT_BANNER_VIEW", "KEY_EVENT_BANNER_CLICK", "KEY_PLAN_DATE", "KEY_NEW_SELECTED_DATE", "KEY_ITEM_STATUS", "KEY_PLAN_WINDOW", "KEY_BANNER_NAME", "KEY_PRODUCT_NAME", "KEY_DSP_CANCEL_PARTY_NUMBER", "KEY_DSP_CANCEL_FACILITY_ID", "KEY_DSP_CANCEL_ENTITY_TYPE", "KEY_DSP_CANCEL_TIME_SLOT", "VALUE_MANUAL_PICK_DATE", "VALUE_SELECT_DATE", "VALUE_VIEW_PLAN", "VALUE_NEW_PLAN", "VALUE_NEXT", "VALUE_EMPTY", "VALUE_NOT_EMPTY", "VALUE_NULL", "VALUE_ALL_PLAN_LIST", "VALUE_ADD_FROM_TEMPLATE", "VALUE_ADD_MANUALLY", "VALUE_UPSELL", "VALUE_SWITCH_NEW_DATE", "VALUE_PARK_ADMISSION", "VALUE_ADMISSION", "VALUE_GO_MY_BINDING", "VALUE_MANAGE_PARTY", "VALUE_GO_BINDING", "VALUE_CREATE_PARTY", "VALUE_STANDBY_PASS", "VALUE_STANDBY_PASS_CANCEL", "VALUE_BACK_TO_MYPLAN", "VALUE_BACK_TO_HOMEPAGE", "MYPLAN_SCREEN_TYPE", "MYPLAN_CTA_CLICK_EVENT", "MYPLAN_CTA_NAME_EVENT", "MYPLAN_MAP_VIEW_EVENT", "MYPLAN_SEARCH_CLICK_EVENT", "MYPLAN_SEARCH_HOT_KEYWORD_CLICK_EVENT", "MYPLAN_SEARCH_RESULT_CLICK_EVENT", "MYPLAN_SEARCH_RESULT_ACTION", "MYPLAN_SEARCH_KEYWORD_KEY", "MYPLAN_SEARCH_KEYWORD_RANKING_KEY", "MYPLAN_SEARCH_PAGE_NAME", "MYPLAN_SEARCH_INPUT_PAGE_NAME", "MYPLAN_SEARCH_RESULTS_NUMBER", "MYPLAN_SEARCH_RESULTS_TIME", "MYPLAN_SEARCH_RESULTS_ORDER", "MYPLAN_SEARCH_INSERTION_NAME", "MYPLAN_ENTITY_TYPE", "MYPLAN_ITEM_TYPE", "MYPLAN_FACILITY_ID", "WISH_ITEM_PAGE_NAME", "MYPLAN_TEMPLATE_NAME_KEY", "TEMPLATE_LIST_PAGE_NAME", "TEMPLATE_DETAIL_PAGE_NAME", "MYPLAN_MAP_LIST_PAGE_NAME", "TEMPLATE_LIST_FILTER_CAT_NAME", "TEMPLATE_CAT_NAME", "ADD_CAT_NAME", "CANCEL_CAT_NAME", "SEARCH_CAT_NAME", "CHECK_PRICE_CAT_NAME", "CHOOSE_CAT_NAME", "LIST_ITEM_MOVE_CAT_NAME", "MYPLAN_DETAIL_PAGE_NAME", "PARK_ADMISSION_PAGE_NAME", "MYPLAN_ENTRY_POINT_KEY", "MYPLAN_ENTRY_POINT", "MY_PLAN_AND_SMED_ENTRY_POINT", "MYPLAN_PRODUCT_TYPE_KEY", "MYPLAN_PRODUCT_CATEGORY_KEY", "MYPLAN_IF_PAID_KEY", "DETAIL_PAGE_CTA_NAME", "MAP_CTA_NAME", "CONFIRM_CTA_NAME", "MYPLAN_FINDER_DETAIL_CTA_NAME", "MYPLAN_ADD_LISTING_CTA_NAME", "MYPLAN_CHECK_CTA_NAME", "MYPLAN_DSP_RESERVATION_BANNER_NAME", "MYPLAN_SHARE_CTA_NAME", "MORE_ACTION_CTA_NAME", "MY_COUPON_CTA_NAME", "SWITCH_DATE_CTA_NAME", "PARK_ADMISSION_CTA_NAME", "EDIT_MODE_CTA_NAME", "EDIT_PLAN_CTA_NAME", "QUICK_FILTER_CTA_NAME", "REMINDER_SETTING_CTA_NAME", "NOTIFICATION_POPUP_NAME", "SET_REMINDER_POPUP_NAME", "GO_TO_SETTINGS_CTA_NAME", "SET_CTA_NAME", "buildMyPlanPageName", UIProperty.action_value, "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanTrackingConstants {
    public static final String ADD_CAT_NAME = "add";
    public static final String CANCEL_CAT_NAME = "cancel";
    public static final String CHECK_PRICE_CAT_NAME = "check_price";
    public static final String CHOOSE_CAT_NAME = "choose";
    public static final String CONFIRM_CTA_NAME = "confirm";
    public static final String DETAIL_PAGE_CTA_NAME = "detail_page";
    public static final String EDIT_MODE_CTA_NAME = "edit_mode";
    public static final String EDIT_PLAN_CTA_NAME = "edit_plan";
    public static final String EVENT_DSP_CANCEL_CLICK = "standbypass_memberselectionpage_cancel_click";
    public static final String EVENT_DSP_CANCEL_SUCCESS = "standbypass_cancel_success";
    public static final String EVENT_POPUP_CLICK = "popup_click";
    public static final String EVENT_POPUP_TEXT = "popup_text";
    public static final String EVENT_POPUP_VIEW = "popup_view";
    public static final String GO_TO_SETTINGS_CTA_NAME = "go_to_settings";
    public static final MyPlanTrackingConstants INSTANCE = new MyPlanTrackingConstants();
    public static final String KEY_BANNER_NAME = "banner_name";
    public static final String KEY_DSP_CANCEL_ENTITY_TYPE = "entity_type";
    public static final String KEY_DSP_CANCEL_FACILITY_ID = "facility_id";
    public static final String KEY_DSP_CANCEL_PARTY_NUMBER = "party_number";
    public static final String KEY_DSP_CANCEL_TIME_SLOT = "time_slot";
    public static final String KEY_EVENT_BANNER_CLICK = "banner_click";
    public static final String KEY_EVENT_BANNER_VIEW = "banner_view";
    public static final String KEY_EVENT_POPUP_NAME = "popup_name";
    public static final String KEY_ITEM_STATUS = "item_status";
    public static final String KEY_NEW_SELECTED_DATE = "new_selected_date";
    public static final String KEY_PLAN_DATE = "plan_date";
    public static final String KEY_PLAN_WINDOW = "plan_window";
    public static final String KEY_PRODUCT_NAME = "product_name";
    public static final String LIST_ITEM_MOVE_CAT_NAME = "drag";
    public static final String MAP_CTA_NAME = "map";
    public static final String MORE_ACTION_CTA_NAME = "more_action";
    public static final String MYPLAN_ADD_LISTING_CTA_NAME = "add_listing";
    public static final String MYPLAN_CHECK_CTA_NAME = "check";
    public static final String MYPLAN_CTA_CLICK_EVENT = "cta_click";
    public static final String MYPLAN_CTA_NAME_EVENT = "cta_name";
    public static final String MYPLAN_DETAIL_PAGE_NAME = "purchased_item_detail";
    public static final String MYPLAN_DSP_RESERVATION_BANNER_NAME = "dsp_reservation";
    public static final String MYPLAN_ENTITY_TYPE = "entity_type";
    public static final String MYPLAN_ENTRY_POINT = "my_plan";
    public static final String MYPLAN_ENTRY_POINT_KEY = "entry_point";
    public static final String MYPLAN_FACILITY_ID = "facility_id";
    public static final String MYPLAN_FINDER_DETAIL_CTA_NAME = "finder_detail";
    public static final String MYPLAN_IF_PAID_KEY = "if_paid";
    public static final String MYPLAN_ITEM_TYPE = "item_type";
    public static final String MYPLAN_MAP_LIST_PAGE_NAME = "map";
    public static final String MYPLAN_MAP_VIEW_EVENT = "map_view";
    public static final String MYPLAN_POPUP_VIEW_EVENT = "popup_view";
    public static final String MYPLAN_PRODUCT_CATEGORY_KEY = "product_category";
    public static final String MYPLAN_PRODUCT_TYPE_KEY = "product_type";
    public static final String MYPLAN_SCREEN_TYPE = "myplan";
    public static final String MYPLAN_SEARCH_CLICK_EVENT = "search_apply_click";
    public static final String MYPLAN_SEARCH_HOT_KEYWORD_CLICK_EVENT = "hot_keyword_click";
    public static final String MYPLAN_SEARCH_INPUT_PAGE_NAME = "tools/myplan/wish_item/searchinput";
    public static final String MYPLAN_SEARCH_INSERTION_NAME = "insertion_name";
    public static final String MYPLAN_SEARCH_KEYWORD_KEY = "search_keyword";
    public static final String MYPLAN_SEARCH_KEYWORD_RANKING_KEY = "search_keyword_ranking";
    public static final String MYPLAN_SEARCH_PAGE_NAME = "tools/myplan/wish_item/searchresult";
    public static final String MYPLAN_SEARCH_RESULTS_NUMBER = "search_results_number";
    public static final String MYPLAN_SEARCH_RESULTS_ORDER = "search_results_order";
    public static final String MYPLAN_SEARCH_RESULTS_TIME = "search_results_time";
    public static final String MYPLAN_SEARCH_RESULT_ACTION = "search_result";
    public static final String MYPLAN_SEARCH_RESULT_CLICK_EVENT = "search_result_click";
    public static final String MYPLAN_SHARE_CTA_NAME = "share";
    public static final String MYPLAN_TEMPLATE_NAME_KEY = "template_name";
    public static final String MY_COUPON_CTA_NAME = "my_coupon";
    public static final String MY_PLAN_AND_SMED_ENTRY_POINT = "my_plan_and_smed";
    public static final String NOTIFICATION_POPUP_NAME = "notification";
    public static final String PAGE_NAME_HOMEPAGE = "hp";
    public static final String PAGE_NAME_PLAN_DETAIL = "all_plan_list/plan_detail";
    public static final String PAGE_NAME_TEMPLATE_DETAIL = "template_detail";
    public static final String PARK_ADMISSION_CTA_NAME = "park_admission";
    public static final String PARK_ADMISSION_PAGE_NAME = "park_admission";
    public static final String QUICK_FILTER_CTA_NAME = "quick_filter";
    public static final String REMINDER_SETTING_CTA_NAME = "reminder_setting";
    public static final String SEARCH_CAT_NAME = "search";
    public static final String SET_CTA_NAME = "set";
    public static final String SET_REMINDER_POPUP_NAME = "set_reminder";
    public static final String SWITCH_DATE_CTA_NAME = "switch_date";
    public static final String TEMPLATE_CAT_NAME = "template";
    public static final String TEMPLATE_DETAIL_PAGE_NAME = "template_detail";
    public static final String TEMPLATE_LIST_FILTER_CAT_NAME = "filter";
    public static final String TEMPLATE_LIST_PAGE_NAME = "template_list";
    public static final String VALUE_ADD_FROM_TEMPLATE = "add_from_template";
    public static final String VALUE_ADD_MANUALLY = "add_manually";
    public static final String VALUE_ADMISSION = "admission";
    public static final String VALUE_ALL_PLAN_LIST = "all_plan_list";
    public static final String VALUE_BACK_TO_HOMEPAGE = "back_to_homepage";
    public static final String VALUE_BACK_TO_MYPLAN = "back_to_myplan";
    public static final String VALUE_CREATE_PARTY = "create_party";
    public static final String VALUE_EMPTY = "empty";
    public static final String VALUE_GO_BINDING = "go_binding";
    public static final String VALUE_GO_MY_BINDING = "go_my_binding";
    public static final String VALUE_MANAGE_PARTY = "manage_party";
    public static final String VALUE_MANUAL_PICK_DATE = "manual_pick_date";
    public static final String VALUE_NEW_PLAN = "new_plan";
    public static final String VALUE_NEXT = "next";
    public static final String VALUE_NOT_EMPTY = "not_empty";
    public static final String VALUE_NULL = "NULL";
    public static final String VALUE_PARK_ADMISSION = "park_admission";
    public static final String VALUE_SELECT_DATE = "select_date";
    public static final String VALUE_STANDBY_PASS = "standby_pass";
    public static final String VALUE_STANDBY_PASS_CANCEL = "tools/standbypass/cancel/memberselection";
    public static final String VALUE_SWITCH_NEW_DATE = "switch_new_date";
    public static final String VALUE_UPSELL = "upsell";
    public static final String VALUE_VIEW_PLAN = "view_plan";
    public static final String WISH_ITEM_PAGE_NAME = "wish_item";

    private MyPlanTrackingConstants() {
    }

    public final String buildMyPlanPageName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return "tools/myplan/" + value;
    }
}
