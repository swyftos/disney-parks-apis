package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\bj\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010k\u001a\b\u0012\u0004\u0012\u00020m0l*\u00020n\u001a\n\u0010o\u001a\u00020p*\u00020n\u001a0\u0010q\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s0rj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s`t*\u00020u2\b\b\u0002\u0010v\u001a\u00020\u0001\u001a>\u0010w\u001a\u00020x2\u0006\u0010v\u001a\u00020\u00012\n\u0010y\u001a\u0006\u0012\u0002\b\u00030l2\"\u0010z\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s0rj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s`t\u001aB\u0010{\u001a\u00020x2\u000e\u0010y\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030|2\u0006\u0010}\u001a\u00020\u00012\"\u0010z\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s0rj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s`t\u001a\r\u0010~\u001a\u0004\u0018\u00010\u007f*\u00030\u0080\u0001\u001a\u000f\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001*\u00030\u0080\u0001\u001a.\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001*\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s\u0018\u00010rj\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s\u0018\u0001`t\u001a.\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001*\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s\u0018\u00010rj\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s\u0018\u0001`t\u001a\u000f\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001*\u00030\u0080\u0001\u001a\u000f\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u0001*\u00030\u0080\u0001\u001a\u0012\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020m0l*\u00030\u0080\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010(\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010)\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010*\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010+\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010-\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00104\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00105\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00106\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00108\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010:\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010<\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010=\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010>\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010?\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010@\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010B\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010C\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010D\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010E\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010F\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010G\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010H\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010I\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010K\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010L\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010M\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010N\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010O\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010P\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Q\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010R\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010S\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010T\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010U\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010V\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010W\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010X\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Y\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Z\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010[\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\\\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010]\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010^\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010_\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010`\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010c\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010d\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010g\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010h\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010i\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010j\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u009c\u0001"}, d2 = {"OLCI_FORM", "", "ERROR_PAGE", "COMMON", "CHECKED_IN", "SAVE_LABEL", "CONTINUE_LABEL", "NEXT_LABEL", "CANCEL_LABEL", "OLCI_HEADER", "TITLE", "TITLE_ACCESSIBILITY", "TITLE_VACATION_INFO", "TITLE_VACATION_INFO_ACCESSIBILITY", "INFORMATION_SECTION", "RESORT_COMMUNICATION_SECTION", "SETTLEMENT_DETAILS_SECTION", "RESORT_PIN_SECTION", "SET_PIN_SECTION", "PET_POLICY_SECTION", "ROOM_REQUEST_SECTION", "RESERVATION_ADDRESS_SECTION", "RESERVATION_ADDRESS_MODAL_SECTION", "TERMS_AND_CONDITIONS_SECTION", "RESORT_ARRIVAL_TIME_SECTION", "ARRIVAL_TIME_RANGE", "ADDITIONAL_INFORMATION_DETAIL_REVIEW", "ADDITIONAL_INFORMATION_DETAIL", "ADDITIONAL_INFORMATION_TEXT", "REVIEW_DETAILS", "DESCRIPTION", "LINK_TEXT", "LINK_TEXT_ACCESSIBILITY", "ACCEPT", "DONE", "EMAIL", "PHONE", "MOBILE_INFO_TEXT_AVAILABILITY", "MOBILE_INFO_TEXT_RATES", "REVIEW_EMAIL", "REVIEW_PHONE", "REVIEW_NO_EMAIL", "REVIEW_NO_PHONE", "PRIVACY_POLICY_TEXT", "PRIVACY_POLICY_LINK", "EMPTY_TEXT", "INVALID_PHONE_TEXT", "INVALID_EMAIL_TEXT", "SCAN_CARD_TEXT", "ADD_CARD_TEXT", "UPDATE_CARD_TEXT", "PIN_NOT_SET_TEXT", "PIN_NOT_SET_TEXT_SECOND", "PIN_ALREADY_SET_TEXT", "SET_PIN", "ENTER_PIN_WATER_MARK", "CONFIRM_PIN_WATER_MARK", "ALREADY_PIN_SET", "PIN_CHECKBOX_MESSAGE", "MANAGE_PIN", "YOUR_PIN", "DISABLED_MESSAGE", "PIN_ERROR", "PIN_NUMBER_ERROR", "PIN_NUMBER_SEQUENTIAL_ERROR", "CONFIRM_PIN_ERROR", "PIN_MISS_MATCH", "NO_REQUEST_TEXT", "PREFER_ROOM_READY", "ROOM_REQUEST_FIRST", "ROOM_REQUEST_SECOND", "PET_COUNT", "MIN_PET_COUNT", "MAX_PET_COUNT", "YES", "NO", "REQUIRED_FIELD_MISSING", "REQUIRED_FIELD_TEXT", "COUNTRY_LABEL", "ADDRESS_LINE_ONE_LABEL", "ADDRESS_LINE_TWO_LABEL", "CITY_LABEL", "STATE_LABEL", "PROVINCE_LABEL", "COUNTY_LABEL", "TERRITORY_LABEL", "ZIP_CODE_LABEL", "POSTAL_CODE_LABEL", "SAVE_ADDRESS_TO_PROFILE_TEXT", "ENTER_ADDRESS", "ENTER_CITY", "ENTER_STATE", "ENTER_POSTAL_CODE", "ENTER_ZIP_CODE", "ADDRESS_ERROR", "CITY_ERROR", "ZIP_CODE_ERROR", "GENERIC_ERROR", "POST_SAVE_ERROR", "CANCEL_RES_ERROR", "WRONG_GUEST_ERROR", "HEADER_TEXT", "CTA_BUTTON_TEXT", "STANDARD_RESORT_ARRIVAL_TIME_PARAM", "ARRIVAL_DATE_PARAM", "ARRIVAL_TIME_PARAM", "STRING_PARAM", "extractArrivalTimeRange", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContentRes;", "mapToCheckInStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "mapToModuleDescriptionToHashMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Description;", "section", "getListFromValue", "", "value", "formLabel", "getLinkedTreeMapFromValue", "Lcom/google/gson/internal/LinkedTreeMap;", BuildConfig.FLAVOR, "mapToErrorContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Module;", "mapToCheckedInContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "mapToCommonContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "mapToOlciHeader", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "mapToInformationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;", "mapToResortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "mapToSettlementDetailSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SettlementDetailSection;", "mapToResortPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortPinSection;", "mapToSetPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;", "mapToRoomRequestSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;", "mapToReservationAddressSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;", "mapPetPolicySection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "mapToReservationAddressModalSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "mapToTermsAndCondition", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;", "mapToArrivalTimeRange", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInStaticContentRes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStaticContentRes.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContentResKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,551:1\n1#2:552\n1#2:577\n1869#3,2:553\n1869#3,2:555\n1869#3,2:557\n1869#3,2:559\n1869#3:561\n1870#3:564\n295#3,2:565\n1617#3,9:567\n1869#3:576\n1870#3:578\n1626#3:579\n1400#4,2:562\n*S KotlinDebug\n*F\n+ 1 CheckInStaticContentRes.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContentResKt\n*L\n546#1:577\n176#1:553,2\n189#1:555,2\n278#1:557,2\n283#1:559,2\n450#1:561\n450#1:564\n543#1:565,2\n546#1:567,9\n546#1:576\n546#1:578\n546#1:579\n455#1:562,2\n*E\n"})
public final class CheckInStaticContentResKt {

    @NotNull
    private static final String ACCEPT = "accept";

    @NotNull
    private static final String ADDITIONAL_INFORMATION_DETAIL = "additionalInformationDetail";

    @NotNull
    private static final String ADDITIONAL_INFORMATION_DETAIL_REVIEW = "additionalInformationDetailReview";

    @NotNull
    private static final String ADDITIONAL_INFORMATION_TEXT = "additionalInformationText";

    @NotNull
    private static final String ADDRESS_ERROR = "addressError";

    @NotNull
    private static final String ADDRESS_LINE_ONE_LABEL = "addressLineOneLabel";

    @NotNull
    private static final String ADDRESS_LINE_TWO_LABEL = "addressLineTwoLabel";

    @NotNull
    private static final String ADD_CARD_TEXT = "addCardText";

    @NotNull
    private static final String ALREADY_PIN_SET = "alreadyPinSet";

    @NotNull
    public static final String ARRIVAL_DATE_PARAM = "${arrivalDate}";

    @NotNull
    public static final String ARRIVAL_TIME_PARAM = "${arrivalTime}";

    @NotNull
    private static final String ARRIVAL_TIME_RANGE = "arrivalTimeRange";

    @NotNull
    private static final String CANCEL_LABEL = "cancelLabel";

    @NotNull
    private static final String CANCEL_RES_ERROR = "cancelResError";

    @NotNull
    private static final String CHECKED_IN = "alreadyCheckedIn";

    @NotNull
    private static final String CITY_ERROR = "cityError";

    @NotNull
    private static final String CITY_LABEL = "cityLabel";

    @NotNull
    private static final String COMMON = "common";

    @NotNull
    private static final String CONFIRM_PIN_ERROR = "confirmPINError";

    @NotNull
    private static final String CONFIRM_PIN_WATER_MARK = "confirmPinWaterMark";

    @NotNull
    private static final String CONTINUE_LABEL = "continueLabel";

    @NotNull
    private static final String COUNTRY_LABEL = "countryLabel";

    @NotNull
    private static final String COUNTY_LABEL = "countyLabel";

    @NotNull
    private static final String CTA_BUTTON_TEXT = "ctaButtonText";

    @NotNull
    private static final String DESCRIPTION = "description";

    @NotNull
    private static final String DISABLED_MESSAGE = "disabledMessage";

    @NotNull
    private static final String DONE = "done";

    @NotNull
    private static final String EMAIL = "email";

    @NotNull
    private static final String EMPTY_TEXT = "emptyText";

    @NotNull
    private static final String ENTER_ADDRESS = "enterAddress";

    @NotNull
    private static final String ENTER_CITY = "enterCity";

    @NotNull
    private static final String ENTER_PIN_WATER_MARK = "enterPinWaterMark";

    @NotNull
    private static final String ENTER_POSTAL_CODE = "enterPostalCode";

    @NotNull
    private static final String ENTER_STATE = "enterState";

    @NotNull
    private static final String ENTER_ZIP_CODE = "enterZipCode";

    @NotNull
    private static final String ERROR_PAGE = "errorPage";

    @NotNull
    private static final String GENERIC_ERROR = "genericError";

    @NotNull
    private static final String HEADER_TEXT = "headerText";

    @NotNull
    private static final String INFORMATION_SECTION = "informationSection";

    @NotNull
    private static final String INVALID_EMAIL_TEXT = "invalidEmailText";

    @NotNull
    private static final String INVALID_PHONE_TEXT = "invalidPhoneText";

    @NotNull
    private static final String LINK_TEXT = "linkText";

    @NotNull
    private static final String LINK_TEXT_ACCESSIBILITY = "linkTextAccesability";

    @NotNull
    private static final String MANAGE_PIN = "managePin";

    @NotNull
    private static final String MAX_PET_COUNT = "maxPetCount";

    @NotNull
    private static final String MIN_PET_COUNT = "minPetCount";

    @NotNull
    private static final String MOBILE_INFO_TEXT_AVAILABILITY = "mobileInfoTextAvailability";

    @NotNull
    private static final String MOBILE_INFO_TEXT_RATES = "mobileInfoTextRates";

    @NotNull
    private static final String NEXT_LABEL = "nextLabel";

    @NotNull
    private static final String NO = "no";

    @NotNull
    private static final String NO_REQUEST_TEXT = "noRequestText";

    @NotNull
    private static final String OLCI_FORM = "olciForm";

    @NotNull
    private static final String OLCI_HEADER = "olciHeader";

    @NotNull
    private static final String PET_COUNT = "petCount";

    @NotNull
    private static final String PET_POLICY_SECTION = "petDetails";

    @NotNull
    private static final String PHONE = "phone";

    @NotNull
    private static final String PIN_ALREADY_SET_TEXT = "pinAlreadySetText";

    @NotNull
    private static final String PIN_CHECKBOX_MESSAGE = "pinCheckBoxMessage";

    @NotNull
    private static final String PIN_ERROR = "pinError";

    @NotNull
    private static final String PIN_MISS_MATCH = "pinMissMatch";

    @NotNull
    private static final String PIN_NOT_SET_TEXT = "pinNotSetText1";

    @NotNull
    private static final String PIN_NOT_SET_TEXT_SECOND = "pinNotSetText2";

    @NotNull
    private static final String PIN_NUMBER_ERROR = "pinNumberError";

    @NotNull
    private static final String PIN_NUMBER_SEQUENTIAL_ERROR = "pinNumberSequentialError";

    @NotNull
    private static final String POSTAL_CODE_LABEL = "postalCodeLabel";

    @NotNull
    private static final String POST_SAVE_ERROR = "postSaveError";

    @NotNull
    private static final String PREFER_ROOM_READY = "preferRoomReady";

    @NotNull
    private static final String PRIVACY_POLICY_LINK = "privacyPolicylink";

    @NotNull
    private static final String PRIVACY_POLICY_TEXT = "privacyPolicyText";

    @NotNull
    private static final String PROVINCE_LABEL = "proviceLabel";

    @NotNull
    private static final String REQUIRED_FIELD_MISSING = "requiredFieldsMissing";

    @NotNull
    private static final String REQUIRED_FIELD_TEXT = "requiredFieldText";

    @NotNull
    private static final String RESERVATION_ADDRESS_MODAL_SECTION = "reservationAddressModal";

    @NotNull
    private static final String RESERVATION_ADDRESS_SECTION = "reservationAddress";

    @NotNull
    private static final String RESORT_ARRIVAL_TIME_SECTION = "resortArrivalTime";

    @NotNull
    private static final String RESORT_COMMUNICATION_SECTION = "resortCommunication";

    @NotNull
    private static final String RESORT_PIN_SECTION = "resortPin";

    @NotNull
    private static final String REVIEW_DETAILS = "reviewDetails";

    @NotNull
    private static final String REVIEW_EMAIL = "reviewEmail";

    @NotNull
    private static final String REVIEW_NO_EMAIL = "reviewNoEmail";

    @NotNull
    private static final String REVIEW_NO_PHONE = "reviewNoPhone";

    @NotNull
    private static final String REVIEW_PHONE = "reviewPhone";

    @NotNull
    private static final String ROOM_REQUEST_FIRST = "roomRequestFirst";

    @NotNull
    private static final String ROOM_REQUEST_SECOND = "roomRequestSecond";

    @NotNull
    private static final String ROOM_REQUEST_SECTION = "roomRequests";

    @NotNull
    private static final String SAVE_ADDRESS_TO_PROFILE_TEXT = "saveAddressToProfileText";

    @NotNull
    private static final String SAVE_LABEL = "saveLabel";

    @NotNull
    private static final String SCAN_CARD_TEXT = "scanCardText";

    @NotNull
    private static final String SETTLEMENT_DETAILS_SECTION = "settlementDetails";

    @NotNull
    private static final String SET_PIN = "setPin";

    @NotNull
    private static final String SET_PIN_SECTION = "setPin";

    @NotNull
    public static final String STANDARD_RESORT_ARRIVAL_TIME_PARAM = "${standarResortArrivalTime}";

    @NotNull
    private static final String STATE_LABEL = "stateLabel";

    @NotNull
    public static final String STRING_PARAM = "%1$s";

    @NotNull
    private static final String TERMS_AND_CONDITIONS_SECTION = "termsAndConditions";

    @NotNull
    private static final String TERRITORY_LABEL = "territoryLabel";

    @NotNull
    private static final String TITLE = "title";

    @NotNull
    private static final String TITLE_ACCESSIBILITY = "titleAccessibility";

    @NotNull
    private static final String TITLE_VACATION_INFO = "titleVacationInfo";

    @NotNull
    private static final String TITLE_VACATION_INFO_ACCESSIBILITY = "titleVacationInfoAccessibility";

    @NotNull
    private static final String UPDATE_CARD_TEXT = "updateCardText";

    @NotNull
    private static final String WRONG_GUEST_ERROR = "wrongGuestError";

    @NotNull
    private static final String YES = "yes";

    @NotNull
    private static final String YOUR_PIN = "yourPin";

    @NotNull
    private static final String ZIP_CODE_ERROR = "zipCodeError";

    @NotNull
    private static final String ZIP_CODE_LABEL = "zipCodeLabel";

    @NotNull
    public static final List<ArrivalTimeRange> extractArrivalTimeRange(@NotNull CheckInStaticContentRes checkInStaticContentRes) {
        List<ArrivalTimeRange> listMapToArrivalTimeRange;
        Object next;
        List<Module> childrenModule;
        Object next2;
        Intrinsics.checkNotNullParameter(checkInStaticContentRes, "<this>");
        Iterator<T> it = checkInStaticContentRes.getModules().iterator();
        do {
            listMapToArrivalTimeRange = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals(((Module) next).getId(), OLCI_FORM, true));
        Module module = (Module) next;
        if (module != null && (childrenModule = module.getChildrenModule()) != null) {
            Iterator<T> it2 = childrenModule.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!StringsKt.equals(((Module) next2).getId(), RESORT_ARRIVAL_TIME_SECTION, true));
            Module module2 = (Module) next2;
            if (module2 != null) {
                listMapToArrivalTimeRange = mapToArrivalTimeRange(module2);
            }
        }
        return listMapToArrivalTimeRange == null ? CollectionsKt.emptyList() : listMapToArrivalTimeRange;
    }

    public static final void getLinkedTreeMapFromValue(@NotNull LinkedTreeMap<?, ?> linkedTreeMap, @NotNull String str, @NotNull HashMap<String, Object> map) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(linkedTreeMap, "value");
        Intrinsics.checkNotNullParameter(str, BuildConfig.FLAVOR);
        Intrinsics.checkNotNullParameter(map, "formLabel");
        Set setKeySet = linkedTreeMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        if (StringsKt.equals(str, YES, true)) {
            for (Object obj : setKeySet) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj;
                if (str2.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((Object) CharsKt.titlecase(str2.charAt(0)));
                    String strSubstring = str2.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    string2 = sb.toString();
                } else {
                    string2 = str2;
                }
                String str3 = YES + string2;
                Object obj2 = linkedTreeMap.get(str2);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                map.put(str3, (String) obj2);
            }
            return;
        }
        for (Object obj3 : setKeySet) {
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj3;
            if (str4.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append((Object) CharsKt.titlecase(str4.charAt(0)));
                String strSubstring2 = str4.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb2.append(strSubstring2);
                string = sb2.toString();
            } else {
                string = str4;
            }
            String str5 = NO + string;
            Object obj4 = linkedTreeMap.get(str4);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            map.put(str5, (String) obj4);
        }
    }

    public static final void getListFromValue(@NotNull String str, @NotNull List<?> list, @NotNull HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(str, "section");
        Intrinsics.checkNotNullParameter(list, "value");
        Intrinsics.checkNotNullParameter(map, "formLabel");
        if (StringsKt.equals(str, ROOM_REQUEST_SECTION, true)) {
            Object objFirst = CollectionsKt.first(list);
            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type kotlin.String");
            map.put(ROOM_REQUEST_FIRST, (String) objFirst);
            Object objLast = CollectionsKt.last(list);
            Intrinsics.checkNotNull(objLast, "null cannot be cast to non-null type kotlin.String");
            map.put(ROOM_REQUEST_SECOND, (String) objLast);
        }
    }

    @Nullable
    public static final PetPolicySection mapPetPolicySection(@NotNull Module module) {
        KeyType keyType;
        double d;
        double d2;
        Intrinsics.checkNotNullParameter(module, "<this>");
        ArrayList arrayList = new ArrayList();
        List<Description> descriptions = module.getDescriptions();
        if (descriptions != null) {
            for (Description description : descriptions) {
                Map sections = description.getSections();
                if (sections == null) {
                    sections = MapsKt.emptyMap();
                }
                List<DeepLink> deeplinks = description.getDeeplinks();
                if (deeplinks == null) {
                    deeplinks = CollectionsKt.emptyList();
                }
                KeyType[] keyTypeArrValues = KeyType.values();
                int length = keyTypeArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        keyType = null;
                        break;
                    }
                    keyType = keyTypeArrValues[i];
                    if (Intrinsics.areEqual(keyType.getId(), description.getId())) {
                        break;
                    }
                    i++;
                }
                if (keyType == null) {
                    keyType = KeyType.DEFAULT;
                }
                Object orDefault = sections.getOrDefault("title", "");
                Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.String");
                String str = (String) orDefault;
                Object orDefault2 = sections.getOrDefault(TITLE_ACCESSIBILITY, "");
                Intrinsics.checkNotNull(orDefault2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) orDefault2;
                Object orDefault3 = sections.getOrDefault("description", "");
                Intrinsics.checkNotNull(orDefault3, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) orDefault3;
                Object orDefault4 = sections.getOrDefault(ADDITIONAL_INFORMATION_TEXT, "");
                Intrinsics.checkNotNull(orDefault4, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) orDefault4;
                Object orDefault5 = sections.getOrDefault(PET_COUNT, "");
                Intrinsics.checkNotNull(orDefault5, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) orDefault5;
                Object obj = sections.get(MIN_PET_COUNT);
                if (obj != null) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    d = Double.parseDouble((String) obj);
                } else {
                    d = 0.0d;
                }
                double d3 = d;
                Object obj2 = sections.get(MAX_PET_COUNT);
                if (obj2 != null) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    d2 = Double.parseDouble((String) obj2);
                } else {
                    d2 = 2.0d;
                }
                double d4 = d2;
                Object orDefault6 = sections.getOrDefault(ACCEPT, "");
                Intrinsics.checkNotNull(orDefault6, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) orDefault6;
                Object orDefault7 = sections.getOrDefault(DONE, "");
                Intrinsics.checkNotNull(orDefault7, "null cannot be cast to non-null type kotlin.String");
                String str7 = (String) orDefault7;
                Object orDefault8 = sections.getOrDefault(LINK_TEXT, "");
                Intrinsics.checkNotNull(orDefault8, "null cannot be cast to non-null type kotlin.String");
                String str8 = (String) orDefault8;
                Object orDefault9 = sections.getOrDefault(LINK_TEXT_ACCESSIBILITY, "");
                Intrinsics.checkNotNull(orDefault9, "null cannot be cast to non-null type kotlin.String");
                arrayList.add(new PetPolicyDescription(keyType, new Section(str, str2, str3, str4, str5, d3, d4, str6, str7, str8, (String) orDefault9, null, null, null, 14336, null), deeplinks));
            }
        }
        HashMap<String, String> sections2 = module.getSections();
        if (sections2 == null) {
            return null;
        }
        String str9 = sections2.get("title");
        String str10 = str9 == null ? "" : str9;
        String str11 = sections2.get(TITLE_ACCESSIBILITY);
        String str12 = str11 == null ? "" : str11;
        String str13 = sections2.get(ADDITIONAL_INFORMATION_TEXT);
        String str14 = str13 == null ? "" : str13;
        String str15 = sections2.get("description");
        return new PetPolicySection(new Section(str10, str12, str15 == null ? "" : str15, str14, null, 0.0d, 0.0d, null, null, null, null, null, null, null, 16368, null), arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    @NotNull
    public static final List<ArrivalTimeRange> mapToArrivalTimeRange(@NotNull Module module) {
        HashMap<String, Object> sections;
        Object next;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        if (descriptions != null) {
            Iterator<T> it = descriptions.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals(((Description) next).getId(), "form-label", true));
            Description description = (Description) next;
            if (description != null) {
                sections = description.getSections();
            } else {
                sections = null;
            }
        } else {
            sections = null;
        }
        Object obj = sections != null ? sections.get(ARRIVAL_TIME_RANGE) : null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Map map = obj2 instanceof Map ? (Map) obj2 : null;
            ArrivalTimeRange arrivalTimeRange = map == null ? null : new ArrivalTimeRange((String) map.get(BuildConfig.FLAVOR), (String) map.get("value"));
            if (arrivalTimeRange != null) {
                arrayList.add(arrivalTimeRange);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final CheckInStaticContent mapToCheckInStaticContent(@NotNull CheckInStaticContentRes checkInStaticContentRes) {
        CheckedInContent checkedInContentMapToCheckedInContent;
        Object next;
        Object next2;
        Object next3;
        Module module;
        Intrinsics.checkNotNullParameter(checkInStaticContentRes, "<this>");
        CheckInStaticContent checkInStaticContent = new CheckInStaticContent();
        Iterator<T> it = checkInStaticContentRes.getModules().iterator();
        do {
            checkedInContentMapToCheckedInContent = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals(((Module) next).getId(), OLCI_FORM, true));
        Module module2 = (Module) next;
        if (module2 != null) {
            List<Description> descriptions = module2.getDescriptions();
            if (descriptions != null) {
                for (Description description : descriptions) {
                    if (StringsKt.equals(description.getId(), OLCI_HEADER, true)) {
                        checkInStaticContent.setHeader(mapToOlciHeader(mapToModuleDescriptionToHashMap$default(description, null, 1, null)));
                    } else if (StringsKt.equals(description.getId(), COMMON, true)) {
                        checkInStaticContent.setCommonContent(mapToCommonContent(mapToModuleDescriptionToHashMap$default(description, null, 1, null)));
                    }
                }
            }
            List<Module> childrenModule = module2.getChildrenModule();
            if (childrenModule != null) {
                for (Module module3 : childrenModule) {
                    if (StringsKt.equals(module3.getId(), INFORMATION_SECTION, true)) {
                        checkInStaticContent.setInformationSection(mapToInformationSection(module3));
                    } else if (StringsKt.equals(module3.getId(), RESORT_COMMUNICATION_SECTION, true)) {
                        checkInStaticContent.setResortCommunicationSection(mapToResortCommunicationSection(module3));
                    } else if (StringsKt.equals(module3.getId(), SETTLEMENT_DETAILS_SECTION, true)) {
                        checkInStaticContent.setSettlementDetailSection(mapToSettlementDetailSection(module3));
                    } else if (StringsKt.equals(module3.getId(), RESORT_PIN_SECTION, true)) {
                        checkInStaticContent.setResortPinSection(mapToResortPinSection(module3));
                    } else if (StringsKt.equals(module3.getId(), "setPin", true)) {
                        checkInStaticContent.setSetPinSection(mapToSetPinSection(module3));
                    } else if (StringsKt.equals(module3.getId(), ROOM_REQUEST_SECTION, true)) {
                        checkInStaticContent.setRoomRequestSection(mapToRoomRequestSection(module3));
                    } else if (StringsKt.equals(module3.getId(), RESERVATION_ADDRESS_SECTION, true)) {
                        checkInStaticContent.setReservationAddressSection(mapToReservationAddressSection(module3));
                    } else if (StringsKt.equals(module3.getId(), RESERVATION_ADDRESS_MODAL_SECTION, true)) {
                        checkInStaticContent.setReservationAddressModalSection(mapToReservationAddressModalSection(module3));
                    } else if (StringsKt.equals(module3.getId(), TERMS_AND_CONDITIONS_SECTION, true)) {
                        checkInStaticContent.setTermsAndConditionsSection(mapToTermsAndCondition(module3));
                    } else if (StringsKt.equals(module3.getId(), PET_POLICY_SECTION, true)) {
                        checkInStaticContent.setPetPolicySection(mapPetPolicySection(module3));
                    }
                }
            }
        }
        Iterator<T> it2 = checkInStaticContentRes.getModules().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!StringsKt.equals(((Module) next2).getId(), ERROR_PAGE, true));
        Module module4 = (Module) next2;
        if (module4 != null) {
            List<Module> childrenModule2 = module4.getChildrenModule();
            checkInStaticContent.setErrorContent((childrenModule2 == null || (module = (Module) CollectionsKt.firstOrNull(childrenModule2)) == null) ? null : mapToErrorContent(module));
            List<Module> childrenModule3 = module4.getChildrenModule();
            if (childrenModule3 != null) {
                Iterator<T> it3 = childrenModule3.iterator();
                do {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                } while (!StringsKt.equals(((Module) next3).getId(), CHECKED_IN, true));
                Module module5 = (Module) next3;
                if (module5 != null) {
                    checkedInContentMapToCheckedInContent = mapToCheckedInContent(module5);
                }
            }
            checkInStaticContent.setCheckedInContent(checkedInContentMapToCheckedInContent);
        }
        return checkInStaticContent;
    }

    @Nullable
    public static final CheckedInContent mapToCheckedInContent(@NotNull Module module) {
        CheckedInImage checkedInImage;
        String url;
        Intrinsics.checkNotNullParameter(module, "<this>");
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str = sections.get(HEADER_TEXT);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = sections.get(CTA_BUTTON_TEXT);
        if (str3 == null) {
            str3 = "";
        }
        Media media = module.getMedia();
        if (media != null && (checkedInImage = media.getCheckedInImage()) != null && (url = checkedInImage.getUrl()) != null) {
            str2 = url;
        }
        return new CheckedInContent(str, str3, str2);
    }

    @Nullable
    public static final CommonContent mapToCommonContent(@Nullable HashMap<String, Object> map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get(CONTINUE_LABEL);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Object obj2 = map.get(SAVE_LABEL);
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        Object obj3 = map.get(NEXT_LABEL);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj4 = map.get(CANCEL_LABEL);
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        return new CommonContent(str, str2, str3, str4 != null ? str4 : "");
    }

    @Nullable
    public static final ErrorContent mapToErrorContent(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "<this>");
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str = sections.get(GENERIC_ERROR);
        if (str == null) {
            str = "";
        }
        String str2 = sections.get(POST_SAVE_ERROR);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = sections.get(CANCEL_RES_ERROR);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = sections.get(WRONG_GUEST_ERROR);
        return new ErrorContent(str, str2, str3, str4 != null ? str4 : "");
    }

    @Nullable
    public static final InformationSection mapToInformationSection(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "<this>");
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str = sections.get("title");
        if (str == null) {
            str = "";
        }
        String str2 = sections.get(TITLE_ACCESSIBILITY);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = sections.get(ADDITIONAL_INFORMATION_DETAIL);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = sections.get(REVIEW_DETAILS);
        return new InformationSection(str, str2, str3, str4 != null ? str4 : "");
    }

    @NotNull
    public static final HashMap<String, Object> mapToModuleDescriptionToHashMap(@NotNull Description description, @NotNull String str) {
        Intrinsics.checkNotNullParameter(description, "<this>");
        Intrinsics.checkNotNullParameter(str, "section");
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> sections = description.getSections();
        if (sections != null) {
            for (Map.Entry<String, Object> entry : sections.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof List) {
                    getListFromValue(str, (List) value, map);
                } else if (value instanceof LinkedTreeMap) {
                    getLinkedTreeMapFromValue((LinkedTreeMap) value, key, map);
                } else if (value instanceof Double) {
                    map.put(key, value);
                } else {
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                    map.put(key, (String) value);
                }
            }
        }
        return map;
    }

    public static /* synthetic */ HashMap mapToModuleDescriptionToHashMap$default(Description description, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return mapToModuleDescriptionToHashMap(description, str);
    }

    @Nullable
    public static final Header mapToOlciHeader(@Nullable HashMap<String, Object> map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get("title");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Object obj2 = map.get(TITLE_ACCESSIBILITY);
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        Object obj3 = map.get(TITLE_VACATION_INFO);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj4 = map.get(TITLE_VACATION_INFO_ACCESSIBILITY);
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        return new Header(str, str2, str3, str4 != null ? str4 : "");
    }

    @Nullable
    public static final ReservationAddressModalSection mapToReservationAddressModalSection(@NotNull Module module) {
        Object obj;
        String str;
        Description description;
        Description description2;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default = (descriptions == null || (description2 = (Description) CollectionsKt.lastOrNull(descriptions)) == null) ? null : mapToModuleDescriptionToHashMap$default(description2, null, 1, null);
        List<Description> descriptions2 = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default2 = (descriptions2 == null || (description = (Description) CollectionsKt.firstOrNull(descriptions2)) == null) ? null : mapToModuleDescriptionToHashMap$default(description, null, 1, null);
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str2 = sections.get("title");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = sections.get(TITLE_ACCESSIBILITY);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = sections.get("description");
        if (str4 == null) {
            str4 = "";
        }
        Object obj2 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(REQUIRED_FIELD_TEXT) : null;
        String str5 = obj2 instanceof String ? (String) obj2 : null;
        if (str5 == null) {
            str5 = "";
        }
        Object obj3 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(COUNTRY_LABEL) : null;
        String str6 = obj3 instanceof String ? (String) obj3 : null;
        if (str6 == null) {
            str6 = "";
        }
        Object obj4 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(ADDRESS_LINE_ONE_LABEL) : null;
        String str7 = obj4 instanceof String ? (String) obj4 : null;
        if (str7 == null) {
            str7 = "";
        }
        Object obj5 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(ADDRESS_LINE_TWO_LABEL) : null;
        String str8 = obj5 instanceof String ? (String) obj5 : null;
        if (str8 == null) {
            str8 = "";
        }
        Object obj6 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(CITY_LABEL) : null;
        String str9 = obj6 instanceof String ? (String) obj6 : null;
        if (str9 == null) {
            str9 = "";
        }
        Object obj7 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(STATE_LABEL) : null;
        String str10 = obj7 instanceof String ? (String) obj7 : null;
        if (str10 == null) {
            str10 = "";
        }
        Object obj8 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(PROVINCE_LABEL) : null;
        String str11 = obj8 instanceof String ? (String) obj8 : null;
        if (str11 == null) {
            str11 = "";
        }
        if (mapMapToModuleDescriptionToHashMap$default != null) {
            obj = mapMapToModuleDescriptionToHashMap$default.get(COUNTY_LABEL);
            str = null;
        } else {
            obj = null;
            str = null;
        }
        String str12 = obj instanceof String ? (String) obj : str;
        if (str12 == null) {
            str12 = "";
        }
        Object obj9 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(TERRITORY_LABEL) : str;
        String str13 = str4;
        String str14 = obj9 instanceof String ? (String) obj9 : str;
        if (str14 == null) {
            str14 = "";
        }
        Object obj10 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(ZIP_CODE_LABEL) : str;
        String str15 = str14;
        String str16 = obj10 instanceof String ? (String) obj10 : str;
        if (str16 == null) {
            str16 = "";
        }
        Object obj11 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(POSTAL_CODE_LABEL) : str;
        String str17 = str16;
        String str18 = obj11 instanceof String ? (String) obj11 : str;
        if (str18 == null) {
            str18 = "";
        }
        Object obj12 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(SAVE_ADDRESS_TO_PROFILE_TEXT) : str;
        String str19 = obj12 instanceof String ? (String) obj12 : str;
        String str20 = str19 == null ? "" : str19;
        Object obj13 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(ENTER_ADDRESS) : str;
        String str21 = obj13 instanceof String ? (String) obj13 : str;
        String str22 = str21 == null ? "" : str21;
        Object obj14 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(ENTER_CITY) : str;
        String str23 = obj14 instanceof String ? (String) obj14 : str;
        String str24 = str23 == null ? "" : str23;
        Object obj15 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(ENTER_STATE) : str;
        String str25 = obj15 instanceof String ? (String) obj15 : str;
        String str26 = str25 == null ? "" : str25;
        Object obj16 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(ENTER_POSTAL_CODE) : str;
        String str27 = obj16 instanceof String ? (String) obj16 : str;
        String str28 = str27 == null ? "" : str27;
        Object obj17 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(ENTER_ZIP_CODE) : str;
        String str29 = obj17 instanceof String ? (String) obj17 : str;
        String str30 = str29 == null ? "" : str29;
        Object obj18 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(ADDRESS_ERROR) : str;
        String str31 = obj18 instanceof String ? (String) obj18 : str;
        String str32 = str31 == null ? "" : str31;
        Object obj19 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(CITY_ERROR) : str;
        String str33 = obj19 instanceof String ? (String) obj19 : str;
        String str34 = str33 == null ? "" : str33;
        Object obj20 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(ZIP_CODE_ERROR) : str;
        String str35 = obj20 instanceof String ? (String) obj20 : str;
        return new ReservationAddressModalSection(str2, str3, str13, str5, str6, str7, str8, str9, str10, str11, str12, str15, str17, str18, str20, str22, str24, str26, str28, str30, str32, str34, str35 == null ? "" : str35);
    }

    @Nullable
    public static final ReservationAddressSection mapToReservationAddressSection(@NotNull Module module) {
        Description description;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default = (descriptions == null || (description = (Description) CollectionsKt.firstOrNull(descriptions)) == null) ? null : mapToModuleDescriptionToHashMap$default(description, null, 1, null);
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str = sections.get("title");
        if (str == null) {
            str = "";
        }
        String str2 = sections.get(TITLE_ACCESSIBILITY);
        if (str2 == null) {
            str2 = "";
        }
        Object obj = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(REQUIRED_FIELD_MISSING) : null;
        String str3 = obj instanceof String ? (String) obj : null;
        return new ReservationAddressSection(str, str2, str3 != null ? str3 : "");
    }

    @Nullable
    public static final ResortCommunicationSection mapToResortCommunicationSection(@NotNull Module module) {
        Object obj;
        String str;
        Description description;
        Description description2;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default = (descriptions == null || (description2 = (Description) CollectionsKt.firstOrNull(descriptions)) == null) ? null : mapToModuleDescriptionToHashMap$default(description2, null, 1, null);
        List<Description> descriptions2 = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default2 = (descriptions2 == null || (description = (Description) CollectionsKt.lastOrNull(descriptions2)) == null) ? null : mapToModuleDescriptionToHashMap$default(description, null, 1, null);
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str2 = sections.get("title");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = sections.get(TITLE_ACCESSIBILITY);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = sections.get("description");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = sections.get(ADDITIONAL_INFORMATION_TEXT);
        if (str5 == null) {
            str5 = "";
        }
        Object obj2 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get("email") : null;
        String str6 = obj2 instanceof String ? (String) obj2 : null;
        if (str6 == null) {
            str6 = "";
        }
        Object obj3 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get("phone") : null;
        String str7 = obj3 instanceof String ? (String) obj3 : null;
        if (str7 == null) {
            str7 = "";
        }
        Object obj4 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(MOBILE_INFO_TEXT_AVAILABILITY) : null;
        String str8 = obj4 instanceof String ? (String) obj4 : null;
        if (str8 == null) {
            str8 = "";
        }
        Object obj5 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(MOBILE_INFO_TEXT_RATES) : null;
        String str9 = obj5 instanceof String ? (String) obj5 : null;
        if (str9 == null) {
            str9 = "";
        }
        Object obj6 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(REVIEW_EMAIL) : null;
        String str10 = obj6 instanceof String ? (String) obj6 : null;
        if (str10 == null) {
            str10 = "";
        }
        Object obj7 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(REVIEW_PHONE) : null;
        String str11 = obj7 instanceof String ? (String) obj7 : null;
        if (str11 == null) {
            str11 = "";
        }
        if (mapMapToModuleDescriptionToHashMap$default != null) {
            obj = mapMapToModuleDescriptionToHashMap$default.get(REVIEW_NO_EMAIL);
            str = null;
        } else {
            obj = null;
            str = null;
        }
        String str12 = obj instanceof String ? (String) obj : str;
        if (str12 == null) {
            str12 = "";
        }
        Object obj8 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(REVIEW_NO_PHONE) : str;
        String str13 = str5;
        String str14 = obj8 instanceof String ? (String) obj8 : str;
        if (str14 == null) {
            str14 = "";
        }
        Object obj9 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(PRIVACY_POLICY_TEXT) : str;
        String str15 = str14;
        String str16 = obj9 instanceof String ? (String) obj9 : str;
        if (str16 == null) {
            str16 = "";
        }
        Object obj10 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(PRIVACY_POLICY_LINK) : str;
        String str17 = obj10 instanceof String ? (String) obj10 : str;
        String str18 = str17 == null ? "" : str17;
        Object obj11 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(EMPTY_TEXT) : str;
        String str19 = obj11 instanceof String ? (String) obj11 : str;
        String str20 = str19 == null ? "" : str19;
        Object obj12 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(INVALID_PHONE_TEXT) : str;
        String str21 = obj12 instanceof String ? (String) obj12 : str;
        String str22 = str21 == null ? "" : str21;
        Object obj13 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(INVALID_EMAIL_TEXT) : str;
        String str23 = obj13 instanceof String ? (String) obj13 : str;
        return new ResortCommunicationSection(str2, str3, str4, str13, str6, str7, str8, str9, str10, str11, str12, str15, str16, str18, str20, str22, str23 == null ? "" : str23);
    }

    @Nullable
    public static final ResortPinSection mapToResortPinSection(@NotNull Module module) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(module, "<this>");
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str3 = sections.get("title");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = sections.get(TITLE_ACCESSIBILITY);
        if (str4 == null) {
            str4 = "";
        }
        String str5 = sections.get("description");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = sections.get(PIN_NOT_SET_TEXT);
        if (str6 == null) {
            str6 = "";
        }
        String str7 = sections.get(PIN_NOT_SET_TEXT_SECOND);
        if (str7 == null) {
            str7 = "";
        }
        String str8 = sections.get(PIN_ALREADY_SET_TEXT);
        if (str8 == null) {
            String str9 = str7;
            str2 = "";
            str = str9;
        } else {
            str = str7;
            str2 = str8;
        }
        return new ResortPinSection(str3, str4, str5, str6, str, str2);
    }

    @Nullable
    public static final RoomRequestSection mapToRoomRequestSection(@NotNull Module module) {
        Description description;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        HashMap<String, Object> mapMapToModuleDescriptionToHashMap = (descriptions == null || (description = (Description) CollectionsKt.firstOrNull(descriptions)) == null) ? null : mapToModuleDescriptionToHashMap(description, ROOM_REQUEST_SECTION);
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str = sections.get("title");
        if (str == null) {
            str = "";
        }
        String str2 = sections.get(TITLE_ACCESSIBILITY);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = sections.get("description");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = sections.get(NO_REQUEST_TEXT);
        if (str4 == null) {
            str4 = "";
        }
        Object obj = mapMapToModuleDescriptionToHashMap != null ? mapMapToModuleDescriptionToHashMap.get(PREFER_ROOM_READY) : null;
        String str5 = obj instanceof String ? (String) obj : null;
        if (str5 == null) {
            str5 = "";
        }
        Object obj2 = mapMapToModuleDescriptionToHashMap != null ? mapMapToModuleDescriptionToHashMap.get(ADDITIONAL_INFORMATION_TEXT) : null;
        String str6 = obj2 instanceof String ? (String) obj2 : null;
        if (str6 == null) {
            str6 = "";
        }
        Object obj3 = mapMapToModuleDescriptionToHashMap != null ? mapMapToModuleDescriptionToHashMap.get(ROOM_REQUEST_FIRST) : null;
        String str7 = obj3 instanceof String ? (String) obj3 : null;
        if (str7 == null) {
            str7 = "";
        }
        Object obj4 = mapMapToModuleDescriptionToHashMap != null ? mapMapToModuleDescriptionToHashMap.get(ROOM_REQUEST_SECOND) : null;
        String str8 = obj4 instanceof String ? (String) obj4 : null;
        return new RoomRequestSection(str, str2, str3, str4, str5, str6, str7, str8 == null ? "" : str8);
    }

    @Nullable
    public static final SetPinSection mapToSetPinSection(@NotNull Module module) {
        Object obj;
        String str;
        Description description;
        Description description2;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default = (descriptions == null || (description2 = (Description) CollectionsKt.lastOrNull(descriptions)) == null) ? null : mapToModuleDescriptionToHashMap$default(description2, null, 1, null);
        List<Description> descriptions2 = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default2 = (descriptions2 == null || (description = (Description) CollectionsKt.firstOrNull(descriptions2)) == null) ? null : mapToModuleDescriptionToHashMap$default(description, null, 1, null);
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str2 = sections.get("title");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = sections.get(TITLE_ACCESSIBILITY);
        if (str3 == null) {
            str3 = "";
        }
        Object obj2 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get("setPin") : null;
        String str4 = obj2 instanceof String ? (String) obj2 : null;
        if (str4 == null) {
            str4 = "";
        }
        Object obj3 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(ENTER_PIN_WATER_MARK) : null;
        String str5 = obj3 instanceof String ? (String) obj3 : null;
        if (str5 == null) {
            str5 = "";
        }
        Object obj4 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(CONFIRM_PIN_WATER_MARK) : null;
        String str6 = obj4 instanceof String ? (String) obj4 : null;
        if (str6 == null) {
            str6 = "";
        }
        Object obj5 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(ALREADY_PIN_SET) : null;
        String str7 = obj5 instanceof String ? (String) obj5 : null;
        if (str7 == null) {
            str7 = "";
        }
        Object obj6 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(PIN_CHECKBOX_MESSAGE) : null;
        String str8 = obj6 instanceof String ? (String) obj6 : null;
        if (str8 == null) {
            str8 = "";
        }
        Object obj7 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(MANAGE_PIN) : null;
        String str9 = obj7 instanceof String ? (String) obj7 : null;
        if (str9 == null) {
            str9 = "";
        }
        Object obj8 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(YOUR_PIN) : null;
        String str10 = obj8 instanceof String ? (String) obj8 : null;
        if (str10 == null) {
            str10 = "";
        }
        Object obj9 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(DISABLED_MESSAGE) : null;
        String str11 = obj9 instanceof String ? (String) obj9 : null;
        String str12 = str11 == null ? "" : str11;
        Object obj10 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(PIN_ERROR) : null;
        String str13 = obj10 instanceof String ? (String) obj10 : null;
        String str14 = str13 == null ? "" : str13;
        if (mapMapToModuleDescriptionToHashMap$default2 != null) {
            obj = mapMapToModuleDescriptionToHashMap$default2.get(PIN_NUMBER_ERROR);
            str = null;
        } else {
            obj = null;
            str = null;
        }
        String str15 = obj instanceof String ? (String) obj : str;
        if (str15 == null) {
            str15 = "";
        }
        Object obj11 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(PIN_NUMBER_SEQUENTIAL_ERROR) : str;
        String str16 = str15;
        String str17 = obj11 instanceof String ? (String) obj11 : str;
        String str18 = str17 == null ? "" : str17;
        Object obj12 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(CONFIRM_PIN_ERROR) : str;
        String str19 = obj12 instanceof String ? (String) obj12 : str;
        String str20 = str19 == null ? "" : str19;
        Object obj13 = mapMapToModuleDescriptionToHashMap$default2 != null ? mapMapToModuleDescriptionToHashMap$default2.get(PIN_MISS_MATCH) : str;
        String str21 = obj13 instanceof String ? (String) obj13 : str;
        return new SetPinSection(str2, str3, str4, str5, str6, str7, str8, str9, str10, str12, str14, str16, str18, str20, str21 == null ? "" : str21);
    }

    @Nullable
    public static final SettlementDetailSection mapToSettlementDetailSection(@NotNull Module module) {
        Description description;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default = (descriptions == null || (description = (Description) CollectionsKt.firstOrNull(descriptions)) == null) ? null : mapToModuleDescriptionToHashMap$default(description, null, 1, null);
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str = sections.get("title");
        if (str == null) {
            str = "";
        }
        String str2 = sections.get(TITLE_ACCESSIBILITY);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = sections.get("description");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = sections.get(ADDITIONAL_INFORMATION_TEXT);
        if (str4 == null) {
            str4 = "";
        }
        String str5 = sections.get(ADDITIONAL_INFORMATION_DETAIL);
        if (str5 == null) {
            str5 = "";
        }
        String str6 = sections.get(ADDITIONAL_INFORMATION_DETAIL_REVIEW);
        if (str6 == null) {
            str6 = "";
        }
        Object obj = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(SCAN_CARD_TEXT) : null;
        String str7 = obj instanceof String ? (String) obj : null;
        if (str7 == null) {
            str7 = "";
        }
        Object obj2 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(ADD_CARD_TEXT) : null;
        String str8 = obj2 instanceof String ? (String) obj2 : null;
        if (str8 == null) {
            str8 = "";
        }
        Object obj3 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(UPDATE_CARD_TEXT) : null;
        String str9 = obj3 instanceof String ? (String) obj3 : null;
        return new SettlementDetailSection(str, str2, str3, str4, str5, str6, str7, str8, str9 == null ? "" : str9);
    }

    @Nullable
    public static final TermsAndConditionsSection mapToTermsAndCondition(@NotNull Module module) {
        Description description;
        Intrinsics.checkNotNullParameter(module, "<this>");
        List<Description> descriptions = module.getDescriptions();
        HashMap mapMapToModuleDescriptionToHashMap$default = (descriptions == null || (description = (Description) CollectionsKt.firstOrNull(descriptions)) == null) ? null : mapToModuleDescriptionToHashMap$default(description, null, 1, null);
        HashMap<String, String> sections = module.getSections();
        if (sections == null) {
            return null;
        }
        String str = sections.get("title");
        if (str == null) {
            str = "";
        }
        String str2 = sections.get(TITLE_ACCESSIBILITY);
        if (str2 == null) {
            str2 = "";
        }
        Object obj = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get("description") : null;
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj2 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(LINK_TEXT) : null;
        String str4 = obj2 instanceof String ? (String) obj2 : null;
        if (str4 == null) {
            str4 = "";
        }
        Object obj3 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(LINK_TEXT_ACCESSIBILITY) : null;
        String str5 = obj3 instanceof String ? (String) obj3 : null;
        if (str5 == null) {
            str5 = "";
        }
        Object obj4 = mapMapToModuleDescriptionToHashMap$default != null ? mapMapToModuleDescriptionToHashMap$default.get(ACCEPT) : null;
        String str6 = obj4 instanceof String ? (String) obj4 : null;
        return new TermsAndConditionsSection(str, str2, str3, str4, str5, str6 == null ? "" : str6);
    }
}
