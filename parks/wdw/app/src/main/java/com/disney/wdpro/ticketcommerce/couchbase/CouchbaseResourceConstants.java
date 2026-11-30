package com.disney.wdpro.ticketcommerce.couchbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\b\u0092\u0001\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0096\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0097\u0001"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/couchbase/CouchbaseResourceConstants;", "", "<init>", "()V", "ADULT_PRICE_PER_TICKET", "", "CHILD_PRICE_PER_TICKET", "DESCRIPTION", "DESCRIPTION_ONE_DAY", "SUBTOTAL_LABEL", "SUBTOTAL_SUBTEXT", "TAX_LABEL", "TITLE", "INFO_BUTTON_TEXT", "INFO_BUTTON_URL", "INFO_DEEP_LINK", "INFO_DESCRIPTION", "INFO_TITLE", "INFO_ICON", "IMPORTANT_DETAILS", "INVALID_DETAILS", "INVALID_TITLE", "TITLE_ONE_DAY", "TRAY_DISCLAIMER", "TRAY_FROM", "TRAY_LINK", "TRAY_LINK_TEXT", "TRAY_MULTI_DAY_DETAILS", "TRAY_ONE_DAY_FROM_PRICING", "TRAY_PRICE_PER_DAY", "TRAY_PRICE_PER_ONE_DAY", "TRAY_PRICE_PER_TICKET", "TRAY_PRICE_RANGE", "TRAY_VALID_DATES", "TRAY_VALID_DATES_ONE_DAY", "LOWEST_RATE_LINK_TEXT", "ACCESSIBILITY_FORMAT", "FROM", "PER_DAY", "ONE_DAY_LABEL", "ADULT_AGE", "CHILD_AGE", "MAX_ALLOWED_MESSAGE", "PRICE_PER_TICKET", "LEARN_MORE", "PER_TICKET", "SELECT_PARK_TITLE", "STOP_SALE_MESSAGE", "UNAVAILABLE", "STANDARD_MESSAGE", "CONTINUE_BUTTON", "LOADER", "LOADING", "NAVIGATION_TITLE", "ICON", "MESSAGE", "BUTTON_TEXT", "URL", "BUTTON", "BUTTON_SUBMIT_CHANGES", "BUTTON_CONTINUE", "FLEX_DESCRIPTION", "FLEX_CURRENT_SELECTION", "BUTTON_MORE_CHANGES", "DISCLAIMER_MESSAGE", "TRAY_SELECTION_ORIGINAL", "TRAY_SELECTION_NEW", "TRAY_DATE", "TRAY_DATE_RANGE_1_DAY", "TRAY_DATE_RANGE", "TRAY_DATE_PARK_SPECIFIC", "TOTAL_COST_TO_CHANGE_FROM_TEXT", "TRAY_COST_TO_CHANGE", "TRAY_FROM_PRICE", "BUTTON_CHECKOUT_NO_COST", "SELECT_YOUR_PARK_TITLE", "EXPLANATION", "STOP_SALE_EXPLANATION", "BUTTON_CHECKOUT", "BUTTON_CANCEL", "COST_PER_TICKET", "NO_COST_PER_TICKET", "COST_TO_CHANGE", "PRICING_SUM_USD", "PRICING_SUM_SUBTOTAL", "PRICING_SUM_TAX", "PRICING_SUM_ADULT_QTY", "PRICING_SUM_CHILD_QTY", "PRICING_SUM_DETAILS_1_DAY", "PRICING_SUM_DETAILS_MULTI_DAY", "VIEW_DETAILS_TITLE", "VIEW_DETAILS_MODEL", "CHANGE_PARTY_TITLE", "REQUESTED_CHANGE", "ORIGINAL_TICKET", "BUTTON_UNDO", "STOP_SALE_ITEM_CAPTION", "PARK_SELECTION_TITLE", "MULTI_DAY", "SINGLE_DAY", "REMAINING_BEFORE_PURCHASE", "REMAINING_AFTER_PURCHASE", "VALIDITY_DATES_FLEX", "VALIDITY_DATES", "VALIDITY_DATES_1_DAY_FLEX", "VALIDITY_DATES_1_DAY", "VALIDITY_DATES_1_DAY_WITH_BUFFER_FLEX", "VALIDITY_DATES_1_DAY_WITH_BUFFER", "BLOCKOUT_NOTIFICATION_ICON", "BLOCKOUT_NOTIFICATION_TITLE", "BLOCKOUT_NOTIFICATION_DESCRIPTION", "BLOCKOUT_NOTIFICATION_BUTTON_TEXT", "BLOCKOUT_NOTIFICATION_URL", "BLOCKOUT_NOTIFICATION_BUTTON_URL", "BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_HEADER", "BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_MESSAGE", "TICKET_SELECTED_TITLE", "NO_TICKET_SELECTED_TITLE", "NO_TICKET_SELECTED_DESCRIPTION", "MAX_PARTY_SIZE_DESCRIPTION", "VALID_DATES_TITLE", "NUM_DAYS_TITLE", "TICKET_TYPE_TITLE", "ANNUAL_PASSES_TITLE", "ANNUAL_PASSES_DESCRIPTION", "IMPORTANT_DETAILS_LINK", "IMPORTANT_DETAILS_HEADERS", "ME", "ANYONE_ELSE_HEADER_TITLE", "SELECT_NUMBER_OF_DAYS_HEADER_TITLE", "PRICING_MODAL_ICON", "PRICING_MODAL_NEW_PRICE", "PRICING_MODAL_NEW_PRICE_BREAKDOWN_TEMPLATE", "PRICING_MODAL_OLD_PRICE", "PRICING_MODAL_OLD_PRICE_TEMPLATE", "PRICING_MODAL_VALID_ON_SINGLE_DAY_TEMPLATE", "PRICING_MODAL_VALID_ON_MULTI_DAY_TEMPLATE", "PRICING_MODAL_VALID_ON_SINGLE_DAY_PHP_TEMPLATE", "PRICING_MODAL_MAIN_TITLE", "PRICING_MODAL_MAIN_DESCRIPTION", "PRICING_MODAL_SECONDARY_DESCRIPTION", "PRICING_MODAL_VALID_ON_SINGLE_DAY", "PRICING_MODAL_VALID_ON_MULTI_DAY", "PRICING_MODAL_VALID_ON_SINGLE_DAY_PHP", "PRICING_MODAL_DOWN_PAYMENT_TEMPLATE", "PRICING_MODAL_MONTHLY_PAYMENT_TEMPLATE", "PRICING_MODAL_DECLINE_PRICE_CHANGES", "PRICING_MODAL_ACCEPT_PRICE_CHANGES", "PRICING_MODAL_BACK_PRESSED_TOAST", "CME_RESERVATION_AVAILABILITY_CALENDAR", "DfmConstants", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CouchbaseResourceConstants {

    @NotNull
    public static final String ACCESSIBILITY_FORMAT = "accessibilityFormat";

    @NotNull
    public static final String ADULT_AGE = "adultAge";

    @NotNull
    public static final String ADULT_PRICE_PER_TICKET = "adultPricePerTicket";

    @NotNull
    public static final String ANNUAL_PASSES_DESCRIPTION = "annualPassesDescription";

    @NotNull
    public static final String ANNUAL_PASSES_TITLE = "annualPassesTitle";

    @NotNull
    public static final String ANYONE_ELSE_HEADER_TITLE = "anyoneElseHeaderTitle";

    @NotNull
    public static final String BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_HEADER = "blockoutCalendarDatesNotAvailableHeader";

    @NotNull
    public static final String BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_MESSAGE = "blockoutCalendarDatesNotAvailableMessage";

    @NotNull
    public static final String BLOCKOUT_NOTIFICATION_BUTTON_TEXT = "blockoutNotificationButtonText";

    @NotNull
    public static final String BLOCKOUT_NOTIFICATION_BUTTON_URL = "blockoutNotificationButtonUrl";

    @NotNull
    public static final String BLOCKOUT_NOTIFICATION_DESCRIPTION = "blockoutNotificationDescription";

    @NotNull
    public static final String BLOCKOUT_NOTIFICATION_ICON = "blockoutNotificationIcon";

    @NotNull
    public static final String BLOCKOUT_NOTIFICATION_TITLE = "blockoutNotificationTitle";

    @NotNull
    public static final String BLOCKOUT_NOTIFICATION_URL = "blockoutNotificationUrl";

    @NotNull
    public static final String BUTTON = "button";

    @NotNull
    public static final String BUTTON_CANCEL = "buttonCancel";

    @NotNull
    public static final String BUTTON_CHECKOUT = "buttonCheckout";

    @NotNull
    public static final String BUTTON_CHECKOUT_NO_COST = "buttonCheckoutNoCost";

    @NotNull
    public static final String BUTTON_CONTINUE = "buttonContinue";

    @NotNull
    public static final String BUTTON_MORE_CHANGES = "buttonMoreChanges";

    @NotNull
    public static final String BUTTON_SUBMIT_CHANGES = "buttonSubmitChanges";

    @NotNull
    public static final String BUTTON_TEXT = "buttonText";

    @NotNull
    public static final String BUTTON_UNDO = "buttonUndo";

    @NotNull
    public static final String CHANGE_PARTY_TITLE = "changePartyTitle";

    @NotNull
    public static final String CHILD_AGE = "childAge";

    @NotNull
    public static final String CHILD_PRICE_PER_TICKET = "childPricePerTicket";

    @NotNull
    public static final String CME_RESERVATION_AVAILABILITY_CALENDAR = "cmeReservationAvailabilityCalendar";

    @NotNull
    public static final String CONTINUE_BUTTON = "continueButton";

    @NotNull
    public static final String COST_PER_TICKET = "costPerTicket";

    @NotNull
    public static final String COST_TO_CHANGE = "costToChange";

    @NotNull
    public static final String DESCRIPTION = "description";

    @NotNull
    public static final String DESCRIPTION_ONE_DAY = "description1Day";

    @NotNull
    public static final String DISCLAIMER_MESSAGE = "disclaimerMessage";

    @NotNull
    public static final String EXPLANATION = "explanation";

    @NotNull
    public static final String FLEX_CURRENT_SELECTION = "flexCurrentSelection";

    @NotNull
    public static final String FLEX_DESCRIPTION = "flexDescription";

    @NotNull
    public static final String FROM = "from";

    @NotNull
    public static final String ICON = "icon";

    @NotNull
    public static final String IMPORTANT_DETAILS = "importantDetails";

    @NotNull
    public static final String IMPORTANT_DETAILS_HEADERS = "importantDetailsHeader";

    @NotNull
    public static final String IMPORTANT_DETAILS_LINK = "importantDetailsLink";

    @NotNull
    public static final String INFO_BUTTON_TEXT = "buttonText";

    @NotNull
    public static final String INFO_BUTTON_URL = "buttonUrl";

    @NotNull
    public static final String INFO_DEEP_LINK = "deeplink";

    @NotNull
    public static final String INFO_DESCRIPTION = "description";

    @NotNull
    public static final String INFO_ICON = "icon";

    @NotNull
    public static final String INFO_TITLE = "title";

    @NotNull
    public static final CouchbaseResourceConstants INSTANCE = new CouchbaseResourceConstants();

    @NotNull
    public static final String INVALID_DETAILS = "invalidDetails";

    @NotNull
    public static final String INVALID_TITLE = "invalidTitle";

    @NotNull
    public static final String LEARN_MORE = "learnMore";

    @NotNull
    public static final String LOADER = "loader";

    @NotNull
    public static final String LOADING = "loading";

    @NotNull
    public static final String LOWEST_RATE_LINK_TEXT = "lowestRateLinkText";

    @NotNull
    public static final String MAX_ALLOWED_MESSAGE = "maxAllowedMessage";

    @NotNull
    public static final String MAX_PARTY_SIZE_DESCRIPTION = "maxPartySizeDescription";

    @NotNull
    public static final String ME = "me";

    @NotNull
    public static final String MESSAGE = "message";

    @NotNull
    public static final String MULTI_DAY = "multiDay";

    @NotNull
    public static final String NAVIGATION_TITLE = "navigationTitle";

    @NotNull
    public static final String NO_COST_PER_TICKET = "noCostPerTicket";

    @NotNull
    public static final String NO_TICKET_SELECTED_DESCRIPTION = "noTicketSelectedDescription";

    @NotNull
    public static final String NO_TICKET_SELECTED_TITLE = "noTicketSelectedTitle";

    @NotNull
    public static final String NUM_DAYS_TITLE = "numberOfDaysTitle";

    @NotNull
    public static final String ONE_DAY_LABEL = "oneDayLabel";

    @NotNull
    public static final String ORIGINAL_TICKET = "originalTicket";

    @NotNull
    public static final String PARK_SELECTION_TITLE = "parkSelectionTitle";

    @NotNull
    public static final String PER_DAY = "perDay";

    @NotNull
    public static final String PER_TICKET = "perTicket";

    @NotNull
    public static final String PRICE_PER_TICKET = "pricePerTicket";

    @NotNull
    public static final String PRICING_MODAL_ACCEPT_PRICE_CHANGES = "acceptPriceChanges";

    @NotNull
    public static final String PRICING_MODAL_BACK_PRESSED_TOAST = "backButtonMessage";

    @NotNull
    public static final String PRICING_MODAL_DECLINE_PRICE_CHANGES = "declinePriceChanges";

    @NotNull
    public static final String PRICING_MODAL_DOWN_PAYMENT_TEMPLATE = "downPaymentTemplate";

    @NotNull
    public static final String PRICING_MODAL_ICON = "icon";

    @NotNull
    public static final String PRICING_MODAL_MAIN_DESCRIPTION = "mainDescription";

    @NotNull
    public static final String PRICING_MODAL_MAIN_TITLE = "mainTitle";

    @NotNull
    public static final String PRICING_MODAL_MONTHLY_PAYMENT_TEMPLATE = "monthlyPaymentTemplate";

    @NotNull
    public static final String PRICING_MODAL_NEW_PRICE = "newPrice";

    @NotNull
    public static final String PRICING_MODAL_NEW_PRICE_BREAKDOWN_TEMPLATE = "newPriceBreackdownTemplate";

    @NotNull
    public static final String PRICING_MODAL_OLD_PRICE = "oldPrice";

    @NotNull
    public static final String PRICING_MODAL_OLD_PRICE_TEMPLATE = "oldPriceTemplate";

    @NotNull
    public static final String PRICING_MODAL_SECONDARY_DESCRIPTION = "secondaryDescription";

    @NotNull
    public static final String PRICING_MODAL_VALID_ON_MULTI_DAY = "validOnMultiDay";

    @NotNull
    public static final String PRICING_MODAL_VALID_ON_MULTI_DAY_TEMPLATE = "validOnMultiDayTemplate";

    @NotNull
    public static final String PRICING_MODAL_VALID_ON_SINGLE_DAY = "validOnSingleDay";

    @NotNull
    public static final String PRICING_MODAL_VALID_ON_SINGLE_DAY_PHP = "validOnSingleDayPhp";

    @NotNull
    public static final String PRICING_MODAL_VALID_ON_SINGLE_DAY_PHP_TEMPLATE = "validOnSingleDayPhpTemplate";

    @NotNull
    public static final String PRICING_MODAL_VALID_ON_SINGLE_DAY_TEMPLATE = "validOnSingleDayTemplate";

    @NotNull
    public static final String PRICING_SUM_ADULT_QTY = "pricingSumAdultQty";

    @NotNull
    public static final String PRICING_SUM_CHILD_QTY = "pricingSumChildQty";

    @NotNull
    public static final String PRICING_SUM_DETAILS_1_DAY = "pricingSumDetails1Day";

    @NotNull
    public static final String PRICING_SUM_DETAILS_MULTI_DAY = "pricingSumDetailsMultiDay";

    @NotNull
    public static final String PRICING_SUM_SUBTOTAL = "pricingSumSubtotal";

    @NotNull
    public static final String PRICING_SUM_TAX = "pricingSumTax";

    @NotNull
    public static final String PRICING_SUM_USD = "pricingSumUSD";

    @NotNull
    public static final String REMAINING_AFTER_PURCHASE = "remainingAfterPurchase";

    @NotNull
    public static final String REMAINING_BEFORE_PURCHASE = "remainingBeforePurchase";

    @NotNull
    public static final String REQUESTED_CHANGE = "requestedChange";

    @NotNull
    public static final String SELECT_NUMBER_OF_DAYS_HEADER_TITLE = "headerTitle";

    @NotNull
    public static final String SELECT_PARK_TITLE = "selectParkTitle";

    @NotNull
    public static final String SELECT_YOUR_PARK_TITLE = "selectYourParkTitle";

    @NotNull
    public static final String SINGLE_DAY = "singleDay";

    @NotNull
    public static final String STANDARD_MESSAGE = "standardMessage";

    @NotNull
    public static final String STOP_SALE_EXPLANATION = "stopSaleExplanation";

    @NotNull
    public static final String STOP_SALE_ITEM_CAPTION = "stopSaleItemCaption";

    @NotNull
    public static final String STOP_SALE_MESSAGE = "stopSaleMessage";

    @NotNull
    public static final String SUBTOTAL_LABEL = "subtotalLabel";

    @NotNull
    public static final String SUBTOTAL_SUBTEXT = "subtotalSubtext";

    @NotNull
    public static final String TAX_LABEL = "taxLabel";

    @NotNull
    public static final String TICKET_SELECTED_TITLE = "ticketSelectedTitle";

    @NotNull
    public static final String TICKET_TYPE_TITLE = "ticketTypeTitle";

    @NotNull
    public static final String TITLE = "title";

    @NotNull
    public static final String TITLE_ONE_DAY = "title1Day";

    @NotNull
    public static final String TOTAL_COST_TO_CHANGE_FROM_TEXT = "totalCostToChangeFromText";

    @NotNull
    public static final String TRAY_COST_TO_CHANGE = "trayCostToChange";

    @NotNull
    public static final String TRAY_DATE = "trayDate";

    @NotNull
    public static final String TRAY_DATE_PARK_SPECIFIC = "trayDateParkSpecific";

    @NotNull
    public static final String TRAY_DATE_RANGE = "trayDateRange";

    @NotNull
    public static final String TRAY_DATE_RANGE_1_DAY = "trayDateRange1Day";

    @NotNull
    public static final String TRAY_DISCLAIMER = "trayDisclaimer";

    @NotNull
    public static final String TRAY_FROM = "trayFrom";

    @NotNull
    public static final String TRAY_FROM_PRICE = "trayFromPrice";

    @NotNull
    public static final String TRAY_LINK = "trayLink";

    @NotNull
    public static final String TRAY_LINK_TEXT = "trayLinkText";

    @NotNull
    public static final String TRAY_MULTI_DAY_DETAILS = "trayMultiDayDetails";

    @NotNull
    public static final String TRAY_ONE_DAY_FROM_PRICING = "tray1DayFromPricing";

    @NotNull
    public static final String TRAY_PRICE_PER_DAY = "trayPricePerDay";

    @NotNull
    public static final String TRAY_PRICE_PER_ONE_DAY = "trayPricePerDay1Day";

    @NotNull
    public static final String TRAY_PRICE_PER_TICKET = "trayPricePerTicket";

    @NotNull
    public static final String TRAY_PRICE_RANGE = "trayPriceRange";

    @NotNull
    public static final String TRAY_SELECTION_NEW = "traySelectionNew";

    @NotNull
    public static final String TRAY_SELECTION_ORIGINAL = "traySelectionOriginal";

    @NotNull
    public static final String TRAY_VALID_DATES = "trayValidDates";

    @NotNull
    public static final String TRAY_VALID_DATES_ONE_DAY = "trayValidDates1Day";

    @NotNull
    public static final String UNAVAILABLE = "unavailable";

    @NotNull
    public static final String URL = "url";

    @NotNull
    public static final String VALIDITY_DATES = "validityDates";

    @NotNull
    public static final String VALIDITY_DATES_1_DAY = "validityDates1Day";

    @NotNull
    public static final String VALIDITY_DATES_1_DAY_FLEX = "validityDates1DayFlex";

    @NotNull
    public static final String VALIDITY_DATES_1_DAY_WITH_BUFFER = "validityDates1DayWithBuffer";

    @NotNull
    public static final String VALIDITY_DATES_1_DAY_WITH_BUFFER_FLEX = "validityDates1DayWithBufferFlex";

    @NotNull
    public static final String VALIDITY_DATES_FLEX = "validityDatesFlex";

    @NotNull
    public static final String VALID_DATES_TITLE = "validDatesTitle";

    @NotNull
    public static final String VIEW_DETAILS_MODEL = "viewDetailsModel";

    @NotNull
    public static final String VIEW_DETAILS_TITLE = "viewDetailsTitle";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/couchbase/CouchbaseResourceConstants$DfmConstants;", "", "<init>", "()V", "TICKET_SALES", "", "TICKET_MODS", "TICKET_UPGRADES", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DfmConstants {

        @NotNull
        public static final DfmConstants INSTANCE = new DfmConstants();

        @NotNull
        public static final String TICKET_MODS = "ticketMods";

        @NotNull
        public static final String TICKET_SALES = "ticketSales";

        @NotNull
        public static final String TICKET_UPGRADES = "ticketUpgrades";

        private DfmConstants() {
        }
    }

    private CouchbaseResourceConstants() {
    }
}
